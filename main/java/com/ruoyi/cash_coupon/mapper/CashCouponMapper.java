package com.ruoyi.cash_coupon.mapper;

import java.util.List;
import com.ruoyi.cash_coupon.domain.CashCoupon;

/**
 * 现金卷表Mapper接口
 * 
 * @author sun
 * @date 2025-12-10
 */
public interface CashCouponMapper 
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
     * 删除现金卷表
     * 
     * @param couponId 现金卷表主键
     * @return 结果
     */
    public int deleteCashCouponByCouponId(String couponId);

    /**
     * 批量删除现金卷表
     * 
     * @param couponIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCashCouponByCouponIds(String[] couponIds);
}
