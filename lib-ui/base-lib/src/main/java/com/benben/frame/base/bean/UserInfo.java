package com.benben.frame.base.bean;


import androidx.databinding.BaseObservable;

import com.benben.frame.base.R;
import com.benben.frame.base.app.BaseApplication;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SPStaticUtils;

import java.io.Serializable;
import java.util.List;

/**
 * @Author : Ben
 * @Time : On 2021/7/1 11:01
 * @Description : UserInfo
 */
public class UserInfo extends BaseObservable implements Serializable, BaseUserInfo {

    /**
     * userId : 280347265506398231
     * avatar :
     * account : null
     * name : null
     * nickName :
     * deptId : null
     * email : null
     * mobile : 18799999999
     * password : null
     * tenantId : 0
     * saType : APP
     * permissions : ["*:*"]
     * roleCodes : ["admin"]
     * roleList : [{"roleKey":"admin"}]
     * adminFlag : false
     */

    private String userId;
    private String avatar;
    private String account;
    private String name;
    private String deptId;
    private String email;
    private String mobile;
    private String password;
    private String tenantId;
    private String saType;
    private String invitationCode;
    private String birthday;
    private String userSign;


    private boolean adminFlag;
    /**
     * 用户资料设置步骤 0:未设置 1:性别 2:昵称和生日 3:头像
     */
    private int infoStep;
    private int status;
    private int sex;
    private int isSetPayPassword;
    private int isSetPassword;

    private String id;

    private String idNum;  //	用户ID号（前端展示和搜索使用）

    private String visitorNum;  //访客数量
    private String attentionNum;  //关注数量
    private String fansNum;  //关注数量
    private String gold;   //	追心币
    private String goldBean;  //	星钻数量
    private String invitedFriends;
    private String invitedRevenue;
    private String visitors;

    private int auditStatus; //    //审核状态：1审核中 2通过 3拒绝
    private String age;
    private int alipayStatus;
    private String avatarFrame;
    private String avatarFrameEffects;
    private String avatarFrameImage;
    private String backImg;
    private String baseInfo;
    private int bePraisedNum;
    private String boundHomeDress;
    private String boundHomeEffects;
    private String boundHomeImage;
    private String boundMysterious;
    private String boundMysteriousEffects;
    private String boundMysteriousImage;
    private String boundNumber;
    private String boundNumberEffects;
    private String boundNumberImage;
    private String cashNum;
    private String charmImage;
    private int charmLevel;
    private String chatBubble;
    private String chatBubbleEffects;
    private String chatBubbleImage;
    private String consumeImage;
    private String consumeLevel;
    private String createTime;
    private String curveCharmNum;
    private String diamondNum;
    private int dressUpNum;
    private String enterArena;
    private String enterArenaEffects;
    private String enterArenaImage;
    private List<Integer> equitiesList;
    private String friendInfo;
    private String garland;
    private String garlandEffects;
    private String garlandImage;
    private String homeCity;
    private String homeProvince;
    private String idCard;
    private String interestTagIds;
    private String interestTagNames;
    private String inviteCode;
    private String integralNum;
    private int isAtt;
    private int isCp;
    private int isInvite;
    private int isRoomType;
    private String nickname;
    private int onlineStatus;
    private String realName;
    private String showId;
    private String signature;
    private String starSign;
    private String talentImage;
    private int talentLevel;
    private String userRemark;
    private int watchStatus;
    private int wechatStatus;
    private int whetherShield;
    private int isMaster;
    private String isBoundMysterious = "0";
    private String unionId;//工会ID
    private String unionName;


    private String charmId;
    private String cid;
    private String createBy;
    private int delFlag;
    private int isCertification;
    private int isOnline;
    private int isPretty;
    private String kingName;
    private String labeName;
    private String labelId;
    private String mobileEncrypt;
    private String nameplate;
    private String nameplateImage;
    private String nameplateName;
    private String peerageId;
    private String peerageImage;
    /** 爵位勋章动效（mp4/vap）；有值时优先于 {@link #peerageImage} */
    private String peerageImageEffects;
    private String peerageExpireTime;
    private String registerClient;
    private String salt;
    private String shutTime;
    private int shutType;
    private int unionType;  //所在公会类型（1.会长，2.管理员，3.用户）
    private String updateBy;
    private String updateTime;
    private String wealthId;
    private String wealthImage;
    private String speciality;
    private String stature;
    private String voiceUrl;
    private String weight;
    private String cityName;
    private String countyName;
    private String detailedAddress;
    private String dimensionality;
    private String longitude;
    private String provinceName;
    private List<ImageList> imageList;
    private String isFirstSex;
    private String homePageImage;
    private String colorTone;
    private String pointNum;

    private String labelImage;
    private String beDiamondNum;
    private String isSendImge;

    public String getIsSendImge() {
        return isSendImge;
    }

    public void setIsSendImge(String isSendImge) {
        this.isSendImge = isSendImge;
    }

    public String getPointNum() {
        return ObjectUtils.isEmpty(pointNum) ? "0" : pointNum;
    }

    public void setPointNum(String pointNum) {
        this.pointNum = pointNum;
    }

    public String getBeDiamondNum() {
        return beDiamondNum;
    }

    public void setBeDiamondNum(String beDiamondNum) {
        this.beDiamondNum = beDiamondNum;
    }

    public String getPeerageExpireTime() {
        return peerageExpireTime;
    }

    public void setPeerageExpireTime(String peerageExpireTime) {
        this.peerageExpireTime = peerageExpireTime;
    }

    public String getLabelImage() {
        return labelImage;
    }

    public void setLabelImage(String labelImage) {
        this.labelImage = labelImage;
    }

    public String getColorTone() {
        return colorTone;
    }

    public void setColorTone(String colorTone) {
        this.colorTone = colorTone;
    }

    public String getHomePageImage() {
        return homePageImage;
    }

    public void setHomePageImage(String homePageImage) {
        this.homePageImage = homePageImage;
    }

    public String getIsFirstSex() {
        return isFirstSex;
    }

    public void setIsFirstSex(String isFirstSex) {
        this.isFirstSex = isFirstSex;
    }

    public List<ImageList> getImageList() {
        return imageList;
    }

    public void setImageList(List<ImageList> imageList) {
        this.imageList = imageList;
    }

    public String getCharmId() {
        return charmId;
    }

    public void setCharmId(String charmId) {
        this.charmId = charmId;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public int getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(int delFlag) {
        this.delFlag = delFlag;
    }

    public int getIsCertification() {
        return isCertification;
    }

    public void setIsCertification(int isCertification) {
        this.isCertification = isCertification;
    }

    public int getIsOnline() {
        return isOnline;
    }

    public void setIsOnline(int isOnline) {
        this.isOnline = isOnline;
    }

    public int getIsPretty() {
        return isPretty;
    }

    public void setIsPretty(int isPretty) {
        this.isPretty = isPretty;
    }

    public String getKingName() {
        return kingName;
    }

    public void setKingName(String kingName) {
        this.kingName = kingName;
    }

    public String getLabeName() {
        return labeName;
    }

    public void setLabeName(String labeName) {
        this.labeName = labeName;
    }

    public String getLabelId() {
        return labelId;
    }

    public void setLabelId(String labelId) {
        this.labelId = labelId;
    }

    public String getMobileEncrypt() {
        return mobileEncrypt;
    }

    public void setMobileEncrypt(String mobileEncrypt) {
        this.mobileEncrypt = mobileEncrypt;
    }

    public String getNameplate() {
        return nameplate;
    }

    public void setNameplate(String nameplate) {
        this.nameplate = nameplate;
    }

    public String getNameplateImage() {
        return nameplateImage;
    }

    public void setNameplateImage(String nameplateImage) {
        this.nameplateImage = nameplateImage;
    }

    public String getNameplateName() {
        return nameplateName;
    }

    public void setNameplateName(String nameplateName) {
        this.nameplateName = nameplateName;
    }

    public String getPeerageId() {
        return peerageId;
    }

    public void setPeerageId(String peerageId) {
        this.peerageId = peerageId;
    }

    public String getPeerageImage() {
        return peerageImage;
    }

    public void setPeerageImage(String peerageImage) {
        this.peerageImage = peerageImage;
    }

    public String getPeerageImageEffects() {
        return peerageImageEffects;
    }

    public void setPeerageImageEffects(String peerageImageEffects) {
        this.peerageImageEffects = peerageImageEffects;
    }

    public String getRegisterClient() {
        return registerClient;
    }

    public void setRegisterClient(String registerClient) {
        this.registerClient = registerClient;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    public String getShutTime() {
        return shutTime;
    }

    public void setShutTime(String shutTime) {
        this.shutTime = shutTime;
    }

    public int getShutType() {
        return shutType;
    }

    public void setShutType(int shutType) {
        this.shutType = shutType;
    }

    public int getUnionType() {
        return unionType;
    }

    public void setUnionType(int unionType) {
        this.unionType = unionType;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getWealthId() {
        return wealthId;
    }

    public void setWealthId(String wealthId) {
        this.wealthId = wealthId;
    }

    public String getWealthImage() {
        return wealthImage;
    }

    public void setWealthImage(String wealthImage) {
        this.wealthImage = wealthImage;
    }

    public String getAttentionNum() {
        return attentionNum;
    }

    public void setAttentionNum(String attentionNum) {
        this.attentionNum = attentionNum;
    }

    public String getVisitorNum() {
        return visitorNum;
    }

    public void setVisitorNum(String visitorNum) {
        this.visitorNum = visitorNum;
    }

    public String getUnionId() {
        return unionId;
    }

    public void setUnionId(String unionId) {
        this.unionId = unionId;
    }

    public String getUnionName() {
        return unionName;
    }

    public void setUnionName(String unionName) {
        this.unionName = unionName;
    }

    public String getIsBoundMysterious() {
        return isBoundMysterious;
    }

    public void setIsBoundMysterious(String isBoundMysterious) {
        this.isBoundMysterious = isBoundMysterious;
    }

    public int getIsMaster() {
        return isMaster;
    }

    public void setIsMaster(int isMaster) {
        this.isMaster = isMaster;
    }

    public int getInfoStep() {
        return infoStep;
    }

    public void setInfoStep(int infoStep) {
        this.infoStep = infoStep;
    }

    public int getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(int auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getGold() {
        return gold;
    }

    public void setGold(String gold) {
        this.gold = gold;
    }

    public String getGoldBean() {
        return goldBean;
    }

    public void setGoldBean(String goldBean) {
        this.goldBean = goldBean;
    }

    public String getInvitedFriends() {
        return invitedFriends;
    }

    public void setInvitedFriends(String invitedFriends) {
        this.invitedFriends = invitedFriends;
    }

    public String getInvitedRevenue() {
        return invitedRevenue;
    }

    public void setInvitedRevenue(String invitedRevenue) {
        this.invitedRevenue = invitedRevenue;
    }

    public String getVisitors() {
        return visitors;
    }

    public void setVisitors(String visitors) {
        this.visitors = visitors;
    }

    public String getIdNum() {
        return idNum;
    }

    public void setIdNum(String idNum) {
        this.idNum = idNum;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserSign() {
        return userSign == null ? "" : userSign;
    }

    public void setUserSign(String userSign) {
        this.userSign = userSign == null ? "" : userSign;
    }

    public String getBirthday() {
        return birthday == null ? "" : birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday == null ? "" : birthday;
    }

    public String getInvitationCode() {
        return invitationCode == null ? "" : invitationCode;
    }

    public void setInvitationCode(String invitationCode) {
        this.invitationCode = invitationCode == null ? "" : invitationCode;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getIsSetPassword() {
        return isSetPassword;
    }

    public void setIsSetPassword(int isSetPassword) {
        this.isSetPassword = isSetPassword;
    }

    public int getIsSetPayPassword() {
        return isSetPayPassword;
    }

    public void setIsSetPayPassword(int isSetPayPassword) {
        this.isSetPayPassword = isSetPayPassword;
    }

    public int getSex() {
        return sex;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }


    public String getUserId() {
        return ObjectUtils.isEmpty(userId) ? id : userId;
    }

    public void setUserId(String userId) {
        this.userId = userId == null ? "" : userId;
    }

    public String getAvatar() {
        return avatar == null ? "" : avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar == null ? "" : avatar;
    }


    public String getAccount() {
        return account == null ? "" : account;
    }

    public void setAccount(String account) {
        this.account = account == null ? "" : account;
    }

    public String getName() {
        return name == null ? "" : name;
    }

    public void setName(String name) {
        this.name = name == null ? "" : name;
    }

    public String getNickname() {
        return nickname == null ? "" : nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname == null ? "" : nickname;
    }

    public String getDeptId() {
        return deptId == null ? "" : deptId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId == null ? "" : deptId;
    }

    public String getEmail() {
        return email == null ? "" : email;
    }

    public void setEmail(String email) {
        this.email = email == null ? "" : email;
    }

    public String getMobile() {
        return mobile == null ? "" : mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile == null ? "" : mobile;
    }

    public String getPassword() {
        return password == null ? "" : password;
    }

    public void setPassword(String password) {
        this.password = password == null ? "" : password;
    }

    public String getTenantId() {
        return tenantId == null ? "" : tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId == null ? "" : tenantId;
    }

    public String getSaType() {
        return saType == null ? "" : saType;
    }

    public void setSaType(String saType) {
        this.saType = saType == null ? "" : saType;
    }

    public boolean isAdminFlag() {
        return adminFlag;
    }

    public void setAdminFlag(boolean adminFlag) {
        this.adminFlag = adminFlag;
    }


    @Override
    public String userID() {
        return getUserId();
    }

    @Override
    public String userName() {
        return getNickname();
    }


    @Override
    public String userPhone() {
        return getMobile();
    }

    @Override
    public String userVIPLogo() {
        return null;
    }


    @Override
    public String userShowID() {
        return getAccount();
    }

    @Override
    public String userHeader() {
        return getAvatar();
    }

    @Override
    public String userBirthday() {
        return getBirthday();
    }

    @Override
    public String userSign() {
        return getUserSign();
    }

    @Override
    public String userSex() {
        String content = "";
        switch (sex) {
            case 1:
                content = BaseApplication.mContext.getResources().getString(R.string.sex_man);
                break;
            case 2:
                content = BaseApplication.mContext.getResources().getString(R.string.sex_woman);
                break;
            default:
                content = BaseApplication.mContext.getResources().getString(R.string.sex_confidentiality);
                break;
        }
        return content;
    }

    @Override
    public String userEmail() {
        return getEmail();
    }

    @Override
    public int userRole() {
        return 0;
    }

    @Override
    public boolean userIsSetPayPassword() {
        return getIsSetPayPassword() == 1;
    }

    @Override
    public void userSetPayPassword(int status) {
        setIsSetPayPassword(status);
    }

    @Override
    public void userSetName(String name) {
        setNickname(name);

    }

    @Override
    public void userSetSex(int sex) {
        setSex(sex);
    }

    @Override
    public void userSetPhone(String phone) {
        setMobile(phone);
    }

    @Override
    public void userSetEmail(String phone) {
        setEmail(phone);
    }

    @Override
    public void userSetSign(String phone) {

    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public int getAlipayStatus() {
        return alipayStatus;
    }

    public void setAlipayStatus(int alipayStatus) {
        this.alipayStatus = alipayStatus;
    }

    public String getAvatarFrame() {
        return avatarFrame;
    }

    public void setAvatarFrame(String avatarFrame) {
        this.avatarFrame = avatarFrame;
    }

    public String getAvatarFrameEffects() {
        return avatarFrameEffects;
    }

    public void setAvatarFrameEffects(String avatarFrameEffects) {
        this.avatarFrameEffects = avatarFrameEffects;
    }

    public String getAvatarFrameImage() {
        return avatarFrameImage;
    }

    public void setAvatarFrameImage(String avatarFrameImage) {
        this.avatarFrameImage = avatarFrameImage;
    }

    public String getBackImg() {
        return backImg;
    }

    public void setBackImg(String backImg) {
        this.backImg = backImg;
    }

    public String getBaseInfo() {
        return baseInfo;
    }

    public void setBaseInfo(String baseInfo) {
        this.baseInfo = baseInfo;
    }

    public int getBePraisedNum() {
        return bePraisedNum;
    }

    public void setBePraisedNum(int bePraisedNum) {
        this.bePraisedNum = bePraisedNum;
    }


    public String getBoundHomeDress() {
        return boundHomeDress;
    }

    public void setBoundHomeDress(String boundHomeDress) {
        this.boundHomeDress = boundHomeDress;
    }

    public String getBoundHomeEffects() {
        return boundHomeEffects;
    }

    public void setBoundHomeEffects(String boundHomeEffects) {
        this.boundHomeEffects = boundHomeEffects;
    }

    public String getBoundHomeImage() {
        return boundHomeImage;
    }

    public void setBoundHomeImage(String boundHomeImage) {
        this.boundHomeImage = boundHomeImage;
    }

    public String getBoundMysterious() {
        return boundMysterious;
    }

    public void setBoundMysterious(String boundMysterious) {
        this.boundMysterious = boundMysterious;
    }

    public String getBoundMysteriousEffects() {
        return boundMysteriousEffects;
    }

    public void setBoundMysteriousEffects(String boundMysteriousEffects) {
        this.boundMysteriousEffects = boundMysteriousEffects;
    }

    public String getBoundMysteriousImage() {
        return boundMysteriousImage;
    }

    public void setBoundMysteriousImage(String boundMysteriousImage) {
        this.boundMysteriousImage = boundMysteriousImage;
    }

    public String getBoundNumber() {
        return boundNumber;
    }

    public void setBoundNumber(String boundNumber) {
        this.boundNumber = boundNumber;
    }

    public String getBoundNumberEffects() {
        return boundNumberEffects;
    }

    public void setBoundNumberEffects(String boundNumberEffects) {
        this.boundNumberEffects = boundNumberEffects;
    }

    public String getBoundNumberImage() {
        return boundNumberImage;
    }

    public void setBoundNumberImage(String boundNumberImage) {
        this.boundNumberImage = boundNumberImage;
    }

    public String getCashNum() {
        return cashNum;
    }

    public void setCashNum(String cashNum) {
        this.cashNum = cashNum;
    }

    public String getCharmImage() {
        return charmImage;
    }

    public void setCharmImage(String charmImage) {
        this.charmImage = charmImage;
    }

    public int getCharmLevel() {
        return charmLevel;
    }

    public void setCharmLevel(int charmLevel) {
        this.charmLevel = charmLevel;
    }

    public String getChatBubble() {
        return chatBubble;
    }

    public void setChatBubble(String chatBubble) {
        this.chatBubble = chatBubble;
    }

    public String getChatBubbleEffects() {
        return chatBubbleEffects;
    }

    public void setChatBubbleEffects(String chatBubbleEffects) {
        this.chatBubbleEffects = chatBubbleEffects;
    }

    public String getChatBubbleImage() {
        return chatBubbleImage;
    }

    public void setChatBubbleImage(String chatBubbleImage) {
        this.chatBubbleImage = chatBubbleImage;
    }

    public String getConsumeImage() {
        return consumeImage;
    }

    public void setConsumeImage(String consumeImage) {
        this.consumeImage = consumeImage;
    }

    public String getConsumeLevel() {
        return consumeLevel;
    }

    public void setConsumeLevel(String consumeLevel) {
        this.consumeLevel = consumeLevel;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getCurveCharmNum() {
        return curveCharmNum;
    }

    public void setCurveCharmNum(String curveCharmNum) {
        this.curveCharmNum = curveCharmNum;
    }

    public String getIntegralNum() {
        return integralNum;
    }

    public void setIntegralNum(String integralNum) {
        this.integralNum = integralNum;
    }

    public String getDiamondNum() {
        return diamondNum;
    }

    public void setDiamondNum(String diamondNum) {
        this.diamondNum = diamondNum;
    }

    public int getDressUpNum() {
        return dressUpNum;
    }

    public void setDressUpNum(int dressUpNum) {
        this.dressUpNum = dressUpNum;
    }

    public String getEnterArena() {
        return enterArena;
    }

    public void setEnterArena(String enterArena) {
        this.enterArena = enterArena;
    }

    public String getEnterArenaEffects() {
        return enterArenaEffects;
    }

    public void setEnterArenaEffects(String enterArenaEffects) {
        this.enterArenaEffects = enterArenaEffects;
    }

    public String getEnterArenaImage() {
        return enterArenaImage;
    }

    public void setEnterArenaImage(String enterArenaImage) {
        this.enterArenaImage = enterArenaImage;
    }

    public List<Integer> getEquitiesList() {
        return equitiesList;
    }

    public void setEquitiesList(List<Integer> equitiesList) {
        this.equitiesList = equitiesList;
    }

    public String getFansNum() {
        return fansNum;
    }

    public void setFansNum(String fansNum) {
        this.fansNum = fansNum;
    }

    public String getFriendInfo() {
        return friendInfo;
    }

    public void setFriendInfo(String friendInfo) {
        this.friendInfo = friendInfo;
    }

    public String getGarland() {
        return garland;
    }

    public void setGarland(String garland) {
        this.garland = garland;
    }

    public String getGarlandEffects() {
        return garlandEffects;
    }

    public void setGarlandEffects(String garlandEffects) {
        this.garlandEffects = garlandEffects;
    }

    public String getGarlandImage() {
        return garlandImage;
    }

    public void setGarlandImage(String garlandImage) {
        this.garlandImage = garlandImage;
    }

    public String getHomeCity() {
        return homeCity;
    }

    public void setHomeCity(String homeCity) {
        this.homeCity = homeCity;
    }

    public String getHomeProvince() {
        return homeProvince;
    }

    public void setHomeProvince(String homeProvince) {
        this.homeProvince = homeProvince;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getInterestTagIds() {
        return interestTagIds;
    }

    public void setInterestTagIds(String interestTagIds) {
        this.interestTagIds = interestTagIds;
    }

    public String getInterestTagNames() {
        return interestTagNames;
    }

    public void setInterestTagNames(String interestTagNames) {
        this.interestTagNames = interestTagNames;
    }

    public String getInviteCode() {
        return inviteCode;
    }

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }

    public int getIsAtt() {
        return isAtt;
    }

    public void setIsAtt(int isAtt) {
        this.isAtt = isAtt;
    }

    public int getIsCp() {
        return isCp;
    }

    public void setIsCp(int isCp) {
        this.isCp = isCp;
    }

    public int getIsInvite() {
        return isInvite;
    }

    public void setIsInvite(int isInvite) {
        this.isInvite = isInvite;
    }

    public int getIsRoomType() {
        return isRoomType;
    }

    public void setIsRoomType(int isRoomType) {
        this.isRoomType = isRoomType;
    }

    public int getOnlineStatus() {
        return onlineStatus;
    }

    public void setOnlineStatus(int onlineStatus) {
        this.onlineStatus = onlineStatus;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getShowId() {
        return showId;
    }

    public void setShowId(String showId) {
        this.showId = showId;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getStarSign() {
        return starSign;
    }

    public void setStarSign(String starSign) {
        this.starSign = starSign;
    }

    public String getTalentImage() {
        return talentImage;
    }

    public void setTalentImage(String talentImage) {
        this.talentImage = talentImage;
    }

    public int getTalentLevel() {
        return talentLevel;
    }

    public void setTalentLevel(int talentLevel) {
        this.talentLevel = talentLevel;
    }

    public String getUserRemark() {
        return userRemark;
    }

    public void setUserRemark(String userRemark) {
        this.userRemark = userRemark;
    }

    public int getWatchStatus() {
        return watchStatus;
    }

    public void setWatchStatus(int watchStatus) {
        this.watchStatus = watchStatus;
    }

    public int getWechatStatus() {
        return wechatStatus;
    }

    public void setWechatStatus(int wechatStatus) {
        this.wechatStatus = wechatStatus;
    }

    public int getWhetherShield() {
        return whetherShield;
    }

    public void setWhetherShield(int whetherShield) {
        this.whetherShield = whetherShield;
    }

    /**
     * 设置青少年模式
     *
     * @param adolescentModel
     */
    public void setAdolescentModel(int adolescentModel) {
        SPStaticUtils.put("adolescentModel", adolescentModel);
    }

    public int getAdolescentModel() {
        return SPStaticUtils.getInt("adolescentModel", 0);
    }

    public String getSpeciality() {
        return ObjectUtils.isEmpty(speciality) ? "" : speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    public String getStature() {
        return ObjectUtils.isEmpty(stature) ? "" : stature;
    }

    public void setStature(String stature) {
        this.stature = stature;
    }

    public String getVoiceUrl() {
        return voiceUrl;
    }

    public void setVoiceUrl(String voiceUrl) {
        this.voiceUrl = voiceUrl;
    }

    public String getWeight() {
        return ObjectUtils.isEmpty(weight) ? "" : weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getCountyName() {
        return countyName;
    }

    public void setCountyName(String countyName) {
        this.countyName = countyName;
    }

    public String getDetailedAddress() {
        return detailedAddress;
    }

    public void setDetailedAddress(String detailedAddress) {
        this.detailedAddress = detailedAddress;
    }

    public String getDimensionality() {
        return dimensionality;
    }

    public void setDimensionality(String dimensionality) {
        this.dimensionality = dimensionality;
    }

    public String getLongitude() {
        return ObjectUtils.isEmpty(longitude) ? "" : longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getProvinceName() {
        return ObjectUtils.isEmpty(provinceName) ? "" : provinceName;
    }

    public void setProvinceName(String provinceName) {
        this.provinceName = provinceName;
    }

    public static class ImageList implements Serializable {

        private String id;
        private String userId;
        private String image;
        private String createTime;
        private int delFlag;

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

        public String getImage() {
            return image;
        }

        public void setImage(String image) {
            this.image = image;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public int getDelFlag() {
            return delFlag;
        }

        public void setDelFlag(int delFlag) {
            this.delFlag = delFlag;
        }
    }
}
