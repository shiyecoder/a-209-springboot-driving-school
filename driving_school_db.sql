/*
 Navicat Premium Dump SQL

 Source Server         : local
 Source Server Type    : MySQL
 Source Server Version : 80041 (8.0.41)
 Source Host           : localhost:3306
 Source Schema         : driving_school_db

 Target Server Type    : MySQL
 Target Server Version : 80041 (8.0.41)
 File Encoding         : 65001

 Date: 09/01/2026 20:15:41
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for appointments
-- ----------------------------
DROP TABLE IF EXISTS `appointments`;
CREATE TABLE `appointments`  (
  `appointment_id` int NOT NULL AUTO_INCREMENT COMMENT '预约ID',
  `student_id` int NOT NULL COMMENT '学员ID（外键）',
  `coach_id` int NOT NULL COMMENT '教练ID（外键）',
  `course_type_id` int NOT NULL COMMENT '课程类型ID（外键）',
  `field_id` int NULL DEFAULT NULL COMMENT '场地ID（外键）',
  `appointment_date` date NOT NULL COMMENT '预约日期',
  `start_time` time NOT NULL COMMENT '预约开始时间',
  `end_time` time NOT NULL COMMENT '预约结束时间',
  `appointment_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '待确认' COMMENT '预约状态（待确认/已确认/已完成/已取消）',
  `cancel_reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '取消原因',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`appointment_id`) USING BTREE,
  INDEX `course_type_id`(`course_type_id` ASC) USING BTREE,
  INDEX `field_id`(`field_id` ASC) USING BTREE,
  INDEX `idx_student_appointment`(`student_id` ASC, `appointment_date` ASC) USING BTREE,
  INDEX `idx_coach_appointment`(`coach_id` ASC, `appointment_date` ASC) USING BTREE,
  INDEX `idx_appointment_status`(`appointment_status` ASC) USING BTREE,
  INDEX `idx_appointment_date`(`appointment_date` ASC) USING BTREE,
  CONSTRAINT `appointments_ibfk_1` FOREIGN KEY (`student_id`) REFERENCES `students` (`student_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `appointments_ibfk_2` FOREIGN KEY (`coach_id`) REFERENCES `coaches` (`coach_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `appointments_ibfk_3` FOREIGN KEY (`course_type_id`) REFERENCES `course_types` (`course_type_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `appointments_ibfk_4` FOREIGN KEY (`field_id`) REFERENCES `training_fields` (`field_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '课程预约表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of appointments
-- ----------------------------
INSERT INTO `appointments` VALUES (1, 1, 1, 2, 1, '2024-03-15', '09:00:00', '11:00:00', '已确认', NULL, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `appointments` VALUES (2, 1, 1, 2, 1, '2024-03-16', '14:00:00', '16:00:00', '待确认', NULL, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `appointments` VALUES (3, 2, 2, 2, 2, '2024-03-15', '10:00:00', '12:00:00', '已确认', NULL, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `appointments` VALUES (4, 3, 1, 3, 3, '2024-03-17', '08:00:00', '10:00:00', '已确认', NULL, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `appointments` VALUES (5, 3, 1, 3, 3, '2024-03-18', '14:00:00', '16:00:00', '待确认', NULL, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `appointments` VALUES (6, 4, 3, 2, 1, '2024-03-16', '09:00:00', '11:00:00', '已确认', NULL, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `appointments` VALUES (7, 6, 2, 3, 3, '2024-03-14', '08:00:00', '10:00:00', '已完成', NULL, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `appointments` VALUES (8, 7, 4, 3, 3, '2024-03-17', '10:00:00', '12:00:00', '已确认', NULL, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `appointments` VALUES (9, 8, 3, 2, 2, '2024-03-16', '14:00:00', '16:00:00', '待确认', NULL, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `appointments` VALUES (10, 9, 1, 1, NULL, '2024-03-18', '09:00:00', '11:00:00', '待确认', NULL, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `appointments` VALUES (11, 1, 1, 1, 1, '2026-01-10', '09:31:00', '10:31:00', '待确认', NULL, '2026-01-09 09:31:50', '2026-01-09 09:31:50');

-- ----------------------------
-- Table structure for attendance
-- ----------------------------
DROP TABLE IF EXISTS `attendance`;
CREATE TABLE `attendance`  (
  `attendance_id` int NOT NULL AUTO_INCREMENT COMMENT '考勤ID',
  `appointment_id` int NOT NULL COMMENT '预约ID（外键）',
  `student_id` int NOT NULL COMMENT '学员ID（外键）',
  `coach_id` int NOT NULL COMMENT '教练ID（外键）',
  `attendance_date` date NOT NULL COMMENT '考勤日期',
  `attendance_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '考勤状态（到场/缺席/迟到）',
  `check_in_time` datetime NULL DEFAULT NULL COMMENT '签到时间',
  `check_out_time` datetime NULL DEFAULT NULL COMMENT '签退时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`attendance_id`) USING BTREE,
  INDEX `appointment_id`(`appointment_id` ASC) USING BTREE,
  INDEX `idx_student_attendance`(`student_id` ASC, `attendance_date` ASC) USING BTREE,
  INDEX `idx_coach_attendance`(`coach_id` ASC, `attendance_date` ASC) USING BTREE,
  INDEX `idx_attendance_date`(`attendance_date` ASC) USING BTREE,
  CONSTRAINT `attendance_ibfk_1` FOREIGN KEY (`appointment_id`) REFERENCES `appointments` (`appointment_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `attendance_ibfk_2` FOREIGN KEY (`student_id`) REFERENCES `students` (`student_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `attendance_ibfk_3` FOREIGN KEY (`coach_id`) REFERENCES `coaches` (`coach_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '考勤表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of attendance
-- ----------------------------
INSERT INTO `attendance` VALUES (1, 1, 1, 1, '2024-03-10', '到场', '2024-03-10 09:05:00', '2024-03-10 11:00:00', '按时到达', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `attendance` VALUES (2, 2, 2, 2, '2024-03-11', '到场', '2024-03-11 10:02:00', '2024-03-11 12:00:00', '按时到达', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `attendance` VALUES (3, 3, 3, 1, '2024-03-12', '迟到', '2024-03-12 08:15:00', '2024-03-12 10:00:00', '迟到15分钟', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `attendance` VALUES (4, 4, 4, 3, '2024-03-13', '到场', '2024-03-13 09:00:00', '2024-03-13 11:00:00', '按时到达', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `attendance` VALUES (5, 7, 6, 2, '2024-03-14', '到场', '2024-03-14 08:00:00', '2024-03-14 10:00:00', '按时到达，表现优秀', '2026-01-08 15:59:01', '2026-01-08 15:59:01');

-- ----------------------------
-- Table structure for coach_schedules
-- ----------------------------
DROP TABLE IF EXISTS `coach_schedules`;
CREATE TABLE `coach_schedules`  (
  `schedule_id` int NOT NULL AUTO_INCREMENT COMMENT '安排ID',
  `coach_id` int NOT NULL COMMENT '教练ID（外键）',
  `course_type_id` int NOT NULL COMMENT '课程类型ID（外键）',
  `field_id` int NULL DEFAULT NULL COMMENT '场地ID（外键）',
  `schedule_date` date NOT NULL COMMENT '安排日期',
  `start_time` time NOT NULL COMMENT '开始时间',
  `end_time` time NOT NULL COMMENT '结束时间',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '可用' COMMENT '状态（可用/已预约/已取消）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`schedule_id`) USING BTREE,
  INDEX `course_type_id`(`course_type_id` ASC) USING BTREE,
  INDEX `field_id`(`field_id` ASC) USING BTREE,
  INDEX `idx_coach_schedule`(`coach_id` ASC, `schedule_date` ASC) USING BTREE,
  INDEX `idx_schedule_status`(`status` ASC) USING BTREE,
  INDEX `idx_schedule_date`(`schedule_date` ASC) USING BTREE,
  CONSTRAINT `coach_schedules_ibfk_1` FOREIGN KEY (`coach_id`) REFERENCES `coaches` (`coach_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `coach_schedules_ibfk_2` FOREIGN KEY (`course_type_id`) REFERENCES `course_types` (`course_type_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `coach_schedules_ibfk_3` FOREIGN KEY (`field_id`) REFERENCES `training_fields` (`field_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '教练课程安排表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of coach_schedules
-- ----------------------------
INSERT INTO `coach_schedules` VALUES (1, 1, 2, 1, '2024-03-20', '09:00:00', '11:00:00', '可用', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `coach_schedules` VALUES (2, 1, 2, 1, '2024-03-20', '14:00:00', '16:00:00', '可用', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `coach_schedules` VALUES (3, 1, 3, 3, '2024-03-21', '08:00:00', '10:00:00', '可用', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `coach_schedules` VALUES (4, 2, 2, 2, '2024-03-20', '10:00:00', '12:00:00', '可用', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `coach_schedules` VALUES (5, 2, 2, 2, '2024-03-21', '14:00:00', '16:00:00', '可用', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `coach_schedules` VALUES (6, 3, 2, 1, '2024-03-20', '09:00:00', '11:00:00', '可用', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `coach_schedules` VALUES (7, 3, 2, 1, '2024-03-21', '14:00:00', '16:00:00', '已预约', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `coach_schedules` VALUES (8, 4, 3, 3, '2024-03-20', '10:00:00', '12:00:00', '可用', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `coach_schedules` VALUES (9, 4, 3, 3, '2024-03-21', '14:00:00', '16:00:00', '可用', '2026-01-08 15:59:02', '2026-01-08 15:59:02');

-- ----------------------------
-- Table structure for coaches
-- ----------------------------
DROP TABLE IF EXISTS `coaches`;
CREATE TABLE `coaches`  (
  `coach_id` int NOT NULL AUTO_INCREMENT COMMENT '教练ID',
  `user_id` int NOT NULL COMMENT '用户ID（外键）',
  `coach_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '教练编号',
  `gender` tinyint NULL DEFAULT NULL COMMENT '性别（1-男，2-女）',
  `age` int NULL DEFAULT NULL COMMENT '年龄',
  `certificate_number` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '资质证书编号',
  `certification_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '待审核' COMMENT '资质审核状态（待审核/已通过/已拒绝）',
  `audit_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `auditor_id` int NULL DEFAULT NULL COMMENT '审核人（管理员ID，外键）',
  `hire_date` date NULL DEFAULT NULL COMMENT '入职时间',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '在职' COMMENT '状态（在职/离职）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`coach_id`) USING BTREE,
  UNIQUE INDEX `user_id`(`user_id` ASC) USING BTREE,
  UNIQUE INDEX `coach_number`(`coach_number` ASC) USING BTREE,
  INDEX `auditor_id`(`auditor_id` ASC) USING BTREE,
  INDEX `idx_coach_number`(`coach_number` ASC) USING BTREE,
  INDEX `idx_certification_status`(`certification_status` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  CONSTRAINT `coaches_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `coaches_ibfk_2` FOREIGN KEY (`auditor_id`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '教练表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of coaches
-- ----------------------------
INSERT INTO `coaches` VALUES (1, 3, 'COACH2024001', 1, 38, 'CERT2024001', '已通过', '2026-01-08 15:59:01', 1, '2020-01-15', '在职', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `coaches` VALUES (2, 4, 'COACH2024002', 1, 35, 'CERT2024002', '已通过', '2026-01-08 15:59:01', 1, '2020-03-20', '在职', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `coaches` VALUES (3, 5, 'COACH2024003', 2, 32, 'CERT2024003', '已通过', '2026-01-08 15:59:01', 1, '2021-05-10', '在职', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `coaches` VALUES (4, 6, 'COACH2024004', 1, 40, 'CERT2024004', '已通过', '2026-01-08 15:59:01', 1, '2019-08-15', '在职', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `coaches` VALUES (5, 7, 'COACH2024005', 1, 36, 'CERT2024005', '待审核', NULL, NULL, '2024-01-10', '在职', '2026-01-08 15:59:01', '2026-01-08 15:59:01');

-- ----------------------------
-- Table structure for course_types
-- ----------------------------
DROP TABLE IF EXISTS `course_types`;
CREATE TABLE `course_types`  (
  `course_type_id` int NOT NULL AUTO_INCREMENT COMMENT '课程类型ID',
  `course_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '课程名称（科目一/科目二/科目三/科目四）',
  `course_description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '课程描述',
  `course_duration` decimal(10, 2) NULL DEFAULT NULL COMMENT '课程时长（小时）',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（1-启用，0-禁用）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`course_type_id`) USING BTREE,
  UNIQUE INDEX `course_name`(`course_name` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '课程类型表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of course_types
-- ----------------------------
INSERT INTO `course_types` VALUES (1, '科目一', '道路交通安全法律、法规和相关知识考试', 0.00, 1, 1, '2026-01-08 15:58:56', '2026-01-08 15:58:56');
INSERT INTO `course_types` VALUES (2, '科目二', '场地驾驶技能考试', 0.00, 2, 1, '2026-01-08 15:58:56', '2026-01-08 15:58:56');
INSERT INTO `course_types` VALUES (3, '科目三', '道路驾驶技能考试', 0.00, 3, 1, '2026-01-08 15:58:56', '2026-01-08 15:58:56');
INSERT INTO `course_types` VALUES (4, '科目四', '安全文明驾驶常识考试', 0.00, 4, 1, '2026-01-08 15:58:56', '2026-01-08 15:58:56');

-- ----------------------------
-- Table structure for exam_registrations
-- ----------------------------
DROP TABLE IF EXISTS `exam_registrations`;
CREATE TABLE `exam_registrations`  (
  `registration_id` int NOT NULL AUTO_INCREMENT COMMENT '报名ID',
  `exam_id` int NOT NULL COMMENT '考试ID（外键）',
  `student_id` int NOT NULL COMMENT '学员ID（外键）',
  `registration_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '报名时间',
  `registration_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '已报名' COMMENT '报名状态（已报名/已取消）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`registration_id`) USING BTREE,
  UNIQUE INDEX `uk_exam_student`(`exam_id` ASC, `student_id` ASC) USING BTREE,
  INDEX `idx_exam_registration`(`exam_id` ASC) USING BTREE,
  INDEX `idx_student_registration`(`student_id` ASC) USING BTREE,
  CONSTRAINT `exam_registrations_ibfk_1` FOREIGN KEY (`exam_id`) REFERENCES `exams` (`exam_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `exam_registrations_ibfk_2` FOREIGN KEY (`student_id`) REFERENCES `students` (`student_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '考试报名表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of exam_registrations
-- ----------------------------
INSERT INTO `exam_registrations` VALUES (1, 1, 1, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (2, 1, 2, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (3, 1, 3, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (4, 1, 4, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (5, 1, 6, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (6, 1, 7, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (7, 1, 8, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (8, 1, 9, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (9, 2, 1, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (10, 2, 2, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (11, 2, 3, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (12, 2, 4, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (13, 2, 6, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (14, 3, 3, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (15, 3, 6, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (16, 3, 7, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (17, 5, 6, '2026-01-08 15:59:01', '已报名', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exam_registrations` VALUES (18, 5, 1, '2026-01-09 09:31:57', '已报名', '2026-01-09 09:31:57', '2026-01-09 09:31:57');

-- ----------------------------
-- Table structure for exam_scores
-- ----------------------------
DROP TABLE IF EXISTS `exam_scores`;
CREATE TABLE `exam_scores`  (
  `score_id` int NOT NULL AUTO_INCREMENT COMMENT '成绩ID',
  `exam_id` int NOT NULL COMMENT '考试ID（外键）',
  `student_id` int NOT NULL COMMENT '学员ID（外键）',
  `score` decimal(5, 2) NULL DEFAULT NULL COMMENT '考试分数',
  `is_passed` tinyint NULL DEFAULT NULL COMMENT '是否通过（1-是，0-否）',
  `pass_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '未考试' COMMENT '考试通过状态（未考试/已通过/未通过）',
  `entry_time` datetime NULL DEFAULT NULL COMMENT '录入时间',
  `entry_person_id` int NULL DEFAULT NULL COMMENT '录入人（管理员ID，外键）',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`score_id`) USING BTREE,
  UNIQUE INDEX `uk_exam_student_score`(`exam_id` ASC, `student_id` ASC) USING BTREE,
  INDEX `entry_person_id`(`entry_person_id` ASC) USING BTREE,
  INDEX `idx_exam_score`(`exam_id` ASC) USING BTREE,
  INDEX `idx_student_score`(`student_id` ASC) USING BTREE,
  INDEX `idx_pass_status`(`pass_status` ASC) USING BTREE,
  CONSTRAINT `exam_scores_ibfk_1` FOREIGN KEY (`exam_id`) REFERENCES `exams` (`exam_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `exam_scores_ibfk_2` FOREIGN KEY (`student_id`) REFERENCES `students` (`student_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `exam_scores_ibfk_3` FOREIGN KEY (`entry_person_id`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 18 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '考试成绩表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of exam_scores
-- ----------------------------
INSERT INTO `exam_scores` VALUES (1, 1, 1, 95.00, 1, '已通过', '2024-03-20 11:00:00', 1, '成绩优秀', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (2, 1, 2, 92.00, 1, '已通过', '2024-03-20 11:00:00', 1, '成绩良好', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (3, 1, 3, 98.00, 1, '已通过', '2024-03-20 11:00:00', 1, '成绩优秀', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (4, 1, 4, 88.00, 1, '已通过', '2024-03-20 11:00:00', 1, '成绩良好', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (5, 1, 6, 96.00, 1, '已通过', '2024-03-20 11:00:00', 1, '成绩优秀', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (6, 1, 7, 90.00, 1, '已通过', '2024-03-20 11:00:00', 1, '成绩良好', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (7, 1, 8, 85.00, 1, '已通过', '2024-03-20 11:00:00', 1, '成绩合格', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (8, 1, 9, 82.00, 1, '已通过', '2024-03-20 11:00:00', 1, '成绩合格', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (9, 2, 1, 90.00, 1, '已通过', '2024-03-25 13:00:00', 1, '成绩良好', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (10, 2, 2, 85.00, 1, '已通过', '2024-03-25 13:00:00', 1, '成绩合格', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (11, 2, 3, 95.00, 1, '已通过', '2024-03-25 13:00:00', 1, '成绩优秀', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (12, 2, 4, 80.00, 1, '已通过', '2024-03-25 13:00:00', 1, '成绩合格', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (13, 2, 6, 92.00, 1, '已通过', '2024-03-25 13:00:00', 1, '成绩良好', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (14, 3, 3, 88.00, 1, '已通过', '2024-03-28 18:00:00', 1, '成绩良好', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (15, 3, 6, 90.00, 1, '已通过', '2024-03-28 18:00:00', 1, '成绩良好', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (16, 3, 7, 85.00, 1, '已通过', '2024-03-28 18:00:00', 1, '成绩合格', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `exam_scores` VALUES (17, 5, 6, 94.00, 1, '已通过', '2024-04-15 11:00:00', 1, '成绩优秀，已结业', '2026-01-08 15:59:02', '2026-01-08 15:59:02');

-- ----------------------------
-- Table structure for exams
-- ----------------------------
DROP TABLE IF EXISTS `exams`;
CREATE TABLE `exams`  (
  `exam_id` int NOT NULL AUTO_INCREMENT COMMENT '考试ID',
  `exam_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '考试名称',
  `course_type_id` int NOT NULL COMMENT '课程类型ID（外键）',
  `exam_date` date NOT NULL COMMENT '考试日期',
  `start_time` time NOT NULL COMMENT '考试开始时间',
  `end_time` time NOT NULL COMMENT '考试结束时间',
  `exam_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '考试地点',
  `max_capacity` int NULL DEFAULT NULL COMMENT '考试人数上限',
  `registered_count` int NULL DEFAULT 0 COMMENT '已报名人数',
  `exam_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '报名中' COMMENT '考试状态（报名中/进行中/已结束）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`exam_id`) USING BTREE,
  INDEX `idx_exam_date`(`exam_date` ASC) USING BTREE,
  INDEX `idx_exam_status`(`exam_status` ASC) USING BTREE,
  INDEX `idx_course_type_exam`(`course_type_id` ASC) USING BTREE,
  CONSTRAINT `exams_ibfk_1` FOREIGN KEY (`course_type_id`) REFERENCES `course_types` (`course_type_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '考试表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of exams
-- ----------------------------
INSERT INTO `exams` VALUES (1, '2024年3月科目一考试', 1, '2024-03-20', '09:00:00', '10:30:00', '北京市朝阳区考试中心1号考场', 50, 8, '报名中', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exams` VALUES (2, '2024年3月科目二考试', 2, '2024-03-25', '08:00:00', '12:00:00', '北京市朝阳区考试中心2号考场', 30, 5, '报名中', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exams` VALUES (3, '2024年3月科目三考试', 3, '2024-03-28', '08:00:00', '17:00:00', '北京市朝阳区考试中心3号考场', 20, 3, '报名中', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exams` VALUES (4, '2024年4月科目一考试', 1, '2024-04-10', '09:00:00', '10:30:00', '北京市朝阳区考试中心1号考场', 50, 0, '报名中', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `exams` VALUES (5, '2024年4月科目四考试', 4, '2024-04-15', '09:00:00', '10:30:00', '北京市朝阳区考试中心1号考场', 40, 2, '报名中', '2026-01-08 15:59:01', '2026-01-09 09:31:57');

-- ----------------------------
-- Table structure for messages
-- ----------------------------
DROP TABLE IF EXISTS `messages`;
CREATE TABLE `messages`  (
  `message_id` int NOT NULL AUTO_INCREMENT COMMENT '消息ID',
  `receiver_id` int NOT NULL COMMENT '接收人ID（用户ID，外键）',
  `message_title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '消息标题',
  `message_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '消息内容',
  `message_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '消息类型（预约通知/考试通知/系统通知）',
  `related_business_id` int NULL DEFAULT NULL COMMENT '关联业务ID（预约ID/考试ID等）',
  `is_read` tinyint NULL DEFAULT 0 COMMENT '是否已读（1-是，0-否）',
  `read_time` datetime NULL DEFAULT NULL COMMENT '阅读时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`message_id`) USING BTREE,
  INDEX `idx_receiver_message`(`receiver_id` ASC, `is_read` ASC) USING BTREE,
  INDEX `idx_message_type`(`message_type` ASC) USING BTREE,
  INDEX `idx_create_time`(`create_time` ASC) USING BTREE,
  CONSTRAINT `messages_ibfk_1` FOREIGN KEY (`receiver_id`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '消息通知表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of messages
-- ----------------------------
INSERT INTO `messages` VALUES (1, 8, '预约成功通知', '您的课程预约已确认，预约时间：2024-03-15 09:00-11:00，教练：王教练，请准时到达。', '预约通知', 1, 0, NULL, '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `messages` VALUES (2, 9, '预约成功通知', '您的课程预约已确认，预约时间：2024-03-15 10:00-12:00，教练：李教练，请准时到达。', '预约通知', 2, 0, NULL, '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `messages` VALUES (3, 10, '考试报名成功', '您已成功报名2024年3月科目一考试，考试时间：2024-03-20 09:00-10:30，请提前30分钟到达考场。', '考试通知', 1, 0, NULL, '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `messages` VALUES (4, 8, '考试成绩通知', '您的科目一考试成绩：95分，已通过。恭喜您！', '考试通知', 1, 1, NULL, '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `messages` VALUES (5, 9, '考试成绩通知', '您的科目一考试成绩：92分，已通过。恭喜您！', '考试通知', 1, 1, NULL, '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `messages` VALUES (6, 10, '考试成绩通知', '您的科目一考试成绩：98分，已通过。恭喜您！', '考试通知', 1, 0, NULL, '2026-01-08 15:59:02', '2026-01-08 15:59:02');

-- ----------------------------
-- Table structure for notices
-- ----------------------------
DROP TABLE IF EXISTS `notices`;
CREATE TABLE `notices`  (
  `notice_id` int NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `notice_title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '公告标题',
  `notice_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '公告内容',
  `notice_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '公告类型（系统公告/考试通知/其他）',
  `publisher_id` int NULL DEFAULT NULL COMMENT '发布人（管理员ID，外键）',
  `publish_time` datetime NULL DEFAULT NULL COMMENT '发布时间',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '已发布' COMMENT '状态（已发布/已下架）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`notice_id`) USING BTREE,
  INDEX `publisher_id`(`publisher_id` ASC) USING BTREE,
  INDEX `idx_notice_type`(`notice_type` ASC) USING BTREE,
  INDEX `idx_notice_status`(`status` ASC) USING BTREE,
  INDEX `idx_publish_time`(`publish_time` ASC) USING BTREE,
  CONSTRAINT `notices_ibfk_1` FOREIGN KEY (`publisher_id`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统公告表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of notices
-- ----------------------------
INSERT INTO `notices` VALUES (1, '欢迎使用驾校管理系统', '欢迎各位学员和教练使用本系统。系统提供在线预约、考勤管理、考试报名等功能，请大家熟悉使用。', '系统公告', 1, '2026-01-08 15:59:02', '已发布', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `notices` VALUES (2, '2024年3月考试安排通知', '2024年3月考试安排如下：\n科目一：3月20日 09:00-10:30\n科目二：3月25日 08:00-12:00\n科目三：3月28日 08:00-17:00\n请各位学员及时报名。', '考试通知', 1, '2026-01-03 15:59:02', '已发布', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `notices` VALUES (3, '科目二训练场维护通知', '科目二训练场B区将于3月20日进行设备维护，预计维护时间1天。请各位学员合理安排训练时间，给您带来不便敬请谅解。', '培训通知', 1, '2026-01-05 15:59:02', '已发布', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `notices` VALUES (4, '新教练入职通知', '欢迎新教练陈教练加入我们的团队。陈教练拥有10年教学经验，擅长科目二和科目三教学。', '系统公告', 1, '2026-01-06 15:59:02', '已发布', '2026-01-08 15:59:02', '2026-01-08 15:59:02');
INSERT INTO `notices` VALUES (5, '清明节放假通知', '根据国家法定节假日安排，驾校将于4月4日-4月6日放假3天。放假期间暂停所有训练和考试安排，请各位学员提前做好安排。', '系统公告', 1, '2026-01-07 15:59:02', '已发布', '2026-01-08 15:59:02', '2026-01-08 15:59:02');

-- ----------------------------
-- Table structure for roles
-- ----------------------------
DROP TABLE IF EXISTS `roles`;
CREATE TABLE `roles`  (
  `role_id` int NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色名称（管理员/教练/学员）',
  `role_description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '角色描述',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`role_id`) USING BTREE,
  UNIQUE INDEX `role_name`(`role_name` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of roles
-- ----------------------------
INSERT INTO `roles` VALUES (1, '管理员', '系统管理员，拥有所有权限', '2026-01-08 15:58:56');
INSERT INTO `roles` VALUES (2, '教练', '驾校教练，负责教学和考勤管理', '2026-01-08 15:58:56');
INSERT INTO `roles` VALUES (3, '学员', '驾校学员，可以预约课程和报名考试', '2026-01-08 15:58:56');

-- ----------------------------
-- Table structure for student_progress
-- ----------------------------
DROP TABLE IF EXISTS `student_progress`;
CREATE TABLE `student_progress`  (
  `progress_id` int NOT NULL AUTO_INCREMENT COMMENT '进度ID',
  `student_id` int NOT NULL COMMENT '学员ID（外键）',
  `course_type_id` int NOT NULL COMMENT '课程类型ID（外键）',
  `learning_progress` decimal(5, 2) NULL DEFAULT 0.00 COMMENT '学习进度（百分比）',
  `learning_hours` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '学习时长（小时）',
  `last_update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
  PRIMARY KEY (`progress_id`) USING BTREE,
  UNIQUE INDEX `uk_student_course`(`student_id` ASC, `course_type_id` ASC) USING BTREE,
  INDEX `idx_student_id`(`student_id` ASC) USING BTREE,
  INDEX `idx_course_type_id`(`course_type_id` ASC) USING BTREE,
  CONSTRAINT `student_progress_ibfk_1` FOREIGN KEY (`student_id`) REFERENCES `students` (`student_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `student_progress_ibfk_2` FOREIGN KEY (`course_type_id`) REFERENCES `course_types` (`course_type_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '学员学习进度表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of student_progress
-- ----------------------------
INSERT INTO `student_progress` VALUES (1, 1, 1, 100.00, 12.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (2, 1, 2, 75.00, 20.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (3, 2, 1, 100.00, 10.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (4, 2, 2, 50.00, 15.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (5, 3, 1, 100.00, 11.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (6, 3, 2, 100.00, 25.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (7, 3, 3, 60.00, 18.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (8, 4, 1, 100.00, 12.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (9, 4, 2, 30.00, 10.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (10, 6, 1, 100.00, 10.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (11, 6, 2, 100.00, 24.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (12, 6, 3, 100.00, 30.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (13, 6, 4, 100.00, 8.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (14, 7, 1, 100.00, 11.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (15, 7, 2, 100.00, 26.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (16, 7, 3, 80.00, 22.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (17, 8, 1, 100.00, 10.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (18, 8, 2, 40.00, 12.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (19, 9, 1, 50.00, 6.00, '2026-01-08 15:59:01');
INSERT INTO `student_progress` VALUES (20, 10, 1, 20.00, 3.00, '2026-01-08 15:59:01');

-- ----------------------------
-- Table structure for students
-- ----------------------------
DROP TABLE IF EXISTS `students`;
CREATE TABLE `students`  (
  `student_id` int NOT NULL AUTO_INCREMENT COMMENT '学员ID',
  `user_id` int NOT NULL COMMENT '用户ID（外键）',
  `gender` tinyint NULL DEFAULT NULL COMMENT '性别（1-男，2-女）',
  `age` int NULL DEFAULT NULL COMMENT '年龄',
  `learning_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '待学' COMMENT '学习状态（待学/在学/结业）',
  `registration_date` date NULL DEFAULT NULL COMMENT '报名时间',
  `graduation_date` date NULL DEFAULT NULL COMMENT '结业时间',
  `remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`student_id`) USING BTREE,
  UNIQUE INDEX `user_id`(`user_id` ASC) USING BTREE,
  CONSTRAINT `students_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '学员表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of students
-- ----------------------------
INSERT INTO `students` VALUES (1, 8, 1, 22, '在学', '2024-01-15', NULL, '学习认真，进步很快', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `students` VALUES (2, 9, 2, 23, '在学', '2024-01-20', NULL, '科目二学习中', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `students` VALUES (3, 10, 1, 21, '在学', '2024-02-01', NULL, '科目三学习中', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `students` VALUES (4, 11, 2, 24, '在学', '2024-02-10', NULL, '科目二学习中', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `students` VALUES (5, 12, 1, 25, '待学', '2024-03-01', NULL, '刚报名，等待安排', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `students` VALUES (6, 13, 2, 22, '在学', '2024-01-25', NULL, '科目一已通过', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `students` VALUES (7, 14, 1, 23, '结业', '2023-06-01', '2024-01-20', '已通过所有科目，顺利结业', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `students` VALUES (8, 15, 2, 24, '在学', '2024-02-15', NULL, '科目三学习中', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `students` VALUES (9, 16, 1, 21, '在学', '2024-01-30', NULL, '科目二学习中', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `students` VALUES (10, 17, 2, 25, '在学', '2024-02-20', NULL, '科目一学习中', '2026-01-08 15:59:01', '2026-01-08 15:59:01');

-- ----------------------------
-- Table structure for training_fields
-- ----------------------------
DROP TABLE IF EXISTS `training_fields`;
CREATE TABLE `training_fields`  (
  `field_id` int NOT NULL AUTO_INCREMENT COMMENT '场地ID',
  `field_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '场地名称',
  `field_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '场地地址',
  `field_area` decimal(10, 2) NULL DEFAULT NULL COMMENT '场地面积（平方米）',
  `capacity` int NULL DEFAULT NULL COMMENT '可容纳人数',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '可用' COMMENT '状态（可用/维护中/停用）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`field_id`) USING BTREE,
  INDEX `idx_field_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '训练场地表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of training_fields
-- ----------------------------
INSERT INTO `training_fields` VALUES (1, '科目二训练场A区', '北京市朝阳区驾校路1号A区', 5000.00, 20, '可用', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `training_fields` VALUES (2, '科目二训练场B区', '北京市朝阳区驾校路1号B区', 4500.00, 18, '可用', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `training_fields` VALUES (3, '科目三训练场', '北京市朝阳区驾校路2号', 8000.00, 30, '可用', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `training_fields` VALUES (4, '综合训练场', '北京市朝阳区驾校路3号', 10000.00, 40, '可用', '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `training_fields` VALUES (5, '模拟训练场', '北京市朝阳区驾校路4号', 3000.00, 15, '维护中', '2026-01-08 15:59:01', '2026-01-08 15:59:01');

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `user_id` int NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码（加密）',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '手机号',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `id_card` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '身份证号',
  `role_id` int NOT NULL COMMENT '角色ID（外键）',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（1-启用，0-禁用）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `username`(`username` ASC) USING BTREE,
  UNIQUE INDEX `phone`(`phone` ASC) USING BTREE,
  UNIQUE INDEX `id_card`(`id_card` ASC) USING BTREE,
  INDEX `idx_username`(`username` ASC) USING BTREE,
  INDEX `idx_phone`(`phone` ASC) USING BTREE,
  INDEX `idx_id_card`(`id_card` ASC) USING BTREE,
  INDEX `idx_role_id`(`role_id` ASC) USING BTREE,
  CONSTRAINT `users_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `roles` (`role_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 18 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, 'admin', 'e10adc3949ba59abbe56e057f20f883e', '13800138000', 'admin@drivingschool.com', '系统管理员', '110101199001011234', 1, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (2, 'manager', 'e10adc3949ba59abbe56e057f20f883e', '13800138001', 'manager@drivingschool.com', '张经理', '110101199002021234', 1, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (3, 'coach001', 'e10adc3949ba59abbe56e057f20f883e', '13900139001', 'coach001@drivingschool.com', '王教练', '110101198501011234', 2, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (4, 'coach002', 'e10adc3949ba59abbe56e057f20f883e', '13900139002', 'coach002@drivingschool.com', '李教练', '110101198502021234', 2, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (5, 'coach003', 'e10adc3949ba59abbe56e057f20f883e', '13900139003', 'coach003@drivingschool.com', '张教练', '110101198503031234', 2, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (6, 'coach004', 'e10adc3949ba59abbe56e057f20f883e', '13900139004', 'coach004@drivingschool.com', '刘教练', '110101198504041234', 2, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (7, 'coach005', 'e10adc3949ba59abbe56e057f20f883e', '13900139005', 'coach005@drivingschool.com', '陈教练', '110101198505051234', 2, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (8, 'student001', 'e10adc3949ba59abbe56e057f20f883e', '15000150001', 'student001@example.com', '张三', '110101200001011234', 3, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (9, 'student002', 'e10adc3949ba59abbe56e057f20f883e', '15000150002', 'student002@example.com', '李四', '110101200002021234', 3, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (10, 'student003', 'e10adc3949ba59abbe56e057f20f883e', '15000150003', 'student003@example.com', '王五', '110101200003031234', 3, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (11, 'student004', 'e10adc3949ba59abbe56e057f20f883e', '15000150004', 'student004@example.com', '赵六', '110101200004041234', 3, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (12, 'student005', 'e10adc3949ba59abbe56e057f20f883e', '15000150005', 'student005@example.com', '钱七', '110101200005051234', 3, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (13, 'student006', 'e10adc3949ba59abbe56e057f20f883e', '15000150006', 'student006@example.com', '孙八', '110101200006061234', 3, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (14, 'student007', 'e10adc3949ba59abbe56e057f20f883e', '15000150007', 'student007@example.com', '周九', '110101200007071234', 3, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (15, 'student008', 'e10adc3949ba59abbe56e057f20f883e', '15000150008', 'student008@example.com', '吴十', '110101200008081234', 3, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (16, 'student009', 'e10adc3949ba59abbe56e057f20f883e', '15000150009', 'student009@example.com', '郑十一', '110101200009091234', 3, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');
INSERT INTO `users` VALUES (17, 'student010', 'e10adc3949ba59abbe56e057f20f883e', '15000150010', 'student010@example.com', '王十二', '110101200010101234', 3, 1, '2026-01-08 15:59:01', '2026-01-08 15:59:01');

SET FOREIGN_KEY_CHECKS = 1;
