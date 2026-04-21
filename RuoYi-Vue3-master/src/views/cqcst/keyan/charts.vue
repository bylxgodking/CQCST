<template>
  <div class="app-container">
    <!-- 查询条件 -->
    <el-form :inline="true" :model="queryParams" class="search-box">
      <DepartmentSelector :handleQuery="getChartData" v-model="deptIds"></DepartmentSelector>
      <el-form-item label="项目级别" prop="jibie">
        <el-select v-model="queryParams.jibie" placeholder="请选择项目级别" clearable>
          <el-option v-for="dict in jibie" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="当前状态" prop="zhuangtai">
        <el-select v-model="queryParams.zhuangtai" placeholder="请选择当前状态" clearable>
          <el-option v-for="dict in xmzt" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="立项时间">
        <el-date-picker v-model="daterangeRiqi" value-format="YYYY-MM-DD" type="daterange" range-separator="-"
          start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="getData">查询</el-button>
        <el-button icon="Refresh" @click="reset">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 图表布局 → 美观排版 -->
    <div class="chart-layout">
      <div class="chart-card">
        <div class="card-title">项目级别分布</div>
        <div ref="chart1" class="chart" />
      </div>
      <div class="chart-card">
        <div class="card-title">项目状态分布</div>
        <div ref="chart2" class="chart" />
      </div>
      <div class="chart-card">
        <div class="card-title">项目归属系部分布</div>
        <div ref="chart3" class="chart" />
      </div>
      <div class="chart-card">
        <div class="card-title">立项年度统计</div>
        <div ref="chart4" class="chart" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, nextTick } from 'vue'
import * as echarts from 'echarts'
import { getKeyanLevel, getKeyanStatus, getKeyanDept, getKeyanYear } from '@/api/cqcst/keyan'
import DepartmentSelector from '@/components/DepartmentSelectorForCollege/index.vue';
const { proxy } = getCurrentInstance()
const { jibie, xmzt } = proxy.useDict('jibie', 'xmzt')
const daterangeRiqi = ref([])
const deptIds = ref([])
const queryParams = ref({
  jibie: '',
  zhuangtai: '',
  zhuangtai: '',
  params: {}
})

const chart1 = ref(null)
const chart2 = ref(null)
const chart3 = ref(null)
const chart4 = ref(null)

let c1, c2, c3, c4
let resizeTimer = null

// 初始化（修复 ECharts 主进程报错）
onMounted(() => {
  nextTick(() => {
    c1 = echarts.init(chart1.value)
    c2 = echarts.init(chart2.value)
    c3 = echarts.init(chart3.value)
    c4 = echarts.init(chart4.value)
    getData()
    window.addEventListener('resize', handleResize)
  })
})

// 防抖 resize（彻底解决报错）
const handleResize = () => {
  clearTimeout(resizeTimer)
  resizeTimer = setTimeout(() => {
    c1?.resize()
    c2?.resize()
    c3?.resize()
    c4?.resize()
  }, 100)
}

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
  clearTimeout(resizeTimer)
  c1?.dispose()
  c2?.dispose()
  c3?.dispose()
  c4?.dispose()
})

const reset = () => {
  deptIds.value = []
  daterangeRiqi.value = []
  queryParams.value = {
    jibie: '',
    zhuangtai: '',
    zhuangtai: '',
    params: {}
  }
  getData()
}

const getData = async () => {
  if (null != daterangeRiqi.value && '' != daterangeRiqi.value) {
    queryParams.value.params["beginTime"] = daterangeRiqi.value[0]
    queryParams.value.params["endTime"] = daterangeRiqi.value[1]
  }
  queryParams.value.params['deptId'] = deptIds.value.length ? deptIds.value[deptIds.value.length - 1] : null

  const p = { ...queryParams.value }
  try {
    const [r1, r2, r3, r4] = await Promise.all([
      getKeyanLevel(p), getKeyanStatus(p), getKeyanDept(p), getKeyanYear(p)
    ])
    pie(c1, '级别', r1?.data || [])
    pie(c2, '状态', r2?.data || [])
    pie(c3, '系部', r3?.data || [])
    bar(c4, '立项年度', r4?.data || [])
  } catch (e) {
    pie(c1, '级别', [])
    pie(c2, '状态', [])
    pie(c3, '系部', [])
    bar(c4, '年度', [])
  }
}

const pie = (chart, name, data) => {
  if (!chart) return
  if (!data || data.length === 0) {
    chart.setOption({
      tooltip: { trigger: 'item' },
      legend: { bottom: 0, left: 'center' },
      series: [{
        name, type: 'pie', radius: ['40%', '70%'],
        label: { show: true, formatter: '无数据' },
        data: [{ name: '无数据', value: 1 }]
      }]
    })
    return
  }
  chart.setOption({
    tooltip: { trigger: 'item', formatter: '{b}: {c} 项 ({d}%)' },
    legend: { bottom: 0, left: 'center', orient: 'horizontal', data: data.map(x => x?.name || '-') },
    series: [{
      name, type: 'pie', radius: ['40%', '70%'],
      label: { show: true, formatter: '{b}: {c}项 ({d}%)' },
      labelLine: { show: true },
      data: data
    }]
  })
}

const bar = (chart, name, data) => {
  if (!chart) return;

  // 无数据时 → 完整清空 + 显示暂无数据（彻底清除旧图表）
  if (!data || data.length === 0) {
    chart.setOption({
      title: {
        text: '暂无数据',
        left: 'center',
        top: 'center',
        textStyle: {
          fontSize: 16,
          color: '#999'
        }
      },
      xAxis: {
        type: 'category',
        data: [] // 清空X轴
      },
      yAxis: {
        type: 'value',
        data: [] // 清空Y轴
      },
      series: [], // 关键：清空所有柱子数据
      tooltip: {
        show: false // 无数据时隐藏提示框
      },
      legend: {
        show: false
      }
    }, true);
    return;
  }

  // 有数据时 → 正常渲染
  const xData = data.map(i => i?.name || '');
  const yData = data.map(i => i?.value || 0);
  chart.setOption({
    title: { show: false }, // 隐藏暂无数据
    tooltip: { trigger: 'axis', show: true },
    legend: { show: true },
    xAxis: { type: 'category', data: xData },
    yAxis: { type: 'value', name: '项目数' },
    series: [{
      name, type: 'bar', data: yData, itemStyle: { color: '#409EFF' },
      label: { show: true, position: 'top', formatter: '{c}' }
    }]
  }, true);
}
</script>

<style scoped>
/* === 搜索框美化 === */
.search-box {
  padding: 20px 24px;
  background: #fff;
  border-radius: 12px;
  margin-bottom: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
}

/* === 图表布局（核心美观） === */
.chart-layout {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
}

/* 一行2个 */
.chart-card {
  width: calc(50% - 10px);
  background: #ffffff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
  box-sizing: border-box;
}

/* 全屏卡片 */
.card-full {
  width: 100%;
}

.card-title {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  text-align: center;
  margin-bottom: 15px;
}

.chart {
  width: 100%;
  height: 250px;
}

/* 小屏幕自适应 */
@media (max-width: 768px) {
  .chart-card {
    width: 100%;
  }
}
</style>