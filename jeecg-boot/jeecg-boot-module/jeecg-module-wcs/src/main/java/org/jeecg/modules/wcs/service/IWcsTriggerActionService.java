package org.jeecg.modules.wcs.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.wcs.entity.WcsTriggerAction;

import java.util.List;

/**
 * WCS触发动作表 服务接口
 * @author jeecg-boot
 */
public interface IWcsTriggerActionService extends IService<WcsTriggerAction> {

    /**
     * 根据规则ID获取动作列表
     * @param ruleId 规则ID
     * @return 动作列表
     */
    List<WcsTriggerAction> getActionsByRuleId(String ruleId);

    /**
     * 根据规则ID删除所有动作
     * @param ruleId 规则ID
     */
    void deleteByRuleId(String ruleId);
}
