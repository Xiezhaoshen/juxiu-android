package com.benben.frame.base.BaseRequest;


/**
 * @Author : Ben
 * @Time : On 2021/7/1 10:32
 * @Description : ICodeView
 */
public interface ICodeView {
    /**
     *
     * @param response
     */
    void getCodeResponse(String response);

   default void checkCodeResponse(String response){

   };
}
