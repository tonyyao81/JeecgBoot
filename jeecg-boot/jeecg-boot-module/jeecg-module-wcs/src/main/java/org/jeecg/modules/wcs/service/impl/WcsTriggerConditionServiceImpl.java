package org.jeecg.modules.wcs.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.modules.wcs.entity.WcsTriggerCondition;
import org.jeecg.modules.wcs.mapper.WcsTriggerConditionMapper;
import org.jeecg.modules.wcs.service.IWcsTriggerConditionService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * WCS触发条件表 服务实现类
 * @author jeecg-boot
 */
@Service
public class WcsTriggerConditionServiceImpl extends ServiceImpl<WcsTriggerConditionMapper, WcsTriggerCondition> implements IWcsTriggerConditionService {

    @Override
    public List<WcsTriggerCondition> getConditionsByRuleId(String ruleId) {
        LambdaQueryWrapper<WcsTriggerCondition> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(WcsTriggerCondition::getRuleId, ruleId)
                .eq(WcsTriggerCondition::getDelFlag, 0)
                .orderByAsc(WcsTriggerCondition::getSortOrder);
        return this.list(queryWrapper);
    }

    @Override
    public List<WcsTriggerCondition> getConditionsByGroupId(String groupId) {
        LambdaQueryWrapper<WcsTriggerCondition> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(WcsTriggerCondition::getGroupId, groupId)
                .eq(WcsTriggerCondition::getDelFlag, 0)
                .orderByAsc(WcsTriggerCondition::getSortOrder);
        return this.list(queryWrapper);
    }

    @Override
    public void deleteByRuleId(String ruleId) {
        LambdaQueryWrapper<WcsTriggerCondition> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(WcsTriggerCondition::getRuleId, ruleId);
        this.remove(queryWrapper);
    }
}
