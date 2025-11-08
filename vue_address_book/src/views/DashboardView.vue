<template>
    <div class="registerData">
        
    </div>
    <div class="echarts-box">
        <div id="RoomEchart" :style="{ width: '700px', height: '60vh' }" ref="RoomEchart"></div>
    </div>
</template>

<script lang="ts">
import { defineComponent, onMounted, ref, nextTick } from 'vue';
import * as echarts from 'echarts';
import CountTo from '@/components/CountTo.vue'
import request from '@/utils/request';

export default defineComponent({
    name: 'DashboardView',
    components: {
        CountTo
    },
    setup() {
        // 初始化注册数据
        const yearVal = ref(0)
        const monthVal = ref(0)
        const weekVal = ref(0)
        const resData = ref<any[]>([])
        const RoomEchart = ref<HTMLElement | null>(null)
        const chart = ref<any>(null)

        const getRoomData = async () => {
            try {
                const res = await request.get('/sys/user', {
                    params: {
                        pageNum: 1,
                        pageSize: 1000,
                        search: ''
                    }
                })
                resData.value = res.data.records || []
                console.log("resData", resData.value)
                return resData.value
            } catch (error) {
                console.error('获取用户数据失败:', error)
                return []
            }
        }

        const initRoomChart = async () => {
            try {
                // 先获取数据
                await getRoomData();
                
                // 等待DOM更新
                await nextTick()
                
                console.log("用户数据:", resData.value)

                if (!RoomEchart.value) {
                    console.error("图表容器未找到")
                    return
                }

                // 统计不同role的人数
                const roleCount: Record<string, number> = {};

                // 遍历统计角色数量
                resData.value.forEach(user => {
                    const role = user.role?.toString() || '未知';
                    roleCount[role] = (roleCount[role] || 0) + 1;
                });

                console.log("角色统计:", roleCount);

                // 角色名称映射
                const roleNameMap: Record<string, string> = {
                    '1': '管理员',
                    '2': '亲人通讯录',
                    '3': '朋友通讯录',
                    '未知': '未知角色'
                };

                // 销毁之前的图表实例
                if (chart.value) {
                    chart.value.dispose()
                }

                // 初始化图表
                chart.value = echarts.init(RoomEchart.value!)
                
                const option = {
                    title: {
                        text: '用户角色占比统计',
                        subtext: `总用户数: ${resData.value.length}人`,
                        left: 'center',
                        textStyle: {
                            fontSize: 16,
                            fontWeight: 'bold'
                        }
                    },
                    tooltip: {
                        trigger: 'item',
                        formatter: '{b}: {c}人 ({d}%)'
                    },
                    legend: {
                        orient: 'vertical',
                        left: 'left',
                        top: 'middle'
                    },
                    series: [
                        {
                            name: '用户角色占比',
                            type: 'pie',
                            radius: '60%',
                            center: ['60%', '50%'],
                            data: Object.keys(roleCount).map((role, index) => {
                                const colors = ['#73c0de', '#fac858', '#91cc75', '#ee6666', '#3ba272'];
                                return {
                                    value: roleCount[role],
                                    name: roleNameMap[role] || `角色${role}`,
                                    itemStyle: { 
                                        color: colors[index % colors.length] 
                                    }
                                };
                            }),
                            emphasis: {
                                itemStyle: {
                                    shadowBlur: 10,
                                    shadowOffsetX: 0,
                                    shadowColor: 'rgba(0, 0, 0, 0.5)'
                                }
                            },
                            label: {
                                show: true,
                                formatter: '{b}: {c}人 ({d}%)'
                            }
                        }
                    ]
                };

                chart.value.setOption(option);

                // 响应式调整
                const handleResize = () => {
                    chart.value?.resize();
                };

                window.addEventListener('resize', handleResize);

            } catch (error) {
                console.error("初始化图表失败:", error);
            }
        }

        // 初始化所有数据
        const initAllData = async () => {
            try {
                await Promise.all([getRoomData()])
                await initRoomChart()
            } catch (error) {
                console.error('初始化数据失败:', error)
            }
        }

        onMounted(() => {
            initAllData()
        })

        return {
            RoomEchart,
            yearVal,
            monthVal,
            weekVal,
        }
    }
});
</script>

<style scoped>
.registerData {
    margin: 10px;
    font-size: 16px;
    font-weight: bold;
}

.echarts-box {
    display: flex;
    justify-content: center;
    margin-top: 20px;
}
</style>