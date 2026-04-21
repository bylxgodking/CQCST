<template>
    <div class="app-container">
        <!-- 多条件查询 -->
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

        <!-- 图表布局：一行2图 -->
        <div class="chart-layout">
            <div class="chart-card">
                <div class="card-title">教研项目级别分布</div>
                <div ref="chart1" class="chart" />
            </div>
            <div class="chart-card">
                <div class="card-title">教研项目状态分布</div>
                <div ref="chart2" class="chart" />
            </div>
            <div class="chart-card">
                <div class="card-title">教研项目归属系部分布</div>
                <div ref="chart3" class="chart" />
            </div>
            <div class="chart-card">
                <div class="card-title">教研项目立项时间统计</div>
                <div ref="chart4" class="chart" />
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, nextTick } from 'vue'
import * as echarts from 'echarts'
import { getJiaogaiJibie, getJiaogaiZhuangtai, getJiaogaiDept, getJiaogaiLixiangTime } from '@/api/cqcst/jiaogai'
import DepartmentSelector from '@/components/DepartmentSelectorForCollege/index.vue';
const daterangeRiqi = ref([])
const { proxy } = getCurrentInstance()
const { jibie, xmzt } = proxy.useDict('jibie', 'xmzt')

const deptIds = ref([])
const queryParams = ref({
    jibie: '',
    zhuangtai: '',
    params: {}
})

const chart1 = ref(null), chart2 = ref(null), chart3 = ref(null), chart4 = ref(null)
let c1, c2, c3, c4, resizeTimer = null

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

const handleResize = () => {
    clearTimeout(resizeTimer)
    resizeTimer = setTimeout(() => {
        c1?.resize(); c2?.resize(); c3?.resize(); c4?.resize()
    }, 100)
}

onUnmounted(() => {
    window.removeEventListener('resize', handleResize)
    clearTimeout(resizeTimer)
    c1?.dispose(); c2?.dispose(); c3?.dispose(); c4?.dispose()
})

const reset = () => {
    deptIds.value = []
    daterangeRiqi.value = []
    queryParams.value = {
        jibie: '',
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
            getJiaogaiJibie(p), getJiaogaiZhuangtai(p), getJiaogaiDept(p), getJiaogaiLixiangTime(p)
        ])
        renderPie(c1, '级别', r1?.data || [])
        renderPie(c2, '状态', r2?.data || [])
        renderPie(c3, '系部', r3?.data || [])
        renderBar(c4, '时间', r4?.data || [])
    } catch (e) {
        renderPie(c1, '级别', []); renderPie(c2, '状态', []); renderPie(c3, '系部', []); renderBar(c4, '时间', [])
    }
}

const renderPie = (chart, name, data) => {
    if (!chart) return
    if (!data.length) {
        chart.setOption({
            tooltip: { trigger: 'item' },
            legend: { bottom: 0, left: 'center' },
            series: [{ name, type: 'pie', radius: ['40%', '70%'], label: { show: true, formatter: '无数据' }, data: [{ name: '无数据', value: 1 }] }]
        })
        return
    }
    chart.setOption({
        tooltip: { trigger: 'item', formatter: '{b}: {c} 项 ({d}%)' },
        legend: { bottom: 0, left: 'center', data: data.map(x => x?.name || '-') },
        series: [{ name, type: 'pie', radius: ['40%', '70%'], label: { show: true, formatter: '{b}: {c}项 ({d}%)' }, data }]
    })
}

const renderBar = (chart, name, data) => {
    if (!chart) return
    if (!data.length) {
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
        return
    }
    const xData = data.map(x => x?.name || ''), yData = data.map(x => x?.value || 0)
    chart.setOption({
        title: { show: false },
        tooltip: { trigger: 'axis' },
        xAxis: { type: 'category', data: xData, axisLabel: { rotate: 30 } },
        yAxis: { type: 'value', name: '项目数' },
        series: [{ name, type: 'bar', data: yData, itemStyle: { color: '#409EFF' }, label: { show: true, position: 'top' } }]
    })
}
</script>

<style scoped>
.search-box {
    padding: 20px 24px;
    background: #fff;
    border-radius: 12px;
    margin-bottom: 20px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
}

.time-sep {
    margin: 0 8px;
    color: #999;
}

.chart-layout {
    display: flex;
    flex-wrap: wrap;
    gap: 16px;
}

.chart-card {
    width: calc(50% - 8px);
    background: #fff;
    border-radius: 12px;
    padding: 18px;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
    box-sizing: border-box;
}

.card-title {
    font-size: 15px;
    font-weight: 600;
    text-align: center;
    margin-bottom: 12px;
    color: #333;
}

.chart {
    width: 100%;
    height: 300px;
}

@media (max-width: 768px) {
    .chart-card {
        width: 100%;
    }
}
</style>