<template>
  <div>
    <el-page-header @back="goBack" content="可视化" />
    <el-divider />
    <div style="max-width: 600px; margin: 40px auto;">
      <div v-if="deptData.length" style="margin-bottom: 16px; font-size: 18px; font-weight: 500; text-align: left;">
        公司员工总数：<span style="color:#409EFF">{{ total }}</span>
      </div>
      <el-table :data="deptData" v-if="deptData.length" border stripe>
        <el-table-column prop="dname" label="部门名称" min-width="120" />
        <el-table-column prop="count" label="人数" min-width="80" />
        <el-table-column label="占比" min-width="200">
          <template slot-scope="scope">
            <el-progress 
              :percentage="getPercent(scope.row.count)" 
              :text-inside="false" 
              :stroke-width="20" 
              style="width: 70%; min-width: 80px; vertical-align: middle; display: inline-block; margin-right: 8px;"
              :show-text="false"
            />
            <span style="display:inline-block;width:40px;text-align:left;">{{ getPercent(scope.row.count) }}%</span>
          </template>
        </el-table-column>
      </el-table>
      <el-empty v-else description="暂无数据" />
    </div>
  </div>
</template>

<script>
export default {
  name: 'Visualization',
  data() {
    return {
      deptData: [],
      total: 0
    }
  },
  methods: {
    goBack() {
      this.$router.go(-1)
    },
    getPercent(count) {
      if (!this.total) return 0
      return Math.round((count / this.total) * 100)
    },
    // 递归分页获取所有员工数据，保证与员工管理界面一致
    async fetchAllEmpList(pageNum = 1, pageSize = 100) {
      let allEmpList = []
      let total = 0
      while (true) {
        const res = await this.$request.post('/emp/page', { pageNum, pageSize })
        if (res.status === 0 && Array.isArray(res.list)) {
          allEmpList = allEmpList.concat(res.list)
          total = res.total || allEmpList.length
          if (allEmpList.length >= total) break
          pageNum++
        } else {
          break
        }
      }
      return allEmpList
    },
    async updateDeptData() {
      // 获取所有员工数据
      const empList = await this.fetchAllEmpList(1, 100)
      // 聚合统计各部门人数
      const deptMap = {}
      empList.forEach(emp => {
        if (!emp.dept) return
        const dname = emp.dept.dname || '未知部门'
        if (!deptMap[dname]) {
          deptMap[dname] = 0
        }
        deptMap[dname]++
      })
      this.deptData = Object.keys(deptMap).map(dname => ({ dname, count: deptMap[dname] }))
      this.total = empList.length
    }
  },
  mounted() {
    this.updateDeptData()
  }
}
</script>

<style scoped>
::v-deep .el-progress-bar__innerText {
  font-size: 16px !important;
  left: 8px !important;
  right: 8px !important;
  width: auto !important;
  overflow: visible !important;
  white-space: nowrap !important;
}
</style>
