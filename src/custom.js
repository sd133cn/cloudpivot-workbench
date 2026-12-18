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
 *
 * 应用编码(appCode): APP202311139867
 * —— 表单里调 /businessRule/invoke 等前后端通讯接口（OpenWebAPI）时要传的 appCode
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
        var formInst = this;
        var button = /** @type {HTMLButtonElement | null} */ (document.getElementById('btn1'));
        if (!button) {
            return;
        }
        var invokeButton = button;

        // 自定义 HTML 按钮：避免默认提交行为，只触发业务规则调用
        button.type = 'button';
        button.addEventListener('click', function () {
            var token = formInst.token.value;
            var title = formInst.title.value;
            var msg = formInst.ShortText1764728098875.value;

            if (!token || !title || !msg) {
                formInst.$message.error('请先填写钉钉群Token、标题和待发送消息');
                return;
            }

            invokeButton.disabled = true;
            var closeLoading = formInst.$message.loading('正在调用业务规则...', 0);

            axios.post('/api/v2/businessRule/invoke', {
                // 来源：本文件头注释「应用编码(appCode)」
                appCode: 'APP202311139867',
                // 来源：规则类 MDL202512039538postJsonHandler 的命名，规则编码为 postJson
                businessRuleCode: 'postJson',
                // data 键与 Java 规则 request.getData().getCustomParams() 的取值键一一对应
                data: {
                    token: token,
                    title: title,
                    msg: msg
                },
                // 来源：template.html 的 cloudpivot-form-code 标记（表单编码与 schemaCode 同值）
                schemaCode: 'MDL202512039538'
            }, {
                headers: {
                    'Content-Type': 'application/json'
                }
            }).then(function (response) {
                var payload = response.data;
                var result = payload;

                if (payload && typeof payload === 'object' && payload.errcode !== undefined && payload.errcode !== 0) {
                    throw new Error(payload.errmsg || '业务规则执行失败');
                }
                if (payload && typeof payload === 'object' && payload.data !== undefined) {
                    result = payload.data;
                }

                formInst.log.value = typeof result === 'string' ? result : JSON.stringify(result);
                formInst.$message.success('业务规则调用成功');
            }).catch(function (error) {
                var message = error && error.message ? error.message : '业务规则调用失败';
                formInst.log.value = message;
                formInst.$message.error(message);
            }).then(function () {
                closeLoading();
                invokeButton.disabled = false;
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
