package com.ruoyi.coupon.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.coupon.mapper.CouponMapper;
import com.ruoyi.coupon.domain.Coupon;
import com.ruoyi.coupon.service.ICouponService;

/**
 * 优惠券基表Service业务层处理
 * 
 * @author sun
 * @date 2025-12-10
 */
@Service
public class CouponServiceImpl implements ICouponService 
{
    @Autowired
    private CouponMapper couponMapper;

    /**
     * 查询优惠券基表
     * 
     * @param couponId 优惠券基表主键
     * @return 优惠券基表
     */
    @Override
    public Coupon selectCouponByCouponId(String couponId)
    {
        return couponMapper.selectCouponByCouponId(couponId);
    }

    /**
     * 查询优惠券基表列表
     * 
     * @param coupon 优惠券基表
     * @return 优惠券基表
     */
    @Override
    public List<Coupon> selectCouponList(Coupon coupon)
    {
        return couponMapper.selectCouponList(coupon);
    }

    /**
     * 新增优惠券基表
     * 
     * @param coupon 优惠券基表
     * @return 结果
     */
    @Override
    public int insertCoupon(Coupon coupon)
    {
        return couponMapper.insertCoupon(coupon);
    }

    /**
     * 修改优惠券基表
     * 
     * @param coupon 优惠券基表
     * @return 结果
     */
    @Override
    public int updateCoupon(Coupon coupon)
    {
        return couponMapper.updateCoupon(coupon);
    }

    /**
     * 批量删除优惠券基表
     * 
     * @param couponIds 需要删除的优惠券基表主键
     * @return 结果
     */
    @Override
    public int deleteCouponByCouponIds(String[] couponIds)
    {
        return couponMapper.deleteCouponByCouponIds(couponIds);
    }

    /**
     * 删除优惠券基表信息
     * 
     * @param couponId 优惠券基表主键
     * @return 结果
     */
    @Override
    public int deleteCouponByCouponId(String couponId)
    {
        return couponMapper.deleteCouponByCouponId(couponId);
    }
}
