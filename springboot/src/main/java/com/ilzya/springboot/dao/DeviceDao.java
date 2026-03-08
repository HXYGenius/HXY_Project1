package com.ilzya.springboot.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ilzya.springboot.entity.Device;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
@Mapper
public interface DeviceDao extends BaseMapper<Device> {
    
    @Select("SELECT d.id, d.device_name, d.device_code, d.device_type, d.status, " +
            "DATE_FORMAT(d.purchase_date, '%Y-%m-%d') as purchase_date, " +
            "d.price, d.dept_id, d.manager_id, d.remark, " +
            "dept.dname as 'dept.dname', e.ename as 'manager.ename' " +
            "FROM device d " +
            "LEFT JOIN dept ON d.dept_id = dept.id " +
            "LEFT JOIN emp e ON d.manager_id = e.id " +
            "WHERE (#{deviceName} IS NULL OR d.device_name LIKE CONCAT('%', #{deviceName}, '%')) " +
            "AND (#{deviceType} IS NULL OR d.device_type = #{deviceType})")
    List<Device> queryByNameAndType(@Param("deviceName") String deviceName, @Param("deviceType") String deviceType);

    @Insert("INSERT INTO device(device_name, device_code, device_type, status, purchase_date, price, dept_id, manager_id, remark) " +
            "VALUES(#{deviceName}, #{deviceCode}, #{deviceType}, #{status}, " +
            "DATE(#{purchaseDate}), #{price}, #{deptId}, #{managerId}, #{remark})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int addDevice(Device device);

    @Update("UPDATE device SET device_name=#{deviceName}, device_type=#{deviceType}, status=#{status}, " +
            "purchase_date=DATE(#{purchaseDate}), " +
            "price=#{price}, dept_id=#{deptId}, manager_id=#{managerId}, remark=#{remark} " +
            "WHERE id=#{id}")
    int updateDevice(Device device);

    @Delete("DELETE FROM device WHERE id=#{id}")
    int deleteDevice(Long id);

    @Select("SELECT DISTINCT device_type FROM device")
    List<String> getAllDeviceTypes();

    List<Device> selectDeviceWithRelations();
} 