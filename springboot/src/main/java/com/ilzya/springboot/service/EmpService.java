package com.ilzya.springboot.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ilzya.springboot.dao.EmpDao;
import com.ilzya.springboot.entity.Emp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmpService extends ServiceImpl<EmpDao, Emp> {

    @Autowired
    private EmpDao empDao;

    /**
     * 查询所有员工信息
     */
    public List<Emp> queryAll() {
        return list();
    }

    /**
     * 查询所有员工信息及部门信息
     */
    public List<Emp> queryEmpAndDept() {
        return empDao.queryEmpAndDept();
    }

    /**
     * 删除员工信息
     */
    public boolean delete(Long id) {
        return removeById(id);
    }

    /**
     * 根据id查询员工信息
     */
    public Emp queryById(Long id) {
        return getById(id);
    }

    /**
     * 修改员工信息
     */
    public boolean changeInfo(Emp emp) {
        return updateById(emp);
    }

    /**
     * 根据姓名或部门ID查询用户
     */
    public List<Emp> queryByNameAndDeptId(String ename, Long deptno) {
        return empDao.queryByNameAndDeptId(ename, deptno);
    }

    /**
     * 新增员工信息
     */
    public boolean addInfo(Emp emp) {
        return save(emp);
    }

    /**
     * 员工注册
     */
    public boolean register(Emp emp) {
        return empDao.register(emp) > 0;
    }

    /**
     * 根据手机号查询员工
     * @param phone
     * @return
     */
    public List<Emp> queryByPhone(String phone) {
        return empDao.queryByPhone(phone);
    }

    /**
     * 登录：支持手机号或用户名+密码
     */
    public Emp login(String phone, String ename, String password) {
        Emp emp = empDao.login(phone, ename, password);
        if (emp == null) {
            throw new RuntimeException("用户名/手机号或密码错误");
        }
        return emp;
    }
}
