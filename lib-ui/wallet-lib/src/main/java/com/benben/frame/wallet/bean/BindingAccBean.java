package com.benben.frame.wallet.bean;

/**
 * @Author yangxin
 * @Description 绑定账号信息
 * @CreateTime 2021/7/3 16:00
 * @E-Mail try2017yx@163.com
 * @Version 1.0
 */
public class BindingAccBean {

    /**
     * true_name : Hmvbb
     * account_type : 1
     * is_default : 0
     * qrcode : /storage/emulated/0/yingtan/qishibao_share.jpg
     * status : 1
     * account_id :
     * bank_namea :
     * bank_name :
     */

    private String true_name;
    private int account_type;
    private int is_default;
    private String qrcode;
    private int status;
    private String account_id;
    private String bank_namea;
    private String bank_name;

    public String getTrue_name() {
        return true_name;
    }

    public void setTrue_name(String true_name) {
        this.true_name = true_name;
    }

    public int getAccount_type() {
        return account_type;
    }

    public void setAccount_type(int account_type) {
        this.account_type = account_type;
    }

    public int getIs_default() {
        return is_default;
    }

    public void setIs_default(int is_default) {
        this.is_default = is_default;
    }

    public String getQrcode() {
        return qrcode;
    }

    public void setQrcode(String qrcode) {
        this.qrcode = qrcode;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getAccount_id() {
        return account_id;
    }

    public void setAccount_id(String account_id) {
        this.account_id = account_id;
    }

    public String getBank_namea() {
        return bank_namea;
    }

    public void setBank_namea(String bank_namea) {
        this.bank_namea = bank_namea;
    }

    public String getBank_name() {
        return bank_name;
    }

    public void setBank_name(String bank_name) {
        this.bank_name = bank_name;
    }
}
