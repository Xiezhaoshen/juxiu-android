package com.benben;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;

import androidx.fragment.app.FragmentManager;

import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ClickUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ReflectUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.UtilsTransActivity;

import java.io.File;
import java.util.Locale;

/**
 * 更新记录
 */


/**
 * 描述：常用功能目录
 *
 * @see com.blankj.utilcode.util.ActivityUtils                      关于Activity中常用
 * @see com.blankj.utilcode.util.AdaptScreenUtils                   屏幕相关
 * @see com.blankj.utilcode.util.AppUtils                           APP相关
 * @see com.blankj.utilcode.util.ArrayUtils                         数组相关
 * @see com.blankj.utilcode.util.BarUtils                           状态栏相关
 * @see com.blankj.utilcode.util.BrightnessUtils                    亮度相关
 * @see com.blankj.utilcode.util.BusUtils                           Bus 相关
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils               磁盘缓存相关
 * @see com.blankj.utilcode.util.CacheDiskUtils                     磁盘缓存相关
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils             二级缓存相关
 * @see com.blankj.utilcode.util.CacheMemoryStaticUtils             内存缓存相关
 * @see com.blankj.utilcode.util.CacheMemoryUtils                   内存缓存相关
 * @see com.blankj.utilcode.util.CleanUtils                         清除相关
 * @see com.blankj.utilcode.util.ClickUtils                         点击相关
 * @see com.blankj.utilcode.util.ClipboardUtils                     剪贴板相关
 * @see com.blankj.utilcode.util.CloseUtils                         关闭相关
 * @see com.blankj.utilcode.util.CollectionUtils                    集合相关
 * @see com.blankj.utilcode.util.ColorUtils                         颜色相关
 * @see com.blankj.utilcode.util.ConvertUtils                       转换相关
 * @see com.blankj.utilcode.util.CrashUtils                         崩溃相关
 * @see com.blankj.utilcode.util.DebouncingUtils                    防抖相关
 * @see com.blankj.utilcode.util.DeviceUtils                        设备相关
 * @see com.blankj.utilcode.util.FlashlightUtils                    闪光灯相关
 * @see com.blankj.utilcode.util.EncodeUtils                        编码解码相关
 * @see com.blankj.utilcode.util.EncryptUtils                       加密解密相关
 * @see com.blankj.utilcode.util.FileIOUtils                        文件相关
 * @see com.blankj.utilcode.util.FileUtils                          文件相关
 * @see com.blankj.utilcode.util.FragmentUtils                      Fragment相关
 * @see com.blankj.utilcode.util.GsonUtils                          Gson 相关
 * @see com.blankj.utilcode.util.ImageUtils                         图片
 * @see com.blankj.utilcode.util.IntentUtils                        意图相关
 * @see com.blankj.utilcode.util.KeyboardUtils                      键盘相关
 * @see com.blankj.utilcode.util.LanguageUtils                      语言相关
 * @see com.blankj.utilcode.util.LogUtils                           日志相关
 * @see com.blankj.utilcode.util.MapUtils                           Map 相关
 * @see com.blankj.utilcode.util.MetaDataUtils                      MetaData 相关
 * @see com.blankj.utilcode.util.NetworkUtils                       网络相关
 * @see com.blankj.utilcode.util.NotificationUtils                  通知相关
 * @see com.blankj.utilcode.util.NumberUtils                        数字相关
 * @see com.blankj.utilcode.util.ObjectUtils                        对象相关
 * @see com.blankj.utilcode.util.PathUtils                          路径相关
 * @see com.blankj.utilcode.util.PermissionUtils                    权限相关
 * @see com.blankj.utilcode.util.PhoneUtils                         手机相关
 * @see com.blankj.utilcode.util.ProcessUtils                       进程相关
 * @see com.blankj.utilcode.util.ReflectUtils                       反射相关
 * @see com.blankj.utilcode.util.RegexUtils                         正则相关
 * @see com.blankj.utilcode.util.ResourceUtils                      资源相关
 * @see com.blankj.utilcode.util.RomUtils                           Rom 相关
 * @see com.blankj.utilcode.util.ScreenUtils                        屏幕相关
 * @see com.blankj.utilcode.util.SDCardUtils                        SD 卡相关
 * @see com.blankj.utilcode.util.ServiceUtils                       服务相关
 * @see com.blankj.utilcode.util.ShadowUtils                        阴影相关
 * @see com.blankj.utilcode.util.ShellUtils                         Shell 相关
 * @see com.blankj.utilcode.util.SizeUtils                          尺寸相关
 * @see com.blankj.utilcode.util.SnackbarUtils                      Snackbar 相关
 * @see com.blankj.utilcode.util.SpanUtils                          SpannableString 相关
 * @see com.blankj.utilcode.util.SPStaticUtils                      SP 相关
 * @see com.blankj.utilcode.util.SPUtils                            SP 相关
 * @see com.blankj.utilcode.util.StringUtils                        字符串相关
 * @see com.blankj.utilcode.util.ThreadUtils                        线程相关
 * @see com.blankj.utilcode.util.TimeUtils                          时间相关
 * @see com.blankj.utilcode.util.ToastUtils                         吐司相关
 * @see com.blankj.utilcode.util.TouchUtils                         触摸相关
 * @see com.blankj.utilcode.util.UiMessageUtils                     UI 消息相关
 * @see com.blankj.utilcode.util.UriUtils                           URI 相关
 * @see com.blankj.utilcode.util.UtilsTransActivity                 启动随当前线程的透明
 * @see com.blankj.utilcode.util.UtilsTransActivity4MainProcess     启动主线程的透明
 * @see com.blankj.utilcode.util.VibrateUtils                       震动相关 震动相关
 * @see com.blankj.utilcode.util.ViewUtils                          视图相关
 * @see com.blankj.utilcode.util.VolumeUtils                        音量相关
 * @see com.blankj.utilcode.util.ZipUtils                           压缩相关
 * <p>
 * 缓存工具 常用在设置获取缓存和清除缓存使用
 * @see com.benben.basecommon.common.CacheUtils 缓存工具 建议使用
 * <p/>
 * 文件操作
 * @see com.benben.basecommon.common.file.FileUtil 文件操作类
 * <p/>
 * @see com.benben.basecommon.common.IDCard 身份证校验工具类
 * <p/>
 * 输入手机号、密码校验
 * @see com.benben.basecommon.common.InputCheckUtil
 * <p/>
 * 数字转换，保留小数、校验文字
 * @see com.benben.utils.ToolCabinetUtils
 * <p>
 * 储存账户信息  - 登录 个人中心使用，修改头像后需要更改
 * @see android.accounts.AccountManager
 * <p>
 * <p>
 * 自定义VIew
 * @see com.benben.basecommon.baseapp.AppManager APP管理器
 * @see com.benben.basecommon.widget.StatusBarView 状态栏高度 用在xml中占位
 * @see com.benben.basecommon.widget.RatioImageView imageView宽高比
 * @see com.benben.basecommon.widget.RatingBar 星星条 打分使用
 * @see com.benben.widget.CustomRatingBar 星星条 用这个
 * @see com.benben.basecommon.widget.PasswordView 密码输入框
 * @see com.benben.basecommon.widget.NineGridTestLayout 目前在意见与反馈中使用图片九宫格使用
 * @see com.benben.basecommon.widget.MaxHeightRecyclerView 最大高度的RecycleView
 * @see com.benben.basecommon.widget.FlowLayoutManager 支持RecycleView 流式布局
 * @see com.benben.basecommon.imageload.GlideCacheUtil Glide缓存工具类
 * @see com.benben.widget.edittext.SearchEditText 自定义搜索框
 * @see com.benben.widget.edittext.BigInputEdittext 大文本输入框，带数字
 * @see com.benben.basecommon.widget.dialogfragment.DBBaseDialog 自定义弹框
 */


/**
 * 缓存工具 常用在设置获取缓存和清除缓存使用
 * @see com.benben.basecommon.common.CacheUtils 缓存工具 建议使用
 * <p/>
 * 文件操作
 * @see com.benben.basecommon.common.file.FileUtil 文件操作类
 * <p/>
 * @see com.benben.basecommon.common.IDCard 身份证校验工具类
 * <p/>
 * 输入手机号、密码校验
 * @see com.benben.basecommon.common.InputCheckUtil
 * <p/>
 * 数字转换，保留小数、校验文字
 * @see com.benben.utils.ToolCabinetUtils
 *
 * 储存账户信息  - 登录 个人中心使用，修改头像后需要更改
 * @see android.accounts.AccountManager
 *
 */

/**
 * 自定义VIew
 * @see com.benben.basecommon.baseapp.AppManager APP管理器
 * @see com.benben.basecommon.widget.StatusBarView 状态栏高度 用在xml中占位
 * @see com.benben.basecommon.widget.RatioImageView imageView宽高比
 * @see com.benben.basecommon.widget.RatingBar 星星条 打分使用
 * @see com.benben.widget.CustomRatingBar 星星条 用这个
 * @see com.benben.basecommon.widget.PasswordView 密码输入框
 * @see com.benben.basecommon.widget.NineGridTestLayout 目前在意见与反馈中使用图片九宫格使用
 * @see com.benben.basecommon.widget.MaxHeightRecyclerView 最大高度的RecycleView
 * @see com.benben.basecommon.widget.FlowLayoutManager 支持RecycleView 流式布局
 * @see com.benben.basecommon.imageload.GlideCacheUtil Glide缓存工具类
 * @see com.benben.widget.edittext.SearchEditText 自定义搜索框
 * @see com.benben.widget.edittext.BigInputEdittext 大文本输入框，带数字
 *
 *
 */

//****************************************************上面是目录*******************************************************************************
//****************************************************上面是目录*******************************************************************************
//****************************************************上面是目录*******************************************************************************
//*******************************************************************************************************************************************
//*******************************************************************************************************************************************
//*******************************************************************************************************************************************
//*******************************************************************************************************************************************、
//****************************************************下面是详细*******************************************************************************
//****************************************************下面是详细*******************************************************************************
//****************************************************下面是详细*******************************************************************************

/**
 * 描述：全部使用功能
 * ***********************************下面基础工具类*************************************************************
 *
 * @see com.blankj.utilcode.util.ActivityUtils  关于Activity中常用
 * @see com.blankj.utilcode.util.ActivityUtils#addActivityLifecycleCallbacks(Utils.ActivityLifecycleCallbacks)    : 增加 Activity 生命周期监听
 * @see com.blankj.utilcode.util.ActivityUtils#removeActivityLifecycleCallbacks(Activity)                         : 移除 Activity 生命周期监听
 * @see com.blankj.utilcode.util.ActivityUtils#getActivityByContext(Context)                                      : 根据上下文获取 Activity
 * @see com.blankj.utilcode.util.ActivityUtils#isActivityExists(String, String)                                   : 判断 Activity 是否存在
 * @see com.blankj.utilcode.util.ActivityUtils#startActivity(Intent)                                              : 启动 Activity
 * @see com.blankj.utilcode.util.ActivityUtils#startActivityForResult(Activity, Intent, int)                      : 启动 Activity 为返回结果
 * @see com.blankj.utilcode.util.ActivityUtils#startActivities(Intent[])                                          : 启动多个 Activity
 * @see ActivityUtils#startHomeActivity()                                                                          : 回到桌面
 * @see ActivityUtils#getActivityList()                                                                            : 获取 Activity 栈链表
 * @see ActivityUtils#getLauncherActivity()                                                                         : 获取启动项 Activity
 * @see ActivityUtils#getMainActivities()                                                                           : 获取主的 Activity 们
 * @see ActivityUtils#getTopActivity()                                                                              : 获取栈顶 Activity
 * @see com.blankj.utilcode.util.ActivityUtils#isActivityAlive(Context)                                             : 判断 Activity 是否存活
 * @see com.blankj.utilcode.util.ActivityUtils#isActivityExistsInStack(Activity)                                    : 判断 Activity 是否存在栈中
 * @see com.blankj.utilcode.util.ActivityUtils#finishActivity(Activity)                                             : 结束 Activity
 * @see com.blankj.utilcode.util.ActivityUtils#finishToActivity(Activity, boolean)                                  : 结束到指定 Activity
 * @see com.blankj.utilcode.util.ActivityUtils#finishOtherActivities(Class)                                         : 结束所有其他类型的 Activity
 * @see ActivityUtils#finishAllActivities()                                                                         : 结束所有 Activity
 * @see ActivityUtils#finishAllActivitiesExceptNewest()                                                             : 结束除最新之外的所有 Activity
 * <p>
 * ***********************************AdaptScreenUtils  屏幕相关*************************************************************
 * @see com.blankj.utilcode.util.AdaptScreenUtils
 * @see com.blankj.utilcode.util.AdaptScreenUtils#adaptWidth(Resources, int)  : 适配宽度
 * @see com.blankj.utilcode.util.AdaptScreenUtils#adaptHeight(Resources, int) : 适配高度
 * @see com.blankj.utilcode.util.AdaptScreenUtils#closeAdapt(Resources)  : 关闭适配（pt 等同于 dp）
 * @see com.blankj.utilcode.util.AdaptScreenUtils#pt2Px(float)       : pt 转 px
 * @see com.blankj.utilcode.util.AdaptScreenUtils#px2Pt(float)       : px 转 pt
 * <p>
 * ***********************************AppUtils  APP相关*************************************************************
 * @see com.blankj.utilcode.util.AppUtils
 * @see com.blankj.utilcode.util.AppUtils#registerAppStatusChangedListener  : 注册 App 前后台切换监听器
 * @see com.blankj.utilcode.util.AppUtils#unregisterAppStatusChangedListener: 注销 App 前后台切换监听器
 * @see com.blankj.utilcode.util.AppUtils#installApp                        : 安装 App（支持 8.0）
 * @see com.blankj.utilcode.util.AppUtils#uninstallApp                      : 卸载 App
 * @see com.blankj.utilcode.util.AppUtils#isAppInstalled                    : 判断 App 是否安装
 * @see com.blankj.utilcode.util.AppUtils#isAppRoot                         : 判断 App 是否有 root 权限
 * @see com.blankj.utilcode.util.AppUtils#isAppDebug                        : 判断 App 是否是 Debug 版本
 * @see com.blankj.utilcode.util.AppUtils#isAppSystem                       : 判断 App 是否是系统应用
 * @see com.blankj.utilcode.util.AppUtils#isAppForeground                   : 判断 App 是否处于前台
 * @see com.blankj.utilcode.util.AppUtils#isAppRunning                      : 判断 App 是否运行
 * @see com.blankj.utilcode.util.AppUtils#launchApp                         : 打开 App
 * @see com.blankj.utilcode.util.AppUtils#relaunchApp                       : 重启 App
 * @see com.blankj.utilcode.util.AppUtils#launchAppDetailsSettings          : 打开 App 具体设置
 * @see com.blankj.utilcode.util.AppUtils#exitApp                           : 关闭应用
 * @see com.blankj.utilcode.util.AppUtils#getAppIcon                        : 获取 App 图标
 * @see com.blankj.utilcode.util.AppUtils#getAppPackageName                 : 获取 App 包名
 * @see com.blankj.utilcode.util.AppUtils#getAppName                        : 获取 App 名称
 * @see com.blankj.utilcode.util.AppUtils#getAppPath                        : 获取 App 路径
 * @see com.blankj.utilcode.util.AppUtils#getAppVersionName                 : 获取 App 版本号
 * @see com.blankj.utilcode.util.AppUtils#getAppVersionCode                 : 获取 App 版本码
 * @see com.blankj.utilcode.util.AppUtils#getAppMinSdkVersion               : 获取 App 支持最低系统版本号
 * @see com.blankj.utilcode.util.AppUtils#getAppTargetSdkVersion            : 获取 App 目标系统版本号
 * @see com.blankj.utilcode.util.AppUtils#getAppSignatures                  : 获取 App 签名
 * @see com.blankj.utilcode.util.AppUtils#getAppSignaturesSHA1              : 获取应用签名的的 SHA1 值
 * @see com.blankj.utilcode.util.AppUtils#getAppSignaturesSHA256            : 获取应用签名的的 SHA256 值
 * @see com.blankj.utilcode.util.AppUtils#getAppSignaturesMD5               : 获取应用签名的的 MD5 值
 * @see com.blankj.utilcode.util.AppUtils#getAppInfo                        : 获取 App 信息
 * @see com.blankj.utilcode.util.AppUtils#getAppsInfo                       : 获取所有已安装 App 信息
 * @see com.blankj.utilcode.util.AppUtils#getApkInfo                        : 获取 Apk 信息
 * @see com.blankj.utilcode.util.AppUtils#isFirstTimeInstalled              : 判断应用是否首次安装
 * <p>
 * <p>
 * ***********************************ArrayUtils  数组相关*************************************************************
 * @see com.blankj.utilcode.util.ArrayUtils
 * @see com.blankj.utilcode.util.ArrayUtils#newArray          : 新建数组
 * @see com.blankj.utilcode.util.ArrayUtils#newLongArray      : 新建长整型数组
 * @see com.blankj.utilcode.util.ArrayUtils#newIntArray       : 新建整型数组
 * @see com.blankj.utilcode.util.ArrayUtils#newShortArray     : 新建 short 数组
 * @see com.blankj.utilcode.util.ArrayUtils#newCharArray      : 新建字符数组
 * @see com.blankj.utilcode.util.ArrayUtils#newByteArray      : 新建字节数组
 * @see com.blankj.utilcode.util.ArrayUtils#newDoubleArray    : 新建双精度数组
 * @see com.blankj.utilcode.util.ArrayUtils#newFloatArray     : 新建浮点数数组
 * @see com.blankj.utilcode.util.ArrayUtils#newBooleanArray   : 新建 boolean 数组
 * @see com.blankj.utilcode.util.ArrayUtils#isEmpty           : 判断数组是否为空
 * @see com.blankj.utilcode.util.ArrayUtils#getLength         : 获取数组长度
 * @see com.blankj.utilcode.util.ArrayUtils#isSameLength      : 判断两数组长度是否相等
 * @see com.blankj.utilcode.util.ArrayUtils#get               : 获取数组的索引值
 * @see com.blankj.utilcode.util.ArrayUtils#set               : 设置数组的索引值
 * @see com.blankj.utilcode.util.ArrayUtils#equals            : 判断数组是否相等
 * @see com.blankj.utilcode.util.ArrayUtils#reverse           : 逆序数组
 * @see com.blankj.utilcode.util.ArrayUtils#copy              : 拷贝数组
 * @see com.blankj.utilcode.util.ArrayUtils#subArray          : 截取数组
 * @see com.blankj.utilcode.util.ArrayUtils#add               : 增加数组
 * @see com.blankj.utilcode.util.ArrayUtils#remove(int[], int): 移除指定的索引
 * @see com.blankj.utilcode.util.ArrayUtils#removeElement     : 移除指定的元素
 * @see com.blankj.utilcode.util.ArrayUtils#indexOf           : 查找第一个元素的索引
 * @see com.blankj.utilcode.util.ArrayUtils#lastIndexOf       : 查找最后一个元素的索引
 * @see com.blankj.utilcode.util.ArrayUtils#contains          : 判断是否包含该元素
 * @see com.blankj.utilcode.util.ArrayUtils#toPrimitive       : 装箱数组转基本类型数组
 * @see com.blankj.utilcode.util.ArrayUtils#toObject          : 基本类型数组转装箱数组
 * @see com.blankj.utilcode.util.ArrayUtils#asList            : 转为链表
 * @see com.blankj.utilcode.util.ArrayUtils#asUnmodifiableList: 转为不可变链表
 * @see com.blankj.utilcode.util.ArrayUtils#asArrayList       : 转为数组链表
 * @see com.blankj.utilcode.util.ArrayUtils#asLinkedList      : 转为双向链表
 * @see com.blankj.utilcode.util.ArrayUtils#sort              : 排序
 * @see com.blankj.utilcode.util.ArrayUtils#forAllDo          : 对所有元素做操作
 * @see com.blankj.utilcode.util.ArrayUtils#toString          : 数组转为字符串
 * <p>
 * <p>
 * ***********************************BarUtils  状态栏相关*************************************************************
 * @see com.blankj.utilcode.util.BarUtils
 * @see com.blankj.utilcode.util.BarUtils#getStatusBarHeight                   : 获取状态栏高度（px）
 * @see com.blankj.utilcode.util.BarUtils#setStatusBarVisibility               : 设置状态栏是否可见
 * @see com.blankj.utilcode.util.BarUtils#isStatusBarVisible                   : 判断状态栏是否可见
 * @see com.blankj.utilcode.util.BarUtils#setStatusBarLightMode                : 设置状态栏是否为浅色模式
 * @see com.blankj.utilcode.util.BarUtils#isStatusBarLightMode                 : 判断状态栏是否为浅色模式
 * @see com.blankj.utilcode.util.BarUtils#addMarginTopEqualStatusBarHeight(View)      : 为 view 增加 MarginTop 为状态栏高度
 * @see com.blankj.utilcode.util.BarUtils#subtractMarginTopEqualStatusBarHeight(View) : 为 view 减少 MarginTop 为状态栏高度
 * @see com.blankj.utilcode.util.BarUtils#setStatusBarColor                    : 设置状态栏颜色
 * @see com.blankj.utilcode.util.BarUtils#setStatusBarColor4Drawer             : 为 DrawerLayout 设置状态栏颜色
 * @see com.blankj.utilcode.util.BarUtils#transparentStatusBar                 : 透明状态栏
 * @see com.blankj.utilcode.util.BarUtils#getActionBarHeight                   : 获取 ActionBar 高度
 * @see com.blankj.utilcode.util.BarUtils#setNotificationBarVisibility         : 设置通知栏是否可见
 * @see com.blankj.utilcode.util.BarUtils#getNavBarHeight                      : 获取导航栏高度
 * @see com.blankj.utilcode.util.BarUtils#setNavBarVisibility                  : 设置导航栏是否可见
 * @see com.blankj.utilcode.util.BarUtils#isNavBarVisible                      : 判断导航栏是否可见
 * @see com.blankj.utilcode.util.BarUtils#setNavBarColor                       : 设置导航栏颜色
 * @see com.blankj.utilcode.util.BarUtils#getNavBarColor                       : 获取导航栏颜色
 * @see com.blankj.utilcode.util.BarUtils#isSupportNavBar                      : 判断是否支持导航栏
 * @see com.blankj.utilcode.util.BarUtils#setNavBarLightMode                   : 设置导航栏是否为浅色模式
 * @see com.blankj.utilcode.util.BarUtils#isNavBarLightMode                    : 判断导航栏是否为浅色模式
 * @see com.blankj.utilcode.util.BarUtils#transparentNavBar                    : 透明导航栏
 * <p>
 * <p>
 * ***********************************BarUtils  亮度相关**********************************************************************************************
 * @see com.blankj.utilcode.util.BrightnessUtils 亮度相关
 * @see com.blankj.utilcode.util.BrightnessUtils#isAutoBrightnessEnabled : 判断是否开启自动调节亮度
 * @see com.blankj.utilcode.util.BrightnessUtils#setAutoBrightnessEnabled: 设置是否开启自动调节亮度
 * @see com.blankj.utilcode.util.BrightnessUtils#getBrightness           : 获取屏幕亮度
 * @see com.blankj.utilcode.util.BrightnessUtils#setBrightness           : 设置屏幕亮度
 * @see com.blankj.utilcode.util.BrightnessUtils#setWindowBrightness     : 设置窗口亮度
 * @see com.blankj.utilcode.util.BrightnessUtils#getWindowBrightness     : 获取窗口亮度
 * <p>
 * ***********************************Bus  亮度相关**********************************************************************************************
 * @see com.blankj.utilcode.util.BusUtils Bus 相关
 * @see com.blankj.utilcode.util.BusUtils#register    : 注册
 * @see com.blankj.utilcode.util.BusUtils#unregister  : 注销
 * @see com.blankj.utilcode.util.BusUtils#post        : 发送
 * @see com.blankj.utilcode.util.BusUtils#postSticky  : 发送粘性
 * @see com.blankj.utilcode.util.BusUtils#removeSticky: 移除粘性
 * @see com.blankj.utilcode.util.BusUtils#toString_   : 查看插入的信息
 * <p>
 * *********************CacheDiskStaticUtils  磁盘缓存相关**************************************************************************************
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils  磁盘缓存相关
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#setDefaultCacheDiskUtils: 设置默认磁盘缓存实例
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#put                     : 缓存中写入数据
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#getBytes                : 缓存中读取字节数组
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#getString               : 缓存中读取 String
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#getJSONObject           : 缓存中读取 JSONObject
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#getJSONArray            : 缓存中读取 JSONArray
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#getBitmap               : 缓存中读取 Bitmap
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#getDrawable             : 缓存中读取 Drawable
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#getParcelable           : 缓存中读取 Parcelable
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#getSerializable         : 缓存中读取 Serializable
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#getCacheSize            : 获取缓存大小
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#getCacheCount           : 获取缓存个数
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#remove                  : 根据键值移除缓存
 * @see com.blankj.utilcode.util.CacheDiskStaticUtils#clear                   : 清除所有缓存
 * <p>
 * *********************CacheDiskStaticUtils  磁盘缓存相关*******************************************************************************************
 * @see com.blankj.utilcode.util.CacheDiskUtils 磁盘缓存相关
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance             : 获取缓存实例
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance()#put         : 缓存中写入数据
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance#getBytes       : 缓存中读取字节数组
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance().getString      : 缓存中读取 String
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance().getJSONObject  : 缓存中读取 JSONObject
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance().getJSONArray   : 缓存中读取 JSONArray
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance().getBitmap      : 缓存中读取 Bitmap
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance().getDrawable    : 缓存中读取 Drawable
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance().getParcelable  : 缓存中读取 Parcelable
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance().getSerializable: 缓存中读取 Serializable
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance().getCacheSize   : 获取缓存大小
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance().getCacheCount  : 获取缓存个数
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance().remove         : 根据键值移除缓存
 * @see com.blankj.utilcode.util.CacheDiskUtils#getInstance().clear          : 清除所有缓存
 * <p>
 *  * *********************二级缓存相关************************************************************************************************************
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils * ### 二级缓存相关
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#setDefaultCacheDoubleUtils: 设置默认二级缓存实例
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#put                       : 缓存中写入数据
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#getBytes                  : 缓存中读取字节数组
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#getString                 : 缓存中读取 String
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#getJSONObject             : 缓存中读取 JSONObject
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#getJSONArray              : 缓存中读取 JSONArray
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#getBitmap                 : 缓存中读取 Bitmap
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#getDrawable               : 缓存中读取 Drawable
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#getParcelable             : 缓存中读取 Parcelable
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#getSerializable           : 缓存中读取 Serializable
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#getCacheDiskSize          : 获取磁盘缓存大小
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#getCacheDiskCount         : 获取磁盘缓存个数
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#getCacheMemoryCount       : 获取内存缓存个数
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#remove                    : 根据键值移除缓存
 * @see com.blankj.utilcode.util.CacheDoubleStaticUtils#clear                     : 清除所有缓存
 * @see com.blankj.utilcode.util.CacheDoubleUtils * ### 二级缓存相关
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance                 : 获取缓存实例
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().put                : 缓存中写入数据
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().getBytes           : 缓存中读取字节数组
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().getString          : 缓存中读取 String
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().getJSONObject      : 缓存中读取 JSONObject
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().getJSONArray       : 缓存中读取 JSONArray
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().getBitmap          : 缓存中读取 Bitmap
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().getDrawable        : 缓存中读取 Drawable
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().getParcelable      : 缓存中读取 Parcelable
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().getSerializable    : 缓存中读取 Serializable
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().getCacheDiskSize   : 获取磁盘缓存大小
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().getCacheDiskCount  : 获取磁盘缓存个数
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().getCacheMemoryCount: 获取内存缓存个数
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().remove             : 根据键值移除缓存
 * @see com.blankj.utilcode.util.CacheDoubleUtils#getInstance().clear              : 清除所有缓存
 * <p>
 * *********************内存缓存相关************************************************************************************************************
 * @see com.blankj.utilcode.util.CacheMemoryStaticUtils ### 内存缓存相关
 * @see com.blankj.utilcode.util.CacheMemoryStaticUtils#setDefaultCacheMemoryUtils: 设置默认内存缓存实例
 * @see com.blankj.utilcode.util.CacheMemoryStaticUtils#put                       : 缓存中写入数据
 * @see com.blankj.utilcode.util.CacheMemoryStaticUtils#get                       : 缓存中读取字节数组
 * @see com.blankj.utilcode.util.CacheMemoryStaticUtils#getCacheCount             : 获取缓存个数
 * @see com.blankj.utilcode.util.CacheMemoryStaticUtils#remove                    : 根据键值移除缓存
 * @see com.blankj.utilcode.util.CacheMemoryStaticUtils#clear                     : 清除所有缓存
 * <p>
 *
 * *********************缓存相关************************************************************************************************************
 * @see com.blankj.utilcode.util.CacheMemoryUtils * ### 内存缓存相关
 * @see com.blankj.utilcode.util.CacheMemoryUtils#getInstance           : 获取缓存实例
 * @see com.blankj.utilcode.util.CacheMemoryUtils#getInstance().put          : 缓存中写入数据
 * @see com.blankj.utilcode.util.CacheMemoryUtils#getInstance().get          : 缓存中读取字节数组
 * @see com.blankj.utilcode.util.CacheMemoryUtils#getInstance().getCacheCount: 获取缓存个数
 * @see com.blankj.utilcode.util.CacheMemoryUtils#getInstance().remove       : 根据键值移除缓存
 * @see com.blankj.utilcode.util.CacheMemoryUtils#getInstance().clear        : 清除所有缓存
 * <p>
 *
 *
 * *********************清除相关************************************************************************************************************
 * @see com.blankj.utilcode.util.CleanUtils * ### 清除相关
 * @see com.blankj.utilcode.util.CleanUtils#cleanInternalCache   : 清除内部缓存
 * @see com.blankj.utilcode.util.CleanUtils#cleanInternalFiles   : 清除内部文件
 * @see com.blankj.utilcode.util.CleanUtils#cleanInternalDbs     : 清除内部数据库
 * @see com.blankj.utilcode.util.CleanUtils#cleanInternalDbByName: 根据名称清除数据库
 * @see com.blankj.utilcode.util.CleanUtils#cleanInternalSp      : 清除内部 SP
 * @see com.blankj.utilcode.util.CleanUtils#cleanExternalCache   : 清除外部缓存
 * @see com.blankj.utilcode.util.CleanUtils#cleanCustomDir       : 清除自定义目录下的文件
 * <p>
 *
 *
 * *********************点击相关************************************************************************************************************
 * @see ClickUtils * ### 点击相关
 * @see ClickUtils#applyPressedViewScale               : 应用点击后对视图缩放
 * @see ClickUtils#applyPressedViewAlpha               : 应用点击后对视图改变透明度
 * @see ClickUtils#applyPressedBgAlpha                 : 应用点击后对背景改变透明度
 * @see ClickUtils#applyPressedBgDark                  : 应用点击后对背景加深
 * @see ClickUtils#applySingleDebouncing               : 对单视图应用防抖点击
 * @see ClickUtils#applyGlobalDebouncing               : 对所有设置 GlobalDebouncing 的视图应用防抖点击
 * @see ClickUtils#expandClickArea                     : 扩大点击区域
 * @see ClickUtils#back2HomeFriendly                   : 友好地返回桌面
 * @see ClickUtils.OnDebouncingClickListener          : 防抖点击监听器
 * @see ClickUtils.OnMultiClickListener               : 连续点击监听器
 * <p>
 * *********************剪贴板相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ClipboardUtils * ### 剪贴板相关
 * @see com.blankj.utilcode.util.ClipboardUtils#copyText             : 复制文本到剪贴板
 * @see com.blankj.utilcode.util.ClipboardUtils#getText              : 获取剪贴板的文本
 * @see com.blankj.utilcode.util.ClipboardUtils#addChangedListener   : 增加剪贴板监听器
 * @see com.blankj.utilcode.util.ClipboardUtils#removeChangedListener: 移除剪贴板监听器
 * <p>
 *
 * *********************关闭相关************************************************************************************************************
 * @see com.blankj.utilcode.util.CloseUtils  * ### 关闭相关
 * @see com.blankj.utilcode.util.CloseUtils#closeIO       : 关闭 IO
 * @see com.blankj.utilcode.util.CloseUtils#closeIOQuietly: 安静关闭 IO
 * <p>
 *
 * *********************集合相关************************************************************************************************************
 *
 * @see com.blankj.utilcode.util.CollectionUtils * ### 集合相关
 * @see com.blankj.utilcode.util.CollectionUtils#newUnmodifiableList: 新建只读[非空]链表
 * @see com.blankj.utilcode.util.CollectionUtils#newArrayList       : 新建数组型[非空]链表
 * @see com.blankj.utilcode.util.CollectionUtils#newLinkedList     : 新建指针型[非空]链表
 * @see com.blankj.utilcode.util.CollectionUtils#newHashSet       : 新建哈希[非空]集合
 * @see com.blankj.utilcode.util.CollectionUtils#newTreeSet         : 新建有序[非空]集合
 * @see com.blankj.utilcode.util.CollectionUtils#newSynchronizedCollection   : 新建同步集合
 * @see com.blankj.utilcode.util.CollectionUtils#newUnmodifiableCollection   : 新建只读集合
 * @see com.blankj.utilcode.util.CollectionUtils#union                       : 获取并集
 * @see com.blankj.utilcode.util.CollectionUtils#intersection                : 获取交集
 * @see com.blankj.utilcode.util.CollectionUtils#disjunction                 : 获取并集减交集
 * @see com.blankj.utilcode.util.CollectionUtils#subtract                    : 获取差集
 * @see com.blankj.utilcode.util.CollectionUtils#containsAny                 : 判断是否有交集
 * @see com.blankj.utilcode.util.CollectionUtils#getCardinalityMap           : 获取集合中所有元素的基数
 * @see com.blankj.utilcode.util.CollectionUtils#isSubCollection             : 是否子集
 * @see com.blankj.utilcode.util.CollectionUtils#isProperSubCollection       : 是否真子集
 * @see com.blankj.utilcode.util.CollectionUtils#isEqualCollection           : 判断集合是否相等
 * @see com.blankj.utilcode.util.CollectionUtils#cardinality                 : 获取集合中元素的基数
 * @see com.blankj.utilcode.util.CollectionUtils#find                        : 查找第一个符合条件的元素
 * @see com.blankj.utilcode.util.CollectionUtils#forAllDo                    : 对所有元素做操作
 * @see com.blankj.utilcode.util.CollectionUtils#filter                      : 删除原集合中不符合条件的元素
 * @see com.blankj.utilcode.util.CollectionUtils#select                      : 查找出所有符合条件的元素并返回新集合
 * @see com.blankj.utilcode.util.CollectionUtils#selectRejected              : 查找出所有不符合条件的元素并返回新集合
 * @see com.blankj.utilcode.util.CollectionUtils#transform                   : 对原集合进行转变
 * @see com.blankj.utilcode.util.CollectionUtils#collect                     : 转变为新的集合
 * @see com.blankj.utilcode.util.CollectionUtils#countMatches                : 查找到匹配的元素个数
 * @see com.blankj.utilcode.util.CollectionUtils#exists                      : 判断集合是否存在符合条件的元素
 * @see com.blankj.utilcode.util.CollectionUtils#addIgnoreNull               : 增加元素如果不为空
 * @see com.blankj.utilcode.util.CollectionUtils#addAll                      : 增加多个元素
 * @see com.blankj.utilcode.util.CollectionUtils#get                         : 获取集合元素
 * @see com.blankj.utilcode.util.CollectionUtils#size                        : 获取集合个数
 * @see com.blankj.utilcode.util.CollectionUtils#sizeIsEmpty                 : 判断个数是否为零
 * @see com.blankj.utilcode.util.CollectionUtils#isEmpty                     : 判断是否为空
 * @see com.blankj.utilcode.util.CollectionUtils#isNotEmpty                  : 判断是否非空
 * @see com.blankj.utilcode.util.CollectionUtils#retainAll                   : 保留元素
 * @see com.blankj.utilcode.util.CollectionUtils#removeAll                   : 删除下来
 * @see com.blankj.utilcode.util.CollectionUtils#toString                    : 集合转为字符串
 * <p>
 *
 * *********************颜色相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ColorUtils 颜色相关
 * @see com.blankj.utilcode.util.ColorUtils#getColor         : 获取颜色
 * @see com.blankj.utilcode.util.ColorUtils#setAlphaComponent: 设置颜色透明度值
 * @see com.blankj.utilcode.util.ColorUtils#setRedComponent  : 设置颜色红色值
 * @see com.blankj.utilcode.util.ColorUtils#setGreenComponent: 设置颜色绿色值
 * @see com.blankj.utilcode.util.ColorUtils#setBlueComponent : 设置颜色蓝色值
 * @see com.blankj.utilcode.util.ColorUtils#string2Int       : 颜色串转颜色值
 * @see com.blankj.utilcode.util.ColorUtils#int2RgbString    : 颜色值转 RGB 串
 * @see com.blankj.utilcode.util.ColorUtils#int2ArgbString   : 颜色值转 ARGB 串
 * @see com.blankj.utilcode.util.ColorUtils#getRandomColor   : 获取随机色
 * @see com.blankj.utilcode.util.ColorUtils#isLightColor     : 判断是否亮色
 * <p>
 *
 * *********************转换相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ConvertUtils  * ### 转换相关
 * @see com.blankj.utilcode.util.ConvertUtils#int2HexString, hexString2Int            : int 与 hexString 互转
 * @see com.blankj.utilcode.util.ConvertUtils#bytes2Bits, bits2Bytes                  : bytes 与 bits 互转
 * @see com.blankj.utilcode.util.ConvertUtils#bytes2Chars, chars2Bytes                : bytes 与 chars 互转
 * @see com.blankj.utilcode.util.ConvertUtils#bytes2HexString, hexString2Bytes        : bytes 与 hexString 互转
 * @see com.blankj.utilcode.util.ConvertUtils#bytes2String, string2Bytes              : bytes 与 string 互转
 * @see com.blankj.utilcode.util.ConvertUtils#bytes2JSONObject, jsonObject2Bytes      : bytes 与 JSONObject 互转
 * @see com.blankj.utilcode.util.ConvertUtils#bytes2JSONArray, jsonArray2Bytes        : bytes 与 JSONArray 互转
 * @see com.blankj.utilcode.util.ConvertUtils#bytes2Parcelable, parcelable2Bytes      : bytes 与 Parcelable 互转
 * @see com.blankj.utilcode.util.ConvertUtils#bytes2Object, serializable2Bytes        : bytes 与 Object 互转
 * @see com.blankj.utilcode.util.ConvertUtils#bytes2Bitmap, bitmap2Bytes              : bytes 与 Bitmap 互转
 * @see com.blankj.utilcode.util.ConvertUtils#memorySize2Byte, byte2MemorySize        : 以 unit 为单位的内存大小与字节数互转
 * @see com.blankj.utilcode.util.ConvertUtils#byte2FitMemorySize                      : 字节数转合适内存大小
 * @see com.blankj.utilcode.util.ConvertUtils#timeSpan2Millis, millis2TimeSpan        : 以 unit 为单位的时间长度与毫秒时间戳互转
 * @see com.blankj.utilcode.util.ConvertUtils#millis2FitTimeSpan                      : 毫秒时间戳转合适时间长度
 * @see com.blankj.utilcode.util.ConvertUtils#input2OutputStream, output2InputStream  : inputStream 与 outputStream 互转
 * @see com.blankj.utilcode.util.ConvertUtils#inputStream2Bytes, bytes2InputStream    : inputStream 与 bytes 互转
 * @see com.blankj.utilcode.util.ConvertUtils#outputStream2Bytes, bytes2OutputStream  : outputStream 与 bytes 互转
 * @see com.blankj.utilcode.util.ConvertUtils#inputStream2String, string2InputStream  : inputStream 与 string 按编码互转
 * @see com.blankj.utilcode.util.ConvertUtils#outputStream2String, string2OutputStream: outputStream 与 string 按编码互转
 * @see com.blankj.utilcode.util.ConvertUtils#inputStream2Lines                       : inputStream 转 文本行
 * @see com.blankj.utilcode.util.ConvertUtils#drawable2Bitmap, bitmap2Drawable        : drawable 与 bitmap 互转
 * @see com.blankj.utilcode.util.ConvertUtils#drawable2Bytes, bytes2Drawable          : drawable 与 bytes 互转
 * @see com.blankj.utilcode.util.ConvertUtils#view2Bitmap                             : view 转 Bitmap
 * @see com.blankj.utilcode.util.ConvertUtils#dp2px, px2dp                            : dp 与 px 互转
 * @see com.blankj.utilcode.util.ConvertUtils#sp2px, px2sp                            : sp 与 px 互转
 * <p>
 *
 * *********************崩溃相关************************************************************************************************************
 * @see com.blankj.utilcode.util.CrashUtils * ### 崩溃相关
 * @see com.blankj.utilcode.util.CrashUtils#init                  : 初始化
 * @see com.blankj.utilcode.util.CrashUtils.CrashInfo#addExtraHead: 增加额外头部
 * @see com.blankj.utilcode.util.CrashUtils.CrashInfo#getThrowable: 获取崩溃异常
 * @see com.blankj.utilcode.util.CrashUtils.CrashInfo#toString    : 获取崩溃信息
 * <p>
 *
 * *********************防抖相关************************************************************************************************************
 * @see com.blankj.utilcode.util.DebouncingUtils * ### 防抖相关
 * @see com.blankj.utilcode.util.DebouncingUtils#isValid: 是否有效
 * <p>
 *
 * *********************设备相关************************************************************************************************************
 * @see com.blankj.utilcode.util.DeviceUtils * ### 设备相关
 * @see com.blankj.utilcode.util.DeviceUtils#isDeviceRooted              : 判断设备是否 rooted
 * @see com.blankj.utilcode.util.DeviceUtils#isAdbEnabled                : 判断设备 ADB 是否可用
 * @see com.blankj.utilcode.util.DeviceUtils#getSDKVersionName           : 获取设备系统版本号
 * @see com.blankj.utilcode.util.DeviceUtils#getSDKVersionCode           : 获取设备系统版本码
 * @see com.blankj.utilcode.util.DeviceUtils#getAndroidID                : 获取设备 AndroidID
 * @see com.blankj.utilcode.util.DeviceUtils#getMacAddress               : 获取设备 MAC 地址
 * @see com.blankj.utilcode.util.DeviceUtils#getManufacturer             : 获取设备厂商
 * @see com.blankj.utilcode.util.DeviceUtils#getModel                    : 获取设备型号
 * @see com.blankj.utilcode.util.DeviceUtils#getABIs                     : 获取设备 ABIs
 * @see com.blankj.utilcode.util.DeviceUtils#isTablet                    : 判断是否是平板
 * @see com.blankj.utilcode.util.DeviceUtils#isEmulator                  : 判断是否是模拟器
 * @see com.blankj.utilcode.util.DeviceUtils#isDevelopmentSettingsEnabled: 开发者选项是否打开
 * @see com.blankj.utilcode.util.DeviceUtils#getUniqueDeviceId           : 获取唯一设备 ID
 * @see com.blankj.utilcode.util.DeviceUtils#isSameDevice                : 判断是否同一设备
 * <p>
 *
 *
 * *********************闪光灯相关************************************************************************************************************
 * @see com.blankj.utilcode.util.FlashlightUtils * ### 闪光灯相关
 * @see com.blankj.utilcode.util.FlashlightUtils#isFlashlightEnable : 判断设备是否支持闪光灯
 * @see com.blankj.utilcode.util.FlashlightUtils#isFlashlightOn     : 判断闪光灯是否打开
 * @see com.blankj.utilcode.util.FlashlightUtils#setFlashlightStatus: 设置闪光灯状态
 * @see com.blankj.utilcode.util.FlashlightUtils#destroy            : 销毁
 * <p>
 *
 * *********************编码解码相关************************************************************************************************************
 * @see com.blankj.utilcode.util.EncodeUtils * ### 编码解码相关
 * @see com.blankj.utilcode.util.EncodeUtils#urlEncode          : URL 编码
 * @see com.blankj.utilcode.util.EncodeUtils#urlDecode          : URL 解码
 * @see com.blankj.utilcode.util.EncodeUtils#base64Encode       : Base64 编码
 * @see com.blankj.utilcode.util.EncodeUtils#base64Encode2String: Base64 编码
 * @see com.blankj.utilcode.util.EncodeUtils#base64Decode       : Base64 解码
 * @see com.blankj.utilcode.util.EncodeUtils#htmlEncode         : Html 编码
 * @see com.blankj.utilcode.util.EncodeUtils#htmlDecode         : Html 解码
 * @see com.blankj.utilcode.util.EncodeUtils#binaryEncode       : 二进制编码
 * @see com.blankj.utilcode.util.EncodeUtils#binaryDecode       : 二进制解码
 * <p>
 *
 * *********************加密解密相关************************************************************************************************************
 * @see com.blankj.utilcode.util.EncryptUtils * ### 加密解密相关
 * @see com.blankj.utilcode.util.EncryptUtils#encryptMD2, encryptMD2ToString                        : MD2 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptMD5, encryptMD5ToString                        : MD5 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptMD5File, encryptMD5File2String                 : MD5 加密文件
 * @see com.blankj.utilcode.util.EncryptUtils#encryptSHA1, encryptSHA1ToString                      : SHA1 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptSHA224, encryptSHA224ToString                  : SHA224 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptSHA256, encryptSHA256ToString                  : SHA256 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptSHA384, encryptSHA384ToString                  : SHA384 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptSHA512, encryptSHA512ToString                  : SHA512 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptHmacMD5, encryptHmacMD5ToString                : HmacMD5 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptHmacSHA1, encryptHmacSHA1ToString              : HmacSHA1 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptHmacSHA224, encryptHmacSHA224ToString          : HmacSHA224 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptHmacSHA256, encryptHmacSHA256ToString          : HmacSHA256 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptHmacSHA384, encryptHmacSHA384ToString          : HmacSHA384 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptHmacSHA512, encryptHmacSHA512ToString          : HmacSHA512 加密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptDES, encryptDES2HexString, encryptDES2Base64   : DES 加密
 * @see com.blankj.utilcode.util.EncryptUtils#decryptDES, decryptHexStringDES, decryptBase64DES     : DES 解密
 * @see com.blankj.utilcode.util.EncryptUtils#encrypt3DES, encrypt3DES2HexString, encrypt3DES2Base64: 3DES 加密
 * @see com.blankj.utilcode.util.EncryptUtils#decrypt3DES, decryptHexString3DES, decryptBase64_3DES : 3DES 解密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptAES, encryptAES2HexString, encryptAES2Base64   : AES 加密
 * @see com.blankj.utilcode.util.EncryptUtils#decryptAES, decryptHexStringAES, decryptBase64AES     : AES 解密
 * @see com.blankj.utilcode.util.EncryptUtils#encryptRSA, encryptRSA2HexString, encryptRSA2Base64   : RSA 加密
 * @see com.blankj.utilcode.util.EncryptUtils#decryptRSA, decryptHexStringRSA, decryptBase64RSA     : RSA 解密
 * @see com.blankj.utilcode.util.EncryptUtils#rc4                                                   : rc4 加解密
 * <p>
 *
 * *********************文件相关************************************************************************************************************
 * @see com.blankj.utilcode.util.FileIOUtils
 * @see com.blankj.utilcode.util.FileIOUtils#writeFileFromIS            : 将输入流写入文件
 * @see com.blankj.utilcode.util.FileIOUtils#writeFileFromBytesByStream : 将字节数组写入文件
 * @see com.blankj.utilcode.util.FileIOUtils#writeFileFromBytesByChannel: 将字节数组写入文件
 * @see com.blankj.utilcode.util.FileIOUtils#writeFileFromBytesByMap    : 将字节数组写入文件
 * @see com.blankj.utilcode.util.FileIOUtils#writeFileFromString        : 将字符串写入文件
 * @see com.blankj.utilcode.util.FileIOUtils#readFile2List              : 读取文件到字符串链表中
 * @see com.blankj.utilcode.util.FileIOUtils#readFile2String            : 读取文件到字符串中
 * @see com.blankj.utilcode.util.FileIOUtils#readFile2BytesByStream     : 读取文件到字节数组中
 * @see com.blankj.utilcode.util.FileIOUtils#readFile2BytesByChannel    : 读取文件到字节数组中
 * @see com.blankj.utilcode.util.FileIOUtils#readFile2BytesByMap        : 读取文件到字节数组中
 * @see com.blankj.utilcode.util.FileIOUtils#setBufferSize              : 设置缓冲区尺寸
 * <p>
 *
 * *********************文件相关************************************************************************************************************
 * @see com.blankj.utilcode.util.FileUtils
 * @see com.blankj.utilcode.util.FileUtils#getFileByPath             : 根据文件路径获取文件
 * @see com.blankj.utilcode.util.FileUtils#isFileExists              : 判断文件是否存在
 * @see com.blankj.utilcode.util.FileUtils#rename                    : 重命名文件
 * @see com.blankj.utilcode.util.FileUtils#isDir                     : 判断是否是目录
 * @see com.blankj.utilcode.util.FileUtils#isFile                    : 判断是否是文件
 * @see com.blankj.utilcode.util.FileUtils#createOrExistsDir         : 判断目录是否存在，不存在则判断是否创建成功
 * @see com.blankj.utilcode.util.FileUtils#createOrExistsFile        : 判断文件是否存在，不存在则判断是否创建成功
 * @see com.blankj.utilcode.util.FileUtils#createFileByDeleteOldFile : 判断文件是否存在，存在则在创建之前删除
 * @see com.blankj.utilcode.util.FileUtils#copy                      : 复制文件或目录
 * @see com.blankj.utilcode.util.FileUtils#move                      : 移动文件或目录
 * @see com.blankj.utilcode.util.FileUtils#delete                    : 删除文件或目录
 * @see com.blankj.utilcode.util.FileUtils#deleteAllInDir            : 删除目录下所有内容
 * @see com.blankj.utilcode.util.FileUtils#deleteFilesInDir          : 删除目录下所有文件
 * @see com.blankj.utilcode.util.FileUtils#deleteFilesInDirWithFilter: 删除目录下所有过滤的文件
 * @see com.blankj.utilcode.util.FileUtils#listFilesInDir            : 获取目录下所有文件
 * @see com.blankj.utilcode.util.FileUtils#listFilesInDirWithFilter  : 获取目录下所有过滤的文件
 * @see com.blankj.utilcode.util.FileUtils#getFileLastModified       : 获取文件最后修改的毫秒时间戳
 * @see com.blankj.utilcode.util.FileUtils#getFileCharsetSimple      : 简单获取文件编码格式
 * @see com.blankj.utilcode.util.FileUtils#getFileLines              : 获取文件行数
 * @see com.blankj.utilcode.util.FileUtils#getSize                   : 获取文件或目录大小
 * @see com.blankj.utilcode.util.FileUtils#getLength                 : 获取文件或目录长度
 * @see com.blankj.utilcode.util.FileUtils#getFileMD5                : 获取文件的 MD5 校验码
 * @see com.blankj.utilcode.util.FileUtils#getFileMD5ToString        : 获取文件的 MD5 校验码
 * @see com.blankj.utilcode.util.FileUtils#getDirName                : 根据全路径获取最长目录
 * @see com.blankj.utilcode.util.FileUtils#getFileName               : 根据全路径获取文件名
 * @see com.blankj.utilcode.util.FileUtils#getFileNameNoExtension    : 根据全路径获取文件名不带拓展名
 * @see com.blankj.utilcode.util.FileUtils#getFileExtension          : 根据全路径获取文件拓展名
 * @see com.blankj.utilcode.util.FileUtils#notifySystemToScan        : 通知系统扫描文件
 * @see com.blankj.utilcode.util.FileUtils#getFsTotalSize            : 获取文件系统总大小
 * @see com.blankj.utilcode.util.FileUtils#getFsAvailableSize        : 获取文件系统可用大小
 * <p>
 *
 *
 * *********************Fragment************************************************************************************************************
 * @see com.blankj.utilcode.util.FragmentUtils
 * @see com.blankj.utilcode.util.FragmentUtils#add                   : 增加 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#show                  : 显示 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#hide                  : 隐藏 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#showHide              : 先显示后隐藏 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#replace               : 替换 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#pop                   : 出栈 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#popTo                 : 出栈到指定 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#popAll                : 出栈所有 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#remove                : 移除 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#removeTo              : 移除到指定 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#removeAll             : 移除所有 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#getTop                : 获取顶部 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#getTopInStack         : 获取栈中顶部 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#getTopShow            : 获取顶部可见 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#getTopShowInStack     : 获取栈中顶部可见 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#getFragments          : 获取同级别的 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#getFragmentsInStack   : 获取同级别栈中的 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#getAllFragments(FragmentManager)        : 获取所有 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#getAllFragmentsInStack(FragmentManager) : 获取栈中所有 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#findFragment          : 查找 fragment
 * @see com.blankj.utilcode.util.FragmentUtils#dispatchBackPress     : 处理 fragment 回退键
 * @see com.blankj.utilcode.util.FragmentUtils#setBackgroundColor    : 设置背景色
 * @see com.blankj.utilcode.util.FragmentUtils#setBackgroundResource : 设置背景资源
 * @see com.blankj.utilcode.util.FragmentUtils#setBackground         : 设置背景
 * <p>
 *
 * *********************Gson 相关************************************************************************************************************
 * @see com.blankj.utilcode.util.GsonUtils Gson 相关
 * @see com.blankj.utilcode.util.GsonUtils#setGsonDelegate: 设置默认的 Gson 代理对象
 * @see com.blankj.utilcode.util.GsonUtils#setGson        : 设置 Gson 对象
 * @see com.blankj.utilcode.util.GsonUtils#getGson        : 获取 Gson 对象
 * @see com.blankj.utilcode.util.GsonUtils#toJson         : 对象转 Json 串
 * @see com.blankj.utilcode.util.GsonUtils#fromJson       : Json 串转对象
 * @see com.blankj.utilcode.util.GsonUtils#getListType    : 获取链表类型
 * @see com.blankj.utilcode.util.GsonUtils#getSetType     : 获取集合类型
 * @see com.blankj.utilcode.util.GsonUtils#getMapType     : 获取字典类型
 * @see com.blankj.utilcode.util.GsonUtils#getArrayType   : 获取数组类型
 * @see com.blankj.utilcode.util.GsonUtils#getType        : 获取类型
 * <p>
 *
 * *********************图片相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ImageUtils
 * @see com.blankj.utilcode.util.ImageUtils#bitmap2Bytes, bytes2Bitmap      : bitmap 与 bytes 互转
 * @see com.blankj.utilcode.util.ImageUtils#drawable2Bitmap, bitmap2Drawable: drawable 与 bitmap 互转
 * @see com.blankj.utilcode.util.ImageUtils#drawable2Bytes, bytes2Drawable  : drawable 与 bytes 互转
 * @see com.blankj.utilcode.util.ImageUtils#view2Bitmap                     : view 转 bitmap
 * @see com.blankj.utilcode.util.ImageUtils#getBitmap                       : 获取 bitmap
 * @see com.blankj.utilcode.util.ImageUtils#scale                           : 缩放图片
 * @see com.blankj.utilcode.util.ImageUtils#clip                            : 裁剪图片
 * @see com.blankj.utilcode.util.ImageUtils#skew                            : 倾斜图片
 * @see com.blankj.utilcode.util.ImageUtils#rotate                          : 旋转图片
 * @see com.blankj.utilcode.util.ImageUtils#getRotateDegree                 : 获取图片旋转角度
 * @see com.blankj.utilcode.util.ImageUtils#toRound                         : 转为圆形图片
 * @see com.blankj.utilcode.util.ImageUtils#toRoundCorner                   : 转为圆角图片
 * @see com.blankj.utilcode.util.ImageUtils#addCornerBorder                 : 添加圆角边框
 * @see com.blankj.utilcode.util.ImageUtils#addCircleBorder                 : 添加圆形边框
 * @see com.blankj.utilcode.util.ImageUtils#addReflection                   : 添加倒影
 * @see com.blankj.utilcode.util.ImageUtils#addTextWatermark                : 添加文字水印
 * @see com.blankj.utilcode.util.ImageUtils#addImageWatermark               : 添加图片水印
 * @see com.blankj.utilcode.util.ImageUtils#toAlpha                         : 转为 alpha 位图
 * @see com.blankj.utilcode.util.ImageUtils#toGray                          : 转为灰度图片
 * @see com.blankj.utilcode.util.ImageUtils#fastBlur                        : 快速模糊
 * @see com.blankj.utilcode.util.ImageUtils#renderScriptBlur                : renderScript 模糊图片
 * @see com.blankj.utilcode.util.ImageUtils#stackBlur                       : stack 模糊图片
 * @see com.blankj.utilcode.util.ImageUtils#save                            : 保存图片
 * @see com.blankj.utilcode.util.ImageUtils#save2Album                      : 保存图片到相册
 * @see com.blankj.utilcode.util.ImageUtils#isImage                         : 根据文件名判断文件是否为图片
 * @see com.blankj.utilcode.util.ImageUtils#getImageType(File)                     : 获取图片类型
 * @see com.blankj.utilcode.util.ImageUtils#compressByScale                 : 按缩放压缩
 * @see com.blankj.utilcode.util.ImageUtils#compressByQuality               : 按质量压缩
 * @see com.blankj.utilcode.util.ImageUtils#compressBySampleSize            : 按采样大小压缩
 * @see com.blankj.utilcode.util.ImageUtils#getSize                         : 获取图片尺寸
 * <p>
 *
 *
 * *********************意图相关************************************************************************************************************
 * @see com.blankj.utilcode.util.IntentUtils
 * @see com.blankj.utilcode.util.IntentUtils#isIntentAvailable                : 判断意图是否可用
 * @see com.blankj.utilcode.util.IntentUtils#getInstallAppIntent              : 获取安装 App（支持 6.0）的意图
 * @see com.blankj.utilcode.util.IntentUtils#getUninstallAppIntent            : 获取卸载 App 的意图
 * @see com.blankj.utilcode.util.IntentUtils#getLaunchAppIntent               : 获取打开 App 的意图
 * @see com.blankj.utilcode.util.IntentUtils#getLaunchAppDetailsSettingsIntent: 获取 App 具体设置的意图
 * @see com.blankj.utilcode.util.IntentUtils#getShareTextIntent               : 获取分享文本的意图
 * @see com.blankj.utilcode.util.IntentUtils#getShareImageIntent              : 获取分享图片的意图
 * @see com.blankj.utilcode.util.IntentUtils#getShareTextImageIntent          : 获取分享图文的意图
 * @see com.blankj.utilcode.util.IntentUtils#getComponentIntent               : 获取其他应用组件的意图
 * @see com.blankj.utilcode.util.IntentUtils#getShutdownIntent                : 获取关机的意图
 * @see com.blankj.utilcode.util.IntentUtils#getCaptureIntent                 : 获取拍照的意图
 * <p>
 *
 * *********************键盘相关************************************************************************************************************
 * @see com.blankj.utilcode.util.KeyboardUtils
 * @see com.blankj.utilcode.util.KeyboardUtils#showSoftInput                     : 显示软键盘
 * @see com.blankj.utilcode.util.KeyboardUtils#hideSoftInput                     : 隐藏软键盘
 * @see com.blankj.utilcode.util.KeyboardUtils#toggleSoftInput                   : 切换键盘显示与否状态
 * @see com.blankj.utilcode.util.KeyboardUtils#isSoftInputVisible                : 判断软键盘是否可见
 * @see com.blankj.utilcode.util.KeyboardUtils#registerSoftInputChangedListener  : 注册软键盘改变监听器
 * @see com.blankj.utilcode.util.KeyboardUtils#unregisterSoftInputChangedListener: 注销软键盘改变监听器
 * @see com.blankj.utilcode.util.KeyboardUtils#fixAndroidBug5497                 : 修复安卓 5497 BUG
 * @see com.blankj.utilcode.util.KeyboardUtils#fixSoftInputLeaks                 : 修复软键盘内存泄漏
 * @see com.blankj.utilcode.util.KeyboardUtils#clickBlankArea2HideSoftInput      : 点击屏幕空白区域隐藏软键盘
 * <p>
 *
 *
 * *********************语言相关************************************************************************************************************
 * @see com.blankj.utilcode.util.LanguageUtils
 * @see com.blankj.utilcode.util.LanguageUtils#applySystemLanguage     : 设置系统语言
 * @see com.blankj.utilcode.util.LanguageUtils#applyLanguage(Locale)            : 设置语言
 * @see com.blankj.utilcode.util.LanguageUtils#isAppliedLanguage       : 是否设置了语言
 * @see com.blankj.utilcode.util.LanguageUtils#getAppliedLanguage      : 获取设置的语言
 * @see com.blankj.utilcode.util.LanguageUtils#getContextLanguage      : 获取上下文的语言
 * @see com.blankj.utilcode.util.LanguageUtils#getAppContextLanguage   : 获取应用上下文的语言
 * @see com.blankj.utilcode.util.LanguageUtils#getSystemLanguage       : 获取系统的语言
 * @see com.blankj.utilcode.util.LanguageUtils#updateAppContextLanguage: 更新应用上下文语言
 * @see com.blankj.utilcode.util.LanguageUtils#attachBaseContext       : 如果设置语言无效则在 Activity#attachBaseContext 调用它
 * <p>
 *
 * *********************日志相关************************************************************************************************************
 * @see com.blankj.utilcode.util.LogUtils
 * @see LogUtils#getConfig                        : 获取 log 配置
 * @see LogUtils#getConfig().setLogSwitch              : 设置 log 总开关
 * @see LogUtils#getConfig().setConsoleSwitch          : 设置 log 控制台开关
 * @see LogUtils#getConfig().setGlobalTag              : 设置 log 全局 tag
 * @see LogUtils#getConfig().setLogHeadSwitch          : 设置 log 头部信息开关
 * @see LogUtils#getConfig().setLog2FileSwitch         : 设置 log 文件开关
 * @see LogUtils#getConfig().setDir                    : 设置 log 文件存储目录
 * @see LogUtils#getConfig().setFilePrefix             : 设置 log 文件前缀
 * @see LogUtils#getConfig().setBorderSwitch           : 设置 log 边框开关
 * @see LogUtils#getConfig().setSingleTagSwitch        : 设置 log 单一 tag 开关（为美化 AS 3.1 的 Logcat）
 * @see LogUtils#getConfig().setConsoleFilter          : 设置 log 控制台过滤器
 * @see LogUtils#getConfig().setFileFilter             : 设置 log 文件过滤器
 * @see LogUtils#getConfig().setStackDeep              : 设置 log 栈深度
 * @see LogUtils#getConfig().setStackOffset            : 设置 log 栈偏移
 * @see LogUtils#getConfig().setSaveDays               : 设置 log 可保留天数
 * @see LogUtils#getConfig().addFormatter              : 增加 log 格式化器
 * @see LogUtils#getConfig().setFileWriter             : 设置文件写入器
 * @see LogUtils#getConfig().setOnConsoleOutputListener: 设置控制台输出监听器
 * @see LogUtils#getConfig().setOnFileOutputListener   : 设置文件输出监听器
 * @see LogUtils#getConfig().addFileExtraHead          : 增加 log 文件头部
 * @see LogUtils#log                              : 自定义 tag 的 type 日志
 * @see LogUtils#v                                : tag 为类名的 Verbose 日志
 * @see LogUtils#vTag                             : 自定义 tag 的 Verbose 日志
 * @see LogUtils#d                                : tag 为类名的 Debug 日志
 * @see LogUtils#dTag                             : 自定义 tag 的 Debug 日志
 * @see LogUtils#i                                : tag 为类名的 Info 日志
 * @see LogUtils#iTag                             : 自定义 tag 的 Info 日志
 * @see LogUtils#w                                : tag 为类名的 Warn 日志
 * @see LogUtils#wTag                             : 自定义 tag 的 Warn 日志
 * @see LogUtils#e                                : tag 为类名的 Error 日志
 * @see LogUtils#eTag                             : 自定义 tag 的 Error 日志
 * @see LogUtils#a                                : tag 为类名的 Assert 日志
 * @see LogUtils#aTag                             : 自定义 tag 的 Assert 日志
 * @see LogUtils#file                             : log 到文件
 * @see LogUtils#json                             : log 字符串之 json
 * @see LogUtils#xml                              : log 字符串之 xml
 * @see LogUtils#getCurrentLogFilePath()             : 获取当前日志文件路径
 * @see LogUtils#getLogFiles                      : 获取所有日志
 * <p>
 *
 * *********************Map 相关************************************************************************************************************
 * @see com.blankj.utilcode.util.MapUtils
 * @see com.blankj.utilcode.util.MapUtils#newUnmodifiableMap: 创建 UnmodifiableMap
 * @see com.blankj.utilcode.util.MapUtils#newHashMap        : 创建 HashMap
 * @see com.blankj.utilcode.util.MapUtils#newLinkedHashMap  : 创建 LinkedHashMap
 * @see com.blankj.utilcode.util.MapUtils#newTreeMap        : 创建 TreeMap
 * @see com.blankj.utilcode.util.MapUtils#newHashTable      : 创建 HashTable
 * @see com.blankj.utilcode.util.MapUtils#isEmpty           : 判断 Map 是否为空
 * @see com.blankj.utilcode.util.MapUtils#isNotEmpty        : 判断 Map 是否非空
 * @see com.blankj.utilcode.util.MapUtils#size              : 获取 Map 元素个数
 * @see com.blankj.utilcode.util.MapUtils#forAllDo          : 对所有元素做操作
 * @see com.blankj.utilcode.util.MapUtils#transform         : 对 Map 做转变
 * @see com.blankj.utilcode.util.MapUtils#toString          : Map 转为字符串
 * <p>
 *
 * *********************MetaData 相关************************************************************************************************************
 * @see com.blankj.utilcode.util.MetaDataUtils
 * @see com.blankj.utilcode.util.MetaDataUtils#getMetaDataInApp     : 获取 application 的 meta-data 值
 * @see com.blankj.utilcode.util.MetaDataUtils#getMetaDataInActivity: 获取 activity 的 meta-data 值
 * @see com.blankj.utilcode.util.MetaDataUtils#getMetaDataInService : 获取 service 的 meta-data 值
 * @see com.blankj.utilcode.util.MetaDataUtils#getMetaDataInReceiver: 获取 receiver 的 meta-data 值
 * <p>
 *
 * *********************网络相关************************************************************************************************************
 * @see com.blankj.utilcode.util.NetworkUtils
 * @see com.blankj.utilcode.util.NetworkUtils#openWirelessSettings                    : 打开网络设置界面
 * @see com.blankj.utilcode.util.NetworkUtils#isConnected                             : 判断网络是否连接
 * @see com.blankj.utilcode.util.NetworkUtils#isAvailable                     : 判断网络是否可用
 * @see com.blankj.utilcode.util.NetworkUtils#isAvailableByPing             : 用 ping 判断网络是否可用
 * @see com.blankj.utilcode.util.NetworkUtils#isAvailableByDns                : 用 DNS 判断网络是否可用
 * @see com.blankj.utilcode.util.NetworkUtils#getMobileDataEnabled                    : 判断移动数据是否打开
 * @see com.blankj.utilcode.util.NetworkUtils#isMobileData                            : 判断网络是否是移动数据
 * @see com.blankj.utilcode.util.NetworkUtils#is4G                                    : 判断网络是否是 4G
 * @see com.blankj.utilcode.util.NetworkUtils#getWifiEnabled                          : 判断 wifi 是否打开
 * @see com.blankj.utilcode.util.NetworkUtils#setWifiEnabled                          : 打开或关闭 wifi
 * @see com.blankj.utilcode.util.NetworkUtils#isWifiConnected                         : 判断 wifi 是否连接状态
 * @see com.blankj.utilcode.util.NetworkUtils#isWifiAvailable               : 判断 wifi 数据是否可用
 * @see com.blankj.utilcode.util.NetworkUtils#getNetworkOperatorName                  : 获取移动网络运营商名称
 * @see com.blankj.utilcode.util.NetworkUtils#getNetworkType                          : 获取当前网络类型
 * @see com.blankj.utilcode.util.NetworkUtils#getIPAddress                   : 获取 IP 地址
 * @see com.blankj.utilcode.util.NetworkUtils#getDomainAddress               : 获取域名 IP 地址
 * @see com.blankj.utilcode.util.NetworkUtils#getIpAddressByWifi                      : 根据 WiFi 获取网络 IP 地址
 * @see com.blankj.utilcode.util.NetworkUtils#getGatewayByWifi                        : 根据 WiFi 获取网关 IP 地址
 * @see com.blankj.utilcode.util.NetworkUtils#getNetMaskByWifi                        : 根据 WiFi 获取子网掩码 IP 地址
 * @see com.blankj.utilcode.util.NetworkUtils#getServerAddressByWifi                  : 根据 WiFi 获取服务端 IP 地址
 * @see com.blankj.utilcode.util.NetworkUtils#registerNetworkStatusChangedListener    : 注册网络状态改变监听器
 * @see com.blankj.utilcode.util.NetworkUtils#isRegisteredNetworkStatusChangedListener: 判断是否注册网络状态改变监听器
 * @see com.blankj.utilcode.util.NetworkUtils#unregisterNetworkStatusChangedListener  : 注销网络状态改变监听器
 * @see com.blankj.utilcode.util.NetworkUtils#getWifiScanResult                       : 获取 WIFI 列表
 * @see com.blankj.utilcode.util.NetworkUtils#addOnWifiChangedConsumer                : 增加 WIFI 改变监听
 * @see com.blankj.utilcode.util.NetworkUtils#removeOnWifiChangedConsumer             : 移除 WIFI 改变监听
 * <p>
 *
 *
 * *********************通知相关************************************************************************************************************
 * @see com.blankj.utilcode.util.NotificationUtils
 * @see com.blankj.utilcode.util.NotificationUtils#areNotificationsEnabled     : 判断通知是否可用
 * @see com.blankj.utilcode.util.NotificationUtils#notify                      : 发送通知
 * @see com.blankj.utilcode.util.NotificationUtils#cancel                      : 取消通知
 * @see com.blankj.utilcode.util.NotificationUtils#cancelAll                   : 取消所有通知
 * @see com.blankj.utilcode.util.NotificationUtils#setNotificationBarVisibility: 设置通知栏是否可见
 * <p>
 *
 *
 * *********************数字相关************************************************************************************************************
 * @see com.blankj.utilcode.util.NumberUtils
 * @see com.blankj.utilcode.util.NumberUtils#format      : 格式化
 * @see com.blankj.utilcode.util.NumberUtils#float2Double: 浮点转双精度
 * <p>
 *
 *
 *
 *  * *********************对象相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ObjectUtils
 * @see com.blankj.utilcode.util.ObjectUtils#isEmpty          : 判断对象是否为空
 * @see com.blankj.utilcode.util.ObjectUtils#isNotEmpty       : 判断对象是否非空
 * @see com.blankj.utilcode.util.ObjectUtils#equals           : 判断对象是否相等
 * @see com.blankj.utilcode.util.ObjectUtils#compare          : 比较对象大小
 * @see com.blankj.utilcode.util.ObjectUtils#requireNonNull(Object) : 要求对象非空
 * @see com.blankj.utilcode.util.ObjectUtils#getOrDefault     : 获取非空或默认对象
 * @see com.blankj.utilcode.util.ObjectUtils#toString         : 转字符串
 * @see ObjectUtils#hashCode()       : 获取对象哈希值
 * <p>
 *
 *
 * *********************路径相关************************************************************************************************************
 * @see com.blankj.utilcode.util.PathUtils
 * @see com.blankj.utilcode.util.PathUtils#join                           : 连接路径
 * @see com.blankj.utilcode.util.PathUtils#getRootPath                    : 获取根路径
 * @see com.blankj.utilcode.util.PathUtils#getDataPath                    : 获取数据路径
 * @see com.blankj.utilcode.util.PathUtils#getDownloadCachePath           : 获取下载缓存路径
 * @see com.blankj.utilcode.util.PathUtils#getInternalAppDataPath         : 获取内存应用数据路径
 * @see com.blankj.utilcode.util.PathUtils#getInternalAppCodeCacheDir     : 获取内存应用代码缓存路径
 * @see com.blankj.utilcode.util.PathUtils#getInternalAppCachePath        : 获取内存应用缓存路径
 * @see com.blankj.utilcode.util.PathUtils#getInternalAppDbsPath          : 获取内存应用数据库路径
 * @see com.blankj.utilcode.util.PathUtils#getInternalAppDbPath           : 获取内存应用数据库路径
 * @see com.blankj.utilcode.util.PathUtils#getInternalAppFilesPath        : 获取内存应用文件路径
 * @see com.blankj.utilcode.util.PathUtils#getInternalAppSpPath           : 获取内存应用 SP 路径
 * @see com.blankj.utilcode.util.PathUtils#getInternalAppNoBackupFilesPath: 获取内存应用未备份文件路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalStoragePath         : 获取外存路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalMusicPath           : 获取外存音乐路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalPodcastsPath        : 获取外存播客路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalRingtonesPath       : 获取外存铃声路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAlarmsPath          : 获取外存闹铃路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalNotificationsPath   : 获取外存通知路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalPicturesPath        : 获取外存图片路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalMoviesPath          : 获取外存影片路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalDownloadsPath       : 获取外存下载路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalDcimPath            : 获取外存数码相机图片路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalDocumentsPath       : 获取外存文档路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppDataPath         : 获取外存应用数据路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppCachePath        : 获取外存应用缓存路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppFilesPath        : 获取外存应用文件路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppMusicPath        : 获取外存应用音乐路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppPodcastsPath     : 获取外存应用播客路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppRingtonesPath    : 获取外存应用铃声路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppAlarmsPath       : 获取外存应用闹铃路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppNotificationsPath: 获取外存应用通知路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppPicturesPath     : 获取外存应用图片路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppMoviesPath       : 获取外存应用影片路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppDownloadPath     : 获取外存应用下载路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppDcimPath         : 获取外存应用数码相机图片路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppDocumentsPath    : 获取外存应用文档路径
 * @see com.blankj.utilcode.util.PathUtils#getExternalAppObbPath          : 获取外存应用 OBB 路径
 * @see com.blankj.utilcode.util.PathUtils#getRootPathExternalFirst       : 优先获取外部根路径
 * @see com.blankj.utilcode.util.PathUtils#getAppDataPathExternalFirst    : 优先获取外部数据路径
 * @see com.blankj.utilcode.util.PathUtils#getFilesPathExternalFirst      : 优先获取外部文件路径
 * @see com.blankj.utilcode.util.PathUtils#getCachePathExternalFirst      : 优先获取外部缓存路径
 * <p>
 *
 *
 *
 * *********************手机相关************************************************************************************************************
 * @see com.blankj.utilcode.util.PhoneUtils
 * @see com.blankj.utilcode.util.PhoneUtils#isPhone            : 判断设备是否是手机
 * @see com.blankj.utilcode.util.PhoneUtils#getDeviceId        : 获取设备码
 * @see com.blankj.utilcode.util.PhoneUtils#getSerial          : 获取序列号
 * @see com.blankj.utilcode.util.PhoneUtils#getIMEI            : 获取 IMEI 码
 * @see com.blankj.utilcode.util.PhoneUtils#getMEID            : 获取 MEID 码
 * @see com.blankj.utilcode.util.PhoneUtils#getIMSI            : 获取 IMSI 码
 * @see com.blankj.utilcode.util.PhoneUtils#getPhoneType       : 获取移动终端类型
 * @see com.blankj.utilcode.util.PhoneUtils#isSimCardReady     : 判断 sim 卡是否准备好
 * @see com.blankj.utilcode.util.PhoneUtils#getSimOperatorName : 获取 Sim 卡运营商名称
 * @see com.blankj.utilcode.util.PhoneUtils#getSimOperatorByMnc: 获取 Sim 卡运营商名称
 * @see com.blankj.utilcode.util.PhoneUtils#dial               : 跳至拨号界面
 * @see com.blankj.utilcode.util.PhoneUtils#call               : 拨打 phoneNumber
 * @see com.blankj.utilcode.util.PhoneUtils#sendSms            : 跳至发送短信界面
 * <p>
 *
 * *********************进程相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ProcessUtils
 * @see com.blankj.utilcode.util.ProcessUtils#getForegroundProcessName  : 获取前台线程包名
 * @see com.blankj.utilcode.util.ProcessUtils#killAllBackgroundProcesses: 杀死所有的后台服务进程
 * @see com.blankj.utilcode.util.ProcessUtils#killBackgroundProcesses   : 杀死后台服务进程
 * @see com.blankj.utilcode.util.ProcessUtils#isMainProcess             : 判断是否运行在主进程
 * @see com.blankj.utilcode.util.ProcessUtils#getCurrentProcessName     : 获取当前进程名称
 * <p>
 *
 *
 *  * *********************反射相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ReflectUtils
 * @see com.blankj.utilcode.util.ReflectUtils#reflect    : 设置要反射的类
 * @see ReflectUtils#newInstance() : 实例化反射对象
 * @see com.blankj.utilcode.util.ReflectUtils#field      : 设置反射的字段
 * @see com.blankj.utilcode.util.ReflectUtils#method(String)      : 设置反射的方法
 * @see com.blankj.utilcode.util.ReflectUtils#get        : 获取反射想要获取的
 * <p>
 *
 *
 *  * *********************正则相关************************************************************************************************************
 * @see com.blankj.utilcode.util.RegexUtils
 * @see com.blankj.utilcode.util.RegexUtils#isMobileSimple                           : 简单验证手机号
 * @see com.blankj.utilcode.util.RegexUtils#isMobileExact                            : 精确验证手机号
 * @see com.blankj.utilcode.util.RegexUtils#isTel                                    : 验证电话号码
 * @see com.blankj.utilcode.util.RegexUtils#isIDCard15                               : 验证身份证号码 15 位
 * @see com.blankj.utilcode.util.RegexUtils#isIDCard18                               : 简单验证身份证号码 18 位
 * @see com.blankj.utilcode.util.RegexUtils#isIDCard18Exact                          : 精确验证身份证号码 18 位
 * @see com.blankj.utilcode.util.RegexUtils#isEmail                                  : 验证邮箱
 * @see com.blankj.utilcode.util.RegexUtils#isURL                                    : 验证 URL
 * @see com.blankj.utilcode.util.RegexUtils#isZh                                     : 验证汉字
 * @see com.blankj.utilcode.util.RegexUtils#isUsername                               : 验证用户名
 * @see com.blankj.utilcode.util.RegexUtils#isDate                                   : 验证 yyyy-MM-dd 格式的日期校验，已考虑平闰年
 * @see com.blankj.utilcode.util.RegexUtils#isIP                                     : 验证 IP 地址
 * @see com.blankj.utilcode.util.RegexUtils#isMatch                                  : 判断是否匹配正则
 * @see com.blankj.utilcode.util.RegexUtils#getMatches                               : 获取正则匹配的部分
 * @see com.blankj.utilcode.util.RegexUtils#getSplits                                : 获取正则匹配分组
 * @see com.blankj.utilcode.util.RegexUtils#getReplaceFirst                          : 替换正则匹配的第一部分
 * @see com.blankj.utilcode.util.RegexUtils#getReplaceAll                            : 替换所有正则匹配的部分
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_DOUBLE_BYTE_CHAR    : 双字节
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_BLANK_LINE          : 空行
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_QQ_NUM              : QQ 号
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_CHINA_POSTAL_CODE   : 邮编
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_INTEGER             : 整数
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_POSITIVE_INTEGER    : 正整数
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_NEGATIVE_INTEGER    : 负整数
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_NOT_NEGATIVE_INTEGER: 非负整数
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_NOT_POSITIVE_INTEGER: 非正整数
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_FLOAT               : 浮点数
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_POSITIVE_FLOAT      : 正浮点数
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_NEGATIVE_FLOAT      : 负浮点数
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_NOT_NEGATIVE_FLOAT  : 非负浮点数
 * com.blankj.utilcode.util.RegexUtils#RegexConstants.REGEX_NOT_POSITIVE_FLOAT  : 非正浮点数
 * <p>
 *
 *
 * *********************资源相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ResourceUtils
 * @see com.blankj.utilcode.util.ResourceUtils#getDrawable        : 获取 Drawable
 * @see com.blankj.utilcode.util.ResourceUtils#getIdByName        : 根据名字获取 ID
 * @see com.blankj.utilcode.util.ResourceUtils#getStringIdByName  : 根据名字获取 string ID
 * @see com.blankj.utilcode.util.ResourceUtils#getColorIdByName   : 根据名字获取 color ID
 * @see com.blankj.utilcode.util.ResourceUtils#getDimenIdByName   : 根据名字获取 dimen ID
 * @see com.blankj.utilcode.util.ResourceUtils#getDrawableIdByName: 根据名字获取 dimen ID
 * @see com.blankj.utilcode.util.ResourceUtils#getMipmapIdByName  : 根据名字获取 mipmap-xhdpi ID
 * @see com.blankj.utilcode.util.ResourceUtils#getLayoutIdByName  : 根据名字获取 layout ID
 * @see com.blankj.utilcode.util.ResourceUtils#getStyleIdByName   : 根据名字获取 style ID
 * @see com.blankj.utilcode.util.ResourceUtils#getAnimIdByName    : 根据名字获取 anim ID
 * @see com.blankj.utilcode.util.ResourceUtils#getMenuIdByName    : 根据名字获取 menu ID
 * @see com.blankj.utilcode.util.ResourceUtils#copyFileFromAssets : 从 assets 中拷贝文件
 * @see com.blankj.utilcode.util.ResourceUtils#readAssets2String  : 从 assets 中读取字符串
 * @see com.blankj.utilcode.util.ResourceUtils#readAssets2List    : 从 assets 中按行读取字符串
 * @see com.blankj.utilcode.util.ResourceUtils#copyFileFromRaw    : 从 raw 中拷贝文件
 * @see com.blankj.utilcode.util.ResourceUtils#readRaw2String     : 从 raw 中读取字符串
 * @see com.blankj.utilcode.util.ResourceUtils#readRaw2List       : 从 raw 中按行读取字符串
 * <p>
 *
 *
 *
 *  * *********************Rom 相关************************************************************************************************************
 * @see com.blankj.utilcode.util.RomUtils
 * @see com.blankj.utilcode.util.RomUtils#isHuawei   : 是否华为
 * @see com.blankj.utilcode.util.RomUtils#isVivo     : 是否 VIVO
 * @see com.blankj.utilcode.util.RomUtils#isXiaomi   : 是否小米
 * @see com.blankj.utilcode.util.RomUtils#isOppo     : 是否 OPPO
 * @see com.blankj.utilcode.util.RomUtils#isLeeco    : 是否乐视
 * @see com.blankj.utilcode.util.RomUtils#is360      : 是否 360
 * @see com.blankj.utilcode.util.RomUtils#isZte      : 是否中兴
 * @see com.blankj.utilcode.util.RomUtils#isOneplus  : 是否一加
 * @see com.blankj.utilcode.util.RomUtils#isNubia    : 是否努比亚
 * @see com.blankj.utilcode.util.RomUtils#isCoolpad  : 是否酷派
 * @see com.blankj.utilcode.util.RomUtils#isLg       : 是否 LG
 * @see com.blankj.utilcode.util.RomUtils#isGoogle   : 是否谷歌
 * @see com.blankj.utilcode.util.RomUtils#isSamsung  : 是否三星
 * @see com.blankj.utilcode.util.RomUtils#isMeizu    : 是否魅族
 * @see com.blankj.utilcode.util.RomUtils#isLenovo   : 是否联想
 * @see com.blankj.utilcode.util.RomUtils#isSmartisan: 是否锤子
 * @see com.blankj.utilcode.util.RomUtils#isHtc      : 是否 HTC
 * @see com.blankj.utilcode.util.RomUtils#isSony     : 是否索尼
 * @see com.blankj.utilcode.util.RomUtils#isGionee   : 是否金立
 * @see com.blankj.utilcode.util.RomUtils#isMotorola : 是否摩托罗拉
 * @see com.blankj.utilcode.util.RomUtils#getRomInfo : 获取 ROM 信息
 * <p>
 *
 * *********************屏幕相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ScreenUtils
 * @see com.blankj.utilcode.util.ScreenUtils#getScreenWidth     : 获取屏幕的宽度（单位：px）
 * @see com.blankj.utilcode.util.ScreenUtils#getScreenHeight    : 获取屏幕的高度（单位：px）
 * @see com.blankj.utilcode.util.ScreenUtils#getAppScreenWidth  : 获取应用屏幕的宽度（单位：px）
 * @see com.blankj.utilcode.util.ScreenUtils#getAppScreenHeight : 获取应用屏幕的高度（单位：px）
 * @see com.blankj.utilcode.util.ScreenUtils#getScreenDensity   : 获取屏幕密度
 * @see com.blankj.utilcode.util.ScreenUtils#getScreenDensityDpi: 获取屏幕密度 DPI
 * @see com.blankj.utilcode.util.ScreenUtils#setFullScreen      : 设置屏幕为全屏
 * @see com.blankj.utilcode.util.ScreenUtils#setNonFullScreen   : 设置屏幕为非全屏
 * @see com.blankj.utilcode.util.ScreenUtils#toggleFullScreen   : 切换屏幕为全屏与否状态
 * @see com.blankj.utilcode.util.ScreenUtils#isFullScreen       : 判断屏幕是否为全屏
 * @see com.blankj.utilcode.util.ScreenUtils#setLandscape       : 设置屏幕为横屏
 * @see com.blankj.utilcode.util.ScreenUtils#setPortrait        : 设置屏幕为竖屏
 * @see com.blankj.utilcode.util.ScreenUtils#isLandscape        : 判断是否横屏
 * @see com.blankj.utilcode.util.ScreenUtils#isPortrait         : 判断是否竖屏
 * @see com.blankj.utilcode.util.ScreenUtils#getScreenRotation  : 获取屏幕旋转角度
 * @see com.blankj.utilcode.util.ScreenUtils#screenShot         : 截屏
 * @see com.blankj.utilcode.util.ScreenUtils#isScreenLock       : 判断是否锁屏
 * @see com.blankj.utilcode.util.ScreenUtils#setSleepDuration   : 设置进入休眠时长
 * @see com.blankj.utilcode.util.ScreenUtils#getSleepDuration   : 获取进入休眠时长
 * <p>
 *
 *
 * *********************SD 卡相关************************************************************************************************************
 * @see com.blankj.utilcode.util.SDCardUtils
 * @see com.blankj.utilcode.util.SDCardUtils#isSDCardEnableByEnvironment: 根据 Environment 判断 SD 卡是否可用
 * @see com.blankj.utilcode.util.SDCardUtils#getSDCardPathByEnvironment : 根据 Environment 获取 SD 卡路径
 * @see com.blankj.utilcode.util.SDCardUtils#getSDCardInfo              : 获取 SD 卡信息
 * @see com.blankj.utilcode.util.SDCardUtils#getMountedSDCardPath       : 获取已挂载的 SD 卡路径
 * @see com.blankj.utilcode.util.SDCardUtils#getExternalTotalSize       : 获取外置 SD 卡总大小
 * @see com.blankj.utilcode.util.SDCardUtils#getExternalAvailableSize   : 获取外置 SD 卡可用大小
 * @see com.blankj.utilcode.util.SDCardUtils#getInternalTotalSize       : 获取内置 SD 卡总大小
 * @see com.blankj.utilcode.util.SDCardUtils#getInternalAvailableSize   : 获取内置 SD 卡可用大小
 * <p>
 *
 *
 *  * *********************服务相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ServiceUtils
 * @see com.blankj.utilcode.util.ServiceUtils#getAllRunningServices: 获取所有运行的服务
 * @see com.blankj.utilcode.util.ServiceUtils#startService         : 启动服务
 * @see com.blankj.utilcode.util.ServiceUtils#stopService          : 停止服务
 * @see com.blankj.utilcode.util.ServiceUtils#bindService          : 绑定服务
 * @see com.blankj.utilcode.util.ServiceUtils#unbindService        : 解绑服务
 * @see com.blankj.utilcode.util.ServiceUtils#isServiceRunning     : 判断服务是否运行
 * <p>
 *
 *
 * *********************阴影相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ShadowUtils
 * @see com.blankj.utilcode.util.ShadowUtils#apply: 应用阴影
 * <p>
 *
 *
 * *********************Shell 相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ShellUtils
 * @see com.blankj.utilcode.util.ShellUtils#execCmd: 执行命令
 * <p>
 *
 *
 * *********************尺寸相关************************************************************************************************************
 * @see com.blankj.utilcode.util.SizeUtils
 * @see com.blankj.utilcode.util.SizeUtils#dp2px, px2dp     : dp 与 px 转换
 * @see com.blankj.utilcode.util.SizeUtils#sp2px, px2sp     : sp 与 px 转换
 * @see com.blankj.utilcode.util.SizeUtils#applyDimension   : 各种单位转换
 * @see com.blankj.utilcode.util.SizeUtils#forceGetViewSize : 在 onCreate 中获取视图的尺寸
 * @see com.blankj.utilcode.util.SizeUtils#measureView      : 测量视图尺寸
 * @see com.blankj.utilcode.util.SizeUtils#getMeasuredWidth : 获取测量视图宽度
 * @see com.blankj.utilcode.util.SizeUtils#getMeasuredHeight: 获取测量视图高度
 * <p>
 *
 * *********************Snackbar 相关 ************************************************************************************************************
 * @see com.blankj.utilcode.util.SnackbarUtils
 * @see com.blankj.utilcode.util.SnackbarUtils#with           : 设置 snackbar 依赖 view
 * @see com.blankj.utilcode.util.SnackbarUtils#setMessage     : 设置消息
 * @see com.blankj.utilcode.util.SnackbarUtils#setMessageColor: 设置消息颜色
 * @see com.blankj.utilcode.util.SnackbarUtils#setBgColor     : 设置背景色
 * @see com.blankj.utilcode.util.SnackbarUtils#setBgResource  : 设置背景资源
 * @see com.blankj.utilcode.util.SnackbarUtils#setDuration    : 设置显示时长
 * @see com.blankj.utilcode.util.SnackbarUtils#setAction      : 设置行为
 * @see com.blankj.utilcode.util.SnackbarUtils#setBottomMargin: 设置底边距
 * @see com.blankj.utilcode.util.SnackbarUtils#show           : 显示 snackbar
 * @see com.blankj.utilcode.util.SnackbarUtils#showSuccess    : 显示预设成功的 snackbar
 * @see com.blankj.utilcode.util.SnackbarUtils#showWarning    : 显示预设警告的 snackbar
 * @see com.blankj.utilcode.util.SnackbarUtils#showError      : 显示预设错误的 snackbar
 * @see com.blankj.utilcode.util.SnackbarUtils#dismiss        : 消失 snackbar
 * @see com.blankj.utilcode.util.SnackbarUtils#getView        : 获取 snackbar 视图
 * @see com.blankj.utilcode.util.SnackbarUtils#addView        : 添加 snackbar 视图
 * <p>
 *
 *
 *
 * *********************SpannableString 相关************************************************************************************************************
 * @see com.blankj.utilcode.util.SpanUtils
 * @see com.blankj.utilcode.util.SpanUtils#with              : 设置控件
 * @see com.blankj.utilcode.util.SpanUtils#setFlag           : 设置标识
 * @see com.blankj.utilcode.util.SpanUtils#setForegroundColor: 设置前景色
 * @see com.blankj.utilcode.util.SpanUtils#setBackgroundColor: 设置背景色
 * @see com.blankj.utilcode.util.SpanUtils#setLineHeight     : 设置行高
 * @see com.blankj.utilcode.util.SpanUtils#setQuoteColor     : 设置引用线的颜色
 * @see com.blankj.utilcode.util.SpanUtils#setLeadingMargin  : 设置缩进
 * @see com.blankj.utilcode.util.SpanUtils#setBullet         : 设置列表标记
 * @see com.blankj.utilcode.util.SpanUtils#setFontSize       : 设置字体尺寸
 * @see com.blankj.utilcode.util.SpanUtils#setFontProportion : 设置字体比例
 * @see com.blankj.utilcode.util.SpanUtils#setFontXProportion: 设置字体横向比例
 * @see com.blankj.utilcode.util.SpanUtils#setStrikethrough  : 设置删除线
 * @see com.blankj.utilcode.util.SpanUtils#setUnderline      : 设置下划线
 * @see com.blankj.utilcode.util.SpanUtils#setSuperscript    : 设置上标
 * @see com.blankj.utilcode.util.SpanUtils#setSubscript      : 设置下标
 * @see com.blankj.utilcode.util.SpanUtils#setBold           : 设置粗体
 * @see com.blankj.utilcode.util.SpanUtils#setItalic         : 设置斜体
 * @see com.blankj.utilcode.util.SpanUtils#setBoldItalic     : 设置粗斜体
 * @see com.blankj.utilcode.util.SpanUtils#setFontFamily     : 设置字体系列
 * @see com.blankj.utilcode.util.SpanUtils#setTypeface       : 设置字体
 * @see com.blankj.utilcode.util.SpanUtils#setClickSpan      : 设置点击事件
 * @see com.blankj.utilcode.util.SpanUtils#setUrl            : 设置超链接
 * @see com.blankj.utilcode.util.SpanUtils#setBlur           : 设置模糊
 * @see com.blankj.utilcode.util.SpanUtils#setShader         : 设置着色器
 * @see com.blankj.utilcode.util.SpanUtils#setShadow         : 设置阴影
 * @see com.blankj.utilcode.util.SpanUtils#setSpans          : 设置样式
 * @see com.blankj.utilcode.util.SpanUtils#append            : 追加样式字符串
 * @see com.blankj.utilcode.util.SpanUtils#appendLine        : 追加一行样式字符串
 * @see com.blankj.utilcode.util.SpanUtils#appendImage       : 追加图片
 * @see com.blankj.utilcode.util.SpanUtils#appendSpace       : 追加空白
 * @see com.blankj.utilcode.util.SpanUtils#create            : 创建样式字符串
 * <p>
 *
 *
 * *********************SP 相关 ************************************************************************************************************
 * @see com.blankj.utilcode.util.SPStaticUtils
 * @see com.blankj.utilcode.util.SPStaticUtils#setDefaultSPUtils: 设置默认 SP 实例
 * @see com.blankj.utilcode.util.SPStaticUtils#put              : SP 中写入数据
 * @see com.blankj.utilcode.util.SPStaticUtils#getString        : SP 中读取 String
 * @see com.blankj.utilcode.util.SPStaticUtils#getInt           : SP 中读取 int
 * @see com.blankj.utilcode.util.SPStaticUtils#getLong          : SP 中读取 long
 * @see com.blankj.utilcode.util.SPStaticUtils#getFloat         : SP 中读取 float
 * @see com.blankj.utilcode.util.SPStaticUtils#getBoolean       : SP 中读取 boolean
 * @see com.blankj.utilcode.util.SPStaticUtils#getAll           : SP 中获取所有键值对
 * @see com.blankj.utilcode.util.SPStaticUtils#contains         : SP 中是否存在该 key
 * @see com.blankj.utilcode.util.SPStaticUtils#remove           : SP 中移除该 key
 * @see com.blankj.utilcode.util.SPStaticUtils#clear            : SP 中清除所有数据
 * <p>
 *
 *
 *
 * *********************SP 相关************************************************************************************************************
 * @see com.blankj.utilcode.util.SPUtils
 * @see com.blankj.utilcode.util.SPUtils#getInstance        : 获取 SP 实例
 * @see SPUtils#getInstance().put       : SP 中写入数据
 * @see SPUtils#getInstance().getString : SP 中读取 String
 * @see SPUtils#getInstance().getInt    : SP 中读取 int
 * @see SPUtils#getInstance().getLong   : SP 中读取 long
 * @see SPUtils#getInstance().getFloat  : SP 中读取 float
 * @see SPUtils#getInstance().getBoolean: SP 中读取 boolean
 * @see SPUtils#getInstance().getAll    : SP 中获取所有键值对
 * @see SPUtils#getInstance().contains  : SP 中是否存在该 key
 * @see SPUtils#getInstance().remove    : SP 中移除该 key
 * @see SPUtils#getInstance().clear     : SP 中清除所有数据
 * <p>
 *
 *
 * *********************字符串相关************************************************************************************************************
 * @see com.blankj.utilcode.util.StringUtils
 * @see com.blankj.utilcode.util.StringUtils#isEmpty         : 判断字符串是否为 null 或长度为 0
 * @see com.blankj.utilcode.util.StringUtils#isTrimEmpty     : 判断字符串是否为 null 或全为空格
 * @see com.blankj.utilcode.util.StringUtils#isSpace         : 判断字符串是否为 null 或全为空白字符
 * @see com.blankj.utilcode.util.StringUtils#equals          : 判断两字符串是否相等
 * @see com.blankj.utilcode.util.StringUtils#equalsIgnoreCase: 判断两字符串忽略大小写是否相等
 * @see com.blankj.utilcode.util.StringUtils#null2Length0    : null 转为长度为 0 的字符串
 * @see com.blankj.utilcode.util.StringUtils#length          : 返回字符串长度
 * @see com.blankj.utilcode.util.StringUtils#upperFirstLetter: 首字母大写
 * @see com.blankj.utilcode.util.StringUtils#lowerFirstLetter: 首字母小写
 * @see com.blankj.utilcode.util.StringUtils#reverse         : 反转字符串
 * @see com.blankj.utilcode.util.StringUtils#toDBC           : 转化为半角字符
 * @see com.blankj.utilcode.util.StringUtils#toSBC           : 转化为全角字符
 * @see com.blankj.utilcode.util.StringUtils#getString       : 获取字符资源
 * @see com.blankj.utilcode.util.StringUtils#getStringArray  : 获取字符数组资源
 * @see com.blankj.utilcode.util.StringUtils#format          : 格式化字符串
 * <p>
 *
 *
 * *********************线程相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ThreadUtils
 * @see com.blankj.utilcode.util.ThreadUtils#isMainThread            : 判断当前是否主线程
 * @see com.blankj.utilcode.util.ThreadUtils#getMainHandler          : 获取主线程 Handler
 * @see com.blankj.utilcode.util.ThreadUtils#runOnUiThread           : 运行在主线程
 * @see com.blankj.utilcode.util.ThreadUtils#runOnUiThreadDelayed    : 延时运行在主线程
 * @see com.blankj.utilcode.util.ThreadUtils#getFixedPool            : 获取固定线程池
 * @see com.blankj.utilcode.util.ThreadUtils#getSinglePool           : 获取单线程池
 * @see com.blankj.utilcode.util.ThreadUtils#getCachedPool           : 获取缓冲线程池
 * @see com.blankj.utilcode.util.ThreadUtils#getIoPool               : 获取 IO 线程池
 * @see com.blankj.utilcode.util.ThreadUtils#getCpuPool              : 获取 CPU 线程池
 * @see com.blankj.utilcode.util.ThreadUtils#executeByFixed          : 在固定线程池执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByFixedWithDelay : 在固定线程池延时执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByFixedAtFixRate : 在固定线程池按固定频率执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeBySingle         : 在单线程池执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeBySingleWithDelay: 在单线程池延时执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeBySingleAtFixRate: 在单线程池按固定频率执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByCached         : 在缓冲线程池执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByCachedWithDelay: 在缓冲线程池延时执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByCachedAtFixRate: 在缓冲线程池按固定频率执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByIo             : 在 IO 线程池执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByIoWithDelay    : 在 IO 线程池延时执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByIoAtFixRate    : 在 IO 线程池按固定频率执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByCpu            : 在 CPU 线程池执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByCpuWithDelay   : 在 CPU 线程池延时执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByCpuAtFixRate   : 在 CPU 线程池按固定频率执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByCustom         : 在自定义线程池执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByCustomWithDelay: 在自定义线程池延时执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#executeByCustomAtFixRate: 在自定义线程池按固定频率执行任务
 * @see com.blankj.utilcode.util.ThreadUtils#cancel                  : 取消任务的执行
 * @see com.blankj.utilcode.util.ThreadUtils#setDeliver              : 设置任务结束后交付的线程
 * <p>
 *
 *
 *
 * *********************时间相关************************************************************************************************************
 * @see com.blankj.utilcode.util.TimeUtils
 * @see com.blankj.utilcode.util.TimeUtils#getSafeDateFormat       : 获取安全的日期格式
 * @see com.blankj.utilcode.util.TimeUtils#millis2String           : 将时间戳转为时间字符串
 * @see com.blankj.utilcode.util.TimeUtils#string2Millis           : 将时间字符串转为时间戳
 * @see com.blankj.utilcode.util.TimeUtils#string2Date             : 将时间字符串转为 Date 类型
 * @see com.blankj.utilcode.util.TimeUtils#date2String             : 将 Date 类型转为时间字符串
 * @see com.blankj.utilcode.util.TimeUtils#date2Millis             : 将 Date 类型转为时间戳
 * @see com.blankj.utilcode.util.TimeUtils#millis2Date             : 将时间戳转为 Date 类型
 * @see com.blankj.utilcode.util.TimeUtils#getTimeSpan             : 获取两个时间差（单位：unit）
 * @see com.blankj.utilcode.util.TimeUtils#getFitTimeSpan          : 获取合适型两个时间差
 * @see com.blankj.utilcode.util.TimeUtils#getNowMills             : 获取当前毫秒时间戳
 * @see com.blankj.utilcode.util.TimeUtils#getNowString            : 获取当前时间字符串
 * @see com.blankj.utilcode.util.TimeUtils#getNowDate              : 获取当前 Date
 * @see com.blankj.utilcode.util.TimeUtils#getTimeSpanByNow        : 获取与当前时间的差（单位：unit）
 * @see com.blankj.utilcode.util.TimeUtils#getFitTimeSpanByNow     : 获取合适型与当前时间的差
 * @see com.blankj.utilcode.util.TimeUtils#getFriendlyTimeSpanByNow: 获取友好型与当前时间的差
 * @see com.blankj.utilcode.util.TimeUtils#getMillis               : 获取与给定时间等于时间差的时间戳
 * @see com.blankj.utilcode.util.TimeUtils#getString               : 获取与给定时间等于时间差的时间字符串
 * @see com.blankj.utilcode.util.TimeUtils#getDate                 : 获取与给定时间等于时间差的 Date
 * @see com.blankj.utilcode.util.TimeUtils#getMillisByNow          : 获取与当前时间等于时间差的时间戳
 * @see com.blankj.utilcode.util.TimeUtils#getStringByNow          : 获取与当前时间等于时间差的时间字符串
 * @see com.blankj.utilcode.util.TimeUtils#getDateByNow            : 获取与当前时间等于时间差的 Date
 * @see com.blankj.utilcode.util.TimeUtils#isToday                 : 判断是否今天
 * @see com.blankj.utilcode.util.TimeUtils#isLeapYear              : 判断是否闰年
 * @see com.blankj.utilcode.util.TimeUtils#getChineseWeek          : 获取中式星期
 * @see com.blankj.utilcode.util.TimeUtils#getUSWeek               : 获取美式式星期
 * @see com.blankj.utilcode.util.TimeUtils#isAm                    : 判断是否上午
 * @see com.blankj.utilcode.util.TimeUtils#isPm                    : 判断是否下午
 * @see com.blankj.utilcode.util.TimeUtils#getValueByCalendarField : 根据日历字段获取值
 * @see com.blankj.utilcode.util.TimeUtils#getChineseZodiac        : 获取生肖
 * @see com.blankj.utilcode.util.TimeUtils#getZodiac               : 获取星座
 * <p>
 *
 *
 *
 * *********************吐司相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ToastUtils
 * @see com.blankj.utilcode.util.ToastUtils#make                     : 制作吐司
 * @see ToastUtils#make().setMode             : 设置模式
 * @see com.blankj.utilcode.util.ToastUtils#make().setGravity          : 设置位置
 * @see com.blankj.utilcode.util.ToastUtils#make().setBgColor          : 设置背景颜色
 * @see com.blankj.utilcode.util.ToastUtils#make().setBgResource       : 设置背景资源
 * @see com.blankj.utilcode.util.ToastUtils#make().setTextColor        : 设置字体颜色
 * @see com.blankj.utilcode.util.ToastUtils#make().setTextSize         : 设置字体大小
 * @see com.blankj.utilcode.util.ToastUtils#make().setDurationIsLong   : 设置是否长时间显示
 * @see com.blankj.utilcode.util.ToastUtils#make().setLeftIcon         : 设置左侧图标
 * @see com.blankj.utilcode.util.ToastUtils#make().setTopIcon          : 设置顶部图标
 * @see com.blankj.utilcode.util.ToastUtils#make().setRightIcon        : 设置右侧图标
 * @see com.blankj.utilcode.util.ToastUtils#make().setBottomIcon       : 设置底部图标
 * @see com.blankj.utilcode.util.ToastUtils#make().setNotUseSystemToast: 设置不使用系统吐司
 * @see com.blankj.utilcode.util.ToastUtils#make().show                : 显示吐司
 * @see com.blankj.utilcode.util.ToastUtils#getDefaultMaker          : 获取默认制作实例（控制 showShort、showLong 样式）
 * @see com.blankj.utilcode.util.ToastUtils#showShort                : 显示短时吐司
 * @see com.blankj.utilcode.util.ToastUtils#showLong                 : 显示长时吐司
 * @see com.blankj.utilcode.util.ToastUtils#cancel                   : 取消吐司显示
 * <p>
 *
 *
 *
 *
 * *********************触摸相关************************************************************************************************************
 * @see com.blankj.utilcode.util.TouchUtils
 * @see com.blankj.utilcode.util.TouchUtils#setOnTouchListener: 设置触摸事件
 * <p>
 *
 *
 * *********************UI 消息相关************************************************************************************************************
 * @see com.blankj.utilcode.util.UiMessageUtils
 * @see com.blankj.utilcode.util.UiMessageUtils#send          : 发送消息
 * @see com.blankj.utilcode.util.UiMessageUtils#addListener   : 增加消息监听器
 * @see com.blankj.utilcode.util.UiMessageUtils#removeListener: 移除消息监听器
 * <p>
 *
 *
 * ********************* URI 相关 ************************************************************************************************************
 * @see com.blankj.utilcode.util.UriUtils
 * @see com.blankj.utilcode.util.UriUtils#res2Uri            : res 转 uri
 * @see com.blankj.utilcode.util.UriUtils#file2Uri           : file 转 uri
 * @see com.blankj.utilcode.util.UriUtils#uri2File           : uri 转 file
 * @see com.blankj.utilcode.util.UriUtils#uri2FileNoCacheCopy: uri 转 file 不拷贝缓存
 * @see com.blankj.utilcode.util.UriUtils#uri2Bytes          : uri 转 bytes
 * <p>
 *
 *
 * *********************启动随当前线程的透明************************************************************************************************************
 * @see com.blankj.utilcode.util.UtilsTransActivity
 * @see com.blankj.utilcode.util.UtilsTransActivity#start(UtilsTransActivity.TransActivityDelegate) : 启动随当前线程的透明 Activity
 * <p>
 *
 *
 * *********************启动主线程的透明************************************************************************************************************
 * @see com.blankj.utilcode.util.UtilsTransActivity4MainProcess
 * @see com.blankj.utilcode.util.UtilsTransActivity4MainProcess#start(UtilsTransActivity.TransActivityDelegate) : 启动主线程的透明 Activity
 * <p>
 *
 *
 * *********************震动相关************************************************************************************************************
 * @see com.blankj.utilcode.util.VibrateUtils### 震动相关
 * @see com.blankj.utilcode.util.VibrateUtils#vibrate: 震动
 * @see com.blankj.utilcode.util.VibrateUtils#cancel : 取消
 * <p>
 *
 *
 * ********************* ************************************************************************************************************
 * @see com.blankj.utilcode.util.ViewUtils ### 视图相关
 * @see com.blankj.utilcode.util.ViewUtils#setViewEnabled      : 设置视图是否可用
 * @see com.blankj.utilcode.util.ViewUtils#runOnUiThread       : 在 UI 线程运行
 * @see com.blankj.utilcode.util.ViewUtils#runOnUiThreadDelayed: 在 UI 线程延迟运行
 * @see com.blankj.utilcode.util.ViewUtils#isLayoutRtl         : 布局是否从右到左
 * @see com.blankj.utilcode.util.ViewUtils#fixScrollViewTopping: 修复 ScrollView 置顶问题
 * @see com.blankj.utilcode.util.ViewUtils#layoutId2View       : layoutId 转为 view
 * <p>
 *
 * *********************音量相关************************************************************************************************************
 * @see com.blankj.utilcode.util.VolumeUtils ### 音量相关
 * @see com.blankj.utilcode.util.VolumeUtils#getVolume   : 获取音量
 * @see com.blankj.utilcode.util.VolumeUtils#setVolume   : 设置音量
 * @see com.blankj.utilcode.util.VolumeUtils#getMaxVolume: 获取最大音量
 * @see com.blankj.utilcode.util.VolumeUtils#getMinVolume: 获取最小音量
 * <p>
 *
 *
 *  * *********************压缩相关************************************************************************************************************
 * @see com.blankj.utilcode.util.ZipUtils ### 压缩相关
 * @see com.blankj.utilcode.util.ZipUtils#zipFiles          : 批量压缩文件
 * @see com.blankj.utilcode.util.ZipUtils#zipFile(File, File)            : 压缩文件
 * @see com.blankj.utilcode.util.ZipUtils#unzipFile         : 解压文件
 * @see com.blankj.utilcode.util.ZipUtils#unzipFileByKeyword: 解压带有关键字的文件
 * @see com.blankj.utilcode.util.ZipUtils#getFilesPath      : 获取压缩文件中的文件路径链表
 * @see com.blankj.utilcode.util.ZipUtils#getComments       : 获取压缩文件中的注释链表
 */
public class BenBenSWBTool {


}
