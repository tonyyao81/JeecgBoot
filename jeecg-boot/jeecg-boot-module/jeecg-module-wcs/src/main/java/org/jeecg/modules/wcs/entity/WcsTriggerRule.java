package org.jeecg.modules.wcs.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * WCS触发规则表
 * @author jeecg-boot
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description = "WCS触发规则表")
@TableName("wcs_trigger_rule")
public class WcsTriggerRule implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 规则ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "规则ID")
    private String id;

    /**
     * 规则名称
     */
    @Excel(name = "规则名称", width = 20)
    @Schema(description = "规则名称")
    private String ruleName;

    /**
     * 规则编码
     */
    @Excel(name = "规则编码", width = 15)
    @Schema(description = "规则编码")
    private String ruleCode;

    /**
     * 规则描述
     */
    @Excel(name = "规则描述", width = 30)
    @Schema(description = "规则描述")
    private String ruleDescription;

    /**
     * 数据源类型
     */
    @Excel(name = "数据源类型", width = 15, dicCode = "wcs_data_source_type")
    @Dict(dicCode = "wcs_data_source_type")
    @Schema(description = "数据源类型")
    private String dataSourceType;

    /**
     * 顶层逻辑运算符
     */
    @Excel(name = "逻辑运算符", width = 10, dicCode = "wcs_logic_operator")
    @Dict(dicCode = "wcs_logic_operator")
    @Schema(description = "顶层逻辑运算符")
    private String logicOperator;

    /**
     * 优先级
     */
    @Excel(name = "优先级", width = 10)
    @Schema(description = "优先级")
    private Integer priority;

    /**
     * 状态
     */
    @Excel(name = "状态", width = 10, dicCode = "depart_status")
    @Dict(dicCode = "depart_status")
    @Schema(description = "状态(0-禁用,1-启用)")
    private Integer status;

    /**
     * 删除标志
     */
    @Schema(description = "删除标志")
    private Integer delFlag;

    /**
     * 创建人
     */
    @Schema(description = "创建人")
    private String createBy;

    /**
     * 创建时间
     */
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间")
    private Date createTime;

    /**
     * 更新人
     */
    @Schema(description = "更新人")
    private String updateBy;

    /**
     * 更新时间
     */
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "更新时间")
    private Date updateTime;

    /**
     * 租户ID
     */
    @Schema(description = "租户ID")
    private Integer tenantId;

    /**
     * 条件分组列表（非持久化字段）
     */
    @TableField(exist = false)
    private List<WcsTriggerConditionGroup> conditionGroups;

    /**
     * 条件列表（非持久化字段）
     */
    @TableField(exist = false)
    private List<WcsTriggerCondition> conditions;

    /**
     * 动作列表（非持久化字段）
     */
    @TableField(exist = false)
    private List<WcsTriggerAction> actions;
}
