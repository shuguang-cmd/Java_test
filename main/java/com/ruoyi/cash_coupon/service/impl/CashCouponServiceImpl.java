package com.ruoyi.cash_coupon.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cash_coupon.mapper.CashCouponMapper;
import com.ruoyi.cash_coupon.domain.CashCoupon;
import com.ruoyi.cash_coupon.service.ICashCouponService;

/**
 * 现金卷表Service业务层处理
 * 
 * @author sun
 * @date 2025-12-10
 */
@Service
public class CashCouponServiceImpl implements ICashCouponService 
{
    @Autowired
    private CashCouponMapper cashCouponMapper;

    /**
     * 查询现金卷表
     * 
     * @param couponId 现金卷表主键
     * @return 现金卷表
     */
    @Override
    public CashCoupon selectCashCouponByCouponId(String couponId)
    {
        return cashCouponMapper.selectCashCouponByCouponId(couponId);
    }

    /**
     * 查询现金卷表列表
     * 
     * @param cashCoupon 现金卷表
     * @return 现金卷表
     */
    @Override
    public List<CashCoupon> selectCashCouponList(CashCoupon cashCoupon)
    {
        return cashCouponMapper.selectCashCouponList(cashCoupon);
    }

    /**
     * 新增现金卷表
     * 
     * @param cashCoupon 现金卷表
     * @return 结果
     */
    @Override
    public int insertCashCoupon(CashCoupon cashCoupon)
    {
        return cashCouponMapper.insertCashCoupon(cashCoupon);
    }

    /**
     * 修改现金卷表
     * 
     * @param cashCoupon 现金卷表
     * @return 结果
     */
    @Override
    public int updateCashCoupon(CashCoupon cashCoupon)
    {
        return cashCouponMapper.updateCashCoupon(cashCoupon);
    }

    /**
     * 批量删除现金卷表
     * 
     * @param couponIds 需要删除的现金卷表主键
     * @return 结果
     */
    @Override
    public int deleteCashCouponByCouponIds(String[] couponIds)
    {
        return cashCouponMapper.deleteCashCouponByCouponIds(couponIds);
    }

    /**
     * 删除现金卷表信息
     * 
     * @param couponId 现金卷表主键
     * @return 结果
     */
    @Override
    public int deleteCashCouponByCouponId(String couponId)
    {
        return cashCouponMapper.deleteCashCouponByCouponId(couponId);
    }
}
