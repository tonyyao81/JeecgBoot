<template>
  <div class="p-4">
    <BasicTable @register="registerTable" :rowSelection="rowSelection">
      <template #tableTitle>
        <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleAdd">新增</a-button>
        <a-button type="primary" preIcon="ant-design:export-outlined" @click="onExportXls">导出</a-button>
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
        <TableAction :actions="getTableAction(record)" :dropDownActions="getDropDownAction(record)" />
      </template>
    </BasicTable>

    <!-- 规则编辑弹窗 -->
    <RuleModal @register="registerModal" @success="handleSuccess" />
  </div>
</template>

<script lang="ts" setup>
  import { ref, computed } from 'vue';
  import { BasicTable, useTable, TableAction } from '@/components/Table';
  import { useModal } from '@/components/Modal';
  import { columns, searchFormSchema } from './triggerRule.data';
  import { list, deleteRule, batchDeleteRule, changeRuleStatus, copyRule } from '@/api/wcs/triggerRule';
  import { useMessage } from '@/hooks/web/useMessage';
  import RuleModal from './components/RuleModal.vue';

  const { createConfirm, createMessage } = useMessage();

  // 列表选中keys
  const selectedRowKeys = ref<Array<string | number>>([]);

  // 表格配置
  const [registerTable, { reload, getForm }] = useTable({
    title: '触发规则列表',
    api: list,
    columns,
    formConfig: {
      labelWidth: 100,
      schemas: searchFormSchema,
      autoSubmitOnEnter: true,
    },
    useSearchForm: true,
    showTableSetting: true,
    bordered: true,
    actionColumn: {
      width: 180,
      title: '操作',
      dataIndex: 'action',
      slots: { customRender: 'action' },
    },
  });

  // 弹窗配置
  const [registerModal, { openModal }] = useModal();

  // 行选择配置
  const rowSelection = computed(() => ({
    type: 'checkbox',
    selectedRowKeys: selectedRowKeys.value,
    onChange: (keys: (string | number)[]) => {
      selectedRowKeys.value = keys;
    },
  }));

  // 新增
  function handleAdd() {
    openModal(true, {
      isUpdate: false,
    });
  }

  // 编辑
  function handleEdit(record) {
    openModal(true, {
      record,
      isUpdate: true,
    });
  }

  // 删除
  async function handleDelete(record) {
    await deleteRule({ id: record.id });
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
        await batchDeleteRule({ ids: selectedRowKeys.value.join(',') });
        createMessage.success('删除成功');
        selectedRowKeys.value = [];
        reload();
      },
    });
  }

  // 启用/禁用
  async function handleChangeStatus(record) {
    const newStatus = record.status === 1 ? 0 : 1;
    await changeRuleStatus(record.id, newStatus);
    createMessage.success(newStatus === 1 ? '启用成功' : '禁用成功');
    reload();
  }

  // 复制规则
  async function handleCopy(record) {
    await copyRule(record.id);
    createMessage.success('复制成功');
    reload();
  }

  // 导出
  function onExportXls() {
    // 导出逻辑
  }

  // 操作成功回调
  function handleSuccess() {
    reload();
  }

  // 获取表格行操作
  function getTableAction(record) {
    return [
      {
        label: '编辑',
        onClick: handleEdit.bind(null, record),
      },
      {
        label: record.status === 1 ? '禁用' : '启用',
        onClick: handleChangeStatus.bind(null, record),
      },
    ];
  }

  // 获取下拉菜单操作
  function getDropDownAction(record) {
    return [
      {
        label: '复制',
        onClick: handleCopy.bind(null, record),
      },
      {
        label: '删除',
        popConfirm: {
          title: '是否确认删除',
          confirm: handleDelete.bind(null, record),
        },
      },
    ];
  }
</script>
