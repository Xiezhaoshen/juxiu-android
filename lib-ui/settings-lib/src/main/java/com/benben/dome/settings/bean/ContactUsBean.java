package com.benben.dome.settings.bean;

import com.benben.network.noHttp.bean.BaseResponse;

public class ContactUsBean extends BaseResponse {

    /**
     * customerServicePhone : 1234124124
     * customerServiceWX : 124124124
     * customerServiceQQ : 12412412412
     */

    private String customerServicePhone;
    private String customerServiceWX;
    private String customerServiceQQ;

    public String getCustomerServicePhone() {
        return customerServicePhone;
    }

    public void setCustomerServicePhone(String customerServicePhone) {
        this.customerServicePhone = customerServicePhone;
    }

    public String getCustomerServiceWX() {
        return customerServiceWX;
    }

    public void setCustomerServiceWX(String customerServiceWX) {
        this.customerServiceWX = customerServiceWX;
    }

    public String getCustomerServiceQQ() {
        return customerServiceQQ;
    }

    public void setCustomerServiceQQ(String customerServiceQQ) {
        this.customerServiceQQ = customerServiceQQ;
    }
}
