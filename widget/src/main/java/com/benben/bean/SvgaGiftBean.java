package com.benben.bean;

import com.blankj.utilcode.util.ObjectUtils;
import com.opensource.svgaplayer.SVGAImageView;

import java.net.URL;

public class SvgaGiftBean {

    private String url;
    private SVGAImageView image;
    private String userAvatar;
    private String nickName;
    private String toUserNickName;
    private String toUserAvatar;
    private String userId;
    private String toUserId;
    private String md5;
    private boolean isSvg;
    private String messageType;
    private String giftImage;
    private String giftCount;
    private String peerageName;
    private String wealth_image;
    private String peerage_image;
    /** 开通爵位横幅文案（open_peerage），服务端已拼接 */
    private String message;
    /**
     * VAP 播放次数；&lt;=0 表示默认播 1 次。send_big_gift 等全服横幅可设为 3。
     */
    private int playLoopCount;

    public String getPeerage_image() {
        return peerage_image;
    }

    public void setPeerage_image(String peerage_image) {
        this.peerage_image = peerage_image;
    }

    public String getWealth_image() {
        return wealth_image;
    }

    public void setWealth_image(String wealth_image) {
        this.wealth_image = wealth_image;
    }

    public void setPeerageName(String peerageName) {
        this.peerageName = peerageName;
    }

    public String getPeerageName() {
        return peerageName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getPlayLoopCount() {
        return playLoopCount;
    }

    public void setPlayLoopCount(int playLoopCount) {
        this.playLoopCount = playLoopCount;
    }

    public String getGiftCount() {
        return giftCount;
    }

    public void setGiftCount(String giftCount) {
        this.giftCount = giftCount;
    }

    public String getGiftImage() {
        return giftImage;
    }

    public void setGiftImage(String giftImage) {
        this.giftImage = giftImage;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public boolean isSvg() {
        return isSvg;
    }

    public void setSvg(boolean svg) {
        isSvg = svg;
    }

    public SvgaGiftBean(String url, SVGAImageView image) {
        this.url = url;
        this.image = image;
    }

    public SvgaGiftBean(String url, String md5) {
        this.url = url;
        this.md5 = md5;
        String fileExtensionFromUrl = getFileExtensionFromUrl(url);
        isSvg = "svg".equals(fileExtensionFromUrl);
    }

    public SvgaGiftBean(String url, SVGAImageView image, String userAvatar, String nickName, String toUserNickName, String toUserAvatar, String userId, String toUserId) {
        this.url = url;
        this.image = image;
        this.userAvatar = userAvatar;
        this.nickName = nickName;
        this.toUserNickName = toUserNickName;
        this.toUserAvatar = toUserAvatar;
        this.userId = userId;
        this.toUserId = toUserId;
    }

    public String getMd5() {
        return md5;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public String getNickName() {
        return ObjectUtils.isEmpty(nickName) ? "" : nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public String getToUserNickName() {
        return ObjectUtils.isEmpty(toUserNickName) ? "" : toUserNickName;
    }

    public void setToUserNickName(String toUserNickName) {
        this.toUserNickName = toUserNickName;
    }

    public String getToUserAvatar() {
        return toUserAvatar;
    }

    public void setToUserAvatar(String toUserAvatar) {
        this.toUserAvatar = toUserAvatar;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getToUserId() {
        return toUserId;
    }

    public void setToUserId(String toUserId) {
        this.toUserId = toUserId;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public SVGAImageView getImage() {
        return image;
    }

    public void setImage(SVGAImageView image) {
        this.image = image;
    }

    public String getFileExtensionFromUrl(String urlString) {
        try {
            URL url = new URL(urlString);
            String path = url.getPath();
            int lastDotIndex = path.lastIndexOf('.');
            if (lastDotIndex != -1) {
                return path.substring(lastDotIndex + 1).toLowerCase();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }
}