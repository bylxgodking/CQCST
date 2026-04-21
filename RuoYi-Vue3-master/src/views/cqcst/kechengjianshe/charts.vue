<template>
    <div class="app-container">
        <el-form :inline="true" class="search-box">
            <DepartmentSelector :handleQuery="getChartData" v-model="deptIds"></DepartmentSelector>
            <el-form-item label="项目级别" prop="jibie">
                <el-select v-model="queryParams.jibie" placeholder="请选择项目级别" clearable style="width: 120px;">
                    <el-option v-for="dict in jibie" :key="dict.value" :label="dict.label" :value="dict.value" />
                </el-select>
            </el-form-item>
            <el-form-item label="建设类型" prop="leixing">
                <el-select v-model="queryParams.leixing" placeholder="请选择建设类型" clearable style="width: 120px;">
                    <el-option v-for="dict in kcjslx" :key="dict.value" :label="dict.label" :value="dict.value" />
                </el-select>
            </el-form-item>
            <el-form-item label="当前状态" prop="zhuangtai">
                <el-select v-model="queryParams.zhuangtai" placeholder="请选择当前状态" clearable style="width: 120px;">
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

        <div class="chart-layout">
            <div class="chart-card">
                <div class="card-title">项目级别分布</div>
                <div ref="chart1" class="chart" />
            </div>
            <div class="chart-card">
                <div class="card-title">建设类型分布</div>
                <div ref="chart2" class="chart" />
            </div>
            <div class="chart-card">
                <div class="card-title">项目状态分布</div>
                <div ref="chart3" class="chart" />
            </div>
            <div class="chart-card">
                <div class="card-title">立项年份统计</div>
                <div ref="chart4" class="chart" />
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, nextTick } from 'vue'
import * as echarts from 'echarts'
import {
    getKechengJibie,
    getKechengLeixing,
    getKechengZhuangtai,
    getKechengYear
} from '@/api/cqcst/kechengjianshe'
import DepartmentSelector from '@/components/DepartmentSelectorForCollege/index.vue';
const daterangeRiqi = ref([])
const { proxy } = getCurrentInstance()
const { jibie, kcjslx, xmzt } = proxy.useDict('jibie', 'kcjslx', 'xmzt')

const deptIds = ref([])
const queryParams = ref({
    jibie: '',
    leixing: '',
    zhuangtai: '',
    params: {}
})

const chart1 = ref(null), chart2 = ref(null), chart3 = ref(null), chart4 = ref(null)
let c1, c2, c3, c4
let resizeTimer = null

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
        leixing: '',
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
            getKechengJibie(p),
            getKechengLeixing(p),
            getKechengZhuangtai(p),
            getKechengYear(p)
        ])
        pie(c1, '级别', r1?.data || [])
        pie(c2, '类型', r2?.data || [])
        pie(c3, '状态', r3?.data || [])
        bar(c4, '年份', r4?.data || [])
    } catch (e) {
        pie(c1, '级别', []); pie(c2, '类型', []); pie(c3, '状态', []); bar(c4, '年份', [])
    }
}

const pie = (chart, name, data) => {
    if (!chart) return
    if (!data.length) {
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
        tooltip: { trigger: 'item', formatter: '{b}: {c}项 ({d}%)' },
        legend: { bottom: 0, left: 'center', data: data.map(x => x?.name || '-') },
        series: [{
            name, type: 'pie', radius: ['40%', '70%'],
            label: { show: true, formatter: '{b}: {c}项 ({d}%)' },
            data
        }]
    })
}

const bar = (chart, name, data) => {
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
    const x = data.map(i => i?.name || '')
    const y = data.map(i => i?.value || 0)
    chart.setOption({
        title: { show: false },
        tooltip: { trigger: 'axis' },
        xAxis: { type: 'category', data: x },
        yAxis: { type: 'value', name: '数量' },
        series: [{
            name, type: 'bar', data: y,
            itemStyle: { color: '#409EFF' },
            label: { show: true, position: 'top', formatter: '{c}' }
        }]
    })
}
</script>

<style scoped>
.search-box {
    padding: 20px;
    background: #fff;
    border-radius: 10px;
    margin-bottom: 20px;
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
    padding: 20px;
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.card-title {
    text-align: center;
    font-weight: 600;
    margin-bottom: 10px;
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