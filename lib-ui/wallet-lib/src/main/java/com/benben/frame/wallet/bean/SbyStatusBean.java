package com.benben.frame.wallet.bean;

public class SbyStatusBean {
    /**编号*/

    private String id;
    /**用户编号*/

    private String userId;
    /**签约状态（0.未签约，1.已签约，2.已提交）*/

    private int signStatus;
    /**身份证人脸图片*/

    private String idCardPicOne;
    /**身份证国徽图片*/
    private String idCardPicTwo;
    /**签约失败原因*/

    private String signFailureCause;
    /**人脸失败原因*/

    private String faceFailureCause;
    /**人脸识别状态（0.未识别，1.已识别）*/

    private int faceStatus;
    /**人脸识别到期时间（yyyy-MM-dd）*/
    private String faceExpireTime;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getSignStatus() {
        return signStatus;
    }

    public void setSignStatus(int signStatus) {
        this.signStatus = signStatus;
    }

    public String getIdCardPicOne() {
        return idCardPicOne;
    }

    public void setIdCardPicOne(String idCardPicOne) {
        this.idCardPicOne = idCardPicOne;
    }

    public String getIdCardPicTwo() {
        return idCardPicTwo;
    }

    public void setIdCardPicTwo(String idCardPicTwo) {
        this.idCardPicTwo = idCardPicTwo;
    }

    public String getSignFailureCause() {
        return signFailureCause;
    }

    public void setSignFailureCause(String signFailureCause) {
        this.signFailureCause = signFailureCause;
    }

    public String getFaceFailureCause() {
        return faceFailureCause;
    }

    public void setFaceFailureCause(String faceFailureCause) {
        this.faceFailureCause = faceFailureCause;
    }

    public int getFaceStatus() {
        return faceStatus;
    }

    public void setFaceStatus(int faceStatus) {
        this.faceStatus = faceStatus;
    }

    public String getFaceExpireTime() {
        return faceExpireTime;
    }

    public void setFaceExpireTime(String faceExpireTime) {
        this.faceExpireTime = faceExpireTime;
    }
}
