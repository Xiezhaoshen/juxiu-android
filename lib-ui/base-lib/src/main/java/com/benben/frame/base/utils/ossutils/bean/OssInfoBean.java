package com.benben.frame.base.utils.ossutils.bean;

/**
 * 创建日期：2021/8/26 0026 13:34
 *
 * @author Mi Chun Lai
 * @version 1.0
 * @since JDK 1.8.0
 * 类说明： $
 */
public class OssInfoBean {

    /**
     * host : https://zydx.oss-cn-beijing.aliyuncs.com
     * aliyunData : {"key":"uploads/files/a0/bc5aa396c9b0dd26417db435c9fbef.mp4","policy":"eyJleHBpcmF0aW9uIjoiMjAyMS0wOC0yNlQxMjozNToyNFoiLCJjb25kaXRpb25zIjpbWyJjb250ZW50LWxlbmd0aC1yYW5nZSIsMCwxMDczNzQxODI0XV19","OSSAccessKeyId":"LTAI5tJNtFjm2gm51vuxchWM","success_action_status":200,"signature":"Vowcpgfbd9dinhe4+ps1Gq8vgWQ=","host":"https://zydx.oss-cn-beijing.aliyuncs.com","callback":"eyJjYWxsYmFja1VybCI6Imh0dHA6XC9cL2FwaS56eWR4dC5jblwvYXBpXC92MVwvNWY0MzY1YjMxNDk1Nz9hbGl5dW49MSZmaWxlbWQ1PWEwYmM1YWEzOTZjOWIwZGQyNjQxN2RiNDM1YzlmYmVmIiwiY2FsbGJhY2tCb2R5IjoiYnVja2V0PSR7YnVja2V0fSZvYmplY3Q9JHtvYmplY3R9JmV0YWc9JHtldGFnfSZzaXplPSR7c2l6ZX0mbWltZT0ke21pbWVUeXBlfSZ3aWR0aD0ke2ltYWdlSW5mby53aWR0aH0maGVpZ2h0PSR7aW1hZ2VJbmZvLmhlaWdodH0mZXh0PSR7aW1hZ2VJbmZvLmZvcm1hdH0ifQ=="}
     * callback : {"callbackUrl":"http://api.zydxt.cn/api/v1/5f4365b314957?aliyun=1&filemd5=a0bc5aa396c9b0dd26417db435c9fbef","callbackBody":"bucket=${bucket}&object=${object}&etag=${etag}&size=${size}&mime=${mimeType}&width=${imageInfo.width}&height=${imageInfo.height}&ext=${imageInfo.format}"}
     */

    private String host;
    private AliyunDataBean aliyunData;
    private CallbackBean callback;

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public AliyunDataBean getAliyunData() {
        return aliyunData;
    }

    public void setAliyunData(AliyunDataBean aliyunData) {
        this.aliyunData = aliyunData;
    }

    public CallbackBean getCallback() {
        return callback;
    }

    public void setCallback(CallbackBean callback) {
        this.callback = callback;
    }

    public static class AliyunDataBean {
        /**
         * key : uploads/files/a0/bc5aa396c9b0dd26417db435c9fbef.mp4
         * policy : eyJleHBpcmF0aW9uIjoiMjAyMS0wOC0yNlQxMjozNToyNFoiLCJjb25kaXRpb25zIjpbWyJjb250ZW50LWxlbmd0aC1yYW5nZSIsMCwxMDczNzQxODI0XV19
         * OSSAccessKeyId : LTAI5tJNtFjm2gm51vuxchWM
         * success_action_status : 200
         * signature : Vowcpgfbd9dinhe4+ps1Gq8vgWQ=
         * host : https://zydx.oss-cn-beijing.aliyuncs.com
         * callback : eyJjYWxsYmFja1VybCI6Imh0dHA6XC9cL2FwaS56eWR4dC5jblwvYXBpXC92MVwvNWY0MzY1YjMxNDk1Nz9hbGl5dW49MSZmaWxlbWQ1PWEwYmM1YWEzOTZjOWIwZGQyNjQxN2RiNDM1YzlmYmVmIiwiY2FsbGJhY2tCb2R5IjoiYnVja2V0PSR7YnVja2V0fSZvYmplY3Q9JHtvYmplY3R9JmV0YWc9JHtldGFnfSZzaXplPSR7c2l6ZX0mbWltZT0ke21pbWVUeXBlfSZ3aWR0aD0ke2ltYWdlSW5mby53aWR0aH0maGVpZ2h0PSR7aW1hZ2VJbmZvLmhlaWdodH0mZXh0PSR7aW1hZ2VJbmZvLmZvcm1hdH0ifQ==
         */

        private String key;
        private String policy;
        private String OSSAccessKeyId;
        private int success_action_status;
        private String signature;
        private String host;
        private String callback;

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getPolicy() {
            return policy;
        }

        public void setPolicy(String policy) {
            this.policy = policy;
        }

        public String getOSSAccessKeyId() {
            return OSSAccessKeyId;
        }

        public void setOSSAccessKeyId(String OSSAccessKeyId) {
            this.OSSAccessKeyId = OSSAccessKeyId;
        }

        public int getSuccess_action_status() {
            return success_action_status;
        }

        public void setSuccess_action_status(int success_action_status) {
            this.success_action_status = success_action_status;
        }

        public String getSignature() {
            return signature;
        }

        public void setSignature(String signature) {
            this.signature = signature;
        }

        public String getHost() {
            return host;
        }

        public void setHost(String host) {
            this.host = host;
        }

        public String getCallback() {
            return callback;
        }

        public void setCallback(String callback) {
            this.callback = callback;
        }
    }

    public static class CallbackBean {
        /**
         * callbackUrl : http://api.zydxt.cn/api/v1/5f4365b314957?aliyun=1&filemd5=a0bc5aa396c9b0dd26417db435c9fbef
         * callbackBody : bucket=${bucket}&object=${object}&etag=${etag}&size=${size}&mime=${mimeType}&width=${imageInfo.width}&height=${imageInfo.height}&ext=${imageInfo.format}
         */

        private String callbackUrl;
        private String callbackBody;

        public String getCallbackUrl() {
            return callbackUrl;
        }

        public void setCallbackUrl(String callbackUrl) {
            this.callbackUrl = callbackUrl;
        }

        public String getCallbackBody() {
            return callbackBody;
        }

        public void setCallbackBody(String callbackBody) {
            this.callbackBody = callbackBody;
        }
    }
}
