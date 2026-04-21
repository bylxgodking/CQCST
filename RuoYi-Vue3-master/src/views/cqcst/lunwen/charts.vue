<template>
  <div class="app-container">
    <!-- 查询条件：学院、系部、方向、等级、时间范围 -->
    <el-form :inline="true" :model="queryParams" class="search-form">
      <DepartmentSelector :handleQuery="getChartData"  ref="departmentSelector"></DepartmentSelector>

      <el-form-item label="论文方向" prop="fangxiang">
        <el-select v-model="queryParams.fangxiang" placeholder="请选择方向" clearable>
          <el-option v-for="dict in lwfx" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="论文等级" prop="dengji">
        <el-select v-model="queryParams.dengji" placeholder="请选择等级" clearable>
          <el-option v-for="dict in lwlx" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="发表日期" style="width: 308px">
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
        <h3>论文方向分布</h3>
        <div ref="chart1" class="chart" />
      </div>
      <div class="chart-item">
        <h3>论文等级分布</h3>
        <div ref="chart2" class="chart" />
      </div>
      <div class="chart-item">
        <h3>成果归属系部</h3>
        <div ref="chart3" class="chart" />
      </div>
      <div class="chart-item">
        <h3>发表月份趋势</h3>
        <div ref="chart4" class="chart" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import DepartmentSelector from '@/components/DepartmentSelector/index.vue';
import * as echarts from 'echarts'
import {
  countByFangxiang,
  countByDengji,
  countByDepartment,
  countByMonth
} from '@/api/cqcst/lunwen'

const departmentSelector = ref(null)
const { proxy } = getCurrentInstance()
const { lwfx, lwlx, jsxs } = proxy.useDict('lwfx', 'lwlx', 'jsxs')
const daterangeRiqi = ref([])

// 查询条件
const queryParams = ref({
  fangxiang: '',
  dengji: '',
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
    fangxiang: '',
    dengji: '',
    beginTime: '',
    endTime: ''
  }
  getData()
}

// 查询数据
const getData = async () => {
  if (null != daterangeRiqi.value && '' != daterangeRiqi.value) {
    queryParams.value.params["beginTime"] = daterangeRiqi.value[0]
    queryParams.value.params["endTime"] = daterangeRiqi.value[1]
  }
  queryParams.value.params = { ...queryParams.value.params, ...departmentSelector.value.getData() }
  
  const p = { ...queryParams.value,  }
  const [r1, r2, r3, r4] = await Promise.all([
    countByFangxiang(p),
    countByDengji(p),
    countByDepartment(p),
    countByMonth(p)
  ])

  pie(c1, '方向', r1.data)
  pie(c2, '等级', r2.data)
  pie(c3, '系部', r3.data)
  line(c4, '发表月份', r4.data)
}

// 饼图
const pie = (chart, name, data) => {
  chart.setOption({
    tooltip: { trigger: 'item', formatter: '{b}: {c}篇 ({d}%)' },
    legend: { bottom: 0, left: 'center', orient: 'horizontal', data: data.map(x => x.name) },
    series: [{
      name,
      type: 'pie',
      radius: ['40%', '70%'],
      label: { show: true, formatter: '{b}: {c}篇({d}%)' },
      labelLine: { show: true },
      data: data.length ? data : [{ name: '无数据', value: 1 }]
    }]
  })
}

// 折线图
const line = (chart, name, data) => {
  const xData = data.map(x => x.name)
  const yData = data.map(x => x.value)
  chart.setOption({
    tooltip: { trigger: 'axis' },
    xAxis: { type: 'category', data: xData },
    yAxis: { type: 'value', name: '篇数' },
    series: [{
      name,
      type: 'line',
      smooth: true,
      data: yData,
      label: { show: true, formatter: '{c}篇' }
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