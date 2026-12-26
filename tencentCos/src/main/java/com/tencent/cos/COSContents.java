package com.tencent.cos;

/**
 * author : yzhg
 * 包名: com.luzi.baseframework.activity.main.cos
 * 时间: 2023-03-04 17:24
 * 描述：
 */
public class COSContents {

    /*秘钥*/
    public static String secretId = "AKID4wkV5ScfdOwGZjjV7ZsBOSJxRjogWBds";

    /*固定key*/
    public static String secretKey = "73nLgpoeItKWXw75qNiqwtjRxGOJ0Uu6";

    /*地区*/
    public static String region = "ap-nanjing";

    /*桶名*/
    public static String bucket = "yzhg-1254092864";

    /*配置储存的目录  完整的目录  /目录1/目录2/(cosImagePrefix + 当前时间戳 + .png) */
    public static String cosDirectory = "release";

    public static String imageUrl = "release";

    /*配置文件名前缀  比如完整的文件名 (cosImagePrefix + 当前时间戳 + .png)  */
    public static String cosImagePrefix = "video";
}
