package com.benben.frame.base.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/4/3
 * Time: 10:34
 * 项目名称：base-demo
 * 类名称：UserData
 */
public class UserData {
    /**
     * {
     * "token":"eyJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJ7XCJjbGllbnRcIjowLFwib3BlbklkXCI6XCJcIixcInBob25lXCI6XCIxODczNzE2MTA2MlwiLFwidXNlcklkXCI6XCIxNjQyNzE2NjcwMDgwMzM5OTY5XCJ9IiwidXNlcklkIjoiMTY0MjcxNjY3MDA4MDMzOTk2OSIsInBob25lIjoiMTg3MzcxNjEwNjIiLCJjbGllbnQiOjAsImV4cCI6MTY4MTA5Mzk0OX0.B4jZfc3F4Sr77FKy-KJayPolKJTio1gmGh-YzXF1GGfKU5Q5QQoPDfwNMJ2OJcmCWj6w1otcFsQUqMd34QQzFe5HoVnSKiwNQvtJLPyiVXvHRdEIyblVM4m-JcV9DBUo16gZ1P0IC4sR0TR0rmL-c8Omjhkpwwcjlf_azawglj5pkt-Pyege8dELIc39SOh6xiCyx-kM5ZGbtgEhy7Z7T0unJGZpGYOICZMvONNNAIwXE7svkJqWa5jkmAYJYInJxU4Fo3CNFCp9Nls0vfGg-cOApU_DRxjrnlIWXZ7FhlFNHHuJvEXwYuTvX9DUN-cb7SAXfPkwbVDor78dlMddkQ",
     * "userVo":{
     * "avatar":"",
     * "birthday":null,
     * "id":"1642716670080339969",
     * "inviteCode":"",
     * "isCertification":0,
     * "mobile":"18737161062",
     * "nickname":"用户1062",
     * "sex":0,
     * "shareCode":"10623",
     * "userSig":"",
     * "userType":0
     * }*     	}
     */
    private String token;
    public UserInfo userVo;


    public String getToken() {
        return token == null ? "" : token;
    }

    public void setToken(String token) {
        this.token = token == null ? "" : token;
    }


    public UserInfo getUserVo() {
        return userVo;
    }

    public void setUserVo(UserInfo userVo) {
        this.userVo = userVo;
    }

    public UserInfo getUserInfo() {
        return userVo;
    }
}
