/*
 Navicat Premium Data Transfer

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 100427 (10.4.27-MariaDB)
 Source Host           : localhost:3306
 Source Schema         : sik_new_141023

 Target Server Type    : MySQL
 Target Server Version : 100427 (10.4.27-MariaDB)
 File Encoding         : 65001

 Date: 16/01/2025 19:57:47
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for discharge_planning_customrsms
-- ----------------------------
DROP TABLE IF EXISTS `discharge_planning_customrsms`;
CREATE TABLE `discharge_planning_customrsms`  (
  `no_rawat` varchar(17) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL,
  `tanggal_a1` datetime NULL DEFAULT NULL,
  `nip_a1` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_a2` datetime NULL DEFAULT NULL,
  `nip_a2` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_b1` datetime NULL DEFAULT NULL,
  `nip_b1` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_b2` datetime NULL DEFAULT NULL,
  `nip_b2` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_b3` datetime NULL DEFAULT NULL,
  `nip_b3` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_b4` datetime NULL DEFAULT NULL,
  `nip_b4` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_b5` datetime NULL DEFAULT NULL,
  `nip_b5` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_b6` datetime NULL DEFAULT NULL,
  `nip_b6` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_b7` datetime NULL DEFAULT NULL,
  `nip_b7` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_b8` datetime NULL DEFAULT NULL,
  `nip_b8` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_b9` datetime NULL DEFAULT NULL,
  `nip_b9` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_b10` datetime NULL DEFAULT NULL,
  `nip_b10` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_b11` datetime NULL DEFAULT NULL,
  `nip_b11` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_b12` datetime NULL DEFAULT NULL,
  `nip_b12` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_c1` datetime NULL DEFAULT NULL,
  `nip_c1` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_c2` datetime NULL DEFAULT NULL,
  `nip_c2` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_c3` datetime NULL DEFAULT NULL,
  `nip_c3` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_c4` datetime NULL DEFAULT NULL,
  `nip_c4` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_c5` datetime NULL DEFAULT NULL,
  `nip_c5` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_c6` datetime NULL DEFAULT NULL,
  `nip_c6` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_c7` datetime NULL DEFAULT NULL,
  `nip_c7` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_c8` datetime NULL DEFAULT NULL,
  `nip_c8` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `tanggal_c9` datetime NULL DEFAULT NULL,
  `nip_c9` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  PRIMARY KEY (`no_rawat`) USING BTREE,
  INDEX `discharge_planning_petugas`(`nip_a1` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_3`(`nip_a2` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_4`(`nip_b1` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_5`(`nip_b2` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_6`(`nip_b3` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_7`(`nip_b4` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_8`(`nip_b5` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_9`(`nip_b6` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_10`(`nip_b7` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_11`(`nip_b8` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_12`(`nip_b9` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_13`(`nip_b10` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_14`(`nip_b11` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_15`(`nip_b12` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_16`(`nip_c1` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_17`(`nip_c2` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_18`(`nip_c3` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_19`(`nip_c4` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_20`(`nip_c5` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_21`(`nip_c6` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_22`(`nip_c7` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_23`(`nip_c8` ASC) USING BTREE,
  INDEX `discharge_planning_customrsms_ibfk_24`(`nip_c9` ASC) USING BTREE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_10` FOREIGN KEY (`nip_b7`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_11` FOREIGN KEY (`nip_b8`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_12` FOREIGN KEY (`nip_b9`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_13` FOREIGN KEY (`nip_b10`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_14` FOREIGN KEY (`nip_b11`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_15` FOREIGN KEY (`nip_b12`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_16` FOREIGN KEY (`nip_c1`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_17` FOREIGN KEY (`nip_c2`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_18` FOREIGN KEY (`nip_c3`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_19` FOREIGN KEY (`nip_c4`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_2` FOREIGN KEY (`nip_a1`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_20` FOREIGN KEY (`nip_c5`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_21` FOREIGN KEY (`nip_c6`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_22` FOREIGN KEY (`nip_c7`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_23` FOREIGN KEY (`nip_c8`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_24` FOREIGN KEY (`nip_c9`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_3` FOREIGN KEY (`nip_a2`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_4` FOREIGN KEY (`nip_b1`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_5` FOREIGN KEY (`nip_b2`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_6` FOREIGN KEY (`nip_b3`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_7` FOREIGN KEY (`nip_b4`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_8` FOREIGN KEY (`nip_b5`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `discharge_planning_customrsms_ibfk_9` FOREIGN KEY (`nip_b6`) REFERENCES `pegawai` (`nik`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;
