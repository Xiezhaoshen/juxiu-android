package com.benben.frame.base.presenter;

public class ChatVideoBean {

    /**
     * {
     *     "audioRevenueOne": "10",//音频通话上级分佣比例（%）
     *     "goldToMode": "1",//追心币兑换星钻
     *     "videoPrice": "20",//视频通话价格
     *     "videoRevenueOne": "10",//视频通话上级分佣比例（%）
     *     "audioRevenue": "40",//音频通话收益比例（%）
     *     "audioPrice": "50",//音频通话价格
     *     "giftsIncome": "40",//收到礼物收益比例（%）
     *     "videoRevenue": "40",//视频通话收益比例（%）
     *     "audioSpeedPrice": "30",//音频速配价格
     *     "videoSpeedPrice": "60",//视频速配价格
     *     "giftsIncomeOne": "10"//收到礼物上级分佣比例（%）
     *   }
     */


    private String audioPrice;
    private String videoPrice;
    private String videoSpeedPrice;


    private String audioSpeedPrice;

    public String getVideoPrice() {
        return videoPrice;
    }

    public void setVideoPrice(String videoPrice) {
        this.videoPrice = videoPrice;
    }

    public String getAudioSpeedPrice() {
        return audioSpeedPrice;
    }

    public void setAudioSpeedPrice(String audioSpeedPrice) {
        this.audioSpeedPrice = audioSpeedPrice;
    }

    public String getAudioPrice() {
        return audioPrice;
    }

    public void setAudioPrice(String audioPrice) {
        this.audioPrice = audioPrice;
    }

    public String getVideoSpeedPrice() {
        return videoSpeedPrice;
    }

    public void setVideoSpeedPrice(String videoSpeedPrice) {
        this.videoSpeedPrice = videoSpeedPrice;
    }
}
