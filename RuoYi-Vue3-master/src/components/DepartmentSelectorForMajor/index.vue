<template>
  <el-form-item label="归属部门">
    <el-cascader v-model="selDepts" :options="deptOptions" :props="{ value: 'id', checkStrictly: true }"
      value-key="deptId" @change="handleChange" clearable placeholder="选择所属部门">
    </el-cascader>
  </el-form-item>
</template>

<script setup>
import { listDeptTree } from "@/api/system/dept"
const deptOptions = ref([])
onMounted(() => {
  listDeptTree().then(response => {
    deptOptions.value = response.data[0]?.children || []
  })
})

const props = defineProps({
  handleQuery: {
    type: Function,
    default: () => { }
  },
  modelValue: [String, Number]
})

const selDepts = ref([])

const emit = defineEmits(['update:modelValue'])
function handleChange(val) {
  emit('update:modelValue', val)
}

// 监听父组件传入的字符串 → 自动转数组（回显）
watch(() => props.modelValue, (val) => {
  if (!val)
    selDepts.value = []
  else
    selDepts.value = val
}, { immediate: true })

// // 监听子组件选择 → 取最后一位同步给父组件
// watch(selDepts, (val) => {
//   if (val && val.length > 0)
//     emit('update:modelValue', val[val.length - 1])
//   else
//     emit('update:modelValue', null)
// }, { deep: true })
</script>