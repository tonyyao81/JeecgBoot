import { BasicColumn, FormSchema } from '@/components/Table';

// 规则列表列定义
export const columns: BasicColumn[] = [
  {
    title: '规则名称',
    dataIndex: 'ruleName',
    width: 180,
  },
  {
    title: '规则编码',
    dataIndex: 'ruleCode',
    width: 150,
  },
  {
    title: '数据源类型',
    dataIndex: 'dataSourceType_dictText',
    width: 120,
  },
  {
    title: '逻辑运算符',
    dataIndex: 'logicOperator_dictText',
    width: 100,
  },
  {
    title: '优先级',
    dataIndex: 'priority',
    width: 80,
  },
  {
    title: '状态',
    dataIndex: 'status',
    width: 80,
    customRender: ({ text }) => {
      return text === 1 ? '启用' : '禁用';
    },
  },
  {
    title: '创建时间',
    dataIndex: 'createTime',
    width: 180,
  },
];

// 搜索表单
export const searchFormSchema: FormSchema[] = [
  {
    field: 'ruleName',
    label: '规则名称',
    component: 'Input',
    colProps: { span: 6 },
  },
  {
    field: 'ruleCode',
    label: '规则编码',
    component: 'Input',
    colProps: { span: 6 },
  },
  {
    field: 'dataSourceType',
    label: '数据源类型',
    component: 'JDictSelectTag',
    componentProps: {
      dictCode: 'wcs_data_source_type',
      placeholder: '请选择',
    },
    colProps: { span: 6 },
  },
  {
    field: 'status',
    label: '状态',
    component: 'Select',
    componentProps: {
      options: [
        { label: '启用', value: 1 },
        { label: '禁用', value: 0 },
      ],
    },
    colProps: { span: 6 },
  },
];

// 规则表单
export const ruleFormSchema: FormSchema[] = [
  {
    field: 'id',
    label: 'ID',
    component: 'Input',
    show: false,
  },
  {
    field: 'ruleName',
    label: '规则名称',
    component: 'Input',
    required: true,
    componentProps: {
      placeholder: '请输入规则名称',
    },
  },
  {
    field: 'ruleCode',
    label: '规则编码',
    component: 'Input',
    componentProps: {
      placeholder: '请输入规则编码',
    },
  },
  {
    field: 'dataSourceType',
    label: '数据源类型',
    component: 'JDictSelectTag',
    required: true,
    componentProps: {
      dictCode: 'wcs_data_source_type',
      placeholder: '请选择数据源类型',
    },
  },
  {
    field: 'logicOperator',
    label: '顶层逻辑运算符',
    component: 'JDictSelectTag',
    defaultValue: 'AND',
    componentProps: {
      dictCode: 'wcs_logic_operator',
      placeholder: '请选择逻辑运算符',
    },
  },
  {
    field: 'priority',
    label: '优先级',
    component: 'InputNumber',
    defaultValue: 0,
    componentProps: {
      placeholder: '数值越大优先级越高',
      min: 0,
      max: 9999,
    },
  },
  {
    field: 'status',
    label: '状态',
    component: 'RadioGroup',
    defaultValue: 1,
    componentProps: {
      options: [
        { label: '启用', value: 1 },
        { label: '禁用', value: 0 },
      ],
    },
  },
  {
    field: 'ruleDescription',
    label: '规则描述',
    component: 'InputTextArea',
    componentProps: {
      placeholder: '请输入规则描述',
      rows: 3,
    },
  },
];

// 条件运算符选项
export const operatorOptions = [
  { label: '等于', value: 'eq' },
  { label: '不等于', value: 'ne' },
  { label: '大于', value: 'gt' },
  { label: '小于', value: 'lt' },
  { label: '大于等于', value: 'ge' },
  { label: '小于等于', value: 'le' },
  { label: '包含', value: 'like' },
  { label: '在列表中', value: 'in' },
  { label: '不在列表中', value: 'not_in' },
  { label: '为空', value: 'is_null' },
  { label: '不为空', value: 'is_not_null' },
];

// 值类型选项
export const valueTypeOptions = [
  { label: '字符串', value: 'string' },
  { label: '数字', value: 'number' },
  { label: '日期', value: 'date' },
  { label: '布尔值', value: 'boolean' },
  { label: '列表', value: 'list' },
];

// 动作类型选项
export const actionTypeOptions = [
  { label: '创建任务', value: 'create_task' },
  { label: '更新状态', value: 'update_status' },
  { label: '发送消息', value: 'send_message' },
  { label: '调用接口', value: 'call_api' },
];

// 日志列表列定义
export const logColumns: BasicColumn[] = [
  {
    title: '规则名称',
    dataIndex: 'ruleName',
    width: 180,
  },
  {
    title: '执行状态',
    dataIndex: 'executeStatus',
    width: 100,
    customRender: ({ text }) => {
      return text === 1 ? '成功' : '失败';
    },
  },
  {
    title: '执行时间',
    dataIndex: 'executeTime',
    width: 180,
  },
  {
    title: '执行耗时(ms)',
    dataIndex: 'executeDuration',
    width: 120,
  },
  {
    title: '错误信息',
    dataIndex: 'errorMessage',
    width: 200,
    ellipsis: true,
  },
];

// 日志搜索表单
export const logSearchFormSchema: FormSchema[] = [
  {
    field: 'ruleName',
    label: '规则名称',
    component: 'Input',
    colProps: { span: 6 },
  },
  {
    field: 'executeStatus',
    label: '执行状态',
    component: 'Select',
    componentProps: {
      options: [
        { label: '成功', value: 1 },
        { label: '失败', value: 0 },
      ],
    },
    colProps: { span: 6 },
  },
];
