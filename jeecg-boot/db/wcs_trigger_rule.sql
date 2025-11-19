-- ==============================================
-- WCS 任务触发条件配置系统 数据库表设计
-- ==============================================

-- 1. 触发规则主表
CREATE TABLE `wcs_trigger_rule` (
  `id` varchar(32) NOT NULL COMMENT '规则ID',
  `rule_name` varchar(100) NOT NULL COMMENT '规则名称',
  `rule_code` varchar(64) COMMENT '规则编码',
  `rule_description` varchar(500) COMMENT '规则描述',
  `data_source_type` varchar(50) NOT NULL COMMENT '数据源类型(user_command-用户指令,location-库位,task-任务)',
  `logic_operator` varchar(10) DEFAULT 'AND' COMMENT '顶层逻辑运算符(AND/OR)',
  `priority` int(11) DEFAULT 0 COMMENT '优先级(数值越大优先级越高)',
  `status` tinyint(1) DEFAULT 1 COMMENT '状态(0-禁用,1-启用)',
  `del_flag` tinyint(1) DEFAULT 0 COMMENT '删除标志(0-正常,1-已删除)',
  `create_by` varchar(32) COMMENT '创建人',
  `create_time` datetime COMMENT '创建时间',
  `update_by` varchar(32) COMMENT '更新人',
  `update_time` datetime COMMENT '更新时间',
  `tenant_id` int(11) COMMENT '租户ID',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uniq_wcs_rule_code` (`rule_code`),
  KEY `idx_wcs_rule_status` (`status`),
  KEY `idx_wcs_rule_data_source` (`data_source_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='WCS触发规则表';

-- 2. 条件分组表（支持嵌套的条件组）
CREATE TABLE `wcs_trigger_condition_group` (
  `id` varchar(32) NOT NULL COMMENT '分组ID',
  `rule_id` varchar(32) NOT NULL COMMENT '规则ID',
  `parent_group_id` varchar(32) COMMENT '父分组ID(为空表示顶层分组)',
  `group_name` varchar(100) COMMENT '分组名称',
  `logic_operator` varchar(10) DEFAULT 'AND' COMMENT '组内逻辑运算符(AND/OR)',
  `sort_order` int(11) DEFAULT 0 COMMENT '排序号',
  `del_flag` tinyint(1) DEFAULT 0 COMMENT '删除标志',
  `create_by` varchar(32) COMMENT '创建人',
  `create_time` datetime COMMENT '创建时间',
  `update_by` varchar(32) COMMENT '更新人',
  `update_time` datetime COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_wcs_group_rule` (`rule_id`),
  KEY `idx_wcs_group_parent` (`parent_group_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='WCS触发条件分组表';

-- 3. 触发条件表
CREATE TABLE `wcs_trigger_condition` (
  `id` varchar(32) NOT NULL COMMENT '条件ID',
  `rule_id` varchar(32) NOT NULL COMMENT '规则ID',
  `group_id` varchar(32) COMMENT '所属分组ID',
  `condition_name` varchar(100) COMMENT '条件名称',
  `data_source_type` varchar(50) NOT NULL COMMENT '数据源类型(user_command/location/task)',
  `field_name` varchar(100) NOT NULL COMMENT '字段名称',
  `field_label` varchar(100) COMMENT '字段显示名',
  `operator` varchar(20) NOT NULL COMMENT '比较运算符(eq/ne/gt/lt/ge/le/like/in/not_in/is_null/is_not_null)',
  `field_value` varchar(500) COMMENT '比较值',
  `field_value_type` varchar(20) DEFAULT 'string' COMMENT '值类型(string/number/date/boolean/list)',
  `sort_order` int(11) DEFAULT 0 COMMENT '排序号',
  `del_flag` tinyint(1) DEFAULT 0 COMMENT '删除标志',
  `create_by` varchar(32) COMMENT '创建人',
  `create_time` datetime COMMENT '创建时间',
  `update_by` varchar(32) COMMENT '更新人',
  `update_time` datetime COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_wcs_condition_rule` (`rule_id`),
  KEY `idx_wcs_condition_group` (`group_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='WCS触发条件表';

-- 4. 触发动作表
CREATE TABLE `wcs_trigger_action` (
  `id` varchar(32) NOT NULL COMMENT '动作ID',
  `rule_id` varchar(32) NOT NULL COMMENT '规则ID',
  `action_type` varchar(50) NOT NULL COMMENT '动作类型(create_task-创建任务,update_status-更新状态,send_message-发送消息)',
  `action_name` varchar(100) COMMENT '动作名称',
  `action_config` text COMMENT '动作配置(JSON格式)',
  `sort_order` int(11) DEFAULT 0 COMMENT '排序号',
  `del_flag` tinyint(1) DEFAULT 0 COMMENT '删除标志',
  `create_by` varchar(32) COMMENT '创建人',
  `create_time` datetime COMMENT '创建时间',
  `update_by` varchar(32) COMMENT '更新人',
  `update_time` datetime COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_wcs_action_rule` (`rule_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='WCS触发动作表';

-- 5. 数据源字段配置表（用于动态获取可配置的字段列表）
CREATE TABLE `wcs_data_source_field` (
  `id` varchar(32) NOT NULL COMMENT '字段ID',
  `data_source_type` varchar(50) NOT NULL COMMENT '数据源类型',
  `field_name` varchar(100) NOT NULL COMMENT '字段名称',
  `field_label` varchar(100) NOT NULL COMMENT '字段显示名',
  `field_type` varchar(20) NOT NULL COMMENT '字段类型(string/number/date/boolean)',
  `dict_code` varchar(100) COMMENT '字典编码(用于下拉选择)',
  `is_required` tinyint(1) DEFAULT 0 COMMENT '是否必填',
  `sort_order` int(11) DEFAULT 0 COMMENT '排序号',
  `status` tinyint(1) DEFAULT 1 COMMENT '状态',
  `del_flag` tinyint(1) DEFAULT 0 COMMENT '删除标志',
  `create_by` varchar(32) COMMENT '创建人',
  `create_time` datetime COMMENT '创建时间',
  `update_by` varchar(32) COMMENT '更新人',
  `update_time` datetime COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uniq_wcs_field` (`data_source_type`, `field_name`),
  KEY `idx_wcs_field_source` (`data_source_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='WCS数据源字段配置表';

-- 6. 规则执行日志表
CREATE TABLE `wcs_trigger_log` (
  `id` varchar(32) NOT NULL COMMENT '日志ID',
  `rule_id` varchar(32) NOT NULL COMMENT '规则ID',
  `rule_name` varchar(100) COMMENT '规则名称',
  `trigger_data` text COMMENT '触发数据(JSON)',
  `condition_result` text COMMENT '条件评估结果(JSON)',
  `action_result` text COMMENT '动作执行结果(JSON)',
  `execute_status` tinyint(1) COMMENT '执行状态(0-失败,1-成功)',
  `error_message` varchar(1000) COMMENT '错误信息',
  `execute_time` datetime COMMENT '执行时间',
  `execute_duration` int(11) COMMENT '执行耗时(毫秒)',
  `create_time` datetime COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_wcs_log_rule` (`rule_id`),
  KEY `idx_wcs_log_time` (`execute_time`),
  KEY `idx_wcs_log_status` (`execute_status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='WCS触发规则执行日志表';

-- ==============================================
-- 初始化数据源字段配置
-- ==============================================

-- 用户指令字段
INSERT INTO `wcs_data_source_field` (`id`, `data_source_type`, `field_name`, `field_label`, `field_type`, `dict_code`, `sort_order`, `status`, `del_flag`, `create_time`) VALUES
('1001', 'user_command', 'command_type', '指令类型', 'string', 'wcs_command_type', 1, 1, 0, NOW()),
('1002', 'user_command', 'command_status', '指令状态', 'string', 'wcs_command_status', 2, 1, 0, NOW()),
('1003', 'user_command', 'priority', '优先级', 'number', NULL, 3, 1, 0, NOW()),
('1004', 'user_command', 'source_location', '源库位', 'string', NULL, 4, 1, 0, NOW()),
('1005', 'user_command', 'target_location', '目标库位', 'string', NULL, 5, 1, 0, NOW()),
('1006', 'user_command', 'create_time', '创建时间', 'date', NULL, 6, 1, 0, NOW());

-- 库位字段
INSERT INTO `wcs_data_source_field` (`id`, `data_source_type`, `field_name`, `field_label`, `field_type`, `dict_code`, `sort_order`, `status`, `del_flag`, `create_time`) VALUES
('2001', 'location', 'location_code', '库位编码', 'string', NULL, 1, 1, 0, NOW()),
('2002', 'location', 'location_type', '库位类型', 'string', 'wcs_location_type', 2, 1, 0, NOW()),
('2003', 'location', 'location_status', '库位状态', 'string', 'wcs_location_status', 3, 1, 0, NOW()),
('2004', 'location', 'is_empty', '是否为空', 'boolean', NULL, 4, 1, 0, NOW()),
('2005', 'location', 'current_quantity', '当前数量', 'number', NULL, 5, 1, 0, NOW()),
('2006', 'location', 'max_capacity', '最大容量', 'number', NULL, 6, 1, 0, NOW()),
('2007', 'location', 'warehouse_code', '仓库编码', 'string', NULL, 7, 1, 0, NOW()),
('2008', 'location', 'zone_code', '区域编码', 'string', NULL, 8, 1, 0, NOW());

-- 任务字段
INSERT INTO `wcs_data_source_field` (`id`, `data_source_type`, `field_name`, `field_label`, `field_type`, `dict_code`, `sort_order`, `status`, `del_flag`, `create_time`) VALUES
('3001', 'task', 'task_type', '任务类型', 'string', 'wcs_task_type', 1, 1, 0, NOW()),
('3002', 'task', 'task_status', '任务状态', 'string', 'wcs_task_status', 2, 1, 0, NOW()),
('3003', 'task', 'priority', '优先级', 'number', NULL, 3, 1, 0, NOW()),
('3004', 'task', 'source_location', '源库位', 'string', NULL, 4, 1, 0, NOW()),
('3005', 'task', 'target_location', '目标库位', 'string', NULL, 5, 1, 0, NOW()),
('3006', 'task', 'equipment_code', '设备编码', 'string', NULL, 6, 1, 0, NOW()),
('3007', 'task', 'container_code', '容器编码', 'string', NULL, 7, 1, 0, NOW()),
('3008', 'task', 'create_time', '创建时间', 'date', NULL, 8, 1, 0, NOW()),
('3009', 'task', 'complete_time', '完成时间', 'date', NULL, 9, 1, 0, NOW());

-- ==============================================
-- 字典数据
-- ==============================================

-- 数据源类型字典
INSERT INTO `sys_dict` (`id`, `dict_name`, `dict_code`, `description`, `del_flag`, `create_by`, `create_time`, `type`, `tenant_id`) VALUES
('wcs_data_source_type_dict', '数据源类型', 'wcs_data_source_type', 'WCS数据源类型', 0, 'admin', NOW(), 0, 0);

INSERT INTO `sys_dict_item` (`id`, `dict_id`, `item_text`, `item_value`, `description`, `sort_order`, `status`, `create_by`, `create_time`) VALUES
('wcs_dst_1', 'wcs_data_source_type_dict', '用户指令', 'user_command', '用户从PDA下发的任务指令', 1, 1, 'admin', NOW()),
('wcs_dst_2', 'wcs_data_source_type_dict', '库位', 'location', '库位及其库存状态和属性', 2, 1, 'admin', NOW()),
('wcs_dst_3', 'wcs_data_source_type_dict', '任务', 'task', '任务的状态和属性', 3, 1, 'admin', NOW());

-- 比较运算符字典
INSERT INTO `sys_dict` (`id`, `dict_name`, `dict_code`, `description`, `del_flag`, `create_by`, `create_time`, `type`, `tenant_id`) VALUES
('wcs_operator_dict', '比较运算符', 'wcs_condition_operator', 'WCS条件比较运算符', 0, 'admin', NOW(), 0, 0);

INSERT INTO `sys_dict_item` (`id`, `dict_id`, `item_text`, `item_value`, `description`, `sort_order`, `status`, `create_by`, `create_time`) VALUES
('wcs_op_1', 'wcs_operator_dict', '等于', 'eq', '等于', 1, 1, 'admin', NOW()),
('wcs_op_2', 'wcs_operator_dict', '不等于', 'ne', '不等于', 2, 1, 'admin', NOW()),
('wcs_op_3', 'wcs_operator_dict', '大于', 'gt', '大于', 3, 1, 'admin', NOW()),
('wcs_op_4', 'wcs_operator_dict', '小于', 'lt', '小于', 4, 1, 'admin', NOW()),
('wcs_op_5', 'wcs_operator_dict', '大于等于', 'ge', '大于等于', 5, 1, 'admin', NOW()),
('wcs_op_6', 'wcs_operator_dict', '小于等于', 'le', '小于等于', 6, 1, 'admin', NOW()),
('wcs_op_7', 'wcs_operator_dict', '包含', 'like', '包含', 7, 1, 'admin', NOW()),
('wcs_op_8', 'wcs_operator_dict', '在列表中', 'in', '在列表中', 8, 1, 'admin', NOW()),
('wcs_op_9', 'wcs_operator_dict', '不在列表中', 'not_in', '不在列表中', 9, 1, 'admin', NOW()),
('wcs_op_10', 'wcs_operator_dict', '为空', 'is_null', '为空', 10, 1, 'admin', NOW()),
('wcs_op_11', 'wcs_operator_dict', '不为空', 'is_not_null', '不为空', 11, 1, 'admin', NOW());

-- 逻辑运算符字典
INSERT INTO `sys_dict` (`id`, `dict_name`, `dict_code`, `description`, `del_flag`, `create_by`, `create_time`, `type`, `tenant_id`) VALUES
('wcs_logic_operator_dict', '逻辑运算符', 'wcs_logic_operator', 'WCS逻辑运算符', 0, 'admin', NOW(), 0, 0);

INSERT INTO `sys_dict_item` (`id`, `dict_id`, `item_text`, `item_value`, `description`, `sort_order`, `status`, `create_by`, `create_time`) VALUES
('wcs_lo_1', 'wcs_logic_operator_dict', '并且', 'AND', '所有条件都必须满足', 1, 1, 'admin', NOW()),
('wcs_lo_2', 'wcs_logic_operator_dict', '或者', 'OR', '满足任一条件即可', 2, 1, 'admin', NOW());

-- 任务类型字典
INSERT INTO `sys_dict` (`id`, `dict_name`, `dict_code`, `description`, `del_flag`, `create_by`, `create_time`, `type`, `tenant_id`) VALUES
('wcs_task_type_dict', '任务类型', 'wcs_task_type', 'WCS任务类型', 0, 'admin', NOW(), 0, 0);

INSERT INTO `sys_dict_item` (`id`, `dict_id`, `item_text`, `item_value`, `description`, `sort_order`, `status`, `create_by`, `create_time`) VALUES
('wcs_tt_1', 'wcs_task_type_dict', '入库任务', 'inbound', '入库任务', 1, 1, 'admin', NOW()),
('wcs_tt_2', 'wcs_task_type_dict', '出库任务', 'outbound', '出库任务', 2, 1, 'admin', NOW()),
('wcs_tt_3', 'wcs_task_type_dict', '移库任务', 'transfer', '移库任务', 3, 1, 'admin', NOW()),
('wcs_tt_4', 'wcs_task_type_dict', '换托搬运任务', 'pallet_transfer', '换托搬运任务', 4, 1, 'admin', NOW()),
('wcs_tt_5', 'wcs_task_type_dict', '盘点任务', 'inventory', '盘点任务', 5, 1, 'admin', NOW());

-- 任务状态字典
INSERT INTO `sys_dict` (`id`, `dict_name`, `dict_code`, `description`, `del_flag`, `create_by`, `create_time`, `type`, `tenant_id`) VALUES
('wcs_task_status_dict', '任务状态', 'wcs_task_status', 'WCS任务状态', 0, 'admin', NOW(), 0, 0);

INSERT INTO `sys_dict_item` (`id`, `dict_id`, `item_text`, `item_value`, `description`, `sort_order`, `status`, `create_by`, `create_time`) VALUES
('wcs_ts_1', 'wcs_task_status_dict', '待执行', 'pending', '待执行', 1, 1, 'admin', NOW()),
('wcs_ts_2', 'wcs_task_status_dict', '执行中', 'running', '执行中', 2, 1, 'admin', NOW()),
('wcs_ts_3', 'wcs_task_status_dict', '已完成', 'completed', '已完成', 3, 1, 'admin', NOW()),
('wcs_ts_4', 'wcs_task_status_dict', '已取消', 'cancelled', '已取消', 4, 1, 'admin', NOW()),
('wcs_ts_5', 'wcs_task_status_dict', '异常', 'error', '异常', 5, 1, 'admin', NOW());

-- 动作类型字典
INSERT INTO `sys_dict` (`id`, `dict_name`, `dict_code`, `description`, `del_flag`, `create_by`, `create_time`, `type`, `tenant_id`) VALUES
('wcs_action_type_dict', '动作类型', 'wcs_action_type', 'WCS触发动作类型', 0, 'admin', NOW(), 0, 0);

INSERT INTO `sys_dict_item` (`id`, `dict_id`, `item_text`, `item_value`, `description`, `sort_order`, `status`, `create_by`, `create_time`) VALUES
('wcs_at_1', 'wcs_action_type_dict', '创建任务', 'create_task', '创建新任务', 1, 1, 'admin', NOW()),
('wcs_at_2', 'wcs_action_type_dict', '更新状态', 'update_status', '更新数据状态', 2, 1, 'admin', NOW()),
('wcs_at_3', 'wcs_action_type_dict', '发送消息', 'send_message', '发送通知消息', 3, 1, 'admin', NOW()),
('wcs_at_4', 'wcs_action_type_dict', '调用接口', 'call_api', '调用外部接口', 4, 1, 'admin', NOW());
