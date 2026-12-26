package com.benben.dome.settings.bean;

import com.benben.network.noHttp.bean.BaseResponse;

public class AboutUsBean extends BaseResponse {

    public Data data;
    public class Data{
        /**
         * logo : http://iask.niurenjianzhan.com/static/admin/images/none.png
         * version : null
         * web_site_icp :
         * content : 关于我们关于我们关于我们关于我们关于我们关于我们关于我们关于我们关于我们关于我们
         */

        private String logo;
        private String version;
        private String web_site_icp;
        private String content;

        public String getLogo() {
            return logo;
        }

        public void setLogo(String logo) {
            this.logo = logo;
        }

        public String getVersion() {
            return version;
        }

        public void setVersion(String version) {
            this.version = version;
        }

        public String getWeb_site_icp() {
            return web_site_icp;
        }

        public void setWeb_site_icp(String web_site_icp) {
            this.web_site_icp = web_site_icp;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }


}
