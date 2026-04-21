<template>
  <div class="app-container">
    <!-- 查询条件：学院、系部、荣誉类型、级别、时间范围 -->
    <el-form :inline="true" :model="queryParams" class="search-form">
      <DepartmentSelector :handleQuery="getChartData"  ref="departmentSelector"></DepartmentSelector>

      <el-form-item label="荣誉类型" prop="leixing">
        <el-select v-model="queryParams.leixing" placeholder="请选择类型" clearable>
          <el-option v-for="dict in huojiangleixing" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="荣誉级别" prop="jibie">
        <el-select v-model="queryParams.jibie" placeholder="请选择级别" clearable>
          <el-option v-for="dict in jibie" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="获得日期" style="width: 308px">
        <el-date-picker v-model="daterangeRiqi" value-format="YYYY-MM-DD" type="daterange" range-separator="-"
          start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="getData">查询</el-button>
        <el-button icon="Refresh" @click="reset">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 图表：一行2个 -->
    <div class="chart-wrapper">
      <div class="chart-item">
        <h3>荣誉类型分布</h3>
        <div ref="chart1" class="chart" />
      </div>
      <div class="chart-item">
        <h3>荣誉级别分布</h3>
        <div ref="chart2" class="chart" />
      </div>
      <div class="chart-item">
        <h3>成果归属系部</h3>
        <div ref="chart3" class="chart" />
      </div>
      <div class="chart-item">
        <h3>获得年份趋势</h3>
        <div ref="chart4" class="chart" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, getCurrentInstance } from 'vue'
import DepartmentSelector from '@/components/DepartmentSelector/index.vue';
import * as echarts from 'echarts'
import {
  countByLeixing,
  countByJibie,
  countByDepartment,
  countByYear
} from '@/api/cqcst/rongyu'

const departmentSelector = ref(null)
const { proxy } = getCurrentInstance()

// 字典：荣誉类型 / 荣誉级别（你自己修改字典编码）
const { huojiangleixing, jibie } = proxy.useDict('huojiangleixing', 'jibie')

const daterangeRiqi = ref([])

// 查询条件
const queryParams = ref({
  leixing: '',
  jibie: '',
  params: {}
})

// 图表
const chart1 = ref(null)
const chart2 = ref(null)
const chart3 = ref(null)
const chart4 = ref(null)

let c1, c2, c3, c4

// 初始化
const init = () => {
  c1 = echarts.init(chart1.value)
  c2 = echarts.init(chart2.value)
  c3 = echarts.init(chart3.value)
  c4 = echarts.init(chart4.value)
}

// 自适应
const resize = () => {
  c1?.resize()
  c2?.resize()
  c3?.resize()
  c4?.resize()
}

// 重置
const reset = () => {
  departmentSelector.value.reset()
  daterangeRiqi.value = []
  queryParams.value = {
    leixing: '',
    jibie: ''
  }
  getData()
}

// 查询数据
const getData = async () => {
  if (daterangeRiqi.value && daterangeRiqi.value.length === 2) {
    queryParams.value.params["beginRiqi"] = daterangeRiqi.value[0]
    queryParams.value.params["endRiqi"] = daterangeRiqi.value[1]
  }
  queryParams.value.params = { ...queryParams.value.params, ...departmentSelector.value.getData() }
  
  const p = { ...queryParams.value }
  const [r1, r2, r3, r4] = await Promise.all([
    countByLeixing(p),
    countByJibie(p),
    countByDepartment(p),
    countByYear(p)
  ])

  pie(c1, '类型', r1.data)
  pie(c2, '级别', r2.data)
  pie(c3, '系部', r3.data)
  bar(c4, '获得年份', r4.data)
}

// 饼图（修复空数据报错）
const pie = (chart, name, data) => {
  // 空数据兜底
  if (!data || data.length === 0) {
    data = [{ name: '无数据', value: 0 }]
  }
  chart.setOption({
    tooltip: { trigger: 'item', formatter: '{b}: {c}项 ({d}%)' },
    legend: { 
      bottom: 0, 
      left: 'center', 
      orient: 'horizontal', 
      data: data.map(x => x.name || '未知') // 防止name undefined
    },
    series: [{
      name,
      type: 'pie',
      radius: ['40%', '70%'],
      label: { show: true, formatter: '{b}: {c}项({d}%)' },
      labelLine: { show: true },
      data: data
    }]
  })
}

// 折线图（修复空数据报错）
const bar = (chart, name, data) => {
  if (!data || data.length === 0) {
    data = [{ name: '无数据', value: 0 }]
  }
  const xData = data.map(item => item.name || '未知')
  const yData = data.map(item => item.value || 0)

  chart.setOption({
    tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
    xAxis: {
      type: 'category',
      data: xData
    },
    yAxis: {
      type: 'value',
      name: '项数'
    },
    series: [{
      name: '荣誉数量',
      type: 'bar',
      barWidth: '40%',
      data: yData,
      label: {
        show: true,
        position: 'top',
        formatter: '{c}'
      }
    }]
  })
}

onMounted(() => {
  init()
  getData()
  window.addEventListener('resize', resize)
})

onUnmounted(() => {
  window.removeEventListener('resize', resize)
  c1?.dispose()
  c2?.dispose()
  c3?.dispose()
  c4?.dispose()
})
</script>

<style scoped>
.search-form {
  padding: 20px;
  background: #fff;
  border-radius: 6px;
  margin-bottom: 20px;
}

.chart-wrapper {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
}

.chart-item {
  width: calc(50% - 10px);
  border: 1px solid #eee;
  padding: 15px;
  border-radius: 6px;
  background: #fff;
}

.chart-item h3 {
  text-align: center;
  margin-bottom: 10px;
}

.chart {
  width: 100%;
  height: 300px;
}
</style>