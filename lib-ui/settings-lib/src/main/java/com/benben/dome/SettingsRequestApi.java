package com.benben.dome;


import com.benben.frame.base.app.BaseRequestApi;

/**
 * @Author : Ben
 * @Time : On 2021/7/22 13:51
 * @Description : 设置模块接口配置
 */
public class SettingsRequestApi extends BaseRequestApi {


    /**
     * 关于我们
     */
    public static final String URL_ABOUT_US = "/api/v1/60d9aaf19f356";

    /**
     * 联系我们
     */
    public static final String URL_CONTACT_US = "config/queryByConfigGroup";


    /**
     * 修改密码
     */
    public static final String URL_CHANGE_PASSWORD = "user/changePwd";

    /**
     * 修改手机号
     */
    public static final String URL_CHANGE_PHONE = "user/changeMobile";
    /**
     * 修改邮箱
     */
    public static final String URL_CHANGE_EMAIL = "";
    /**
     * 设置支付密码
     */
    public static final String URL_SET_MODIFY_PWD_PAY = "/api/v1/5f69e0271835d";
    /**
     * 修改支付密码
     */
    public static final String URL_MODIFY_PWD_PAY = "user/user-account/updatePayPasswordByOld";
    public static final String URL_SETTING_PWD_PAY = "user/userWithdraw/changePayPassword";
    public static final String URL_SETTING_PWD_PAY_PHONE = "user/userWithdraw/changePayPassword";



    /**
     * 修改手机号
     */
    public static final String URL_MODIFY_PHONE = "user/changeMobile";

    /**
     * 意见反馈记录
     */
    public static final String URL_FEEDBACK_RECORD = "feedback/feedbackTypeCategory/feedbackHistoryList";
    /**
     * 提交意见反馈
     */
    public static final String URL_FEEDBACK_TO = "feedback/addFeedback";

    /**
     * 举报
     */
    public static final String URL_REPORT1 = "report/report";



    /**
     * 举报
     */
    public static final String URL_REPORT= "report/report/add";
    /**
     * 举报
     */
    public static final String URL_REPORT_TYPE= "report/report-type/list";


    /**
     * 申请注销
     */
    public static final String URL_CLEAR_ACCOUNT_SUBMIT = "user/cancelApply";
    /**
     * 查询注销
     */
    public static final String URL_ACCOUNT_SUBMIT = "user/getCancelApplyStatus";



    /**
     * 用户资料
     */
    public static final String URL_USER_INFORMATION = "/api/v1/5c78c4772da97";

    /**
     * 帮助列表
     */
    public static final String HELP = "help/help/page";
    public static final String HELP_DETAIL = "help/queryHelpDetail";
    public static final String REPORT_REASON = "report/queryReportReason";
    public static final String REPORT = "report/report";
}
