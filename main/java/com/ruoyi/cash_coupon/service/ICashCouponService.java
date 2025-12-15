package com.ruoyi.cash_coupon.service;

import java.util.List;
import com.ruoyi.cash_coupon.domain.CashCoupon;

/**
 * 现金卷表Service接口
 * 
 * @author sun
 * @date 2025-12-10
 */
public interface ICashCouponService 
{
    /**
     * 查询现金卷表
     * 
     * @param couponId 现金卷表主键
     * @return 现金卷表
     */
    public CashCoupon selectCashCouponByCouponId(String couponId);

    /**
     * 查询现金卷表列表
     * 
     * @param cashCoupon 现金卷表
     * @return 现金卷表集合
     */
    public List<CashCoupon> selectCashCouponList(CashCoupon cashCoupon);

    /**
     * 新增现金卷表
     * 
     * @param cashCoupon 现金卷表
     * @return 结果
     */
    public int insertCashCoupon(CashCoupon cashCoupon);

    /**
     * 修改现金卷表
     * 
     * @param cashCoupon 现金卷表
     * @return 结果
     */
    public int updateCashCoupon(CashCoupon cashCoupon);

    /**
     * 批量删除现金卷表
     * 
     * @param couponIds 需要删除的现金卷表主键集合
     * @return 结果
     */
    public int deleteCashCouponByCouponIds(String[] couponIds);

    /**
     * 删除现金卷表信息
     * 
     * @param couponId 现金卷表主键
     * @return 结果
     */
    public int deleteCashCouponByCouponId(String couponId);
}
