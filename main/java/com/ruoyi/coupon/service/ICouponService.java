package com.ruoyi.coupon.service;

import java.util.List;
import com.ruoyi.coupon.domain.Coupon;

/**
 * 优惠券基表Service接口
 * 
 * @author sun
 * @date 2025-12-10
 */
public interface ICouponService 
{
    /**
     * 查询优惠券基表
     * 
     * @param couponId 优惠券基表主键
     * @return 优惠券基表
     */
    public Coupon selectCouponByCouponId(String couponId);

    /**
     * 查询优惠券基表列表
     * 
     * @param coupon 优惠券基表
     * @return 优惠券基表集合
     */
    public List<Coupon> selectCouponList(Coupon coupon);

    /**
     * 新增优惠券基表
     * 
     * @param coupon 优惠券基表
     * @return 结果
     */
    public int insertCoupon(Coupon coupon);

    /**
     * 修改优惠券基表
     * 
     * @param coupon 优惠券基表
     * @return 结果
     */
    public int updateCoupon(Coupon coupon);

    /**
     * 批量删除优惠券基表
     * 
     * @param couponIds 需要删除的优惠券基表主键集合
     * @return 结果
     */
    public int deleteCouponByCouponIds(String[] couponIds);

    /**
     * 删除优惠券基表信息
     * 
     * @param couponId 优惠券基表主键
     * @return 结果
     */
    public int deleteCouponByCouponId(String couponId);
}
