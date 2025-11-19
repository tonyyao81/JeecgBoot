<template>
  <div class="p-4">
    <BasicTable @register="registerTable" :rowSelection="rowSelection">
      <template #tableTitle>
        <a-dropdown v-if="selectedRowKeys.length > 0">
          <template #overlay>
            <a-menu>
              <a-menu-item key="1" @click="batchHandleDelete">
                <Icon icon="ant-design:delete-outlined" />
                删除
              </a-menu-item>
            </a-menu>
          </template>
          <a-button>
            批量操作
            <Icon icon="ant-design:down-outlined" />
          </a-button>
        </a-dropdown>
      </template>
      <template #action="{ record }">
        <TableAction :actions="getTableAction(record)" />
      </template>
    </BasicTable>

    <!-- 详情弹窗 -->
    <BasicModal
      v-model:visible="detailVisible"
      title="日志详情"
      :width="800"
      :footer="null"
    >
      <a-descriptions bordered :column="1">
        <a-descriptions-item label="规则名称">{{ currentLog.ruleName }}</a-descriptions-item>
        <a-descriptions-item label="执行状态">
          <a-tag :color="currentLog.executeStatus === 1 ? 'green' : 'red'">
            {{ currentLog.executeStatus === 1 ? '成功' : '失败' }}
          </a-tag>
        </a-descriptions-item>
        <a-descriptions-item label="执行时间">{{ currentLog.executeTime }}</a-descriptions-item>
        <a-descriptions-item label="执行耗时">{{ currentLog.executeDuration }} ms</a-descriptions-item>
        <a-descriptions-item label="触发数据">
          <pre class="json-display">{{ formatJson(currentLog.triggerData) }}</pre>
        </a-descriptions-item>
        <a-descriptions-item label="条件结果">{{ currentLog.conditionResult }}</a-descriptions-item>
        <a-descriptions-item label="动作结果">
          <pre class="json-display">{{ formatJson(currentLog.actionResult) }}</pre>
        </a-descriptions-item>
        <a-descriptions-item v-if="currentLog.errorMessage" label="错误信息">
          <span class="text-red-500">{{ currentLog.errorMessage }}</span>
        </a-descriptions-item>
      </a-descriptions>
    </BasicModal>
  </div>
</template>

<script lang="ts" setup>
  import { ref, computed } from 'vue';
  import { BasicTable, useTable, TableAction } from '@/components/Table';
  import { BasicModal } from '@/components/Modal';
  import { logColumns, logSearchFormSchema } from './triggerRule.data';
  import { logList, deleteLog, batchDeleteLog, queryLogById } from '@/api/wcs/triggerRule';
  import { useMessage } from '@/hooks/web/useMessage';

  const { createConfirm, createMessage } = useMessage();

  // 列表选中keys
  const selectedRowKeys = ref<Array<string | number>>([]);
  const detailVisible = ref(false);
  const currentLog = ref<any>({});

  // 表格配置
  const [registerTable, { reload }] = useTable({
    title: '执行日志列表',
    api: logList,
    columns: logColumns,
    formConfig: {
      labelWidth: 100,
      schemas: logSearchFormSchema,
      autoSubmitOnEnter: true,
    },
    useSearchForm: true,
    showTableSetting: true,
    bordered: true,
    actionColumn: {
      width: 120,
      title: '操作',
      dataIndex: 'action',
      slots: { customRender: 'action' },
    },
  });

  // 行选择配置
  const rowSelection = computed(() => ({
    type: 'checkbox',
    selectedRowKeys: selectedRowKeys.value,
    onChange: (keys: (string | number)[]) => {
      selectedRowKeys.value = keys;
    },
  }));

  // 查看详情
  async function handleDetail(record) {
    const result = await queryLogById(record.id);
    currentLog.value = result;
    detailVisible.value = true;
  }

  // 删除
  async function handleDelete(record) {
    await deleteLog({ id: record.id });
    createMessage.success('删除成功');
    reload();
  }

  // 批量删除
  function batchHandleDelete() {
    createConfirm({
      iconType: 'warning',
      title: '确认删除',
      content: '是否删除选中数据',
      okText: '确认',
      cancelText: '取消',
      onOk: async () => {
        await batchDeleteLog({ ids: selectedRowKeys.value.join(',') });
        createMessage.success('删除成功');
        selectedRowKeys.value = [];
        reload();
      },
    });
  }

  // 格式化JSON
  function formatJson(str) {
    if (!str) return '';
    try {
      return JSON.stringify(JSON.parse(str), null, 2);
    } catch {
      return str;
    }
  }

  // 获取表格行操作
  function getTableAction(record) {
    return [
      {
        label: '详情',
        onClick: handleDetail.bind(null, record),
      },
      {
        label: '删除',
        color: 'error',
        popConfirm: {
          title: '是否确认删除',
          confirm: handleDelete.bind(null, record),
        },
      },
    ];
  }
</script>

<style lang="less" scoped>
  .json-display {
    background: #f5f5f5;
    padding: 8px;
    border-radius: 4px;
    max-height: 200px;
    overflow-y: auto;
    font-size: 12px;
    margin: 0;
  }
</style>
