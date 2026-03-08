package com.ilzya.springboot.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.ilzya.springboot.entity.Emp;
import com.ilzya.springboot.service.EmpService;
import com.ilzya.springboot.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Controller
@CrossOrigin
@RequestMapping(value = "/emp")
public class EmpController {

    @Autowired
    EmpService empService;

    /**
     * 查询所有员工信息
     */
    @PostMapping(value = "/queryall")
    @ResponseBody
    public String queryAll(){
        Map<String,Object> map = new HashMap<>();
        map.put("status",0);
        map.put("data",empService.queryAll());
        return JSON.toJSONString(map);
    }

    /**
     * 查询员工信息及部门信息
     * @return
     */
    @PostMapping(value = "/queryed")
    @ResponseBody
    public String queryEmpAndDept(){
        String json = JSON.toJSONString(empService.queryEmpAndDept());
        return json;
    }

    /**
     * 删除员工信息
     * @param jsonParam
     * @return
     */
    @PostMapping(value = "/delete")
    @ResponseBody
    public String delete(@RequestBody JSONObject jsonParam){
        Map<String,Object> map = new HashMap<>();
        Long id = jsonParam.getLong("id");
        if(id == null || id < 0){
            map.put("status",-2);
            map.put("message","id错误");
        }else {
            boolean flag = empService.delete(id);
            if(flag){
                map.put("status",0);
                map.put("message","删除成功");
            }else {
                map.put("status",-1);
                map.put("message","删除失败");
            }
        }
        return JSON.toJSONString(map);
    }


    /**
     * 根据id查询员工信息
     * @param jsonParam
     * @return
     */
    @PostMapping(value = "/queryid")
    @ResponseBody
    public String queryByid(@RequestBody JSONObject jsonParam){
        Long id = jsonParam.getLong("id");
        Map<String,Object> map = new HashMap<>();
        Emp emp = empService.queryById(id);
        if (emp != null) {
            map.put("status", 0);
            map.put("data", emp);
        } else {
            map.put("status", -1);
            map.put("message", "员工不存在");
        }
        return JSON.toJSONString(map);
    }

    /**
     * 修改员工信息
     * @param emp
     * @return
     */
    @PostMapping(value = "/changeInfo")
    @ResponseBody
    public String changeInfo(@RequestBody Emp emp) {
        Map<String,Object> map = new HashMap<>();
        boolean flag = empService.changeInfo(emp);
        if(flag){
            map.put("status",0);
            map.put("message","修改成功");
        }else {
            map.put("status",-1);
            map.put("message","修改失败");
        }
        return JSON.toJSONString(map);
    }

    /**
     * 分页
     * @param jsonParam
     * @return
     */
    @PostMapping(value = "/page")
    @ResponseBody
    public String page(@RequestBody JSONObject jsonParam){
        Integer pageNum = jsonParam.getInteger("pageNum");
        if(pageNum == null || pageNum < 0){
            pageNum = 1;
        }
        PageHelper.startPage(pageNum,7);
        List<Emp> empList = empService.queryByNameAndDeptId(jsonParam.getString("ename"),jsonParam.getLong("deptno"));
        PageInfo<Emp> pageInfo = new PageInfo<Emp>(empList);
        Map<String,Object> map = new HashMap<>();
        map.put("status",0);
        map.put("list",pageInfo.getList());
        map.put("total",pageInfo.getTotal());
        map.put("pageSize",pageInfo.getPageSize());
        return JSON.toJSONString(map);
    }

    /**
     * 添加用户
     * @param emp
     * @param bindingResult
     * @return
     */
    @PostMapping(value = "/addInfo")
    @ResponseBody
    public String addInfo(@RequestBody @Valid Emp emp, BindingResult bindingResult){
        Map<String,Object> map = new HashMap<>();
        if(bindingResult.hasErrors()){
            map.put("status",-1);
            map.put("message",bindingResult.getAllErrors().get(0).getDefaultMessage());
        }else {
            boolean flag = empService.addInfo(emp);
            if(flag){
                map.put("status",0);
                map.put("message","添加成功");
            }else {
                map.put("status",-1);
                map.put("message","添加失败");
            }
        }
        return JSON.toJSONString(map);
    }

    /**
     * 员工注册
     * @param jsonParam
     * @return
     */
    @PostMapping(value = "/register")
    @ResponseBody
    public String register(@RequestBody JSONObject jsonParam) {
        Map<String,Object> map = new HashMap<>();
        String phone = jsonParam.getString("phone");
        String password = jsonParam.getString("password");
        String ename = jsonParam.getString("ename");
        
        if(phone == null || password == null || ename == null) {
            map.put("status",-1);
            map.put("message","手机号、密码和姓名不能为空");
            return JSON.toJSONString(map);
        }
        
        // 检查手机号是否已存在
        List<Emp> existingEmps = empService.queryByPhone(phone);
        if(existingEmps != null && !existingEmps.isEmpty()) {
            map.put("status",-2);
            map.put("message","该手机号已被注册");
            return JSON.toJSONString(map);
        }
        
        // 创建新员工对象
        Emp emp = new Emp();
        emp.setPhone(phone);
        emp.setPassword(password);
        emp.setEname(ename);
        emp.setAccesslevel(2L); // 设置为普通员工权限
        
        // 调用注册服务
        boolean success = empService.register(emp);
        if(success) {
            map.put("status",0);
            map.put("message","注册成功");
        } else {
            map.put("status",-3);
            map.put("message","注册失败");
        }
        
        return JSON.toJSONString(map);
    }

    /**
     * 员工登录（支持手机号或用户名+密码）
     */
    @PostMapping("/login")
    @ResponseBody
    public String login(@RequestBody Map<String, String> params) {
        Map<String, Object> map = new HashMap<>();
        String phone = params.get("phone");
        String ename = params.get("ename");
        String password = params.get("password");
        try {
            Emp emp = empService.login(phone, ename, password);
            // 生成token
            Map<String, Object> info = new HashMap<>();
            info.put("id", emp.getId());
            info.put("username", emp.getEname());
            info.put("phone", emp.getPhone());
            info.put("accesslevel", emp.getAccesslevel());
            info.put("job", emp.getJob());
            info.put("deptno", emp.getDeptno());
            String id = UUID.randomUUID().toString();
            info.put("uuid", id);
            String token = JwtUtil.sign(id, info);
            map.put("status", 0);
            map.put("token", token);
            map.put("message", "登录成功");
        } catch (Exception e) {
            map.put("status", -1);
            map.put("message", e.getMessage());
        }
        return JSON.toJSONString(map);
    }

    /**
     * 获取员工信息
     * @return
     */
    @PostMapping(value = "/userinfo")
    @ResponseBody
    public String userInfo(HttpServletRequest request){
        Map<String,Object> map = new HashMap<>();
        String token = request.getHeader("token");
        Map<String, Object> info = JwtUtil.getInfo(token);
        
        if (info != null && info.get("id") != null) {
            Long empId = Long.parseLong(info.get("id").toString());
            Emp emp = empService.queryById(empId);
            
            if (emp != null) {
                Map<String,Object> userInfo = new HashMap<>();
                userInfo.put("id", emp.getId());
                userInfo.put("username", emp.getEname());
                userInfo.put("phone", emp.getPhone());
                userInfo.put("accesslevel", emp.getAccesslevel());
                userInfo.put("job", emp.getJob());
                userInfo.put("deptno", emp.getDeptno());
                
                map.put("status", 0);
                map.put("data", userInfo);
            } else {
                map.put("status", -1);
                map.put("message", "用户不存在");
            }
        } else {
            map.put("status", -1);
            map.put("message", "获取用户信息失败");
        }
        
        return JSON.toJSONString(map);
    }
}
