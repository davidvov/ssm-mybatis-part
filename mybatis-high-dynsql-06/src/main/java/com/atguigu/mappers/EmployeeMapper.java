package com.atguigu.mappers;

import com.atguigu.pojo.Employee;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 *
 *
 * @author zlt
 * @date 2025-12-02
 */

public interface EmployeeMapper {
    List<Employee> query(@Param("name") String name,@Param("salary") double salary);

    //根据员工ID更新员工数据，我们要求传入的NAME和salary不为NULL才更新
    int updates(Employee employee);

    List<Employee> queryBatch(@Param("ids") List<Integer> ids);

    int deleteBatch(@Param("ids") List<Integer> ids);

    int insertBatch(@Param("list") List<Employee> employeeList);

    int updateBatch(@Param("list") List<Employee> employeeList);

}
