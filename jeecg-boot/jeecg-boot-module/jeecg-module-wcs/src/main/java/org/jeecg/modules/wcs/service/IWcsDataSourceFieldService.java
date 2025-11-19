package org.jeecg.modules.wcs.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.wcs.entity.WcsDataSourceField;

import java.util.List;

/**
 * WCS数据源字段配置表 服务接口
 * @author jeecg-boot
 */
public interface IWcsDataSourceFieldService extends IService<WcsDataSourceField> {

    /**
     * 根据数据源类型获取字段列表
     * @param dataSourceType 数据源类型
     * @return 字段列表
     */
    List<WcsDataSourceField> getFieldsByDataSourceType(String dataSourceType);
}
