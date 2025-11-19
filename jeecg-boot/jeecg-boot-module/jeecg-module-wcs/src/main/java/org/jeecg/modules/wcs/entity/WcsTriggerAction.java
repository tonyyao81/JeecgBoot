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
 * WCS触发动作表
 * @author jeecg-boot
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description = "WCS触发动作表")
@TableName("wcs_trigger_action")
public class WcsTriggerAction implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 动作ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "动作ID")
    private String id;

    /**
     * 规则ID
     */
    @Schema(description = "规则ID")
    private String ruleId;

    /**
     * 动作类型
     */
    @Excel(name = "动作类型", width = 15, dicCode = "wcs_action_type")
    @Dict(dicCode = "wcs_action_type")
    @Schema(description = "动作类型")
    private String actionType;

    /**
     * 动作名称
     */
    @Excel(name = "动作名称", width = 20)
    @Schema(description = "动作名称")
    private String actionName;

    /**
     * 动作配置(JSON格式)
     */
    @Schema(description = "动作配置(JSON格式)")
    private String actionConfig;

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
