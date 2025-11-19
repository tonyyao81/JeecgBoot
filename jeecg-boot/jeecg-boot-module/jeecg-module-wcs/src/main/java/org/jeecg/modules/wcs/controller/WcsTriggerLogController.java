package org.jeecg.modules.wcs.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.wcs.entity.WcsTriggerLog;
import org.jeecg.modules.wcs.service.IWcsTriggerLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Arrays;

/**
 * WCS触发规则执行日志
 * @author jeecg-boot
 */
@Slf4j
@Tag(name = "WCS触发规则执行日志")
@RestController
@RequestMapping("/wcs/triggerLog")
public class WcsTriggerLogController {

    @Autowired
    private IWcsTriggerLogService triggerLogService;

    /**
     * 分页列表查询
     */
    @Operation(summary = "分页列表查询")
    @GetMapping(value = "/list")
    public Result<IPage<WcsTriggerLog>> queryPageList(WcsTriggerLog logEntity,
                                                       @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                       @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                       HttpServletRequest req) {
        QueryWrapper<WcsTriggerLog> queryWrapper = QueryGenerator.initQueryWrapper(logEntity, req.getParameterMap());
        queryWrapper.orderByDesc("execute_time");
        Page<WcsTriggerLog> page = new Page<>(pageNo, pageSize);
        IPage<WcsTriggerLog> pageList = triggerLogService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 通过id查询
     */
    @Operation(summary = "通过id查询")
    @GetMapping(value = "/queryById")
    public Result<WcsTriggerLog> queryById(@RequestParam(name = "id") String id) {
        WcsTriggerLog logEntity = triggerLogService.getById(id);
        if (logEntity == null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(logEntity);
    }

    /**
     * 删除日志
     */
    @Operation(summary = "删除日志")
    @DeleteMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name = "id") String id) {
        triggerLogService.removeById(id);
        return Result.OK("删除成功！");
    }

    /**
     * 批量删除日志
     */
    @Operation(summary = "批量删除日志")
    @DeleteMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name = "ids") String ids) {
        triggerLogService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }
}
