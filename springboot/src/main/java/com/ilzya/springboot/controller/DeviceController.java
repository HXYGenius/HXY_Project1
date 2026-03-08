package com.ilzya.springboot.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.ilzya.springboot.entity.Device;
import com.ilzya.springboot.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@CrossOrigin
@RequestMapping("/device")
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @PostMapping("/page")
    @ResponseBody
    public String page(@RequestBody JSONObject jsonParam) {
        String deviceName = jsonParam.getString("deviceName");
        String deviceType = jsonParam.getString("deviceType");
        Integer pageNum = jsonParam.getInteger("pageNum");
        
        // 处理空字符串
        deviceName = "".equals(deviceName) ? null : deviceName;
        deviceType = "".equals(deviceType) ? null : deviceType;
        
        if(pageNum == null || pageNum < 0) {
            pageNum = 1;
        }
        
        PageHelper.startPage(pageNum, 7);
        List<Device> deviceList = deviceService.queryByNameAndType(deviceName, deviceType);
        PageInfo<Device> pageInfo = new PageInfo<>(deviceList);
        
        Map<String,Object> map = new HashMap<>();
        map.put("status", 0);
        map.put("list", pageInfo.getList());
        map.put("total", pageInfo.getTotal());
        map.put("pageSize", pageInfo.getPageSize());
        
        return JSON.toJSONString(map);
    }

    @PostMapping("/add")
    @ResponseBody
    public String addDevice(@RequestBody @Valid Device device, BindingResult bindingResult) {
        Map<String,Object> map = new HashMap<>();
        
        if(bindingResult.hasErrors()) {
            map.put("status", -1);
            map.put("message", bindingResult.getAllErrors().get(0).getDefaultMessage());
        } else {
            boolean success = deviceService.addDevice(device);
            if(success) {
                map.put("status", 0);
                map.put("message", "添加成功");
            } else {
                map.put("status", -1);
                map.put("message", "添加失败");
            }
        }
        
        return JSON.toJSONString(map);
    }

    @PostMapping("/update")
    @ResponseBody
    public String updateDevice(@RequestBody @Valid Device device, BindingResult bindingResult) {
        Map<String,Object> map = new HashMap<>();
        
        if(bindingResult.hasErrors()) {
            map.put("status", -1);
            map.put("message", bindingResult.getAllErrors().get(0).getDefaultMessage());
        } else {
            boolean success = deviceService.updateDevice(device);
            if(success) {
                map.put("status", 0);
                map.put("message", "更新成功");
            } else {
                map.put("status", -1);
                map.put("message", "更新失败");
            }
        }
        
        return JSON.toJSONString(map);
    }

    @PostMapping("/delete")
    @ResponseBody
    public String deleteDevice(@RequestBody JSONObject jsonParam) {
        Map<String,Object> map = new HashMap<>();
        Long id = jsonParam.getLong("id");
        
        if(id == null || id < 0) {
            map.put("status", -1);
            map.put("message", "无效的设备ID");
            return JSON.toJSONString(map);
        }
        
        boolean success = deviceService.deleteDevice(id);
        if(success) {
            map.put("status", 0);
            map.put("message", "删除成功");
        } else {
            map.put("status", -1);
            map.put("message", "删除失败");
        }
        
        return JSON.toJSONString(map);
    }

    @PostMapping("/types")
    @ResponseBody
    public String getDeviceTypes() {
        Map<String,Object> map = new HashMap<>();
        List<String> types = deviceService.getAllDeviceTypes();
        map.put("status", 0);
        map.put("data", types);
        return JSON.toJSONString(map);
    }
} 