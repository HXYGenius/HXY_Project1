package com.ilzya.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.sql.Date;

@Data
@TableName("emp")
public class Emp {

  @TableId(type = IdType.AUTO)
  private Long id;

  @NotEmpty(message = "员工姓名不能为空")
  @NotNull(message = "员工姓名不能为空")
  private String ename;

  @NotEmpty(message = "员工手机号不能为空")
  @NotNull(message = "员工手机号不能为空")
  private String phone;

  @NotEmpty(message = "员工职位不能为空")
  @NotNull(message = "员工职位不能为空")
  private String job;

  private Date inaugural;

  @NotNull(message = "员工工资不能为空")
  private Double sal;

  @NotEmpty(message = "员工身份证不能为空")
  @NotNull(message = "员工身份证不能为空")
  private String carno;

  @NotNull(message = "员工部门不能为空")
  @Min(value = 1,message = "请填写正确的员工部门")
  private Long deptno;

  @TableField(exist = false)
  private Dept dept;

  @NotNull(message = "密码不能为空")
  @Min(value = 1,message = "请填写正确的密码")
  private String password;
  
  private Long accesslevel;

}
