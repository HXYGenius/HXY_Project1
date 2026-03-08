/*
 Navicat Premium Data Transfer

 Source Server         : mysql8
 Source Server Type    : MySQL
 Source Server Version : 80023
 Source Host           : localhost:3306
 Source Schema         : staff_manage_system

 Target Server Type    : MySQL
 Target Server Version : 80023
 File Encoding         : 65001

 Date: 12/05/2025 19:55:20
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for dept
-- ----------------------------
DROP TABLE IF EXISTS `dept`;
CREATE TABLE `dept`  (
  `id` int(0) NOT NULL AUTO_INCREMENT,
  `dname` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `status` int(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 120 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Records of dept
-- ----------------------------
INSERT INTO `dept` VALUES (1, '技术部', '研发大楼A座', 1);
INSERT INTO `dept` VALUES (2, '销售部', '营销大楼B座', 1);
INSERT INTO `dept` VALUES (3, '财务部', '行政大楼C座', 1);
INSERT INTO `dept` VALUES (4, '人力资源部', '行政大楼C座', 1);
INSERT INTO `dept` VALUES (5, '市场部', '营销大楼B座', 1);
INSERT INTO `dept` VALUES (6, '客服部', '客户服务中心', 1);
INSERT INTO `dept` VALUES (7, '采购部', '物流中心D区', 1);
INSERT INTO `dept` VALUES (8, '仓库管理部', '物流中心E区', 1);
INSERT INTO `dept` VALUES (9, '总部', '公司总部', 1);
INSERT INTO `dept` VALUES (10, '研发部', '创新中心G楼', 1);
INSERT INTO `dept` VALUES (11, '产品部', '创新中心G楼', 1);
INSERT INTO `dept` VALUES (12, '设计部', '创意园区H栋', 1);
INSERT INTO `dept` VALUES (13, '运营部', '综合大楼I层', 1);
INSERT INTO `dept` VALUES (14, '法务部', '行政大楼C座', 1);
INSERT INTO `dept` VALUES (15, '培训部', '教育中心J区', 1);
INSERT INTO `dept` VALUES (16, '数据中心', '信息大楼K层', 1);
INSERT INTO `dept` VALUES (17, '运维部', '信息大楼K层', 1);
INSERT INTO `dept` VALUES (18, '测试部', '研发大楼A座', 1);
INSERT INTO `dept` VALUES (19, '商务拓展部', '营销大楼B座', 1);
INSERT INTO `dept` VALUES (20, '后勤部', '后勤保障中心', 0);

-- ----------------------------
-- Table structure for device
-- ----------------------------
DROP TABLE IF EXISTS `device`;
CREATE TABLE `device`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `device_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '设备名称',
  `device_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '设备编号',
  `device_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '设备类型',
  `status` int(0) NULL DEFAULT 1 COMMENT '设备状态(1:正常,2:维修中,3:报废)',
  `purchase_date` date NULL DEFAULT NULL COMMENT '购买日期',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '设备价格',
  `dept_id` bigint(0) NULL DEFAULT NULL COMMENT '所属部门ID',
  `manager_id` bigint(0) NULL DEFAULT NULL COMMENT '设备管理员ID',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_device_code`(`device_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 30 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '设备管理表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of device
-- ----------------------------
INSERT INTO `device` VALUES (10, '服务器', 'SERVER001', 'IT设备', 1, '2023-01-10', 25000.00, 1, 1, '高性能服务器');
INSERT INTO `device` VALUES (11, '打印机', 'PRINTER001', '办公设备', 1, '2023-02-15', 3500.00, 2, 2, '彩色激光打印机');
INSERT INTO `device` VALUES (12, '笔记本电脑', 'LAPTOP001', 'IT设备', 2, '2023-03-20', 8500.00, 1, 1, '开发用笔记本');
INSERT INTO `device` VALUES (13, '投影仪', 'PROJECTOR001', '办公设备', 1, '2023-04-25', 6800.00, 3, 3, '会议室投影仪');
INSERT INTO `device` VALUES (14, '收银机', 'CASHIER001', '商用设备', 3, '2022-10-05', 4200.00, 2, 2, '已报废收银设备');
INSERT INTO `device` VALUES (15, '台式电脑', 'PC001', 'IT设备', 1, '2023-01-15', 6200.00, 1, 1, '前端开发用机');
INSERT INTO `device` VALUES (16, '扫描仪', 'SCANNER001', '办公设备', 1, '2023-02-20', 2800.00, 4, 4, '文档扫描仪');
INSERT INTO `device` VALUES (17, '空调', 'AIRCOND001', '电器设备', 1, '2022-12-01', 5600.00, 5, 5, '办公室空调');
INSERT INTO `device` VALUES (18, '复印机', 'COPYMACHINE001', '办公设备', 2, '2023-01-25', 12500.00, 3, 3, '高速复印机');
INSERT INTO `device` VALUES (19, 'POS机', 'POS001', '商用设备', 1, '2023-03-10', 1800.00, 2, 2, '门店POS机');
INSERT INTO `device` VALUES (20, '网络交换机', 'SWITCH001', 'IT设备', 1, '2022-11-15', 4200.00, 1, 1, '企业级交换机');
INSERT INTO `device` VALUES (21, '传真机', 'FAX001', '办公设备', 1, '2023-02-05', 1200.00, 4, 4, '多功能传真机');
INSERT INTO `device` VALUES (22, '冰箱', 'REFRIG001', '电器设备', 1, '2022-10-20', 3500.00, 6, 6, '员工休息室冰箱');
INSERT INTO `device` VALUES (23, '打印机', 'PRINTER002', '办公设备', 3, '2021-09-10', 2100.00, 7, 7, '已报废黑白打印机');
INSERT INTO `device` VALUES (24, '服务器', 'SERVER002', 'IT设备', 1, '2023-01-30', 32000.00, 1, 1, '数据库服务器');
INSERT INTO `device` VALUES (25, '电话系统', 'PHONESYS001', '通讯设备', 1, '2022-12-15', 8600.00, 6, 6, '企业电话系统');
INSERT INTO `device` VALUES (26, '监控摄像头', 'CAMERA001', '安防设备', 1, '2023-03-25', 1200.00, 8, 8, '仓库监控摄像头');
INSERT INTO `device` VALUES (27, '电动叉车', 'FORKLIFT001', '物流设备', 1, '2022-11-05', 28500.00, 8, 8, '仓库电动叉车');
INSERT INTO `device` VALUES (28, '测试仪器', 'TESTEQ001', '检测设备', 1, '2023-02-18', 15600.00, 9, 9, '电子测试仪器');
INSERT INTO `device` VALUES (29, '服务器', 'SERVER003', 'IT设备', 2, '2022-10-28', 29800.00, 1, 15, '正在维修的应用服务器');

-- ----------------------------
-- Table structure for emp
-- ----------------------------
DROP TABLE IF EXISTS `emp`;
CREATE TABLE `emp`  (
  `id` int(0) NOT NULL AUTO_INCREMENT,
  `ename` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `job` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `birdate` date NULL DEFAULT NULL,
  `sal` double(255, 2) NULL DEFAULT NULL,
  `carno` varchar(18) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `deptno` int(0) NULL DEFAULT NULL,
  `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `accesslevel` int(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 207 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Records of emp
-- ----------------------------
INSERT INTO `emp` VALUES (1, '总经理', '13333444433', '总经理', '2025-05-27', 99999999.00, '430422198808090908', 9, '123456', 2);
INSERT INTO `emp` VALUES (2, '张三', '13800138001', '软件工程师', '1990-01-15', 15000.00, '430422198808090908', 1, '123456', 2);
INSERT INTO `emp` VALUES (3, '李四', '13900139001', '销售经理', '1985-05-20', 12000.00, '430422198808090908', 2, '123456', 2);
INSERT INTO `emp` VALUES (4, '王五', '13700137001', '财务总监', '1978-10-10', 20000.00, '430422198808090908', 3, '123456', 2);
INSERT INTO `emp` VALUES (5, '赵六', '13600136001', 'HR经理', '1987-03-12', 11000.00, '430422198808090908', 4, '123456', 2);
INSERT INTO `emp` VALUES (6, '钱七', '13500135001', '市场专员', '1992-07-08', 8500.00, '430422198808090908', 5, '123456', 2);
INSERT INTO `emp` VALUES (7, '孙八', '13400134001', '高级工程师', '1989-12-25', 18000.00, '430422198808090908', 1, '123456', 2);
INSERT INTO `emp` VALUES (8, '周九', '13300133001', '客服主管', '1991-04-18', 9500.00, '430422198808090908', 6, '123456', 2);
INSERT INTO `emp` VALUES (9, '吴十', '13200132002', '采购专员', '1986-09-30', 8800.00, '430422198808090908', 7, '123456', 2);
INSERT INTO `emp` VALUES (10, '郑十一', '13100131003', '仓库管理员', '1993-11-05', 7500.00, '430422198808090908', 8, '123456', 2);
INSERT INTO `emp` VALUES (11, '王十二', '13000130004', '质量检测员', '1984-06-22', 9200.00, '430422198808090908', 9, '123456', 2);
INSERT INTO `emp` VALUES (12, '陈十三', '13800138005', '产品经理', '1988-02-14', 13000.00, '430422198808090908', 10, '123456', 2);
INSERT INTO `emp` VALUES (13, '李十四', '13900139006', 'UI设计师', '1995-08-03', 10500.00, '430422198808090908', 11, '123456', 2);
INSERT INTO `emp` VALUES (14, '张十五', '13700137007', '运营总监', '1983-12-28', 16000.00, '430422198808090908', 12, '123456', 2);
INSERT INTO `emp` VALUES (15, '刘十六', '13600136008', '法务顾问', '1979-07-16', 14500.00, '430422198808090908', 13, '123456', 2);
INSERT INTO `emp` VALUES (16, '杨十七', '13500135009', '培训讲师', '1994-03-29', 9800.00, '430422198808090908', 14, '123456', 2);
INSERT INTO `emp` VALUES (17, '周十九', '13300133011', '测试工程师', '1987-05-19', 11000.00, '430422198808090908', 16, '123456', 2);
INSERT INTO `emp` VALUES (114, '黄十八', '13400134010', '数据分析师', '1990-10-07', 12000.00, '430422198808090908', 15, '123456', 2);
INSERT INTO `emp` VALUES (116, '吴二十', '13200132012', '系统管理员', '1985-01-02', 13500.00, '430422198808090908', 17, '123456', 2);
INSERT INTO `emp` VALUES (117, '郑二十一', '15197411631', '商务拓展经理', '1992-09-11', 12500.00, '430422198808090908', 18, '123456', 2);
INSERT INTO `emp` VALUES (205, '王二十二', '13000130014', '后勤主管', '1986-04-27', 9000.00, '430422198808090908', 19, '123456', 2);
INSERT INTO `emp` VALUES (207, 'admin', '18888888888', '超级管理员', '1986-04-27', 999999.00, NULL, 9, '123456', 1);
INSERT INTO `emp` VALUES (210, 'qmx', '15197411633', '待定', NULL, 0.00, '', NULL, '123456', 2);

SET FOREIGN_KEY_CHECKS = 1;
