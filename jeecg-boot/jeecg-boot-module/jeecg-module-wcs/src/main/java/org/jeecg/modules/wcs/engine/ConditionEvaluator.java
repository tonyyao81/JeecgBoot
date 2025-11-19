package org.jeecg.modules.wcs.engine;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.wcs.entity.WcsTriggerCondition;
import org.jeecg.modules.wcs.entity.WcsTriggerConditionGroup;
import org.jeecg.modules.wcs.entity.WcsTriggerRule;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 条件评估引擎
 * 用于评估触发规则的条件是否满足
 * @author jeecg-boot
 */
@Slf4j
@Component
public class ConditionEvaluator {

    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /**
     * 评估规则条件
     * @param rule 规则
     * @param data 数据
     * @return 是否满足条件
     */
    public boolean evaluate(WcsTriggerRule rule, Map<String, Object> data) {
        if (rule == null) {
            return false;
        }

        List<WcsTriggerConditionGroup> groups = rule.getConditionGroups();
        List<WcsTriggerCondition> conditions = rule.getConditions();

        // 如果有分组，按分组评估
        if (groups != null && !groups.isEmpty()) {
            return evaluateGroups(groups, conditions, data, rule.getLogicOperator());
        }

        // 如果没有分组，直接评估条件列表
        if (conditions != null && !conditions.isEmpty()) {
            return evaluateConditions(conditions, data, rule.getLogicOperator());
        }

        // 没有条件则默认为true
        return true;
    }

    /**
     * 评估条件分组
     */
    private boolean evaluateGroups(List<WcsTriggerConditionGroup> groups,
                                   List<WcsTriggerCondition> allConditions,
                                   Map<String, Object> data,
                                   String logicOperator) {
        if (groups == null || groups.isEmpty()) {
            return true;
        }

        List<Boolean> results = new ArrayList<>();

        for (WcsTriggerConditionGroup group : groups) {
            boolean groupResult = evaluateGroup(group, allConditions, data);
            results.add(groupResult);
        }

        return combineResults(results, logicOperator);
    }

    /**
     * 评估单个分组
     */
    private boolean evaluateGroup(WcsTriggerConditionGroup group,
                                  List<WcsTriggerCondition> allConditions,
                                  Map<String, Object> data) {
        List<Boolean> results = new ArrayList<>();

        // 评估子分组
        if (group.getChildren() != null && !group.getChildren().isEmpty()) {
            for (WcsTriggerConditionGroup child : group.getChildren()) {
                boolean childResult = evaluateGroup(child, allConditions, data);
                results.add(childResult);
            }
        }

        // 评估该分组下的条件
        List<WcsTriggerCondition> groupConditions = group.getConditions();
        if (groupConditions == null) {
            // 从所有条件中筛选该分组的条件
            groupConditions = new ArrayList<>();
            for (WcsTriggerCondition condition : allConditions) {
                if (group.getId().equals(condition.getGroupId())) {
                    groupConditions.add(condition);
                }
            }
        }

        for (WcsTriggerCondition condition : groupConditions) {
            boolean conditionResult = evaluateCondition(condition, data);
            results.add(conditionResult);
        }

        if (results.isEmpty()) {
            return true;
        }

        return combineResults(results, group.getLogicOperator());
    }

    /**
     * 评估条件列表
     */
    private boolean evaluateConditions(List<WcsTriggerCondition> conditions,
                                       Map<String, Object> data,
                                       String logicOperator) {
        if (conditions == null || conditions.isEmpty()) {
            return true;
        }

        List<Boolean> results = new ArrayList<>();
        for (WcsTriggerCondition condition : conditions) {
            boolean result = evaluateCondition(condition, data);
            results.add(result);
        }

        return combineResults(results, logicOperator);
    }

    /**
     * 评估单个条件
     */
    public boolean evaluateCondition(WcsTriggerCondition condition, Map<String, Object> data) {
        String fieldName = condition.getFieldName();
        String operator = condition.getOperator();
        String expectedValue = condition.getFieldValue();
        String valueType = condition.getFieldValueType();

        Object actualValue = data.get(fieldName);

        log.debug("评估条件: field={}, operator={}, expected={}, actual={}, type={}",
                fieldName, operator, expectedValue, actualValue, valueType);

        try {
            switch (operator) {
                case "eq":
                    return compareEqual(actualValue, expectedValue, valueType);
                case "ne":
                    return !compareEqual(actualValue, expectedValue, valueType);
                case "gt":
                    return compareGreaterThan(actualValue, expectedValue, valueType);
                case "lt":
                    return compareLessThan(actualValue, expectedValue, valueType);
                case "ge":
                    return compareGreaterThan(actualValue, expectedValue, valueType)
                            || compareEqual(actualValue, expectedValue, valueType);
                case "le":
                    return compareLessThan(actualValue, expectedValue, valueType)
                            || compareEqual(actualValue, expectedValue, valueType);
                case "like":
                    return compareLike(actualValue, expectedValue);
                case "in":
                    return compareIn(actualValue, expectedValue);
                case "not_in":
                    return !compareIn(actualValue, expectedValue);
                case "is_null":
                    return actualValue == null || "".equals(actualValue.toString().trim());
                case "is_not_null":
                    return actualValue != null && !"".equals(actualValue.toString().trim());
                default:
                    log.warn("未知的运算符: {}", operator);
                    return false;
            }
        } catch (Exception e) {
            log.error("条件评估失败: condition={}, error={}", condition.getId(), e.getMessage(), e);
            return false;
        }
    }

    /**
     * 相等比较
     */
    private boolean compareEqual(Object actual, String expected, String valueType) {
        if (actual == null && expected == null) {
            return true;
        }
        if (actual == null || expected == null) {
            return false;
        }

        switch (valueType) {
            case "number":
                return new BigDecimal(actual.toString()).compareTo(new BigDecimal(expected)) == 0;
            case "boolean":
                return Boolean.parseBoolean(actual.toString()) == Boolean.parseBoolean(expected);
            case "date":
                return compareDates(actual.toString(), expected) == 0;
            default:
                return actual.toString().equals(expected);
        }
    }

    /**
     * 大于比较
     */
    private boolean compareGreaterThan(Object actual, String expected, String valueType) {
        if (actual == null || expected == null) {
            return false;
        }

        switch (valueType) {
            case "number":
                return new BigDecimal(actual.toString()).compareTo(new BigDecimal(expected)) > 0;
            case "date":
                return compareDates(actual.toString(), expected) > 0;
            default:
                return actual.toString().compareTo(expected) > 0;
        }
    }

    /**
     * 小于比较
     */
    private boolean compareLessThan(Object actual, String expected, String valueType) {
        if (actual == null || expected == null) {
            return false;
        }

        switch (valueType) {
            case "number":
                return new BigDecimal(actual.toString()).compareTo(new BigDecimal(expected)) < 0;
            case "date":
                return compareDates(actual.toString(), expected) < 0;
            default:
                return actual.toString().compareTo(expected) < 0;
        }
    }

    /**
     * 包含比较
     */
    private boolean compareLike(Object actual, String expected) {
        if (actual == null || expected == null) {
            return false;
        }
        return actual.toString().contains(expected);
    }

    /**
     * 在列表中比较
     */
    private boolean compareIn(Object actual, String expected) {
        if (actual == null || expected == null) {
            return false;
        }

        String actualStr = actual.toString();

        // 尝试解析为JSON数组
        try {
            JSONArray array = JSON.parseArray(expected);
            for (int i = 0; i < array.size(); i++) {
                if (actualStr.equals(array.getString(i))) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            // 如果不是JSON数组，按逗号分隔处理
            String[] values = expected.split(",");
            for (String value : values) {
                if (actualStr.equals(value.trim())) {
                    return true;
                }
            }
            return false;
        }
    }

    /**
     * 日期比较
     */
    private int compareDates(String actual, String expected) {
        try {
            Date actualDate = DATE_FORMAT.parse(actual);
            Date expectedDate = DATE_FORMAT.parse(expected);
            return actualDate.compareTo(expectedDate);
        } catch (ParseException e) {
            log.error("日期解析失败: actual={}, expected={}", actual, expected, e);
            return 0;
        }
    }

    /**
     * 合并评估结果
     */
    private boolean combineResults(List<Boolean> results, String logicOperator) {
        if (results == null || results.isEmpty()) {
            return true;
        }

        if ("OR".equalsIgnoreCase(logicOperator)) {
            // OR：任一为true则为true
            for (Boolean result : results) {
                if (result) {
                    return true;
                }
            }
            return false;
        } else {
            // AND：全部为true才为true
            for (Boolean result : results) {
                if (!result) {
                    return false;
                }
            }
            return true;
        }
    }
}
