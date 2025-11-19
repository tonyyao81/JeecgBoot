package org.jeecg.modules.wcs.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * WCS触发规则执行日志表
 * @author jeecg-boot
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description = "WCS触发规则执行日志表")
@TableName("wcs_trigger_log")
public class WcsTriggerLog implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 日志ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "日志ID")
    private String id;

    /**
     * 规则ID
     */
    @Schema(description = "规则ID")
    private String ruleId;

    /**
     * 规则名称
     */
    @Excel(name = "规则名称", width = 20)
    @Schema(description = "规则名称")
    private String ruleName;

    /**
     * 触发数据(JSON)
     */
    @Schema(description = "触发数据(JSON)")
    private String triggerData;

    /**
     * 条件评估结果(JSON)
     */
    @Schema(description = "条件评估结果(JSON)")
    private String conditionResult;

    /**
     * 动作执行结果(JSON)
     */
    @Schema(description = "动作执行结果(JSON)")
    private String actionResult;

    /**
     * 执行状态
     */
    @Excel(name = "执行状态", width = 10)
    @Schema(description = "执行状态(0-失败,1-成功)")
    private Integer executeStatus;

    /**
     * 错误信息
     */
    @Schema(description = "错误信息")
    private String errorMessage;

    /**
     * 执行时间
     */
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "执行时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "执行时间")
    private Date executeTime;

    /**
     * 执行耗时(毫秒)
     */
    @Excel(name = "执行耗时(ms)", width = 15)
    @Schema(description = "执行耗时(毫秒)")
    private Integer executeDuration;

    /**
     * 创建时间
     */
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间")
    private Date createTime;
}
