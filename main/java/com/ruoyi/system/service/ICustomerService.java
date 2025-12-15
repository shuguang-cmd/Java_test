package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Customer;

/**
 * customerService接口
 * 
 * @author sun
 * @date 2025-12-10
 */
public interface ICustomerService 
{
    /**
     * 查询customer
     * 
     * @param customerId customer主键
     * @return customer
     */
    public Customer selectCustomerByCustomerId(String customerId);

    /**
     * 查询customer列表
     * 
     * @param customer customer
     * @return customer集合
     */
    public List<Customer> selectCustomerList(Customer customer);

    /**
     * 新增customer
     * 
     * @param customer customer
     * @return 结果
     */
    public int insertCustomer(Customer customer);

    /**
     * 修改customer
     * 
     * @param customer customer
     * @return 结果
     */
    public int updateCustomer(Customer customer);

    /**
     * 批量删除customer
     * 
     * @param customerIds 需要删除的customer主键集合
     * @return 结果
     */
    public int deleteCustomerByCustomerIds(String[] customerIds);

    /**
     * 删除customer信息
     * 
     * @param customerId customer主键
     * @return 结果
     */
    public int deleteCustomerByCustomerId(String customerId);
}
