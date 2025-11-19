package org.jeecg.modules.wcs.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.wcs.entity.WcsTriggerRule;

import java.util.List;
import java.util.Map;

/**
 * WCS触发规则表 服务接口
 * @author jeecg-boot
 */
public interface IWcsTriggerRuleService extends IService<WcsTriggerRule> {

    /**
     * 保存规则及其关联的条件和动作
     * @param rule 规则对象
     */
    void saveRuleWithDetails(WcsTriggerRule rule);

    /**
     * 更新规则及其关联的条件和动作
     * @param rule 规则对象
     */
    void updateRuleWithDetails(WcsTriggerRule rule);

    /**
     * 删除规则及其关联的条件和动作
     * @param ruleId 规则ID
     */
    void deleteRuleWithDetails(String ruleId);

    /**
     * 批量删除规则及其关联的条件和动作
     * @param ruleIds 规则ID列表
     */
    void deleteBatchRuleWithDetails(List<String> ruleIds);

    /**
     * 获取规则详情（包含条件和动作）
     * @param ruleId 规则ID
     * @return 规则详情
     */
    WcsTriggerRule getRuleWithDetails(String ruleId);

    /**
     * 根据数据源类型获取启用的规则列表
     * @param dataSourceType 数据源类型
     * @return 规则列表
     */
    List<WcsTriggerRule> getEnabledRulesByDataSource(String dataSourceType);

    /**
     * 评估并执行规则
     * @param dataSourceType 数据源类型
     * @param data 触发数据
     * @return 执行结果
     */
    Map<String, Object> evaluateAndExecuteRules(String dataSourceType, Map<String, Object> data);

    /**
     * 复制规则
     * @param ruleId 源规则ID
     * @return 新规则ID
     */
    String copyRule(String ruleId);
}
