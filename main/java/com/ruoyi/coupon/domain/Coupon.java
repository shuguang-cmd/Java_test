package com.ruoyi.coupon.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 优惠券基表对象 coupon
 * 
 * @author sun
 * @date 2025-12-10
 */
public class Coupon extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 优惠券编号 */
    private String couponId;

    /** 优惠券名称 */
    @Excel(name = "优惠券名称")
    private String name;

    /** 优惠券类型：CASH(满减券), DISCOUNT(折扣券), ITEM(单品优惠券) */
    @Excel(name = "优惠券类型：CASH(满减券), DISCOUNT(折扣券), ITEM(单品优惠券)")
    private String type;

    /** 使用门槛 */
    @Excel(name = "使用门槛")
    private BigDecimal minimumSpend;

    /** 有效期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "有效期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date expiryDate;

    /** 状态：ACTIVE(可用), USED(已核销), EXPIRED(已过期) */
    @Excel(name = "状态：ACTIVE(可用), USED(已核销), EXPIRED(已过期)")
    private String status;

    /** 使用次数 */
    @Excel(name = "使用次数")
    private Long usageCount;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdAt;

    public void setCouponId(String couponId) 
    {
        this.couponId = couponId;
    }

    public String getCouponId() 
    {
        return couponId;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setType(String type) 
    {
        this.type = type;
    }

    public String getType() 
    {
        return type;
    }

    public void setMinimumSpend(BigDecimal minimumSpend) 
    {
        this.minimumSpend = minimumSpend;
    }

    public BigDecimal getMinimumSpend() 
    {
        return minimumSpend;
    }

    public void setExpiryDate(Date expiryDate) 
    {
        this.expiryDate = expiryDate;
    }

    public Date getExpiryDate() 
    {
        return expiryDate;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setUsageCount(Long usageCount) 
    {
        this.usageCount = usageCount;
    }

    public Long getUsageCount() 
    {
        return usageCount;
    }

    public void setCreatedAt(Date createdAt) 
    {
        this.createdAt = createdAt;
    }

    public Date getCreatedAt() 
    {
        return createdAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("couponId", getCouponId())
            .append("name", getName())
            .append("type", getType())
            .append("minimumSpend", getMinimumSpend())
            .append("expiryDate", getExpiryDate())
            .append("status", getStatus())
            .append("usageCount", getUsageCount())
            .append("createdAt", getCreatedAt())
            .toString();
    }
}
