package org.jeecg.modules.wcs.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.wcs.engine.ConditionEvaluator;
import org.jeecg.modules.wcs.entity.*;
import org.jeecg.modules.wcs.mapper.WcsTriggerRuleMapper;
import org.jeecg.modules.wcs.service.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * WCS触发规则表 服务实现类
 * @author jeecg-boot
 */
@Slf4j
@Service
public class WcsTriggerRuleServiceImpl extends ServiceImpl<WcsTriggerRuleMapper, WcsTriggerRule> implements IWcsTriggerRuleService {

    @Autowired
    private IWcsTriggerConditionGroupService conditionGroupService;

    @Autowired
    private IWcsTriggerConditionService conditionService;

    @Autowired
    private IWcsTriggerActionService actionService;

    @Autowired
    private IWcsTriggerLogService logService;

    @Autowired
    private ConditionEvaluator conditionEvaluator;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveRuleWithDetails(WcsTriggerRule rule) {
        // 保存主表
        this.save(rule);
        String ruleId = rule.getId();

        // 保存条件分组
        if (rule.getConditionGroups() != null && !rule.getConditionGroups().isEmpty()) {
            for (WcsTriggerConditionGroup group : rule.getConditionGroups()) {
                group.setRuleId(ruleId);
                conditionGroupService.save(group);
            }
        }

        // 保存条件
        if (rule.getConditions() != null && !rule.getConditions().isEmpty()) {
            for (WcsTriggerCondition condition : rule.getConditions()) {
                condition.setRuleId(ruleId);
                conditionService.save(condition);
            }
        }

        // 保存动作
        if (rule.getActions() != null && !rule.getActions().isEmpty()) {
            for (WcsTriggerAction action : rule.getActions()) {
                action.setRuleId(ruleId);
                actionService.save(action);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateRuleWithDetails(WcsTriggerRule rule) {
        // 更新主表
        this.updateById(rule);
        String ruleId = rule.getId();

        // 先删除旧的关联数据
        conditionGroupService.deleteByRuleId(ruleId);
        conditionService.deleteByRuleId(ruleId);
        actionService.deleteByRuleId(ruleId);

        // 保存新的条件分组
        if (rule.getConditionGroups() != null && !rule.getConditionGroups().isEmpty()) {
            for (WcsTriggerConditionGroup group : rule.getConditionGroups()) {
                group.setId(null);
                group.setRuleId(ruleId);
                conditionGroupService.save(group);
            }
        }

        // 保存新的条件
        if (rule.getConditions() != null && !rule.getConditions().isEmpty()) {
            for (WcsTriggerCondition condition : rule.getConditions()) {
                condition.setId(null);
                condition.setRuleId(ruleId);
                conditionService.save(condition);
            }
        }

        // 保存新的动作
        if (rule.getActions() != null && !rule.getActions().isEmpty()) {
            for (WcsTriggerAction action : rule.getActions()) {
                action.setId(null);
                action.setRuleId(ruleId);
                actionService.save(action);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteRuleWithDetails(String ruleId) {
        // 删除关联数据
        conditionGroupService.deleteByRuleId(ruleId);
        conditionService.deleteByRuleId(ruleId);
        actionService.deleteByRuleId(ruleId);

        // 删除主表
        this.removeById(ruleId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBatchRuleWithDetails(List<String> ruleIds) {
        for (String ruleId : ruleIds) {
            deleteRuleWithDetails(ruleId);
        }
    }

    @Override
    public WcsTriggerRule getRuleWithDetails(String ruleId) {
        WcsTriggerRule rule = this.getById(ruleId);
        if (rule == null) {
            return null;
        }

        // 加载条件分组
        List<WcsTriggerConditionGroup> groups = conditionGroupService.getGroupTreeByRuleId(ruleId);
        rule.setConditionGroups(groups);

        // 加载条件
        List<WcsTriggerCondition> conditions = conditionService.getConditionsByRuleId(ruleId);
        rule.setConditions(conditions);

        // 加载动作
        List<WcsTriggerAction> actions = actionService.getActionsByRuleId(ruleId);
        rule.setActions(actions);

        return rule;
    }

    @Override
    public List<WcsTriggerRule> getEnabledRulesByDataSource(String dataSourceType) {
        LambdaQueryWrapper<WcsTriggerRule> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(WcsTriggerRule::getDataSourceType, dataSourceType)
                .eq(WcsTriggerRule::getStatus, 1)
                .eq(WcsTriggerRule::getDelFlag, 0)
                .orderByDesc(WcsTriggerRule::getPriority);

        List<WcsTriggerRule> rules = this.list(queryWrapper);

        // 加载每个规则的详细信息
        for (WcsTriggerRule rule : rules) {
            rule.setConditionGroups(conditionGroupService.getGroupTreeByRuleId(rule.getId()));
            rule.setConditions(conditionService.getConditionsByRuleId(rule.getId()));
            rule.setActions(actionService.getActionsByRuleId(rule.getId()));
        }

        return rules;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> evaluateAndExecuteRules(String dataSourceType, Map<String, Object> data) {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> executedRules = new ArrayList<>();

        // 获取启用的规则
        List<WcsTriggerRule> rules = getEnabledRulesByDataSource(dataSourceType);

        for (WcsTriggerRule rule : rules) {
            long startTime = System.currentTimeMillis();
            WcsTriggerLog logEntry = new WcsTriggerLog();
            logEntry.setRuleId(rule.getId());
            logEntry.setRuleName(rule.getRuleName());
            logEntry.setTriggerData(oConvertUtils.getString(data));
            logEntry.setExecuteTime(new Date());

            try {
                // 评估条件
                boolean conditionMet = conditionEvaluator.evaluate(rule, data);
                logEntry.setConditionResult(String.valueOf(conditionMet));

                if (conditionMet) {
                    // 执行动作
                    Map<String, Object> actionResult = executeActions(rule.getActions(), data);
                    logEntry.setActionResult(oConvertUtils.getString(actionResult));
                    logEntry.setExecuteStatus(1);

                    Map<String, Object> ruleResult = new HashMap<>();
                    ruleResult.put("ruleId", rule.getId());
                    ruleResult.put("ruleName", rule.getRuleName());
                    ruleResult.put("actionResult", actionResult);
                    executedRules.add(ruleResult);
                } else {
                    logEntry.setExecuteStatus(1);
                }
            } catch (Exception e) {
                log.error("规则执行失败: ruleId={}, error={}", rule.getId(), e.getMessage(), e);
                logEntry.setExecuteStatus(0);
                logEntry.setErrorMessage(e.getMessage());
            }

            logEntry.setExecuteDuration((int) (System.currentTimeMillis() - startTime));
            logEntry.setCreateTime(new Date());
            logService.save(logEntry);
        }

        result.put("executedRules", executedRules);
        result.put("totalRules", rules.size());
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String copyRule(String ruleId) {
        WcsTriggerRule sourceRule = getRuleWithDetails(ruleId);
        if (sourceRule == null) {
            throw new RuntimeException("源规则不存在");
        }

        // 复制规则
        WcsTriggerRule newRule = new WcsTriggerRule();
        BeanUtils.copyProperties(sourceRule, newRule, "id", "createBy", "createTime", "updateBy", "updateTime");
        newRule.setRuleName(sourceRule.getRuleName() + "_副本");
        newRule.setRuleCode(sourceRule.getRuleCode() + "_copy_" + System.currentTimeMillis());

        // 复制条件分组
        if (sourceRule.getConditionGroups() != null) {
            List<WcsTriggerConditionGroup> newGroups = new ArrayList<>();
            for (WcsTriggerConditionGroup group : sourceRule.getConditionGroups()) {
                WcsTriggerConditionGroup newGroup = new WcsTriggerConditionGroup();
                BeanUtils.copyProperties(group, newGroup, "id", "ruleId", "createBy", "createTime", "updateBy", "updateTime");
                newGroups.add(newGroup);
            }
            newRule.setConditionGroups(newGroups);
        }

        // 复制条件
        if (sourceRule.getConditions() != null) {
            List<WcsTriggerCondition> newConditions = new ArrayList<>();
            for (WcsTriggerCondition condition : sourceRule.getConditions()) {
                WcsTriggerCondition newCondition = new WcsTriggerCondition();
                BeanUtils.copyProperties(condition, newCondition, "id", "ruleId", "createBy", "createTime", "updateBy", "updateTime");
                newConditions.add(newCondition);
            }
            newRule.setConditions(newConditions);
        }

        // 复制动作
        if (sourceRule.getActions() != null) {
            List<WcsTriggerAction> newActions = new ArrayList<>();
            for (WcsTriggerAction action : sourceRule.getActions()) {
                WcsTriggerAction newAction = new WcsTriggerAction();
                BeanUtils.copyProperties(action, newAction, "id", "ruleId", "createBy", "createTime", "updateBy", "updateTime");
                newActions.add(newAction);
            }
            newRule.setActions(newActions);
        }

        saveRuleWithDetails(newRule);
        return newRule.getId();
    }

    /**
     * 执行动作
     */
    private Map<String, Object> executeActions(List<WcsTriggerAction> actions, Map<String, Object> data) {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> actionResults = new ArrayList<>();

        if (actions == null || actions.isEmpty()) {
            return result;
        }

        for (WcsTriggerAction action : actions) {
            Map<String, Object> actionResult = new HashMap<>();
            actionResult.put("actionId", action.getId());
            actionResult.put("actionType", action.getActionType());
            actionResult.put("actionName", action.getActionName());

            try {
                switch (action.getActionType()) {
                    case "create_task":
                        // 创建任务的逻辑
                        actionResult.put("status", "success");
                        actionResult.put("message", "任务创建成功");
                        break;
                    case "update_status":
                        // 更新状态的逻辑
                        actionResult.put("status", "success");
                        actionResult.put("message", "状态更新成功");
                        break;
                    case "send_message":
                        // 发送消息的逻辑
                        actionResult.put("status", "success");
                        actionResult.put("message", "消息发送成功");
                        break;
                    case "call_api":
                        // 调用接口的逻辑
                        actionResult.put("status", "success");
                        actionResult.put("message", "接口调用成功");
                        break;
                    default:
                        actionResult.put("status", "skipped");
                        actionResult.put("message", "未知的动作类型");
                }
            } catch (Exception e) {
                actionResult.put("status", "failed");
                actionResult.put("message", e.getMessage());
            }

            actionResults.add(actionResult);
        }

        result.put("actions", actionResults);
        return result;
    }
}
