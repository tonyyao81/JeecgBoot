package org.jeecg.modules.wcs.entity;

import com.baomidou.mybatisplus.annotation.IdType;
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

/**
 * WCS触发条件表
 * @author jeecg-boot
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description = "WCS触发条件表")
@TableName("wcs_trigger_condition")
public class WcsTriggerCondition implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 条件ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "条件ID")
    private String id;

    /**
     * 规则ID
     */
    @Schema(description = "规则ID")
    private String ruleId;

    /**
     * 所属分组ID
     */
    @Schema(description = "所属分组ID")
    private String groupId;

    /**
     * 条件名称
     */
    @Excel(name = "条件名称", width = 20)
    @Schema(description = "条件名称")
    private String conditionName;

    /**
     * 数据源类型
     */
    @Excel(name = "数据源类型", width = 15, dicCode = "wcs_data_source_type")
    @Dict(dicCode = "wcs_data_source_type")
    @Schema(description = "数据源类型")
    private String dataSourceType;

    /**
     * 字段名称
     */
    @Excel(name = "字段名称", width = 15)
    @Schema(description = "字段名称")
    private String fieldName;

    /**
     * 字段显示名
     */
    @Excel(name = "字段显示名", width = 15)
    @Schema(description = "字段显示名")
    private String fieldLabel;

    /**
     * 比较运算符
     */
    @Excel(name = "比较运算符", width = 10, dicCode = "wcs_condition_operator")
    @Dict(dicCode = "wcs_condition_operator")
    @Schema(description = "比较运算符")
    private String operator;

    /**
     * 比较值
     */
    @Excel(name = "比较值", width = 20)
    @Schema(description = "比较值")
    private String fieldValue;

    /**
     * 值类型
     */
    @Schema(description = "值类型")
    private String fieldValueType;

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
}
