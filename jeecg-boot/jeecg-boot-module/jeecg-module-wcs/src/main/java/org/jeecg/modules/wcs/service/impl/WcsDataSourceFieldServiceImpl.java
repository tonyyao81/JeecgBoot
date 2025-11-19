package org.jeecg.modules.wcs.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.modules.wcs.entity.WcsDataSourceField;
import org.jeecg.modules.wcs.mapper.WcsDataSourceFieldMapper;
import org.jeecg.modules.wcs.service.IWcsDataSourceFieldService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * WCS数据源字段配置表 服务实现类
 * @author jeecg-boot
 */
@Service
public class WcsDataSourceFieldServiceImpl extends ServiceImpl<WcsDataSourceFieldMapper, WcsDataSourceField> implements IWcsDataSourceFieldService {

    @Override
    public List<WcsDataSourceField> getFieldsByDataSourceType(String dataSourceType) {
        LambdaQueryWrapper<WcsDataSourceField> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(WcsDataSourceField::getDataSourceType, dataSourceType)
                .eq(WcsDataSourceField::getStatus, 1)
                .eq(WcsDataSourceField::getDelFlag, 0)
                .orderByAsc(WcsDataSourceField::getSortOrder);
        return this.list(queryWrapper);
    }
}
