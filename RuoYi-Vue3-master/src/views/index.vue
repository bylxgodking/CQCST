<template>
  <div class="dashboard-container">
    <div class="welcome-banner">
      <div class="welcome-left">
        <h2 class="welcome-title">欢迎回来，{{ nickName }}</h2>
        <p class="welcome-date">{{ currentDate }}</p>
      </div>
      <div class="welcome-right">
        <span class="welcome-badge">CQCST 管理平台</span>
      </div>
    </div>

    <el-row :gutter="16" class="stat-row">
      <el-col :xs="12" :sm="8" :md="4" v-for="item in statCards" :key="item.key">
        <div
          class="stat-card"
          :style="{ '--accent': item.color, '--accent-light': item.lightColor }"
          @click="item.route && $router.push(item.route)"
          :class="{ 'cursor-pointer': !!item.route }"
        >
          <div class="stat-icon-wrap">
            <component :is="item.icon" class="stat-icon" />
          </div>
          <div class="stat-info">
            <span class="stat-value">{{ item.value ?? '-' }}</span>
            <span class="stat-label">{{ item.label }}</span>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-row :gutter="16" class="chart-row">
      <el-col :xs="24" :md="12">
        <el-card shadow="hover" class="chart-card">
          <template #header>
            <div class="chart-header">
              <span class="chart-title">教师职称分布</span>
            </div>
          </template>
          <div ref="teacherTitleRef" class="chart-area" />
        </el-card>
      </el-col>
      <el-col :xs="24" :md="12">
        <el-card shadow="hover" class="chart-card">
          <template #header>
            <div class="chart-header">
              <span class="chart-title">学生年级分布</span>
            </div>
          </template>
          <div ref="studentGradeRef" class="chart-area" />
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="16" class="chart-row">
      <el-col :xs="24" :md="12">
        <el-card shadow="hover" class="chart-card">
          <template #header>
            <div class="chart-header">
              <span class="chart-title">科研项目年度趋势</span>
            </div>
          </template>
          <div ref="keyanYearRef" class="chart-area" />
        </el-card>
      </el-col>
      <el-col :xs="24" :md="12">
        <el-card shadow="hover" class="chart-card">
          <template #header>
            <div class="chart-header">
              <span class="chart-title">论文等级分布</span>
            </div>
          </template>
          <div ref="lunwenDengjiRef" class="chart-area" />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup name="Index">
import * as echarts from 'echarts'
import useUserStore from '@/store/modules/user'
import { listTeacher, getChartDataByTitle } from '@/api/cqcst/teacher'
import { listStudent, getChartDataByGrade } from '@/api/cqcst/student'
import { listKeyan, getKeyanYear } from '@/api/cqcst/keyan'
import { listLunwen, countByDengji } from '@/api/cqcst/lunwen'
import { listZhuanli } from '@/api/cqcst/zhuanli'
import { listRongyu } from '@/api/cqcst/rongyu'

const userStore = useUserStore()
const nickName = computed(() => userStore.nickName || userStore.name || '用户')

const currentDate = computed(() => {
  const d = new Date()
  const weekMap = ['日', '一', '二', '三', '四', '五', '六']
  return `${d.getFullYear()}年${d.getMonth() + 1}月${d.getDate()}日 星期${weekMap[d.getDay()]}`
})

const COLORS = ['#409EFF', '#67C23A', '#E6A23C', '#F56C6C', '#9B59B6', '#00BCD4', '#3498DB', '#2ECC71']

const teacherCount = ref(null)
const studentCount = ref(null)
const keyanCount = ref(null)
const lunwenCount = ref(null)
const zhuanliCount = ref(null)
const rongyuCount = ref(null)

const statCards = computed(() => [
  { key: 'teacher', label: '教师总数', value: teacherCount.value, color: '#409EFF', lightColor: '#ecf5ff', icon: 'User' },
  { key: 'student', label: '学生总数', value: studentCount.value, color: '#67C23A', lightColor: '#f0f9eb', icon: 'UserFilled' },
  { key: 'keyan', label: '科研项目', value: keyanCount.value, color: '#E6A23C', lightColor: '#fdf6ec', icon: 'Reading' },
  { key: 'lunwen', label: '论文发表', value: lunwenCount.value, color: '#F56C6C', lightColor: '#fef0f0', icon: 'Document' },
  { key: 'zhuanli', label: '专利成果', value: zhuanliCount.value, color: '#9B59B6', lightColor: '#f5eef8', icon: 'Stamp' },
  { key: 'rongyu', label: '荣誉奖项', value: rongyuCount.value, color: '#00BCD4', lightColor: '#e6f7f9', icon: 'Trophy' },
])

const teacherTitleRef = ref(null)
const studentGradeRef = ref(null)
const keyanYearRef = ref(null)
const lunwenDengjiRef = ref(null)

let charts = []

const safeCall = async (fn) => {
  try {
    return await fn()
  } catch {
    return null
  }
}

const loadCounts = async () => {
  const minQuery = { pageNum: 1, pageSize: 1 }
  const [t, s, k, l, z, r] = await Promise.all([
    safeCall(() => listTeacher(minQuery)),
    safeCall(() => listStudent(minQuery)),
    safeCall(() => listKeyan(minQuery)),
    safeCall(() => listLunwen(minQuery)),
    safeCall(() => listZhuanli(minQuery)),
    safeCall(() => listRongyu(minQuery)),
  ])
  teacherCount.value = t?.total ?? null
  studentCount.value = s?.total ?? null
  keyanCount.value = k?.total ?? null
  lunwenCount.value = l?.total ?? null
  zhuanliCount.value = z?.total ?? null
  rongyuCount.value = r?.total ?? null
}

const initChart = (domRef) => {
  if (!domRef.value) return null
  const chart = echarts.init(domRef.value)
  charts.push(chart)
  return chart
}

const renderDonut = (chart, name, data) => {
  if (!chart || !data?.length) return
  chart.setOption({
    tooltip: { trigger: 'item', formatter: '{a} <br/>{b}: {c} ({d}%)' },
    legend: { orient: 'horizontal', bottom: 0, left: 'center', textStyle: { fontSize: 12 } },
    color: COLORS,
    series: [{
      name,
      type: 'pie',
      radius: ['42%', '70%'],
      center: ['50%', '45%'],
      label: { show: true, formatter: '{b}: {c}', fontSize: 12 },
      labelLine: { show: true },
      emphasis: { itemStyle: { shadowBlur: 10, shadowOffsetX: 0, shadowColor: 'rgba(0,0,0,0.2)' } },
      data,
    }],
  })
}

const renderBar = (chart, name, data, unit = '') => {
  if (!chart || !data?.length) return
  const xData = data.map(i => i.name)
  const yData = data.map(i => i.value)
  chart.setOption({
    tooltip: { trigger: 'axis', formatter: `{b}：{c}${unit}` },
    color: COLORS,
    grid: { left: '3%', right: '4%', bottom: '3%', top: '12%', containLabel: true },
    xAxis: {
      type: 'category',
      data: xData,
      axisLabel: { fontSize: 12, rotate: xData.length > 6 ? 30 : 0 },
      axisTick: { alignWithLabel: true },
    },
    yAxis: { type: 'value', name: unit || '数量', axisLabel: { fontSize: 12 } },
    series: [{
      name,
      type: 'bar',
      barWidth: '50%',
      data: yData,
      itemStyle: {
        borderRadius: [4, 4, 0, 0],
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: '#409EFF' },
          { offset: 1, color: '#79bbff' },
        ]),
      },
      label: { show: true, position: 'top', fontSize: 11 },
    }],
  })
}

const renderAreaLine = (chart, name, data, unit = '') => {
  if (!chart || !data?.length) return
  const xData = data.map(i => i.name)
  const yData = data.map(i => i.value)
  chart.setOption({
    tooltip: { trigger: 'axis', formatter: `{b}：{c}${unit}` },
    grid: { left: '3%', right: '4%', bottom: '3%', top: '12%', containLabel: true },
    xAxis: {
      type: 'category',
      boundaryGap: false,
      data: xData,
      axisLabel: { fontSize: 12 },
    },
    yAxis: { type: 'value', name: unit || '数量', axisLabel: { fontSize: 12 } },
    series: [{
      name,
      type: 'line',
      smooth: true,
      symbol: 'circle',
      symbolSize: 8,
      data: yData,
      areaStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: 'rgba(230,162,60,0.4)' },
          { offset: 1, color: 'rgba(230,162,60,0.05)' },
        ]),
      },
      lineStyle: { width: 2, color: '#E6A23C' },
      itemStyle: { color: '#E6A23C', borderColor: '#fff', borderWidth: 2 },
      label: { show: true, position: 'top', fontSize: 11 },
    }],
  })
}

const loadCharts = async () => {
  const c1 = initChart(teacherTitleRef)
  const c2 = initChart(studentGradeRef)
  const c3 = initChart(keyanYearRef)
  const c4 = initChart(lunwenDengjiRef)

  const [titleRes, gradeRes, yearRes, dengjiRes] = await Promise.all([
    safeCall(() => getChartDataByTitle({})),
    safeCall(() => getChartDataByGrade({})),
    safeCall(() => getKeyanYear({})),
    safeCall(() => countByDengji({})),
  ])

  renderDonut(c1, '职称', titleRes?.data)
  renderBar(c2, '年级', gradeRes?.data?.map(i => ({ name: i.name + '级', value: i.value })), '人')
  renderAreaLine(c3, '科研项目', yearRes?.data, '项')
  renderDonut(c4, '论文等级', dengjiRes?.data)
}

let resizeTimer = null
const handleResize = () => {
  clearTimeout(resizeTimer)
  resizeTimer = setTimeout(() => {
    charts.forEach(c => c?.resize())
  }, 150)
}

onMounted(() => {
  loadCounts()
  loadCharts()
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
  charts.forEach(c => c?.dispose())
  charts = []
})
</script>

<style scoped lang="scss">
.dashboard-container {
  padding: 16px;
}

.welcome-banner {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 24px 28px;
  margin-bottom: 16px;
  border-radius: 12px;
  background: linear-gradient(135deg, #409eff 0%, #79bbff 100%);
  color: #fff;
}

.welcome-title {
  margin: 0 0 6px;
  font-size: 22px;
  font-weight: 600;
  letter-spacing: 0.5px;
}

.welcome-date {
  margin: 0;
  font-size: 14px;
  opacity: 0.85;
}

.welcome-badge {
  display: inline-block;
  padding: 6px 16px;
  border-radius: 20px;
  background: rgba(255, 255, 255, 0.2);
  font-size: 13px;
  font-weight: 500;
  backdrop-filter: blur(4px);
}

.cursor-pointer {
  cursor: pointer;
}

.stat-row {
  margin-bottom: 16px;
}

.stat-card {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 18px 16px;
  border-radius: 12px;
  background: var(--el-bg-color, #fff);
  border: 1px solid var(--el-border-color-light, #ebeef5);
  transition: box-shadow 0.25s ease, transform 0.25s ease;
  margin-bottom: 16px;

  &:hover {
    box-shadow: 0 4px 16px rgba(0, 0, 0, 0.08);
    transform: translateY(-2px);
  }
}

.stat-icon-wrap {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 48px;
  height: 48px;
  border-radius: 12px;
  background: var(--accent-light);
  flex-shrink: 0;
}

.stat-icon {
  width: 24px;
  height: 24px;
  color: var(--accent);
}

.stat-info {
  display: flex;
  flex-direction: column;
  min-width: 0;
}

.stat-value {
  font-size: 24px;
  font-weight: 700;
  color: var(--el-text-color-primary, #303133);
  line-height: 1.2;
}

.stat-label {
  font-size: 13px;
  color: var(--el-text-color-secondary, #909399);
  margin-top: 2px;
}

.chart-row {
  margin-bottom: 0;
}

.chart-card {
  margin-bottom: 16px;
  border-radius: 12px;
  border: 1px solid var(--el-border-color-light, #ebeef5);
  transition: box-shadow 0.25s ease;

  :deep(.el-card__header) {
    padding: 14px 20px;
    border-bottom: 1px solid var(--el-border-color-lighter, #f0f0f0);
  }

  :deep(.el-card__body) {
    padding: 12px 16px 16px;
  }
}

.chart-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.chart-title {
  font-size: 15px;
  font-weight: 600;
  color: var(--el-text-color-primary, #303133);
}

.chart-area {
  width: 100%;
  height: 320px;
}

@media (max-width: 768px) {
  .welcome-banner {
    flex-direction: column;
    align-items: flex-start;
    gap: 12px;
    padding: 20px;
  }

  .welcome-title {
    font-size: 18px;
  }

  .chart-area {
    height: 260px;
  }
}
</style>
