package org.jeecg.modules.wcs.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.wcs.entity.WcsDataSourceField;
import org.jeecg.modules.wcs.service.IWcsDataSourceFieldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.List;

/**
 * WCS数据源字段配置管理
 * @author jeecg-boot
 */
@Slf4j
@Tag(name = "WCS数据源字段配置管理")
@RestController
@RequestMapping("/wcs/dataSourceField")
public class WcsDataSourceFieldController {

    @Autowired
    private IWcsDataSourceFieldService dataSourceFieldService;

    /**
     * 分页列表查询
     */
    @Operation(summary = "分页列表查询")
    @GetMapping(value = "/list")
    public Result<IPage<WcsDataSourceField>> queryPageList(WcsDataSourceField field,
                                                            @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                            @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                            HttpServletRequest req) {
        QueryWrapper<WcsDataSourceField> queryWrapper = QueryGenerator.initQueryWrapper(field, req.getParameterMap());
        queryWrapper.eq("del_flag", 0);
        Page<WcsDataSourceField> page = new Page<>(pageNo, pageSize);
        IPage<WcsDataSourceField> pageList = dataSourceFieldService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 根据数据源类型获取字段列表
     */
    @Operation(summary = "根据数据源类型获取字段列表")
    @GetMapping(value = "/listByDataSource")
    public Result<List<WcsDataSourceField>> listByDataSource(@RequestParam(name = "dataSourceType") String dataSourceType) {
        List<WcsDataSourceField> list = dataSourceFieldService.getFieldsByDataSourceType(dataSourceType);
        return Result.OK(list);
    }

    /**
     * 添加字段配置
     */
    @Operation(summary = "添加字段配置")
    @PostMapping(value = "/add")
    public Result<String> add(@RequestBody WcsDataSourceField field) {
        dataSourceFieldService.save(field);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑字段配置
     */
    @Operation(summary = "编辑字段配置")
    @PutMapping(value = "/edit")
    public Result<String> edit(@RequestBody WcsDataSourceField field) {
        dataSourceFieldService.updateById(field);
        return Result.OK("编辑成功！");
    }

    /**
     * 删除字段配置
     */
    @Operation(summary = "删除字段配置")
    @DeleteMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name = "id") String id) {
        dataSourceFieldService.removeById(id);
        return Result.OK("删除成功！");
    }

    /**
     * 批量删除字段配置
     */
    @Operation(summary = "批量删除字段配置")
    @DeleteMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name = "ids") String ids) {
        dataSourceFieldService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     */
    @Operation(summary = "通过id查询")
    @GetMapping(value = "/queryById")
    public Result<WcsDataSourceField> queryById(@RequestParam(name = "id") String id) {
        WcsDataSourceField field = dataSourceFieldService.getById(id);
        if (field == null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(field);
    }
}
