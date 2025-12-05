package com.atguigu.mapper;

import com.atguigu.pojo.Employee;

import java.util.List;

/**
 *定义方法
 *
 * @author zlt
 * @date 2025-12-03
 */
public interface EmployeeMapper {

    List<Employee> queryAll();
}
