package org.jeecg.modules.wcs.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.wcs.entity.WcsTriggerCondition;

import java.util.List;

/**
 * WCS触发条件表 服务接口
 * @author jeecg-boot
 */
public interface IWcsTriggerConditionService extends IService<WcsTriggerCondition> {

    /**
     * 根据规则ID获取条件列表
     * @param ruleId 规则ID
     * @return 条件列表
     */
    List<WcsTriggerCondition> getConditionsByRuleId(String ruleId);

    /**
     * 根据分组ID获取条件列表
     * @param groupId 分组ID
     * @return 条件列表
     */
    List<WcsTriggerCondition> getConditionsByGroupId(String groupId);

    /**
     * 根据规则ID删除所有条件
     * @param ruleId 规则ID
     */
    void deleteByRuleId(String ruleId);
}
