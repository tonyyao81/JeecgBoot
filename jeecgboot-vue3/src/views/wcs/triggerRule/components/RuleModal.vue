<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    :title="getTitle"
    :width="1000"
    @ok="handleSubmit"
    destroyOnClose
  >
    <a-tabs v-model:activeKey="activeKey">
      <!-- 基本信息 -->
      <a-tab-pane key="basic" tab="基本信息">
        <BasicForm @register="registerForm" />
      </a-tab-pane>

      <!-- 触发条件 -->
      <a-tab-pane key="conditions" tab="触发条件">
        <div class="condition-builder">
          <div class="mb-4">
            <a-space>
              <a-button type="primary" @click="addCondition">
                <template #icon><PlusOutlined /></template>
                添加条件
              </a-button>
              <a-button @click="addConditionGroup">
                <template #icon><GroupOutlined /></template>
                添加条件组
              </a-button>
            </a-space>
          </div>

          <!-- 条件列表 -->
          <div class="condition-list">
            <a-empty v-if="conditions.length === 0" description="暂无条件，请添加" />

            <div v-for="(condition, index) in conditions" :key="condition.id || index" class="condition-item">
              <a-card size="small" class="mb-2">
                <template #title>
                  <span>条件 {{ index + 1 }}</span>
                </template>
                <template #extra>
                  <a-button type="link" danger size="small" @click="removeCondition(index)">
                    <DeleteOutlined />
                  </a-button>
                </template>

                <a-row :gutter="16">
                  <a-col :span="6">
                    <a-form-item label="字段">
                      <a-select
                        v-model:value="condition.fieldName"
                        placeholder="选择字段"
                        @change="(val) => onFieldChange(condition, val)"
                      >
                        <a-select-option
                          v-for="field in fieldOptions"
                          :key="field.fieldName"
                          :value="field.fieldName"
                        >
                          {{ field.fieldLabel }}
                        </a-select-option>
                      </a-select>
                    </a-form-item>
                  </a-col>
                  <a-col :span="5">
                    <a-form-item label="运算符">
                      <a-select v-model:value="condition.operator" placeholder="选择运算符">
                        <a-select-option v-for="op in operatorOptions" :key="op.value" :value="op.value">
                          {{ op.label }}
                        </a-select-option>
                      </a-select>
                    </a-form-item>
                  </a-col>
                  <a-col :span="6">
                    <a-form-item label="值" v-if="!['is_null', 'is_not_null'].includes(condition.operator)">
                      <a-input v-model:value="condition.fieldValue" placeholder="输入值" />
                    </a-form-item>
                  </a-col>
                  <a-col :span="4">
                    <a-form-item label="值类型">
                      <a-select v-model:value="condition.fieldValueType" placeholder="类型">
                        <a-select-option v-for="vt in valueTypeOptions" :key="vt.value" :value="vt.value">
                          {{ vt.label }}
                        </a-select-option>
                      </a-select>
                    </a-form-item>
                  </a-col>
                  <a-col :span="3">
                    <a-form-item label="排序">
                      <a-input-number v-model:value="condition.sortOrder" :min="0" style="width: 100%" />
                    </a-form-item>
                  </a-col>
                </a-row>
              </a-card>

              <!-- 条件间的逻辑运算符 -->
              <div v-if="index < conditions.length - 1" class="logic-operator">
                <a-tag color="blue">{{ formData.logicOperator || 'AND' }}</a-tag>
              </div>
            </div>
          </div>
        </div>
      </a-tab-pane>

      <!-- 触发动作 -->
      <a-tab-pane key="actions" tab="触发动作">
        <div class="action-builder">
          <div class="mb-4">
            <a-button type="primary" @click="addAction">
              <template #icon><PlusOutlined /></template>
              添加动作
            </a-button>
          </div>

          <a-empty v-if="actions.length === 0" description="暂无动作，请添加" />

          <div v-for="(action, index) in actions" :key="action.id || index" class="action-item">
            <a-card size="small" class="mb-2">
              <template #title>
                <span>动作 {{ index + 1 }}</span>
              </template>
              <template #extra>
                <a-button type="link" danger size="small" @click="removeAction(index)">
                  <DeleteOutlined />
                </a-button>
              </template>

              <a-row :gutter="16">
                <a-col :span="6">
                  <a-form-item label="动作类型">
                    <a-select v-model:value="action.actionType" placeholder="选择动作类型">
                      <a-select-option v-for="at in actionTypeOptions" :key="at.value" :value="at.value">
                        {{ at.label }}
                      </a-select-option>
                    </a-select>
                  </a-form-item>
                </a-col>
                <a-col :span="6">
                  <a-form-item label="动作名称">
                    <a-input v-model:value="action.actionName" placeholder="输入名称" />
                  </a-form-item>
                </a-col>
                <a-col :span="9">
                  <a-form-item label="动作配置(JSON)">
                    <a-textarea
                      v-model:value="action.actionConfig"
                      placeholder='{"taskType": "inbound"}'
                      :rows="2"
                    />
                  </a-form-item>
                </a-col>
                <a-col :span="3">
                  <a-form-item label="排序">
                    <a-input-number v-model:value="action.sortOrder" :min="0" style="width: 100%" />
                  </a-form-item>
                </a-col>
              </a-row>
            </a-card>
          </div>
        </div>
      </a-tab-pane>
    </a-tabs>
  </BasicModal>
</template>

<script lang="ts" setup>
  import { ref, computed, unref } from 'vue';
  import { BasicModal, useModalInner } from '@/components/Modal';
  import { BasicForm, useForm } from '@/components/Form';
  import { PlusOutlined, DeleteOutlined, GroupOutlined } from '@ant-design/icons-vue';
  import { ruleFormSchema, operatorOptions, valueTypeOptions, actionTypeOptions } from '../triggerRule.data';
  import { saveRule, queryRuleById, getFieldsByDataSource } from '@/api/wcs/triggerRule';
  import { useMessage } from '@/hooks/web/useMessage';

  const emit = defineEmits(['success', 'register']);
  const { createMessage } = useMessage();

  const isUpdate = ref(false);
  const activeKey = ref('basic');
  const conditions = ref<any[]>([]);
  const actions = ref<any[]>([]);
  const fieldOptions = ref<any[]>([]);
  const formData = ref<any>({});

  // 表单配置
  const [registerForm, { resetFields, setFieldsValue, validate, getFieldsValue }] = useForm({
    labelWidth: 120,
    schemas: ruleFormSchema,
    showActionButtonGroup: false,
  });

  // 弹窗配置
  const [registerModal, { setModalProps, closeModal }] = useModalInner(async (data) => {
    await resetFields();
    conditions.value = [];
    actions.value = [];
    activeKey.value = 'basic';

    isUpdate.value = !!data?.isUpdate;

    if (unref(isUpdate) && data.record) {
      // 加载规则详情
      const result = await queryRuleById(data.record.id);
      const rule = result;

      await setFieldsValue({
        ...rule,
      });

      formData.value = rule;

      // 加载条件
      if (rule.conditions) {
        conditions.value = rule.conditions;
      }

      // 加载动作
      if (rule.actions) {
        actions.value = rule.actions;
      }

      // 加载字段选项
      if (rule.dataSourceType) {
        await loadFieldOptions(rule.dataSourceType);
      }
    }

    setModalProps({ confirmLoading: false });
  });

  // 标题
  const getTitle = computed(() => (!unref(isUpdate) ? '新增规则' : '编辑规则'));

  // 加载字段选项
  async function loadFieldOptions(dataSourceType) {
    if (!dataSourceType) return;
    const result = await getFieldsByDataSource(dataSourceType);
    fieldOptions.value = result || [];
  }

  // 监听数据源类型变化
  async function onDataSourceTypeChange(dataSourceType) {
    await loadFieldOptions(dataSourceType);
    conditions.value = [];
  }

  // 字段选择变化
  function onFieldChange(condition, fieldName) {
    const field = fieldOptions.value.find((f) => f.fieldName === fieldName);
    if (field) {
      condition.fieldLabel = field.fieldLabel;
      condition.fieldValueType = field.fieldType || 'string';
      condition.dataSourceType = field.dataSourceType;
    }
  }

  // 添加条件
  function addCondition() {
    const formValues = getFieldsValue();
    conditions.value.push({
      fieldName: '',
      fieldLabel: '',
      operator: 'eq',
      fieldValue: '',
      fieldValueType: 'string',
      sortOrder: conditions.value.length,
      dataSourceType: formValues.dataSourceType,
    });
  }

  // 移除条件
  function removeCondition(index) {
    conditions.value.splice(index, 1);
  }

  // 添加条件组
  function addConditionGroup() {
    createMessage.info('条件组功能开发中');
  }

  // 添加动作
  function addAction() {
    actions.value.push({
      actionType: 'create_task',
      actionName: '',
      actionConfig: '',
      sortOrder: actions.value.length,
    });
  }

  // 移除动作
  function removeAction(index) {
    actions.value.splice(index, 1);
  }

  // 提交
  async function handleSubmit() {
    try {
      const values = await validate();

      // 组装数据
      const submitData = {
        ...values,
        conditions: conditions.value,
        actions: actions.value,
      };

      setModalProps({ confirmLoading: true });

      await saveRule(submitData, unref(isUpdate));
      createMessage.success(unref(isUpdate) ? '更新成功' : '创建成功');
      closeModal();
      emit('success');
    } finally {
      setModalProps({ confirmLoading: false });
    }
  }
</script>

<style lang="less" scoped>
  .condition-builder,
  .action-builder {
    padding: 16px;
  }

  .condition-item,
  .action-item {
    position: relative;
  }

  .logic-operator {
    text-align: center;
    padding: 8px 0;
  }
</style>
