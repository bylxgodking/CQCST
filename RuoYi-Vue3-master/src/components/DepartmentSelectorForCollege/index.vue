<template>
  <el-form-item label="归属部门" v-if="deptOptions.length">
    <el-cascader v-model="selDepts" :options="deptOptions" :props="{ value: 'id', checkStrictly: true }"
      value-key="deptId" placeholder="选择所属部门" @change="handleChange"></el-cascader>
  </el-form-item>
</template>

<script setup>
import { listDeptTree } from "@/api/system/dept"
const deptOptions = ref([])

onMounted(() => {
  listDeptTree().then(response => {
    let datas = []
    if (response.data.length == 1 && response.data[0].children)  // 学校|学院
      datas = response.data[0].children

    if (datas.length == 1 && datas[0].children)  // 学院|系部
      datas = datas[0].children

    datas.forEach(item => {
      if (item.children) {
        delete item.children;
        return item
      }
    });
    deptOptions.value = datas
  })
})

// 是否包含班级框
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

// 关键：必须暴露方法给父组件
// const data = reactive({
//   college: null,
//   department: null
// })
// defineExpose({
//   getData: () => {
//     data.college = selDepts.value && selDepts.value.length > 0 ? selDepts.value[0] : null
//     data.department = selDepts.value && selDepts.value.length > 1 ? selDepts.value[1] : null
//     return data
//   },
//   reset: () => {
//     data.college = null
//     data.department = null
//     selDepts.value = []
//   }
// })
</script>