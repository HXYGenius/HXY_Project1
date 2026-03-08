package com.ilzya.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Data
@TableName("dept")
public class Dept {

  @TableId(type = IdType.AUTO)
  private Long id;

  @NotEmpty(message = "部门名称不能为空")
  @NotNull(message = "部门名称不能为空")
  private String dname;

  @NotEmpty(message = "部门地址不能为空")
  @NotNull(message = "部门地址不能为空")
  private String address;

  private Long status;


}
