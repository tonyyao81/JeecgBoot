import { defHttp } from '@/utils/http/axios';

enum Api {
  list = '/wcs/triggerRule/list',
  save = '/wcs/triggerRule/add',
  edit = '/wcs/triggerRule/edit',
  deleteOne = '/wcs/triggerRule/delete',
  deleteBatch = '/wcs/triggerRule/deleteBatch',
  queryById = '/wcs/triggerRule/queryById',
  copy = '/wcs/triggerRule/copy',
  changeStatus = '/wcs/triggerRule/changeStatus',
  test = '/wcs/triggerRule/test',
  listByDataSource = '/wcs/triggerRule/listByDataSource',

  // 数据源字段
  fieldList = '/wcs/dataSourceField/list',
  fieldListByDataSource = '/wcs/dataSourceField/listByDataSource',
  fieldSave = '/wcs/dataSourceField/add',
  fieldEdit = '/wcs/dataSourceField/edit',
  fieldDelete = '/wcs/dataSourceField/delete',

  // 执行日志
  logList = '/wcs/triggerLog/list',
  logQueryById = '/wcs/triggerLog/queryById',
  logDelete = '/wcs/triggerLog/delete',
  logDeleteBatch = '/wcs/triggerLog/deleteBatch',
}

/**
 * 规则列表
 */
export const list = (params) => defHttp.get({ url: Api.list, params });

/**
 * 保存规则
 */
export const saveRule = (params, isUpdate) => {
  let url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({ url: url, params }, { isTransformResponse: false });
};

/**
 * 删除规则
 */
export const deleteRule = (params) => defHttp.delete({ url: Api.deleteOne, params }, { joinParamsToUrl: true });

/**
 * 批量删除规则
 */
export const batchDeleteRule = (params) => defHttp.delete({ url: Api.deleteBatch, params }, { joinParamsToUrl: true });

/**
 * 查询规则详情
 */
export const queryRuleById = (id) => defHttp.get({ url: Api.queryById, params: { id } });

/**
 * 复制规则
 */
export const copyRule = (id) => defHttp.post({ url: Api.copy, params: { id } });

/**
 * 启用/禁用规则
 */
export const changeRuleStatus = (id, status) => defHttp.put({ url: Api.changeStatus, params: { id, status } });

/**
 * 测试规则
 */
export const testRule = (dataSourceType, data) => defHttp.post({ url: Api.test, params: data }, { joinParamsToUrl: true, params: { dataSourceType } });

/**
 * 根据数据源类型获取规则列表
 */
export const listByDataSource = (dataSourceType) => defHttp.get({ url: Api.listByDataSource, params: { dataSourceType } });

/**
 * 获取数据源字段列表
 */
export const getFieldsByDataSource = (dataSourceType) => defHttp.get({ url: Api.fieldListByDataSource, params: { dataSourceType } });

/**
 * 日志列表
 */
export const logList = (params) => defHttp.get({ url: Api.logList, params });

/**
 * 查询日志详情
 */
export const queryLogById = (id) => defHttp.get({ url: Api.logQueryById, params: { id } });

/**
 * 删除日志
 */
export const deleteLog = (params) => defHttp.delete({ url: Api.logDelete, params }, { joinParamsToUrl: true });

/**
 * 批量删除日志
 */
export const batchDeleteLog = (params) => defHttp.delete({ url: Api.logDeleteBatch, params }, { joinParamsToUrl: true });
