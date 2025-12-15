package com.ruoyi.order.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 订单表对象 order
 * 
 * @author ruoyi
 * @date 2025-12-10
 */
public class Order extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单ID */
    private String orderId;

    /** 顾客ID */
    @Excel(name = "顾客ID")
    private String customerId;

    /** 原始价格 */
    @Excel(name = "原始价格")
    private BigDecimal originalPrice;

    /** 最终价格 */
    @Excel(name = "最终价格")
    private BigDecimal finalPrice;

    /** 使用的优惠券ID */
    @Excel(name = "使用的优惠券ID")
    private String usedCouponId;

    /** 订单创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "订单创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationDate;

    public void setOrderId(String orderId) 
    {
        this.orderId = orderId;
    }

    public String getOrderId() 
    {
        return orderId;
    }

    public void setCustomerId(String customerId) 
    {
        this.customerId = customerId;
    }

    public String getCustomerId() 
    {
        return customerId;
    }

    public void setOriginalPrice(BigDecimal originalPrice) 
    {
        this.originalPrice = originalPrice;
    }

    public BigDecimal getOriginalPrice() 
    {
        return originalPrice;
    }

    public void setFinalPrice(BigDecimal finalPrice) 
    {
        this.finalPrice = finalPrice;
    }

    public BigDecimal getFinalPrice() 
    {
        return finalPrice;
    }

    public void setUsedCouponId(String usedCouponId) 
    {
        this.usedCouponId = usedCouponId;
    }

    public String getUsedCouponId() 
    {
        return usedCouponId;
    }

    public void setCreationDate(Date creationDate) 
    {
        this.creationDate = creationDate;
    }

    public Date getCreationDate() 
    {
        return creationDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("orderId", getOrderId())
            .append("customerId", getCustomerId())
            .append("originalPrice", getOriginalPrice())
            .append("finalPrice", getFinalPrice())
            .append("usedCouponId", getUsedCouponId())
            .append("creationDate", getCreationDate())
            .toString();
    }
}
