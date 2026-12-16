/// <reference path="../types/index.d.ts" />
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
 * - token (钉钉群Token/短文本)
 * - title (标题/短文本)
 * - ShortText1764728098875 (待发送消息/短文本)
 * - log (返回消息/长文本)
*/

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
    /**
     * 事件绑定，form.on
     * @param eventType 事件类型
     * @params function 事件
     * @param  cover    true, false 是否覆盖root的生命周期 默认不覆盖 
     */
    //数据加载后，渲染之前，this为window
    form.on('onLoad', function (data, dataPermission, interceptConfig) { }, 'cover');
    //渲染完成后
    form.on('onRendered', function (data) {
        const button = document.getElementById('btn1');
        if (!button) return;
        button.addEventListener('click', () => {
            axios.post('/api/v2/businessRule/invoke', { // 要发送的数据，通常是对象
                "appCode": "APP202311139867",
                "businessRuleCode": "postJson",
                "data": {
                    "token":this.token.value,
                    "title":this.title.value,
                    "msg": this.ShortText1764728098875.value
                },
                "schemaCode": "MDL202512039538"
            }, { // 可选：请求配置，如请求头
                headers: {
                    'Content-Type': 'application/json' // 发送JSON的常见请求头
                }
            })
            .then(response => { // 处理成功响应
                console.log('请求成功！', response.data);
                this.log.value = response.data;
            })
            .catch(error => { // 处理错误
                console.error('请求失败！', error);
                this.log.value = error;
            });
        });
    });
    //内置校验完成后，返回false阻止提交
    form.on('onValidate', function (action, data) { });
    //操作前（包含自定义按钮）执行，返回false阻止按钮操作
    form.on('onPreAction', function (action, data) { });
    //自定义按钮执行
    form.on('onCustomAction', function (action, data) { });
    //操作完成后执行
    form.on('onActionDone', function (action, data, httpRes) { });
})
