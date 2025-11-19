package org.jeecg.modules.wcs.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.jeecg.modules.wcs.entity.WcsTriggerLog;

/**
 * WCS触发规则执行日志表 Mapper接口
 * @author jeecg-boot
 */
@Mapper
public interface WcsTriggerLogMapper extends BaseMapper<WcsTriggerLog> {
}
