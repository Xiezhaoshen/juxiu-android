package com.benben.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/24
 * Time: 11:45
 * 项目名称：base-demo
 * 类名称：BaseSelectorStringBean
 */
public abstract class BaseSelectorStringBean {
   private boolean isSelector;
   public BaseSelectorStringBean() {
   }
   public BaseSelectorStringBean(boolean isSelector) {
      this.isSelector = isSelector;
   }

   public boolean isSelector() {
      return isSelector;
   }

   public void setIsSelector(boolean isSelector) {
      this.isSelector = isSelector;
   }

   public abstract  String stringName();
   public abstract  String stringID();
}
