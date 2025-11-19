package org.jeecg.modules.wcs.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.wcs.entity.WcsTriggerRule;
import org.jeecg.modules.wcs.service.IWcsTriggerRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * WCS触发规则管理
 * @author jeecg-boot
 */
@Slf4j
@Tag(name = "WCS触发规则管理")
@RestController
@RequestMapping("/wcs/triggerRule")
public class WcsTriggerRuleController {

    @Autowired
    private IWcsTriggerRuleService triggerRuleService;

    /**
     * 分页列表查询
     */
    @Operation(summary = "分页列表查询")
    @GetMapping(value = "/list")
    public Result<IPage<WcsTriggerRule>> queryPageList(WcsTriggerRule rule,
                                                        @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                        @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                        HttpServletRequest req) {
        QueryWrapper<WcsTriggerRule> queryWrapper = QueryGenerator.initQueryWrapper(rule, req.getParameterMap());
        queryWrapper.eq("del_flag", 0);
        Page<WcsTriggerRule> page = new Page<>(pageNo, pageSize);
        IPage<WcsTriggerRule> pageList = triggerRuleService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加规则
     */
    @Operation(summary = "添加规则")
    @PostMapping(value = "/add")
    public Result<String> add(@RequestBody WcsTriggerRule rule) {
        triggerRuleService.saveRuleWithDetails(rule);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑规则
     */
    @Operation(summary = "编辑规则")
    @PutMapping(value = "/edit")
    public Result<String> edit(@RequestBody WcsTriggerRule rule) {
        triggerRuleService.updateRuleWithDetails(rule);
        return Result.OK("编辑成功！");
    }

    /**
     * 删除规则
     */
    @Operation(summary = "删除规则")
    @DeleteMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name = "id") String id) {
        triggerRuleService.deleteRuleWithDetails(id);
        return Result.OK("删除成功！");
    }

    /**
     * 批量删除规则
     */
    @Operation(summary = "批量删除规则")
    @DeleteMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name = "ids") String ids) {
        List<String> idList = Arrays.asList(ids.split(","));
        triggerRuleService.deleteBatchRuleWithDetails(idList);
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询规则详情
     */
    @Operation(summary = "通过id查询规则详情")
    @GetMapping(value = "/queryById")
    public Result<WcsTriggerRule> queryById(@RequestParam(name = "id") String id) {
        WcsTriggerRule rule = triggerRuleService.getRuleWithDetails(id);
        if (rule == null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(rule);
    }

    /**
     * 复制规则
     */
    @Operation(summary = "复制规则")
    @PostMapping(value = "/copy")
    public Result<String> copyRule(@RequestParam(name = "id") String id) {
        String newRuleId = triggerRuleService.copyRule(id);
        return Result.OK("复制成功", newRuleId);
    }

    /**
     * 启用/禁用规则
     */
    @Operation(summary = "启用/禁用规则")
    @PutMapping(value = "/changeStatus")
    public Result<String> changeStatus(@RequestParam(name = "id") String id,
                                        @RequestParam(name = "status") Integer status) {
        WcsTriggerRule rule = new WcsTriggerRule();
        rule.setId(id);
        rule.setStatus(status);
        triggerRuleService.updateById(rule);
        return Result.OK(status == 1 ? "启用成功！" : "禁用成功！");
    }

    /**
     * 测试规则执行
     */
    @Operation(summary = "测试规则执行")
    @PostMapping(value = "/test")
    public Result<Map<String, Object>> testRule(@RequestParam(name = "dataSourceType") String dataSourceType,
                                                 @RequestBody Map<String, Object> data) {
        Map<String, Object> result = triggerRuleService.evaluateAndExecuteRules(dataSourceType, data);
        return Result.OK(result);
    }

    /**
     * 根据数据源类型获取启用的规则列表
     */
    @Operation(summary = "根据数据源类型获取启用的规则列表")
    @GetMapping(value = "/listByDataSource")
    public Result<List<WcsTriggerRule>> listByDataSource(@RequestParam(name = "dataSourceType") String dataSourceType) {
        List<WcsTriggerRule> list = triggerRuleService.getEnabledRulesByDataSource(dataSourceType);
        return Result.OK(list);
    }
}
