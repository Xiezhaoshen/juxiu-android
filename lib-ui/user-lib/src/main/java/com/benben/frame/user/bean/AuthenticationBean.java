package com.benben.frame.user.bean;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.benben.frame.user.BR;


/**
 * author : yzhg
 * 包名: com.benben.base.bean
 * 时间: 2023-10-20 13:49
 * 描述：
 */
public class AuthenticationBean extends BaseObservable {


    /**
     * cateName :
     * createTime :
     * id : 0
     * idCard :
     * idCardFront :
     * idCardReverse :
     * realName :
     * refuseReason :
     * remark :
     * status : 0
     * userId : 0
     */

    private String cateName;
    private String createTime;
    private String id;
    private String idNumber;
    private String idCardFront;
    private boolean idCardFrontLocation;
    private boolean idCardSideLocation;
    private boolean cardHandLocation;
    private String idCardSide;
    private String cardHand;
    private String realName;
    private String refuseReason;
    private String remark;
    private int state;
    private String userId;
    private String city;
    private String county;
    private String detailAddress;
    private String realMobile;
    private String province;

    private String code;


    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public boolean isIdCardFrontLocation() {
        return idCardFrontLocation;
    }

    public void setIdCardFrontLocation(boolean idCardFrontLocation) {
        this.idCardFrontLocation = idCardFrontLocation;
        notifyPropertyChanged(BR.idCardFront);
    }

    public boolean isIdCardSideLocation() {
        return idCardSideLocation;
    }

    public void setIdCardSideLocation(boolean idCardSideLocation) {
        this.idCardSideLocation = idCardSideLocation;
        notifyPropertyChanged(BR.idCardSide);
    }

    public boolean isCardHandLocation() {
        return cardHandLocation;
    }

    public void setCardHandLocation(boolean cardHandLocation) {
        this.cardHandLocation = cardHandLocation;
        notifyPropertyChanged(BR.cardHand);
    }
    @Bindable
    public String getCardHand() {
        return cardHand;
    }

    public void setCardHand(String cardHand) {
        this.cardHand = cardHand;
        notifyPropertyChanged(BR.cardHand);
    }

    @Bindable
    public String getIdNumber() {
        return idNumber == null ? "" : idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber == null ? "" : idNumber;
    }
    @Bindable
    public String getIdCardSide() {
//        return idCardSide == null ? "" : idCardSide;
        return idCardSide;
    }


    public void setIdCardSide(String idCardSide) {
        this.idCardSide = idCardSide == null ? "" : idCardSide;
        notifyPropertyChanged(BR.idCardSide);
    }

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }

    @Bindable
    public String getCity() {
        return city == null ? "" : city;
    }

    public void setCity(String city) {
        this.city = city == null ? "" : city;
        notifyPropertyChanged(BR.city);
    }

    @Bindable
    public String getCounty() {
        return county == null ? "" : county;
    }

    public void setCounty(String county) {
        this.county = county == null ? "" : county;
        notifyPropertyChanged(BR.county);
    }

    @Bindable
    public String getDetailAddress() {
        return detailAddress == null ? "" : detailAddress;
    }

    public void setDetailAddress(String detailAddress) {
        this.detailAddress = detailAddress == null ? "" : detailAddress;
        notifyPropertyChanged(BR.detailAddress);
    }

    @Bindable
    public String getRealMobile() {
        return realMobile == null ? "" : realMobile;
    }

    public void setRealMobile(String realMobile) {
        this.realMobile = realMobile == null ? "" : realMobile;
        notifyPropertyChanged(BR.realMobile);
    }

    @Bindable
    public String getProvince() {
        return province == null ? "" : province;
    }

    public void setProvince(String province) {
        this.province = province == null ? "" : province;
        notifyPropertyChanged(BR.province);
    }

    public String getCateName() {
        return cateName;
    }

    public void setCateName(String cateName) {
        this.cateName = cateName == null ? "" : cateName;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    @Bindable
    public String getIdCard() {
        return idNumber;
    }

    public void setIdCard(String idCard) {
        this.idNumber = idCard == null ? "" : idCard;
    }

    @Bindable
    public String getIdCardFront() {
        return idCardFront;
    }

    public void setIdCardFront(String idCardFront) {
        this.idCardFront = idCardFront == null ? "" : idCardFront;

        notifyPropertyChanged(BR.idCardFront);
    }



    @Bindable
    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName == null ? "" : realName;
        notifyPropertyChanged(BR.realName);
    }

    public String getRefuseReason() {
        return refuseReason;
    }

    public void setRefuseReason(String refuseReason) {
        this.refuseReason = refuseReason == null ? "" : refuseReason;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? "" : remark;
    }


    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId == null ? "" : userId;
    }
}
