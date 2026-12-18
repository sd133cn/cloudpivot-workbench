import { readFileSync, writeFileSync, existsSync, mkdirSync } from 'fs';
import { join, dirname, resolve } from 'path';
import { fileURLToPath } from 'url';
import { stripGeneratedCssHeader } from './css-header.mjs';

const __dirname = dirname(fileURLToPath(import.meta.url));
const rootDir = join(__dirname, '..');

const CONTROL_TAG_MAP = {
  'a-text': 'TextControl',
  'a-textarea': 'TextareaControl',
  'a-date': 'DateControl',
  'a-number': 'NumberControl',
  'a-radio': 'RadioControl',
  'a-checkbox': 'CheckboxControl',
  'a-dropdown': 'DropdownControl',
  'a-dropdown-multi': 'DropdownMultiControl',
  'a-logic': 'LogicControl',
  'a-attachment': 'AttachmentControl',
  'a-image': 'AttachmentControl',
  'a-signature': 'SignatureControl',
  'a-location': 'LocationControl',
  'a-user-selector': 'StaffControl',
  'a-user-multi-selector': 'StaffControl',
  'a-departmentselector': 'DeptControl',
  'a-departmentmultiselector': 'DeptControl',
  // 注意：查找前 tagName 已 toLowerCase()，映射键必须全小写
  'a-staffdeptmixed': 'StaffDeptMixedControl',
  'a-sheet': 'SheetControl',
  'a-create-by': 'CreateByControl',
  'a-created-time': 'CreatedTimeControl',
  'a-sequence-no': 'SequenceNoControl',
  'a-relevance-form': 'RelevanceFormControl',
  'a-association-form': 'RelevanceFormControl', // 平台实际导出的关联表单标签名
};

/**
 * 提取控件信息（用于生成类型）
 */
function extractControls(html) {
  const topLevelControls = [];
  const sheetControls = {};

  const sheetRegex = /<a-sheet\s+[^>]*key="([^"]+)"[^>]*>([\s\S]*?)<\/a-sheet>/gi;
  let sheetMatch;

  while ((sheetMatch = sheetRegex.exec(html)) !== null) {
    const sheetKey = sheetMatch[1];
    const sheetContent = sheetMatch[2];
    sheetControls[sheetKey] = [];

    const fullSheetTag = sheetMatch[0];
    const dataNameMatch = /data-name="([^"]*)"/.exec(fullSheetTag);
    const sheetDataName = dataNameMatch ? dataNameMatch[1] : '';
    topLevelControls.push({ key: sheetKey, tagName: 'a-sheet', typeClass: 'SheetControl', dataName: sheetDataName });

    const tagRegex = /<([a-z-]+)\s+[^>]*key="([^"]+)"[^>]*data-name="([^"]*)"[^>]*>/gi;
    let tagMatch;
    while ((tagMatch = tagRegex.exec(sheetContent)) !== null) {
      const tagName = tagMatch[1].toLowerCase();
      const key = tagMatch[2];
      const dataName = tagMatch[3];
      const typeClass = CONTROL_TAG_MAP[tagName];
      if (typeClass) {
        sheetControls[sheetKey].push({ key, tagName, typeClass, dataName });
      }
    }
  }

  const htmlWithoutSheets = html.replace(/<a-sheet\s+[^>]*>[\s\S]*?<\/a-sheet>/gi, '');

  const tagRegex = /<([a-z-]+)\s+[^>]*key="([^"]+)"[^>]*data-name="([^"]*)"[^>]*>/gi;
  let tagMatch;
  while ((tagMatch = tagRegex.exec(htmlWithoutSheets)) !== null) {
    const tagName = tagMatch[1].toLowerCase();
    const key = tagMatch[2];
    const dataName = tagMatch[3];
    const typeClass = CONTROL_TAG_MAP[tagName];
    if (typeClass) {
      topLevelControls.push({ key, tagName, typeClass, dataName });
    }
  }

  return { topLevelControls, sheetControls };
}

/**
 * 提取 CSS 内容（<style> 标签内部）
 */
function extractCss(html) {
  const styleRegex = /<style[^>]*>([\s\S]*?)<\/style>/i;
  const match = styleRegex.exec(html);
  return match ? stripGeneratedCssHeader(match[1].trim()) : '';
}

/**
 * 提取 HTML 内容（从 <!--html配置--> 到 </section>，包含边界）
 */
function extractHtml(html) {
  const startMarker = '<!--html配置-->';
  const startIndex = html.indexOf(startMarker);
  
  if (startIndex === -1) {
    console.warn('未找到 <!--html配置--> 标记');
    return '';
  }
  
  const afterStart = html.substring(startIndex);
  const scriptIndex = afterStart.indexOf('<script id="customScript"');
  
  if (scriptIndex === -1) {
    const lastSectionEnd = afterStart.lastIndexOf('</section>');
    if (lastSectionEnd === -1) {
      return afterStart.trim();
    }
    return afterStart.substring(0, lastSectionEnd + '</section>'.length).trim();
  }
  
  const beforeScript = afterStart.substring(0, scriptIndex);
  const lastSectionEnd = beforeScript.lastIndexOf('</section>');
  
  if (lastSectionEnd === -1) {
    return beforeScript.trim();
  }
  
  return beforeScript.substring(0, lastSectionEnd + '</section>'.length).trim();
}

/**
 * 只去掉首尾空行，保留首行缩进
 * 用 trim() 会把首行的缩进一起吃掉，注释块的 /** 就会比后面的 * 少一级缩进
 */
function trimCodeLines(code) {
  return code.replace(/^\s*\n+/, '').replace(/\s+$/, '');
}

/**
 * 提取 JS 内容（<script id="customScript"> 标签内部）
 */
function extractJs(html) {
  const scriptRegex = /<script\s+id="customScript"[^>]*>([\s\S]*?)<\/script>/i;
  const match = scriptRegex.exec(html);
  
  if (match && match[1]) {
    let code = trimCodeLines(match[1]);
    // 移除 IIFE 包装 (function(form){ ... })，括号与 function 之间允许夹 JSDoc 注释
    const iifeMatch = /\(\s*(?:\/\*[\s\S]*?\*\/\s*)?function\s*\(\s*form\s*\)\s*\{([\s\S]*)\}\s*\)/i.exec(code);
    if (iifeMatch) {
      code = trimCodeLines(iifeMatch[1]);
    }
    // 剥掉旧版 generateCustomTs 写过的「已有的代码」包装
    return trimCodeLines(code
      .replace(/^\/\/ =+ 已有的代码 =+\s*\n/, '')
      .replace(/\n\s*\/\/ =+ 已有代码结束 =+\s*$/, ''));
  }
  
  return '';
}

/**
 * 生成 custom-types.d.ts
 */
function generateCustomTypes(topLevelControls, sheetControls) {
  const sheetKeys = Object.keys(sheetControls);

  const controlEntries = topLevelControls.map(c => {
    const comment = c.dataName ? `  /** ${c.dataName} */\n  ` : '  ';
    if (sheetKeys.includes(c.key)) {
      return `${comment}${c.key}: SheetControl<${c.key}Data>;`;
    }
    return `${comment}${c.key}: ${c.typeClass};`;
  }).join('\n');

  let sheetTypes = '';
  for (const [sheetKey, controls] of Object.entries(sheetControls)) {
    const sheetEntries = controls.map(c => {
      const comment = c.dataName ? `  /** ${c.dataName} */\n  ` : '  ';
      return `${comment}${c.key}: ${c.typeClass};`;
    }).join('\n');
    const dataEntries = controls.map(c => {
      const comment = c.dataName ? `  /** ${c.dataName} */\n  ` : '  ';
      return `${comment}${c.key}: ${c.typeClass} extends { value: infer V } ? V : any;`;
    }).join('\n');
    sheetTypes += `\ninterface ${sheetKey}Columns {\n${sheetEntries}\n}\n`;
    sheetTypes += `\ntype ${sheetKey}Data = {\n${dataEntries}\n};\n`;
  }

  return `// Auto-generated by extract.mjs - DO NOT EDIT MANUALLY
// Generated at: ${new Date().toISOString()}

interface FormControls {
${controlEntries}
}
${sheetTypes}
`;
}

/**
 * 生成 custom.html
 */
function generateCustomHtml(htmlContent, topLevelControls, sheetControls) {
  const typeNames = {
    'TextControl': '短文本',
    'TextareaControl': '长文本',
    'DateControl': '日期',
    'NumberControl': '数值',
    'RadioControl': '单选框',
    'CheckboxControl': '复选框',
    'DropdownControl': '下拉单选',
    'DropdownMultiControl': '下拉多选',
    'LogicControl': '逻辑',
    'AttachmentControl': '附件',
    'SignatureControl': '手写签名',
    'LocationControl': '地址',
    'StaffControl': '人员选择',
    'DeptControl': '部门选择',
    'StaffDeptMixedControl': '混合选人',
    'SheetControl': '子表',
    'TitleControl': '标题',
  };

  let controlList = '';
  for (const c of topLevelControls) {
    if (c.key.startsWith('creater') || c.key === 'createdTime' || c.key === 'sequenceNo' || c.key === 'title1') continue;
    const typeName = typeNames[c.typeClass] || c.typeClass;
    const name = c.dataName ? `${c.dataName}/${typeName}` : typeName;
    controlList += `  - ${c.key} (${name})\n`;
  }

  for (const [sheetKey, controls] of Object.entries(sheetControls)) {
    const sheetName = topLevelControls.find(c => c.key === sheetKey)?.dataName || sheetKey;
    controlList += `\n  子表 "${sheetName}" 的列:\n`;
    for (const c of controls) {
      const typeName = typeNames[c.typeClass] || c.typeClass;
      const name = c.dataName ? `${c.dataName}/${typeName}` : typeName;
      controlList += `  - ${c.key} (${name})\n`;
    }
  }

  return `<!--
  云枢表单 HTML 模板
  
  关联文件: custom.css, custom.js
  类型定义: custom-types.d.ts
  
  可用控件:
${controlList}
  使用说明:
  - 复制此文件内容到云枢平台的 HTML 编辑窗口
  - <a-row> 是一行，一行里面最多 4 个 <a-col>，代表 4 列
  - <a-col> 下的第一个子节点不能用 class（会被云枢平台抹除），请使用 id
  - 从第二个子节点开始可以使用 class
  
  限制说明:
  - HTML/CSS 窗口不支持引入外部样式表
  - 不支持静态 ES 模块语法（import/export 静态声明）
  - 支持引入 CDN JS 库（如 jQuery 等，可直接使用全局变量）
  - 如需引入外部 CSS，请在 JS 中动态创建:
    const link = document.createElement('link');
    link.rel = 'stylesheet';
    link.href = 'https://cdn.example.com/style.css';
    document.head.appendChild(link);
  - 如需使用 ES 模块，请在 JS 中动态引入:
    import('https://cdn.skypack.dev/lodash').then(_ => { ... });
  
  自定义控件示例:
    <a-row>
        <a-col>
            <div id="my-custom-area">
                <button class="my-btn">自定义按钮</button>
            </div>
        </a-col>
    </a-row>
-->

${htmlContent}
`;
}

/**
 * 生成 custom.css
 */
function generateCustomCss(cssContent) {
  return `/**
 * 云枢表单 CSS 样式
 * 
 * 关联文件: custom.html, custom.js
 * 
 * 使用说明:
 * - 复制此文件内容到云枢平台的 CSS 编辑窗口
 * - 选择器应与 custom.html 中的元素匹配
 */

/* ========== 原始样式 ========== */
${cssContent || '/* 暂无样式 */'}
`;
}

/**
 * 生成 custom.js
 */
function generateCustomTs(jsContent, topLevelControls, sheetControls, appCode) {
  const typeNames = {
    'TextControl': '短文本',
    'TextareaControl': '长文本',
    'DateControl': '日期',
    'NumberControl': '数值',
    'RadioControl': '单选框',
    'CheckboxControl': '复选框',
    'DropdownControl': '下拉单选',
    'DropdownMultiControl': '下拉多选',
    'LogicControl': '逻辑',
    'AttachmentControl': '附件/图片',
    'SignatureControl': '手写签名',
    'LocationControl': '位置/地址',
    'StaffControl': '人员选择',
    'DeptControl': '部门选择',
    'StaffDeptMixedControl': '混合选人',
    'SheetControl': '子表',
    'CreateByControl': '创建人',
    'CreatedTimeControl': '创建时间',
    'SequenceNoControl': '单据号',
    'TitleControl': '标题',
    'RelevanceFormControl': '关联表单',
  };

  const controlComments = topLevelControls
    .filter(c => !c.key.startsWith('creater') && c.key !== 'createdTime' && c.key !== 'sequenceNo' && c.key !== 'title1')
    .map(c => {
      const typeName = typeNames[c.typeClass] || c.typeClass;
      const name = c.dataName ? ` (${c.dataName}/${typeName})` : ` (${typeName})`;
      return ` * - ${c.key}${name}`;
    }).join('\n');

  let sheetComments = '';
  for (const [sheetKey, controls] of Object.entries(sheetControls)) {
    const sheetName = topLevelControls.find(c => c.key === sheetKey)?.dataName || sheetKey;
    sheetComments += `\n * 子表 "${sheetName}" 的列:\n`;
    sheetComments += controls.map(c => {
      const typeName = typeNames[c.typeClass] || c.typeClass;
      const name = c.dataName ? ` (${c.dataName}/${typeName})` : ` (${typeName})`;
      return ` * - ${c.key}${name}`;
    }).join('\n');
  }

// 检查是否只有模板代码
let existingCode = '';
// 云枢平台默认结构（IIFE 内部），与平台导出表单的 <script id="customScript"> 保持一致
const defaultCode = `    /**
     * 事件绑定，form.on
     * @param eventType 事件类型
     * @params function 事件
     * @param  cover    true, false 是否覆盖root的生命周期 默认不覆盖 
     */
    //数据加载后，渲染之前，this为window
    form.on('onLoad',function(data, dataPermission, interceptConfig){},'cover');
    //渲染完成后
    form.on('onRendered',function(data){});
    //内置校验完成后，返回false阻止提交
    form.on('onValidate',function(action,data){});
    //操作前（包含自定义按钮）执行，返回false阻止按钮操作
    form.on('onPreAction',function(action,data){});
    //自定义按钮执行
    form.on('onCustomAction',function(action,data){});
    //操作完成后执行
    form.on('onActionDone',function(action,data,httpRes){});`;

if (jsContent) {
  // 只与平台默认脚手架做确定性比对：内容不同就原样保留，
  // 不能用「剥掉 form.on 后是否还剩字符」判断——事件体里的真实语句会被一起剥掉
  const stripComments = (s) => s.replace(/\/\*[\s\S]*?\*\//g, '').replace(/\/\/.*$/gm, '');
  const hasRealCode = stripComments(jsContent).replace(/\s+/g, '') !== stripComments(defaultCode).replace(/\s+/g, '');

  if (hasRealCode) existingCode = jsContent;
}

return `/// <reference path="../types/index.d.ts" />
/// <reference path="custom-types.d.ts" />

/**
 * 云枢表单自定义代码
 * 
 * 关联文件: custom.html, custom.css
 * 
 * 使用说明:
 * - 只用 JavaScript 语法编写：云枢不编译 TypeScript，类型注解会导致语法错误
 * - 直接把本文件内容复制到云枢平台的 JS 编辑窗口，无需编译
 * 
 * 可用控件:
${controlComments}${sheetComments}
${appCode ? ` * \n * 应用编码(appCode): ${appCode}\n * —— 表单里调 /businessRule/invoke 等前后端通讯接口（OpenWebAPI）时要传的 appCode\n` : ''}*/

// ========== 以下代码复制到云枢 JS 窗口 ==========
/**
 * 用户自定义JS区域;
 * 注：外部链接的JS统一放置在HTML中，原有script标签下的js统一放置在当前编码区域
 */
(/**
 * 事件绑定，form.on
 * @param {FormBase<FormControls>} form 表单生命周期注册对象
 */
function(form){
${existingCode || defaultCode}
})
`;
}

/**
 * 解析目标文件：默认根目录 template.html，也可传导出文件或 dist 导入文件的路径
 */
function resolveTemplatePath() {
  const arg = process.argv.slice(2).find((a) => !a.startsWith('--'));
  return arg ? resolve(rootDir, arg) : join(rootDir, 'template.html');
}

function main() {
  const templatePath = resolveTemplatePath();

  if (!existsSync(templatePath)) {
    console.error(`错误: 找不到 ${templatePath}`);
    console.error('用法: npm run extract [模板文件路径]，不传路径时默认根目录 template.html');
    process.exit(1);
  }

  const html = readFileSync(templatePath, 'utf-8');
  console.log(`解析文件: ${templatePath}`);

  const markedFormCode = /<!--cloudpivot-form-code:([^>]+?)-->/.exec(html);
  console.log(`表单编码: ${markedFormCode ? markedFormCode[1].trim() : '(模板里没有编码标记)'}`);

  // 应用编码：油猴「下载」写进模板，供 AI 调 /businessRule/invoke 等前后端通讯接口时读取
  const markedAppCode = /<!--cloudpivot-app-code:([^>]+?)-->/.exec(html);
  const appCode = markedAppCode ? markedAppCode[1].trim() : '';
  console.log(`应用编码(appCode): ${appCode || '(模板里没有应用编码标记)'}`);

  // 提取控件信息
  const { topLevelControls, sheetControls } = extractControls(html);
  console.log(`发现 ${topLevelControls.length} 个顶层控件:`);
  topLevelControls.forEach(c => console.log(`  - ${c.key} (${c.dataName || c.typeClass})`));

  for (const [sheetKey, controls] of Object.entries(sheetControls)) {
    console.log(`\n子表 "${sheetKey}" 包含 ${controls.length} 个列:`);
    controls.forEach(c => console.log(`  - ${c.key} (${c.dataName || c.typeClass})`));
  }

  // 创建 src 目录
  const srcDir = join(rootDir, 'src');
  if (!existsSync(srcDir)) {
    mkdirSync(srcDir, { recursive: true });
  }

  // 1. 生成 custom-types.d.ts
  const customTypes = generateCustomTypes(topLevelControls, sheetControls);
  writeFileSync(join(srcDir, 'custom-types.d.ts'), customTypes, 'utf-8');
  console.log('\n✓ 已生成 src/custom-types.d.ts');

  // 2. 提取并生成 custom.html
  const htmlContent = extractHtml(html);
  if (htmlContent) {
    const customHtml = generateCustomHtml(htmlContent, topLevelControls, sheetControls);
    writeFileSync(join(srcDir, 'custom.html'), customHtml, 'utf-8');
    console.log('✓ 已生成 src/custom.html');
  } else {
    console.warn('⚠ 未提取到 HTML 内容');
  }

  // 3. 提取并生成 custom.css
  const cssContent = extractCss(html);
  const customCss = generateCustomCss(cssContent);
  writeFileSync(join(srcDir, 'custom.css'), customCss, 'utf-8');
  console.log('✓ 已生成 src/custom.css');

  // 4. 提取并生成 custom.js（.js + checkJs 才能让 JSDoc 类型注释生效，.ts 文件会忽略 JSDoc）
  const jsContent = extractJs(html);
  const customJsPath = join(srcDir, 'custom.js');
  
  // 总是重新生成 custom.js（因为不再嵌入 HTML 注释）
  const customTs = generateCustomTs(jsContent, topLevelControls, sheetControls, appCode);
  writeFileSync(customJsPath, customTs, 'utf-8');
  console.log('✓ 已生成 src/custom.js');

  console.log('\n========================================');
  console.log('提取完成！');
  console.log('========================================');
  console.log(`源文件: ${templatePath}`);
  console.log('生成的文件:');
  console.log('  src/custom.html    - HTML 片段');
  console.log('  src/custom.css     - CSS 样式');
  console.log('  src/custom.js      - JavaScript 代码（checkJs 提供类型补全）');
  console.log('  src/custom-types.d.ts - 类型定义');
  console.log('');
  console.log('使用方式:');
  console.log('  1. 编辑 src/ 下的文件');
  console.log('  2. 复制内容到云枢平台对应的编辑窗口');
  console.log('========================================');
}

main();