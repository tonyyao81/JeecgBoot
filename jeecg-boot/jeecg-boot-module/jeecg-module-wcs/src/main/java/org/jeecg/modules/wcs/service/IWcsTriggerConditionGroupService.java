package org.jeecg.modules.wcs.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.wcs.entity.WcsTriggerConditionGroup;

import java.util.List;

/**
 * WCS触发条件分组表 服务接口
 * @author jeecg-boot
 */
public interface IWcsTriggerConditionGroupService extends IService<WcsTriggerConditionGroup> {

    /**
     * 根据规则ID获取条件分组列表
     * @param ruleId 规则ID
     * @return 分组列表
     */
    List<WcsTriggerConditionGroup> getGroupsByRuleId(String ruleId);

    /**
     * 根据规则ID获取条件分组树形结构
     * @param ruleId 规则ID
     * @return 树形分组列表
     */
    List<WcsTriggerConditionGroup> getGroupTreeByRuleId(String ruleId);

    /**
     * 根据规则ID删除所有分组
     * @param ruleId 规则ID
     */
    void deleteByRuleId(String ruleId);
}
