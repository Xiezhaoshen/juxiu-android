package com.benben.frame.base.bean

import com.github.gzuliyujiang.wheelview.contract.TextProvider

data class PointsDetailsBean(
    val createTime: String,
    val delFlag: Int,
    val directId: String,
    val giftId: String,
    val giftName: String,
    val giftNum: String,
    val id: String,
    val inOut: Int,
    val integralNum: String,
    val message: String,
    val resourceId: String,
    val showId: String,
    val type: Int,
    val updateTime: String,
    val userId: String
)

/**
 * 省份数据
 */
data class ProvinceDataBean(
    val provinces: List<Province>
)

data class Province(
    val citys: List<City>,
    val provinceName: String
) : TextProvider {
    override fun provideText(): String = provinceName

}

data class City(
    val cityName: String,
    val cityType: String
)