package com.ilzya.springboot.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ilzya.springboot.entity.Emp;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpDao extends BaseMapper<Emp> {
    /**
     * 查询所有员工
     * @return
     */
    @Select("SELECT e.*, d.dname as 'dept.dname' FROM emp e LEFT JOIN dept d ON e.deptno = d.id")
    List<Emp> queryAll();

    /**
     * 查询员工及员工部门信息
     */
    List<Emp> queryEmpAndDept();

    /**
     * 删除员工信息
     * @param id
     * @return
     */
    @Delete(value = "DELETE FROM emp WHERE id = #{id}")
    int delete(Long id);

    /**
     * 根据id查询员工信息
     * @param id
     * @return
     */
    @Select(value = "SELECT * FROM emp WHERE id = #{id}")
    Emp queryById(Long id);

    /**
     * 修改员工信息
     * @param emp
     * @return
     */
    int changeInfo(Emp emp);

    /**
     * 根据ename或deptno查询用户
     */
    List<Emp> queryByNameAndDeptId(@Param("ename") String ename, @Param("deptno") Long deptno);

    /**
     * 新增员工信息
     * @param emp
     * @return
     */
    int addInfo(Emp emp);

    /**
     * 员工注册
     * @param emp
     * @return
     */
    int register(Emp emp);

    /**
     * 根据手机号查询员工
     * @param phone
     * @return
     */
    List<Emp> queryByPhone(@Param("phone") String phone);

    /**
     * 登录：支持手机号或用户名+密码
     */
    Emp login(@Param("phone") String phone, @Param("ename") String ename, @Param("password") String password);
}
