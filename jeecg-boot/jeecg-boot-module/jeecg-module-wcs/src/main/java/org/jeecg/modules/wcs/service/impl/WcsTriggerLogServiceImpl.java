package org.jeecg.modules.wcs.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.modules.wcs.entity.WcsTriggerLog;
import org.jeecg.modules.wcs.mapper.WcsTriggerLogMapper;
import org.jeecg.modules.wcs.service.IWcsTriggerLogService;
import org.springframework.stereotype.Service;

/**
 * WCS触发规则执行日志表 服务实现类
 * @author jeecg-boot
 */
@Service
public class WcsTriggerLogServiceImpl extends ServiceImpl<WcsTriggerLogMapper, WcsTriggerLog> implements IWcsTriggerLogService {
}
