<template>
    <div class="app-container">
        <!-- 统一查询表单 -->
        <el-form :inline="true" class="search-box">
            <DepartmentSelector :handleQuery="getData" v-model="deptIds"></DepartmentSelector>

            <el-form-item label="专利类型">
                <el-select v-model="queryParams.leixing" clearable style="width:130px">
                    <el-option v-for="d in zhuanliType" :key="d.value" :label="d.label" :value="d.value" />
                </el-select>
            </el-form-item>

            <el-form-item label="授权日期">
                <el-date-picker v-model="dateRange" value-format="YYYY-MM-DD" type="daterange" range-separator="-"
                    start-placeholder="开始日期" end-placeholder="结束日期" />
            </el-form-item>

            <el-form-item>
                <el-button type="primary" icon="Search" @click="getData">查询</el-button>
                <el-button icon="Refresh" @click="reset">重置</el-button>
            </el-form-item>
        </el-form>

        <!-- 4张图表在同一页面 -->
        <div class="chart-wrapper">
            <div class="chart-item">
                <div class="chart-title">按学院汇总</div>
                <div ref="chartCollege" class="chart" />
            </div>

            <div class="chart-item">
                <div class="chart-title">按系部汇总</div>
                <div ref="chartDept" class="chart" />
            </div>

            <div class="chart-item">
                <div class="chart-title">按类型汇总</div>
                <div ref="chartType" class="chart" />
            </div>

            <div class="chart-item">
                <div class="chart-title">按获取年份汇总</div>
                <div ref="chartYear" class="chart" />
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, nextTick } from 'vue'
import * as echarts from 'echarts'
import {
    countByCollege,
    countByDept,
    countByType,
    countByYear,
} from '@/api/cqcst/zhuanli'
import DepartmentSelector from '@/components/DepartmentSelectorForCollege/index.vue'

const dateRange = ref([])
const deptIds = ref([])
const { proxy } = getCurrentInstance()
const { zhuanliType } = proxy.useDict('zhuanli_type')

const queryParams = ref({
    leixing: '',
    params: {}
})

const chartCollege = ref(null)
const chartDept = ref(null)
const chartType = ref(null)
const chartYear = ref(null)

let myChartCollege, myChartDept, myChartType, myChartYear
let resizeTimer = null

onMounted(() => {
    nextTick(() => {
        myChartCollege = echarts.init(chartCollege.value)
        myChartDept = echarts.init(chartDept.value)
        myChartType = echarts.init(chartType.value)
        myChartYear = echarts.init(chartYear.value)
        getData()
        window.addEventListener('resize', handleResize)
    })
})

const handleResize = () => {
    clearTimeout(resizeTimer)
    resizeTimer = setTimeout(() => {
        myChartCollege?.resize()
        myChartDept?.resize()
        myChartType?.resize()
        myChartYear?.resize()
    }, 100)
}

onUnmounted(() => {
    window.removeEventListener('resize', handleResize)
    clearTimeout(resizeTimer)
    myChartCollege?.dispose()
    myChartDept?.dispose()
    myChartType?.dispose()
    myChartYear?.dispose()
})

const reset = () => {
    deptIds.value = []
    dateRange.value = []
    queryParams.value = { leixing: '', params: {} }
    getData()
}

const getData = async () => {
    if (dateRange.value?.length === 2) {
        queryParams.value.params.beginTime = dateRange.value[0]
        queryParams.value.params.endTime = dateRange.value[1]
    }
    queryParams.value.params.deptId = deptIds.value.length ? deptIds.value.at(-1) : null
    const params = { ...queryParams.value }
console.log('params', params)
    try {
        const [collegeRes, deptRes, typeRes, yearRes] = await Promise.all([
            countByCollege(params),
            countByDept(params),
            countByType(params),
            countByYear(params)
        ])
        renderBar(myChartCollege, collegeRes.data || [])
        renderBar(myChartDept, deptRes.data || [])
        renderPie(myChartType, typeRes.data || [])
        renderBar(myChartYear, yearRes.data || [])
    } catch (err) {
        renderBar(myChartCollege, [])
        renderBar(myChartDept, [])
        renderPie(myChartType, [])
        renderBar(myChartYear, [])
    }
}

const renderBar = (chart, data) => {
    if (!chart) return
    if (!data || data.length === 0) {
        chart.setOption({ 
            title: { text: '暂无数据', left: 'center' }, 
            grid: { top: 30, bottom: 30, left: 40, right: 20 }, 
            xAxis: { data: [] }, 
            yAxis: {}, 
            series: [] 
        })
        return
    }
    
    // 判断数据量，如果数据过多，建议倾斜标签或省略
    const isManyData = data.length > 10;

    chart.setOption({
        tooltip: { trigger: 'axis' },
        grid: { 
            top: 30, 
            bottom: isManyData ? 60 : 30, 
            left: 40, 
            right: 50, // 保持右侧边距，防止文字被切
            containLabel: true 
        },
        xAxis: { 
            type: 'category', 
            data: data.map(i => i.name),
            axisLabel: {
                interval: isManyData ? 'auto' : 0, 
                rotate: isManyData ? 45 : 0,       
                formatter: function (value) {
                    return value.length > 6 ? value.substring(0, 6) + '...' : value; 
                }
            }
        },
        yAxis: { type: 'value' },
        series: [{ 
            type: 'bar', 
            data: data.map(i => i.value), 
            itemStyle: { color: '#409EFF' }, 
            label: { show: true, position: 'top' },
            markLine: {
                symbol: ['none', 'none'], 
                silent: true, 
                label: {
                    show: true,
                    position: 'insideEndTop', 
                    formatter: '平均 {c}', // 修改此处：添加“平均”前缀
                    color: '#ff7f0e',
                    fontSize: 12,
                    fontWeight: 'bold',
                    backgroundColor: 'rgba(255, 255, 255, 0.8)', 
                    padding: [2, 4],
                    borderRadius: 3
                },
                lineStyle: {
                    color: '#ff7f0e', 
                    type: 'dashed',   
                    width: 2
                },
                data: [
                    { 
                        type: 'average', 
                        name: '平均值',
                        precision: 1 
                    } 
                ]
            }
        }]
    }, true) 
}

const renderPie = (chart, data) => {
    if (!chart) return
    if (!data || data.length === 0) data = [{ name: '无数据', value: 1 }]
    
    chart.setOption({
        tooltip: { trigger: 'item', formatter: '{b}: {c}件 ({d}%)' },
        legend: { 
            type: 'scroll', 
            orient: 'vertical', 
            right: 10,          
            top: 20,
            bottom: 20,
            textStyle: {
                fontSize: 12
            }
        },
        // 移除 grid，因为饼图不需要直角坐标系网格，grid对pie无效且可能干扰布局
        series: [{ 
            type: 'pie', 
            radius: ['40%', '70%'], 
            center: ['40%', '50%'], 
            data,
            label: {
                show: true, // 开启标签显示
                position: 'outside', // 标签显示在外部
                formatter: '{b}\n{c}件 ({d}%)', // 显示格式：名称换行 数量件 (百分比%)
                fontSize: 12,
                color: '#666'
            },
            labelLine: {
                show: true, // 显示引导线
                length: 15,
                length2: 10,
                smooth: true
            },
            itemStyle: {
                borderRadius: 5,
                borderColor: '#fff',
                borderWidth: 2
            }
        }]
    }, true)
}
</script>

<style scoped>
.search-box {
    padding: 20px;
    background: #fff;
    border-radius: 10px;
    margin-bottom: 20px;
}

.chart-wrapper {
    display: flex;
    flex-wrap: wrap;
    gap: 16px;
}

.chart-item {
    flex: 1;
    min-width: 48%;
    background: #fff;
    border-radius: 12px;
    padding: 20px;
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.chart-title {
    text-align: center;
    font-weight: 600;
    margin-bottom: 10px;
    font-size: 14px;
}

.chart {
    width: 100%;
    height: 280px;
}

@media (max-width: 768px) {
    .chart-item {
        min-width: 100%;
    }
}
</style>