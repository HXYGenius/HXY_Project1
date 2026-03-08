package com.ilzya.springboot.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class Device {
    private Long id;

    @NotEmpty(message = "设备名称不能为空")
    @NotNull(message = "设备名称不能为空")
    private String deviceName;

    @NotEmpty(message = "设备编号不能为空")
    @NotNull(message = "设备编号不能为空")
    private String deviceCode;

    @NotEmpty(message = "设备类型不能为空")
    @NotNull(message = "设备类型不能为空")
    private String deviceType;

    private Integer status;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date purchaseDate;

    private BigDecimal price;

    private Long deptId;

    private Long managerId;

    private String remark;

    // 关联部门信息
    private Dept dept;

    // 关联管理员信息（员工）
    private Emp manager;
} 