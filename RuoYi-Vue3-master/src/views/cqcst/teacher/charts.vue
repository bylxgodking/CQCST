<template>
    <div class="app-container">
        <!-- 查询表单 -->
        <el-form :inline="true" :model="queryParams" class="search-form">
            <DepartmentSelector :handleQuery="getChartData" v-model="deptIds">
            </DepartmentSelector>
            <el-form-item>
                <el-button type="primary" icon="Search" @click="getChartData">查询</el-button>
                <el-button icon="Refresh" @click="resetQuery">重置</el-button>
            </el-form-item>
        </el-form>

        <!-- 图表布局：一行2个 -->
        <div class="chart-wrapper">
            <div class="chart-item">
                <h3>教师职称分布</h3>
                <div ref="titleChartRef" class="chart" />
            </div>
            <div class="chart-item">
                <h3>教师学历分布</h3>
                <div ref="degreeChartRef" class="chart" />
            </div>
            <div class="chart-item">
                <h3>教师双师型分布</h3>
                <div ref="engineerChartRef" class="chart" />
            </div>
            <div class="chart-item">
                <h3>教师入职年限分布</h3>
                <div ref="entryYearChartRef" class="chart" />
            </div>
        </div>
    </div>
</template>

<script setup>
import DepartmentSelector from '@/components/DepartmentSelectorForCollege/index.vue';
import { ref, onMounted, onUnmounted } from 'vue'
import * as echarts from 'echarts'
import {
    getChartDataByTitle,
    getChartDataByDegree,
    getChartDataByEngineer,
    getChartDataByEntryYear
} from "@/api/cqcst/teacher";

const deptIds = ref([])


// 图表 DOM 引用
const titleChartRef = ref(null)
const degreeChartRef = ref(null)
const engineerChartRef = ref(null)
const entryYearChartRef = ref(null)

// 图表实例
let titleChart = null
let degreeChart = null
let engineerChart = null
let entryYearChart = null

// 初始化图表
let resizeTimer = null
const initCharts = () => {
    titleChart = echarts.init(titleChartRef.value)
    degreeChart = echarts.init(degreeChartRef.value)
    engineerChart = echarts.init(engineerChartRef.value)
    entryYearChart = echarts.init(entryYearChartRef.value)
}

// 自适应
const resizeCharts = () => {
    clearTimeout(resizeTimer)
    resizeTimer = setTimeout(() => {
        titleChart.resize()
        degreeChart.resize()
        engineerChart.resize()
        entryYearChart.resize()
    }, 100)
}

// 重置
const resetQuery = () => {
    deptIds.value = []
    getChartData()
}

// 获取数据
const getChartData = async () => {
    const params = {
        deptId: deptIds.value.length ? deptIds.value[deptIds.value.length - 1] : null
    }
    const [titleRes, degreeRes, engineerRes, entryYearRes] = await Promise.all([
        getChartDataByTitle(params),
        getChartDataByDegree(params),
        getChartDataByEngineer(params),
        getChartDataByEntryYear(params)
    ])

    renderChart(titleChart, "职称", titleRes.data)
    renderChart(degreeChart, "学历", degreeRes.data)
    renderChart(engineerChart, "双师型", engineerRes.data)
    renderChart(entryYearChart, "入职年限", entryYearRes.data)
}

// 统一渲染饼图
const renderChart = (chart, name, data) => {
    chart.setOption({
        tooltip: { trigger: "item", formatter: "{a} <br/>{b}: {c} ({d}%)" },
        legend: { orient: "horizontal", bottom: 0, left: "center", data: data.map(i => i.name) },
        series: [{
            name, type: "pie", radius: ["40%", "70%"],
            label: { show: true, formatter: '{b}: {c} ({d}%)', fontSize: 12 },
            labelLine: { show: true },
            data
        }]
    })
}

onMounted(() => {
    initCharts()
    getChartData()
    window.addEventListener('resize', resizeCharts)
})

onUnmounted(() => {
    window.removeEventListener('resize', resizeCharts)
    titleChart?.dispose()
    degreeChart?.dispose()
    engineerChart?.dispose()
    entryYearChart?.dispose()
})
</script>

<style scoped>
.chart-wrapper {
    margin-top: 20px;
    display: flex;
    flex-wrap: wrap;
    gap: 20px;
}

.chart-item {
    width: calc(50% - 10px);
    box-sizing: border-box;
    border: 1px solid #ebeef5;
    border-radius: 6px;
    padding: 15px;
    background: #fff;
}

.chart {
    width: 100%;
    height: 300px;
}

.chart-item h3 {
    text-align: center;
    margin: 0 0 10px 0;
    font-size: 16px;
    font-weight: 600;
}

.search-form {
    padding: 20px;
    background: #fff;
    border-radius: 6px;
    border: 1px solid #ebeef5;
}
</style>