package org.jeecg.modules.wcs.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.jeecg.modules.wcs.entity.WcsDataSourceField;

/**
 * WCS数据源字段配置表 Mapper接口
 * @author jeecg-boot
 */
@Mapper
public interface WcsDataSourceFieldMapper extends BaseMapper<WcsDataSourceField> {
}
