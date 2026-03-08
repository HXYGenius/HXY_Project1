package com.ilzya.springboot.service;

import com.ilzya.springboot.dao.DeviceDao;
import com.ilzya.springboot.entity.Device;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DeviceService {

    @Autowired
    private DeviceDao deviceDao;

    public List<Device> queryByNameAndType(String deviceName, String deviceType) {
        return deviceDao.queryByNameAndType(deviceName, deviceType);
    }

    public boolean addDevice(Device device) {
        return deviceDao.addDevice(device) > 0;
    }

    public boolean updateDevice(Device device) {
        return deviceDao.updateDevice(device) > 0;
    }

    public boolean deleteDevice(Long id) {
        return deviceDao.deleteDevice(id) > 0;
    }

    public List<String> getAllDeviceTypes() {
        return deviceDao.getAllDeviceTypes();
    }
} 