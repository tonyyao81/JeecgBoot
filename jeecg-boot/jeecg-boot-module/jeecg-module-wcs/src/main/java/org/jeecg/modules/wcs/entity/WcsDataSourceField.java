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
 * WCS数据源字段配置表
 * @author jeecg-boot
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description = "WCS数据源字段配置表")
@TableName("wcs_data_source_field")
public class WcsDataSourceField implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 字段ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "字段ID")
    private String id;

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
     * 字段类型
     */
    @Excel(name = "字段类型", width = 10)
    @Schema(description = "字段类型")
    private String fieldType;

    /**
     * 字典编码
     */
    @Schema(description = "字典编码")
    private String dictCode;

    /**
     * 是否必填
     */
    @Schema(description = "是否必填")
    private Integer isRequired;

    /**
     * 排序号
     */
    @Schema(description = "排序号")
    private Integer sortOrder;

    /**
     * 状态
     */
    @Dict(dicCode = "depart_status")
    @Schema(description = "状态")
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
}
