<template>
    <div class="app-container">
        <!-- 多条件筛选查询栏 -->
        <el-form :inline="true" :model="queryParams" class="search-form">
            <DepartmentSelector :handleQuery="getChartData" v-model="deptIds"></DepartmentSelector>
            <el-form-item label="年级">
                <el-input v-model="grade" placeholder="如25级" clearable @keyup.enter="getChartData" />
            </el-form-item>
            <el-form-item>
                <el-button type="primary" icon="Search" @click="getChartData">查询</el-button>
                <el-button icon="Refresh" @click="resetQuery">重置</el-button>
            </el-form-item>
        </el-form>

        <!-- 图表容器：一行2个，自动换行 -->
        <div class="chart-wrapper">
            <div class="chart-item">
                <h3>学生系部分布</h3>
                <div ref="deptChartRef" class="chart" />
            </div>
            <div class="chart-item">
                <h3>学生专业分布</h3>
                <div ref="majorChartRef" class="chart" />
            </div>
            <div class="chart-item">
                <h3>学生年级分布（饼图）</h3>
                <div ref="gradePieChartRef" class="chart" />
            </div>
            <div class="chart-item">
                <h3>学生年级分布（柱状图）</h3>
                <div ref="gradeBarChartRef" class="chart" />
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import * as echarts from 'echarts'
import DepartmentSelector from '@/components/DepartmentSelectorForMajor/index.vue';

// 引入学生统计API
import {
    getChartDataByDepartment,
    getChartDataByMajor,
    getChartDataByGrade
} from "@/api/cqcst/student";

const deptIds = ref([])
const grade = ref(null)

// 2. 图表DOM引用
const deptChartRef = ref(null)
const majorChartRef = ref(null)
const gradePieChartRef = ref(null)
const gradeBarChartRef = ref(null)

// 3. 图表实例
let deptChart = null
let majorChart = null
let gradePieChart = null
let gradeBarChart = null

// 4. 初始化图表
const initCharts = () => {
    deptChart = echarts.init(deptChartRef.value)
    majorChart = echarts.init(majorChartRef.value)
    gradePieChart = echarts.init(gradePieChartRef.value)
    gradeBarChart = echarts.init(gradeBarChartRef.value)
}

// 5. 图表自适应（防抖处理）
let resizeTimer = null
const resizeCharts = () => {
    clearTimeout(resizeTimer)
    resizeTimer = setTimeout(() => {
        deptChart?.resize()
        majorChart?.resize()
        gradePieChart?.resize()
        gradeBarChart?.resize()
    }, 100)
}

// 6. 重置查询参数
const resetQuery = () => {
    deptIds.value = []
    grade.value = ''
    getChartData()
}

// 7. 获取所有图表数据并渲染
const getChartData = async () => {

    const params = {
        deptId: deptIds.value && deptIds.value.length ? deptIds.value[deptIds.value.length - 1] : null,
        clazz: grade.value
    }
    // 并行请求接口
    const [deptRes, majorRes, gradeRes] = await Promise.all([
        getChartDataByDepartment(params),
        getChartDataByMajor(params),
        getChartDataByGrade(params)
    ])


    // 渲染图表
    renderPieChart(deptChart, "系部", deptRes.data)
    renderPieChart(majorChart, "专业", majorRes.data)
    renderPieChart(gradePieChart, "年级", gradeRes.data)
    renderBarChart(gradeBarChart, "年级", gradeRes.data)
}

// 8. 统一渲染饼图（系部/专业/年级通用）
const renderPieChart = (chart, name, data) => {
    chart.setOption({
        tooltip: { trigger: "item", formatter: "{a} <br/>{b}: {c} 人 ({d}%)" },
        legend: { orient: "horizontal", bottom: 0, left: "center", data: data.map(i => i.name) },
        series: [{
            name,
            type: "pie",
            radius: ["40%", "70%"],
            label: { show: true, formatter: '{b}: {c}人 ({d}%)', fontSize: 12 },
            labelLine: { show: true },
            data: data.length > 0 ? data : [{ name: "暂无数据", value: 1 }]
        }]
    })
}

// 9. 渲染年级柱状图（柱子上显示具体人数）
const renderBarChart = (chart, name, data) => {
    // 提取x轴（年级）和y轴（人数）数据
    const xData = data.map(i => i.name + '级')
    const yData = data.map(i => i.value)
    chart.setOption({
        tooltip: { trigger: "axis", formatter: "{b}年级：{c} 人" },
        xAxis: {
            type: "category",
            data: xData.length > 0 ? xData : ["暂无数据"],
            axisLabel: { fontSize: 12 }
        },
        yAxis: {
            type: "value",
            name: "人数",
            min: 0,
            axisLabel: { formatter: '{value} 人' }
        },
        series: [{
            name,
            type: "bar",
            data: yData.length > 0 ? yData : [0],
            barWidth: "60%",
            itemStyle: { color: "#409EFF" },
            // 关键新增：柱子上方显示具体人数
            label: {
                show: true, // 开启显示
                position: 'top', // 显示在柱子顶部
                fontSize: 12, // 字体大小
                color: '#333', // 字体颜色
                formatter: '{c}人' // 显示格式：人数+人
            }
        }]
    })
}

// 10. 生命周期：挂载初始化/销毁释放
onMounted(() => {
    initCharts()
    getChartData()
    window.addEventListener('resize', resizeCharts)
})

onUnmounted(() => {
    window.removeEventListener('resize', resizeCharts)
    deptChart?.dispose()
    majorChart?.dispose()
    gradePieChart?.dispose()
    gradeBarChart?.dispose()
})
</script>

<style scoped>
/* 筛选栏样式 */
.search-form {
    padding: 20px;
    background: #fff;
    border-radius: 6px;
    border: 1px solid #ebeef5;
    margin-bottom: 20px;
}

/* 图表容器：一行2个核心布局 */
.chart-wrapper {
    display: flex;
    flex-wrap: wrap;
    gap: 20px;
}

/* 每个图表项：50%宽度-间距，盒模型防止溢出 */
.chart-item {
    width: calc(50% - 10px);
    box-sizing: border-box;
    border: 1px solid #ebeef5;
    border-radius: 6px;
    padding: 15px;
    background: #fff;
}

/* 图表标题 */
.chart-item h3 {
    text-align: center;
    margin: 0 0 10px 0;
    font-size: 16px;
    font-weight: 600;
    color: #333;
}

/* 图表容器大小，保证显示完整 */
.chart {
    width: 100%;
    height: 380px;
}

/* 响应式：小屏幕时一行1个 */
@media (max-width: 768px) {
    .chart-item {
        width: 100%;
    }
}
</style>