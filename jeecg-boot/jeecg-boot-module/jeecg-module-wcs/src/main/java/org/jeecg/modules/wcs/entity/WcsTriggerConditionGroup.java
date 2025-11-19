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
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * WCS触发条件分组表
 * @author jeecg-boot
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description = "WCS触发条件分组表")
@TableName("wcs_trigger_condition_group")
public class WcsTriggerConditionGroup implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 分组ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "分组ID")
    private String id;

    /**
     * 规则ID
     */
    @Schema(description = "规则ID")
    private String ruleId;

    /**
     * 父分组ID
     */
    @Schema(description = "父分组ID")
    private String parentGroupId;

    /**
     * 分组名称
     */
    @Schema(description = "分组名称")
    private String groupName;

    /**
     * 组内逻辑运算符
     */
    @Dict(dicCode = "wcs_logic_operator")
    @Schema(description = "组内逻辑运算符")
    private String logicOperator;

    /**
     * 排序号
     */
    @Schema(description = "排序号")
    private Integer sortOrder;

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
     * 子分组列表（非持久化字段）
     */
    @TableField(exist = false)
    private List<WcsTriggerConditionGroup> children;

    /**
     * 条件列表（非持久化字段）
     */
    @TableField(exist = false)
    private List<WcsTriggerCondition> conditions;
}
