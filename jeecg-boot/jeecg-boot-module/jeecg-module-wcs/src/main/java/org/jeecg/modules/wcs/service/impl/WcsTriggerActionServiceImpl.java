package org.jeecg.modules.wcs.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.modules.wcs.entity.WcsTriggerAction;
import org.jeecg.modules.wcs.mapper.WcsTriggerActionMapper;
import org.jeecg.modules.wcs.service.IWcsTriggerActionService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * WCS触发动作表 服务实现类
 * @author jeecg-boot
 */
@Service
public class WcsTriggerActionServiceImpl extends ServiceImpl<WcsTriggerActionMapper, WcsTriggerAction> implements IWcsTriggerActionService {

    @Override
    public List<WcsTriggerAction> getActionsByRuleId(String ruleId) {
        LambdaQueryWrapper<WcsTriggerAction> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(WcsTriggerAction::getRuleId, ruleId)
                .eq(WcsTriggerAction::getDelFlag, 0)
                .orderByAsc(WcsTriggerAction::getSortOrder);
        return this.list(queryWrapper);
    }

    @Override
    public void deleteByRuleId(String ruleId) {
        LambdaQueryWrapper<WcsTriggerAction> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(WcsTriggerAction::getRuleId, ruleId);
        this.remove(queryWrapper);
    }
}
