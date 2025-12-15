package com.ruoyi.coupon.mapper;

import java.util.List;
import com.ruoyi.coupon.domain.Coupon;

/**
 * 优惠券基表Mapper接口
 * 
 * @author sun
 * @date 2025-12-10
 */
public interface CouponMapper 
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
     * 删除优惠券基表
     * 
     * @param couponId 优惠券基表主键
     * @return 结果
     */
    public int deleteCouponByCouponId(String couponId);

    /**
     * 批量删除优惠券基表
     * 
     * @param couponIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCouponByCouponIds(String[] couponIds);
}
