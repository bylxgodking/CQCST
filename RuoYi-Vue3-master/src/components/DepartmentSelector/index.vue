<template>
  <div>
    <el-form>
      <div style="display: flex;">
        <el-form-item label="归属部门">
          <el-cascader v-model="selDepts" :options="deptOptions" :props="{ value: 'id', checkStrictly: true }"
            value-key="deptId" placeholder="选择所属部门" style="width: 500px;" clearable></el-cascader>
        </el-form-item>
        <el-form-item label="班级" style="margin-left: 20px;width: 300px;" v-if="hasClazz">
          <el-input v-model="data.clazz" placeholder="请输入班级" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="归属人" style="margin-left: 20px;width: 300px;">
          <el-input v-model="data.name" placeholder="请输入成果归属人" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="成果位次" style="margin-left: 20px;">
          <el-select v-model="data.sortFlag" style="width: 100px;">
            <el-option label="等于" value="等于"></el-option>
            <el-option label="小于" value="小于"></el-option>
            <el-option label="大于" value="大于"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item style="margin-left: 20px;"> <el-input v-model="data.sort" clearable @keyup.enter="handleQuery" />
        </el-form-item>
      </div>
    </el-form>
  </div>
</template>

<script setup>
import { listDeptTree } from "@/api/system/dept"
import { reactive } from "vue"
const deptOptions = ref([])
const selDepts = ref([])
const data = reactive({
  deptId: null,
  clazz: null,
  name: null,
  sortFlag: '等于',
  sort: null
})

onMounted(() => {
  listDeptTree().then(response => {
    deptOptions.value = response.data[0]?.children || []
  })
})

// 是否包含班级框
const props = defineProps({
  hasClazz: {
    type: Boolean,
    default: false
  },
  handleQuery: {
    type: Function,
    default: () => { }
  }
})

// 关键：必须暴露方法给父组件
defineExpose({
  getData: () => {
    if (selDepts.value && selDepts.value.length > 0)
      data.deptId = selDepts.value[selDepts.value.length - 1]
    else
      data.deptId = null
    return data
  },
  reset: () => {
    data.deptId = null
    data.clazz = null
    data.name = null
    data.sortFlag = '等于'
    data.sort = null
    selDepts.value = []
  }
})
</script>