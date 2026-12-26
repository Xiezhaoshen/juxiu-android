package com.benben.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.bean.BaseSelectorStringBean;
import com.benben.bean.SelectorStringConfig;
import com.benben.bean.WheelBaseBean;
import com.benben.bean.WheelViewConfig;
import com.benben.dialog.BottomListBean;
import com.benben.dialog.CommonBottomListDialog;
import com.benben.dialog.CommonDialog;
import com.benben.dialog.CommonInputDialog;
import com.benben.dialog.OperatingHintsDialogConfig;
import com.benben.dialog.RulesDialog;
import com.benben.dialog.SelectorTableDialog;
import com.benben.dialog.ShareBean;
import com.benben.dialog.ShareDialog;
import com.benben.dialog.ShareDialog2;
import com.benben.dialog.WheelViewDialog;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.widget.R;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.github.gzuliyujiang.wheelpicker.AddressPicker;
import com.github.gzuliyujiang.wheelpicker.DatePicker;
import com.github.gzuliyujiang.wheelpicker.annotation.AddressMode;
import com.github.gzuliyujiang.wheelpicker.annotation.DateMode;
import com.github.gzuliyujiang.wheelpicker.contract.DateFormatter;
import com.github.gzuliyujiang.wheelpicker.contract.OnAddressPickedListener;
import com.github.gzuliyujiang.wheelpicker.contract.OnDatePickedListener;
import com.github.gzuliyujiang.wheelpicker.entity.DateEntity;
import com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout;
import com.github.gzuliyujiang.wheelpicker.widget.LinkageWheelLayout;
import com.hjq.permissions.OnPermissionCallback;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/23
 * Time: 15:49
 * 项目名称：base-demo
 * 类名称：AppDialogUtils
 */
public class AppDialogUtils {

    /**
     * 分享
     *
     * @param context
     * @param shareListener
     */
    public static void share(Context context, ShareDialog2.ShareListener shareListener) {
        ShareDialog2 dialog2 = new ShareDialog2(context);
        dialog2.setShareListener(shareListener);
        dialog2.show();

    }

    /**
     * 底部列表弹窗
     *
     * @param context
     * @param onClickListener
     */
    public static void bottomListRecDialog(Context context, String title, List<BaseSelectorStringBean> labelBeans, SelectorTableDialog.SelectorListener onClickListener) {
        SelectorStringConfig config = new SelectorStringConfig();
        config.isSingleSelector = true;
        config.tiltle = new SpannableString(title);
        SelectorTableDialog selectorTableDialog = new SelectorTableDialog(context);
        selectorTableDialog.setList(labelBeans);
        selectorTableDialog.setConfig(config);
        selectorTableDialog.setSelectorListener(onClickListener);
        selectorTableDialog.show();

    }

    /**
     * 底部图文弹窗
     *
     * @param context
     * @param shareListener
     */
    public static void bottomListDialog(Context context, List<ShareBean> list, OnItemClickListener shareListener) {
        ShareDialog shareDialog = new ShareDialog(context, list);
        shareDialog.setListener(shareListener);
        shareDialog.show();

    }

    /**
     * 规则显示弹窗
     *
     * @param context
     * @param shareListener
     */
    public static void ruleDialog(Context context, String content, String title, OnItemClickListener shareListener) {
        RulesDialog rulesDialog = new RulesDialog(context);
        rulesDialog.setContent(content);
        rulesDialog.setTitle(title);
        rulesDialog.show();

    }

    public static CommonDialog showTwoBTDialog(String content, CommonDialog.OnClickListener onClickListener) {
        OperatingHintsDialogConfig config = new OperatingHintsDialogConfig();
        if (!TextUtils.isEmpty(content)) config.content = new SpannableString(content);
        config.isShowTitle = false;
        config.isInput = false;
        config.isLeftButtonShow = true;
        config.rightTextColor = ContextCompat.getColor(ActivityUtils.getTopActivity(), R.color.main_color);
        CommonDialog dialog = new CommonDialog(ActivityUtils.getTopActivity(), config);
        dialog.setOnClickListener(onClickListener);
        dialog.show();
        return dialog;
    }

    public static CommonDialog showTwoBTDialog(String title, String content, String leftBt, String rightBt, CommonDialog.OnClickListener onClickListener) {
        return showTwoBTDialog(title, content, leftBt, rightBt, false, false, onClickListener);
    }

    public static CommonDialog showTwoBTDialog(String title, String content, String leftBt, String rightBt, boolean isCancelable, boolean isShowClose, CommonDialog.OnClickListener onClickListener) {
        OperatingHintsDialogConfig config = new OperatingHintsDialogConfig();
        config.title = new SpannableString(title);
        config.isCanceledOnTouchOutside = isCancelable;
        config.isShowRightIcon = isShowClose;
        if (!TextUtils.isEmpty(content)) config.content = new SpannableString(content);
        config.isInput = false;
        if (!TextUtils.isEmpty(rightBt)) config.textRight = rightBt;
        if (!TextUtils.isEmpty(leftBt)) config.textLeft = leftBt;
        config.isLeftButtonShow = true;
        config.rightTextColor = ContextCompat.getColor(ActivityUtils.getTopActivity(), R.color.main_color);

        CommonDialog dialog = new CommonDialog(ActivityUtils.getTopActivity(), config);
        dialog.setOnClickListener(onClickListener);


        dialog.show();
        return dialog;
    }

    public static CommonDialog showOneBTDialog(String title, String content, String rightBt, CommonDialog.OnClickListener onClickListener) {
        OperatingHintsDialogConfig config = new OperatingHintsDialogConfig();
        config.title = new SpannableString(title);
        if (!TextUtils.isEmpty(content)) config.content = new SpannableString(content);
        config.isInput = false;
        if (!TextUtils.isEmpty(rightBt)) config.textRight = rightBt;
        config.isLeftButtonShow = false;
        config.rightTextColor = ContextCompat.getColor(ActivityUtils.getTopActivity(), R.color.main_color);

        CommonDialog dialog = new CommonDialog(ActivityUtils.getTopActivity(), config);
        dialog.setOnClickListener(onClickListener);

        dialog.show();
        return dialog;
    }

    public static CommonDialog showOneBTDialog(String title, String content, String rightBt, boolean cancelable, CommonDialog.OnClickListener onClickListener) {
        OperatingHintsDialogConfig config = new OperatingHintsDialogConfig();
        config.title = new SpannableString(title);
        if (!TextUtils.isEmpty(content)) config.content = new SpannableString(content);
        config.isInput = false;
        if (!TextUtils.isEmpty(rightBt)) config.textRight = rightBt;
        config.isLeftButtonShow = false;
        config.rightTextColor = ContextCompat.getColor(ActivityUtils.getTopActivity(), R.color.main_color);

        CommonDialog dialog = new CommonDialog(ActivityUtils.getTopActivity(), config);
        dialog.setOnClickListener(onClickListener);
        dialog.setCancelable(cancelable);
        dialog.show();
        return dialog;
    }

    /**
     * 输入内容弹窗
     *
     * @param title
     * @param hint
     * @param leftBt
     * @param rightBt
     * @param onClickListener
     * @return
     */
    public static CommonInputDialog showInputTwoDialog(String title, String hint, String leftBt, String rightBt, CommonInputDialog.InputContentListener onClickListener) {
        OperatingHintsDialogConfig config = new OperatingHintsDialogConfig();
        config.title = new SpannableString(title);
        config.hintContentInput = hint;
        if (!TextUtils.isEmpty(rightBt)) config.textRight = rightBt;
        if (!TextUtils.isEmpty(leftBt)) config.textLeft = leftBt;

        CommonInputDialog dialog = new CommonInputDialog(ActivityUtils.getTopActivity(), config);
        dialog.setInputContentListener(onClickListener);
        dialog.show();
        return dialog;
    }

    public static CommonInputDialog showInputTwoDialog(String title, String hint, String content, String leftBt, String rightBt, int inputType, int inputLength, CommonInputDialog.InputContentListener onClickListener) {
        OperatingHintsDialogConfig config = new OperatingHintsDialogConfig();
        config.title = new SpannableString(title);
        config.hintContentInput = hint;
        if (!TextUtils.isEmpty(content)) config.content = new SpannableString(content);
        if (!TextUtils.isEmpty(rightBt)) config.textRight = rightBt;
        if (!TextUtils.isEmpty(leftBt)) config.textLeft = leftBt;
        if (inputType > 0) {
            config.inputType = inputType;
        }
        if (inputLength > 0) {
            config.inputLength = inputLength;
        }
        CommonInputDialog dialog = new CommonInputDialog(ActivityUtils.getTopActivity(), config);
        dialog.setInputContentListener(onClickListener);
        dialog.show();
        return dialog;
    }

    public static CommonInputDialog showInputTwoDialog(String title, String hint, String content, String leftBt, String rightBt, int inputType, int inputLength, int minValue, int maxValue, CommonInputDialog.InputContentListener onClickListener) {
        OperatingHintsDialogConfig config = new OperatingHintsDialogConfig();
        config.title = new SpannableString(title);
        config.hintContentInput = hint;
        config.minValue = minValue;
        config.maxValue = maxValue;
        if (!TextUtils.isEmpty(content)) config.content = new SpannableString(content);
        if (!TextUtils.isEmpty(rightBt)) config.textRight = rightBt;
        if (!TextUtils.isEmpty(leftBt)) config.textLeft = leftBt;
        if (inputType > 0) {
            config.inputType = inputType;
        }
        if (inputLength > 0) {
            config.inputLength = inputLength;
        }
        CommonInputDialog dialog = new CommonInputDialog(ActivityUtils.getTopActivity(), config);
        dialog.setInputContentListener(onClickListener);
        dialog.show();
        return dialog;
    }

    public static CommonInputDialog showInputTwoDialog(String title, String hint, String content, String leftBt, String rightBt, CommonInputDialog.InputContentListener onClickListener) {
        OperatingHintsDialogConfig config = new OperatingHintsDialogConfig();
        config.title = new SpannableString(title);
        config.hintContentInput = hint;
        if (!TextUtils.isEmpty(content)) config.content = new SpannableString(content);
        if (!TextUtils.isEmpty(rightBt)) config.textRight = rightBt;
        if (!TextUtils.isEmpty(leftBt)) config.textLeft = leftBt;

        CommonInputDialog dialog = new CommonInputDialog(ActivityUtils.getTopActivity(), config);
        dialog.setInputContentListener(onClickListener);
        dialog.show();
        return dialog;
    }

    public static WheelViewDialog showWheelViewMainDialog(String title, List<WheelBaseBean> list, WheelViewDialog.SelectorListener selectorListener) {
        WheelViewConfig config = new WheelViewConfig();
        WheelViewDialog dialog = new WheelViewDialog(ActivityUtils.getTopActivity());
        config.setDatas(list);
        config.setTitle(title);
        config.setSelectColor(R.color.main_color);
        dialog.setOpenBackgroundClick(true);
        dialog.setConfig(config);
        dialog.setSelectorListener(selectorListener);
        dialog.show();
        return dialog;
    }

    public static WheelViewDialog showWheelViewDialog(String title, List<WheelBaseBean> list, WheelViewDialog.SelectorListener selectorListener) {
        WheelViewConfig config = new WheelViewConfig();
        WheelViewDialog dialog = new WheelViewDialog(ActivityUtils.getTopActivity());
        config.setDatas(list);
        config.setTitle(title);
        dialog.setOpenBackgroundClick(true);
        dialog.setConfig(config);
        dialog.setSelectorListener(selectorListener);
        dialog.show();
        return dialog;
    }

    /**
     * 图片授权弹窗
     */
    public static void selectorPictureAccredit(Context mContext, String title, String content, CommonDialog.OnClickListener onClickListener) {
        //type =
        showTwoBTDialog(title, content, mContext.getString(R.string.refuse), mContext.getString(R.string.accredit), onClickListener);
    }

    /**
     * 选择头像带裁剪
     *
     * @param context
     * @param result
     */
    public static void selectorHeadPicture(Context context, OnResultCallbackListener<LocalMedia> result) {
        selectorPicture(context, 1, SelectMimeType.ofImage(), true, result);
    }

    /**
     * 选择图片不带裁剪
     *
     * @param context
     * @param result
     */
    public static void selectorPicture(Context context, int max, boolean isCrop, int type, OnResultCallbackListener<LocalMedia> result) {
        selectorPicture(context, max, type, isCrop, result);
    }

    /**
     * 选择图片不带裁剪
     *
     * @param context
     * @param result
     */
    public static void selectorPicture(Context context, int max, boolean isCrop, int type, OnResultCallbackListener<LocalMedia> result, int mode) {
        selectorPicture(context, max, type, isCrop, result, mode);
    }

    /**
     * 选择视频
     *
     * @param context
     * @param result
     */
    public static void selectorPictureVideo(Context context, int max, OnResultCallbackListener<LocalMedia> result) {
        selectorPicture(context, max, SelectMimeType.ofVideo(), false, result);
    }

    /**
     * 选择视频
     *
     * @param context
     * @param result
     */
    public static void selectorPictureAll(Context context, int max, OnResultCallbackListener<LocalMedia> result) {
        selectorPicture(context, max, SelectMimeType.ofAll(), false, result);
    }

    /**
     * 选择图片弹窗
     *
     * @param context
     * @param result
     */
    private static void selectorPicture(Context context, int max, int type, boolean isCrop, OnResultCallbackListener<LocalMedia> result) {
        List<BottomListBean> list = new ArrayList<>();
        list.add(new BottomListBean(context.getResources().getString(R.string.camera)));
        list.add(new BottomListBean(context.getResources().getString(R.string.pictrue_selector)));
        CommonBottomListDialog dialog = new CommonBottomListDialog(context, list);
        dialog.setTitle("");
        dialog.setCancelText(context.getResources().getString(R.string.cancel));
        dialog.setCancelColor(com.benben.widget.R.color.color_999999);
        dialog.setOnClickListener(new CommonBottomListDialog.OnClickListener() {
            @Override
            public void onItemClick(int position) {
                switch (position) {
                    case 0:

                        PermissionToolUtils.getInstance().requestCamera(context, new OnPermissionCallback() {
                            @Override
                            public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                                if (allGranted) {
                                    if (isCrop) {
                                        PictureSelectorTools.goTakePhotosActivity((Activity) context, type, result);
                                    } else {
                                        PictureSelectorTools.goTakePhotosNoCropActivity((Activity) context, type, result);
                                    }

                                    PermissionToolUtils.getInstance().putOpenCamera(true);
                                }
                            }

                            @Override
                            public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
                                if (doNotAskAgain)
                                    PerMissionMannger.goToSetting((Activity) context);
                            }
                        });
                        break;
                    case 1:
                        PermissionToolUtils.getInstance().requestPicture(context, type, new OnPermissionCallback() {
                            @Override
                            public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                                if (allGranted) {
                                    PermissionToolUtils.getInstance().putOpenPicture(true);
                                    PictureSelectorTools.goAlbumActivity((Activity) context, max, type, isCrop, result);
                                }
                            }

                            @Override
                            public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
                                if (doNotAskAgain)
                                    PerMissionMannger.goToSetting((Activity) context);
                            }
                        });

                        break;
                }
            }
        });
        dialog.show();
    }


    /**
     * 选择图片弹窗
     *
     * @param context
     * @param result
     */
    private static void selectorPicture(Context context, int max, int type, boolean isCrop, OnResultCallbackListener<LocalMedia> result, int mode) {
        List<BottomListBean> list = new ArrayList<>();
        list.add(new BottomListBean(context.getResources().getString(R.string.camera)));
        list.add(new BottomListBean(context.getResources().getString(R.string.pictrue_selector)));
        list.add(new BottomListBean(context.getResources().getString(R.string.camera)));

        CommonBottomListDialog dialog = new CommonBottomListDialog(context, list);
        dialog.setTitle("");
        dialog.setCancelText(context.getResources().getString(R.string.cancel));
        dialog.setCancelColor(com.benben.widget.R.color.color_999999);
        dialog.setOnClickListener(new CommonBottomListDialog.OnClickListener() {
            @Override
            public void onItemClick(int position) {
                switch (position) {
                    case 0:

                        PermissionToolUtils.getInstance().requestCamera(context, new OnPermissionCallback() {
                            @Override
                            public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                                if (allGranted) {
                                    if (isCrop) {
                                        PictureSelectorTools.goTakePhotosActivity((Activity) context, type, result);
                                    } else {
                                        PictureSelectorTools.goTakePhotosNoCropActivity((Activity) context, type, result);
                                    }

                                    PermissionToolUtils.getInstance().putOpenCamera(true);
                                }
                            }

                            @Override
                            public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
                                if (doNotAskAgain)
                                    PerMissionMannger.goToSetting((Activity) context);
                            }
                        });
                        break;
                    case 1:
                        PermissionToolUtils.getInstance().requestPicture(context, type, new OnPermissionCallback() {
                            @Override
                            public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                                if (allGranted) {
                                    PermissionToolUtils.getInstance().putOpenPicture(true);
                                    PictureSelectorTools.goAlbumActivity((Activity) context, max, type, isCrop, result);
                                }
                            }

                            @Override
                            public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
                                if (doNotAskAgain)
                                    PerMissionMannger.goToSetting((Activity) context);
                            }
                        });

                        break;
                }
            }
        });
        dialog.show();
    }

    /**
     * 省市区
     *
     * @param context
     * @param onAddressPickedListener
     */
    public static void showAddressDialog(Context context, OnAddressPickedListener onAddressPickedListener) {
        AddressPicker picker = new AddressPicker((Activity) context);
        picker.setTitle("选择所在地区");
        picker.setAddressMode(AddressMode.PROVINCE_CITY_COUNTY);
        picker.setOnAddressPickedListener(onAddressPickedListener);
        picker.getWheelLayout().setOnLinkageSelectedListener((first, second, third) -> picker.getTitleView().setText(String.format("%s%s%s", picker.getFirstWheelView().formatItem(first), picker.getSecondWheelView().formatItem(second), picker.getThirdWheelView().formatItem(third))));
        picker.show();

    }

    public static AddressPicker showAddressProvinceDialog(Context context, OnAddressPickedListener onAddressPickedListener) {
        AddressPicker picker = new AddressPicker((Activity) context);
        picker.setTitle("");
        picker.setAddressMode(AddressMode.PROVINCE_CITY);

        picker.getWheelLayout().setOnLinkageSelectedListener((first, second, third) -> picker.getTitleView().setText(String.format("%s%s%s", picker.getFirstWheelView().formatItem(first), picker.getSecondWheelView().formatItem(second), picker.getThirdWheelView().formatItem(third))));

        picker.setBodyWidth(240);
        LinkageWheelLayout wheelLayout = picker.getWheelLayout();
        //样式设置
        wheelLayout.setSelectedTextColor(0xFF333333);
        wheelLayout.setSelectedTextBold(true);
        wheelLayout.setSelectedTextSize(SizeUtils.sp2px(16));
        wheelLayout.setTextSize(SizeUtils.sp2px(14));
        wheelLayout.setTextColor(0xFFBFBFBF);
        picker.setBackgroundResource(R.drawable.shape_white_top12);
        picker.getTitleView().setTextColor(ContextCompat.getColor(context, R.color.color_333333));
        picker.getTitleView().setTextSize(16);
        picker.getCancelView().setTextSize(16);
        picker.getCancelView().setTextColor(ContextCompat.getColor(context, R.color.color_BFBFBF));
        picker.getCancelView().setText(context.getResources().getString(R.string.cancel));
        picker.getOkView().setTextSize(16);
        picker.getOkView().setTextColor(ContextCompat.getColor(context, R.color.main_color));
        picker.getOkView().setText(context.getResources().getString(R.string.sure));
        picker.setOnAddressPickedListener(onAddressPickedListener);

        return picker;

    }

    /**
     * 时间选择 格式 年月ri
     *
     * @param context
     * @param title
     * @param onDatePickedListener
     * @return
     */

    public static DatePicker showDateSelector(Context context, String title, OnDatePickedListener onDatePickedListener) {
        DatePicker picker = new DatePicker((Activity) context);
        picker.setBodyWidth(240);
        DateWheelLayout wheelLayout = picker.getWheelLayout();
        wheelLayout.setDateMode(DateMode.YEAR_MONTH_DAY);
        wheelLayout.setDateFormatter(new DateFormatter() {
            @Override
            public String formatYear(int year) {
                return year + "";
            }

            @Override
            public String formatMonth(int month) {
                return month + "";
            }

            @Override
            public String formatDay(int day) {
                return day + "";
            }
        });
        wheelLayout.setDateLabel(context.getResources().getString(R.string.year), context.getResources().getString(R.string.month), context.getResources().getString(R.string.day));
        //时间设置
        DateEntity starTime = DateEntity.target(DateEntity.today().getYear() - 65, 1, 1);
        DateEntity endTime = DateEntity.target(DateEntity.today().getYear(), DateEntity.today().getMonth(), DateEntity.today().getDay());
        DateEntity defaultTime = DateEntity.today();
        wheelLayout.setRange(starTime, endTime, defaultTime);
        //样式设置
        wheelLayout.setSelectedTextColor(0xFF333333);
        wheelLayout.getYearLabelView().setTextColor(0xFF333333);
        wheelLayout.getMonthLabelView().setTextColor(0xFF333333);
        wheelLayout.getDayLabelView().setTextColor(0xFF333333);
        wheelLayout.setSelectedTextBold(true);
        wheelLayout.setSelectedTextSize(SizeUtils.sp2px(16));
        wheelLayout.setTextSize(SizeUtils.sp2px(14));
        wheelLayout.setTextColor(0xFFBFBFBF);
        picker.setBackgroundResource(R.drawable.shape_white_top12);
        picker.getWheelLayout().setResetWhenLinkage(false);
        picker.getTitleView().setText(title);
        picker.getTitleView().setTextColor(ContextCompat.getColor(context, R.color.color_333333));
        picker.getTitleView().setTextSize(16);
        picker.getCancelView().setTextSize(16);
        picker.getCancelView().setTextColor(ContextCompat.getColor(context, R.color.color_BFBFBF));
        picker.getCancelView().setText(context.getResources().getString(R.string.cancel));
        picker.getOkView().setTextSize(16);
        picker.getOkView().setTextColor(ContextCompat.getColor(context, R.color.main_color));
        picker.getOkView().setText(context.getResources().getString(R.string.sure));
        picker.setOnDatePickedListener(onDatePickedListener);
        return picker;
    }


    /**
     * 时间选择 格式 年月ri  18年龄
     *
     * @param context
     * @param title
     * @param onDatePickedListener
     * @return
     */

    public static DatePicker show18DateSelector(Context context, String title, OnDatePickedListener onDatePickedListener) {
        DatePicker picker = new DatePicker((Activity) context);
        picker.setBodyWidth(240);
        DateWheelLayout wheelLayout = picker.getWheelLayout();
        wheelLayout.setDateMode(DateMode.YEAR_MONTH_DAY);
        wheelLayout.setDateFormatter(new DateFormatter() {
            @Override
            public String formatYear(int year) {
                return year + "";
            }

            @Override
            public String formatMonth(int month) {
                return month + "";
            }

            @Override
            public String formatDay(int day) {
                return day + "";
            }
        });
        wheelLayout.setDateLabel(context.getResources().getString(R.string.year), context.getResources().getString(R.string.month), context.getResources().getString(R.string.day));
        //时间设置
        DateEntity starTime = DateEntity.target(DateEntity.today().getYear() - 65, 1, 1);
        DateEntity endTime = DateEntity.target(DateEntity.today().getYear() - 18, DateEntity.today().getMonth(), DateEntity.today().getDay());
        DateEntity defaultTime = DateEntity.today();
        wheelLayout.setRange(starTime, endTime, defaultTime);
        //样式设置
        wheelLayout.setSelectedTextColor(ColorUtils.getColor(R.color.color_063A52));
        wheelLayout.getYearLabelView().setTextColor(ColorUtils.getColor(R.color.color_063A52));
        wheelLayout.getMonthLabelView().setTextColor(ColorUtils.getColor(R.color.color_063A52));
        wheelLayout.getDayLabelView().setTextColor(ColorUtils.getColor(R.color.color_063A52));
        wheelLayout.setSelectedTextBold(true);
        wheelLayout.setSelectedTextSize(SizeUtils.sp2px(16));
        wheelLayout.setTextSize(SizeUtils.sp2px(14));
        wheelLayout.setTextColor(ColorUtils.getColor(R.color.color_999999));
        picker.setBackgroundResource(R.drawable.shape_white_top20);
        picker.getWheelLayout().setResetWhenLinkage(false);
        picker.getTitleView().setText(title);
        picker.getTitleView().setTypeface(Typeface.DEFAULT_BOLD);
        picker.getTitleView().setTextColor(ContextCompat.getColor(context, R.color.white));
        picker.getTitleView().setTextSize(16);
        picker.getCancelView().setTextSize(16);
        picker.getCancelView().setTypeface(Typeface.DEFAULT_BOLD);
        picker.getCancelView().setTextColor(ContextCompat.getColor(context, R.color.color_8A8A8A));
        picker.getCancelView().setText(context.getResources().getString(R.string.cancel));
        picker.getOkView().setTextSize(16);
        picker.getOkView().setTypeface(Typeface.DEFAULT_BOLD);
        picker.getOkView().setTextColor(ContextCompat.getColor(context, R.color.main_color));
        picker.getOkView().setText(context.getResources().getString(R.string.sure));
        picker.setOnDatePickedListener(onDatePickedListener);
        return picker;
    }

    public static void showVersion(Context context, boolean isMute, String url, String content) {
        OperatingHintsDialogConfig config = new OperatingHintsDialogConfig();
        config.isInput = false;
        config.title = new SpannableString(context.getResources().getString(R.string.new_version_update));
        config.content = new SpannableString(TextUtils.isEmpty(content) ? context.getResources().getString(R.string.new_version_content) : content);
        config.textLeft = context.getResources().getString(R.string.later_talk);
        config.textRight = context.getResources().getString(R.string.now_update);
        config.isLeftButtonShow = !isMute;
        CommonDialog dialog = new CommonDialog(context, config);
        dialog.setOpenBackgroundClick(!isMute);
        dialog.show();
        dialog.setOnClickListener(new CommonDialog.OnClickListener() {
            @Override
            public void leftOnClick() {

            }

            @Override
            public void rightOnClick() {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                context.startActivity(intent);
                dialog.dismiss();
            }
        });
    }
}
