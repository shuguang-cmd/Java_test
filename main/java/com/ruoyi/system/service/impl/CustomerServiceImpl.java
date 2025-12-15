package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.CustomerMapper;
import com.ruoyi.system.domain.Customer;
import com.ruoyi.system.service.ICustomerService;

/**
 * customerService业务层处理
 * 
 * @author sun
 * @date 2025-12-10
 */
@Service
public class CustomerServiceImpl implements ICustomerService 
{
    @Autowired
    private CustomerMapper customerMapper;

    /**
     * 查询customer
     * 
     * @param customerId customer主键
     * @return customer
     */
    @Override
    public Customer selectCustomerByCustomerId(String customerId)
    {
        return customerMapper.selectCustomerByCustomerId(customerId);
    }

    /**
     * 查询customer列表
     * 
     * @param customer customer
     * @return customer
     */
    @Override
    public List<Customer> selectCustomerList(Customer customer)
    {
        return customerMapper.selectCustomerList(customer);
    }

    /**
     * 新增customer
     * 
     * @param customer customer
     * @return 结果
     */
    @Override
    public int insertCustomer(Customer customer)
    {
        return customerMapper.insertCustomer(customer);
    }

    /**
     * 修改customer
     * 
     * @param customer customer
     * @return 结果
     */
    @Override
    public int updateCustomer(Customer customer)
    {
        return customerMapper.updateCustomer(customer);
    }

    /**
     * 批量删除customer
     * 
     * @param customerIds 需要删除的customer主键
     * @return 结果
     */
    @Override
    public int deleteCustomerByCustomerIds(String[] customerIds)
    {
        return customerMapper.deleteCustomerByCustomerIds(customerIds);
    }

    /**
     * 删除customer信息
     * 
     * @param customerId customer主键
     * @return 结果
     */
    @Override
    public int deleteCustomerByCustomerId(String customerId)
    {
        return customerMapper.deleteCustomerByCustomerId(customerId);
    }
}
