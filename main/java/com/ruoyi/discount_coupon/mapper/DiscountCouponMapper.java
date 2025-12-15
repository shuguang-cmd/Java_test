package com.ruoyi.discount_coupon.mapper;

import java.util.List;
import com.ruoyi.discount_coupon.domain.DiscountCoupon;

/**
 * 折扣表Mapper接口
 * 
 * @author sun
 * @date 2025-12-10
 */
public interface DiscountCouponMapper 
{
    /**
     * 查询折扣表
     * 
     * @param couponId 折扣表主键
     * @return 折扣表
     */
    public DiscountCoupon selectDiscountCouponByCouponId(String couponId);

    /**
     * 查询折扣表列表
     * 
     * @param discountCoupon 折扣表
     * @return 折扣表集合
     */
    public List<DiscountCoupon> selectDiscountCouponList(DiscountCoupon discountCoupon);

    /**
     * 新增折扣表
     * 
     * @param discountCoupon 折扣表
     * @return 结果
     */
    public int insertDiscountCoupon(DiscountCoupon discountCoupon);

    /**
     * 修改折扣表
     * 
     * @param discountCoupon 折扣表
     * @return 结果
     */
    public int updateDiscountCoupon(DiscountCoupon discountCoupon);

    /**
     * 删除折扣表
     * 
     * @param couponId 折扣表主键
     * @return 结果
     */
    public int deleteDiscountCouponByCouponId(String couponId);

    /**
     * 批量删除折扣表
     * 
     * @param couponIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDiscountCouponByCouponIds(String[] couponIds);
}
