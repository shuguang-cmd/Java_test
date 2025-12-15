package com.ruoyi.discount_coupon.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.discount_coupon.mapper.DiscountCouponMapper;
import com.ruoyi.discount_coupon.domain.DiscountCoupon;
import com.ruoyi.discount_coupon.service.IDiscountCouponService;

/**
 * 折扣表Service业务层处理
 * 
 * @author sun
 * @date 2025-12-10
 */
@Service
public class DiscountCouponServiceImpl implements IDiscountCouponService 
{
    @Autowired
    private DiscountCouponMapper discountCouponMapper;

    /**
     * 查询折扣表
     * 
     * @param couponId 折扣表主键
     * @return 折扣表
     */
    @Override
    public DiscountCoupon selectDiscountCouponByCouponId(String couponId)
    {
        return discountCouponMapper.selectDiscountCouponByCouponId(couponId);
    }

    /**
     * 查询折扣表列表
     * 
     * @param discountCoupon 折扣表
     * @return 折扣表
     */
    @Override
    public List<DiscountCoupon> selectDiscountCouponList(DiscountCoupon discountCoupon)
    {
        return discountCouponMapper.selectDiscountCouponList(discountCoupon);
    }

    /**
     * 新增折扣表
     * 
     * @param discountCoupon 折扣表
     * @return 结果
     */
    @Override
    public int insertDiscountCoupon(DiscountCoupon discountCoupon)
    {
        return discountCouponMapper.insertDiscountCoupon(discountCoupon);
    }

    /**
     * 修改折扣表
     * 
     * @param discountCoupon 折扣表
     * @return 结果
     */
    @Override
    public int updateDiscountCoupon(DiscountCoupon discountCoupon)
    {
        return discountCouponMapper.updateDiscountCoupon(discountCoupon);
    }

    /**
     * 批量删除折扣表
     * 
     * @param couponIds 需要删除的折扣表主键
     * @return 结果
     */
    @Override
    public int deleteDiscountCouponByCouponIds(String[] couponIds)
    {
        return discountCouponMapper.deleteDiscountCouponByCouponIds(couponIds);
    }

    /**
     * 删除折扣表信息
     * 
     * @param couponId 折扣表主键
     * @return 结果
     */
    @Override
    public int deleteDiscountCouponByCouponId(String couponId)
    {
        return discountCouponMapper.deleteDiscountCouponByCouponId(couponId);
    }
}
