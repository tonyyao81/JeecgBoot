package org.jeecg.modules.wcs.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.modules.wcs.entity.WcsTriggerCondition;
import org.jeecg.modules.wcs.entity.WcsTriggerConditionGroup;
import org.jeecg.modules.wcs.mapper.WcsTriggerConditionGroupMapper;
import org.jeecg.modules.wcs.service.IWcsTriggerConditionGroupService;
import org.jeecg.modules.wcs.service.IWcsTriggerConditionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * WCS触发条件分组表 服务实现类
 * @author jeecg-boot
 */
@Service
public class WcsTriggerConditionGroupServiceImpl extends ServiceImpl<WcsTriggerConditionGroupMapper, WcsTriggerConditionGroup> implements IWcsTriggerConditionGroupService {

    @Autowired
    @Lazy
    private IWcsTriggerConditionService conditionService;

    @Override
    public List<WcsTriggerConditionGroup> getGroupsByRuleId(String ruleId) {
        LambdaQueryWrapper<WcsTriggerConditionGroup> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(WcsTriggerConditionGroup::getRuleId, ruleId)
                .eq(WcsTriggerConditionGroup::getDelFlag, 0)
                .orderByAsc(WcsTriggerConditionGroup::getSortOrder);
        return this.list(queryWrapper);
    }

    @Override
    public List<WcsTriggerConditionGroup> getGroupTreeByRuleId(String ruleId) {
        List<WcsTriggerConditionGroup> allGroups = getGroupsByRuleId(ruleId);
        List<WcsTriggerCondition> allConditions = conditionService.getConditionsByRuleId(ruleId);

        // 构建树形结构
        return buildGroupTree(allGroups, allConditions, null);
    }

    /**
     * 构建分组树形结构
     */
    private List<WcsTriggerConditionGroup> buildGroupTree(List<WcsTriggerConditionGroup> allGroups,
                                                           List<WcsTriggerCondition> allConditions,
                                                           String parentId) {
        List<WcsTriggerConditionGroup> result = new ArrayList<>();

        for (WcsTriggerConditionGroup group : allGroups) {
            String groupParentId = group.getParentGroupId();
            boolean isChild = (parentId == null && (groupParentId == null || groupParentId.isEmpty()))
                    || (parentId != null && parentId.equals(groupParentId));

            if (isChild) {
                // 递归获取子分组
                List<WcsTriggerConditionGroup> children = buildGroupTree(allGroups, allConditions, group.getId());
                group.setChildren(children);

                // 获取该分组下的条件
                List<WcsTriggerCondition> groupConditions = allConditions.stream()
                        .filter(c -> group.getId().equals(c.getGroupId()))
                        .collect(Collectors.toList());
                group.setConditions(groupConditions);

                result.add(group);
            }
        }

        return result;
    }

    @Override
    public void deleteByRuleId(String ruleId) {
        LambdaQueryWrapper<WcsTriggerConditionGroup> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(WcsTriggerConditionGroup::getRuleId, ruleId);
        this.remove(queryWrapper);
    }
}
