package com.ruoyi.order.service;

import java.util.List;
import com.ruoyi.order.domain.Order;

/**
 * 订单表Service接口
 * 
 * @author ruoyi
 * @date 2025-12-10
 */
public interface IOrderService 
{
    /**
     * 查询订单表
     * 
     * @param orderId 订单表主键
     * @return 订单表
     */
    public Order selectOrderByOrderId(String orderId);

    /**
     * 查询订单表列表
     * 
     * @param order 订单表
     * @return 订单表集合
     */
    public List<Order> selectOrderList(Order order);

    /**
     * 新增订单表
     * 
     * @param order 订单表
     * @return 结果
     */
    public int insertOrder(Order order);

    /**
     * 修改订单表
     * 
     * @param order 订单表
     * @return 结果
     */
    public int updateOrder(Order order);

    /**
     * 批量删除订单表
     * 
     * @param orderIds 需要删除的订单表主键集合
     * @return 结果
     */
    public int deleteOrderByOrderIds(String[] orderIds);

    /**
     * 删除订单表信息
     * 
     * @param orderId 订单表主键
     * @return 结果
     */
    public int deleteOrderByOrderId(String orderId);
}
