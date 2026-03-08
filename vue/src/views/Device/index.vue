<template>
  <div>
    <el-page-header @back="goBack" content="设备管理">
    </el-page-header>
    <el-divider></el-divider>
    
    <div class="device-container">
      <!-- 搜索区域 -->
      <div class="search-area">
        <el-form :inline="true" :model="searchForm" class="search-form">
          <el-form-item>
            <el-input v-model="searchForm.deviceName" placeholder="设备名称"></el-input>
          </el-form-item>
          <el-form-item>
            <el-select v-model="searchForm.deviceType" placeholder="设备类型" clearable>
              <el-option
                v-for="item in deviceTypes"
                :key="item"
                :label="item"
                :value="item">
              </el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="search">查询</el-button>
            <el-button type="success" @click="handleAdd" v-if="isAdmin">新增设备</el-button>
          </el-form-item>
        </el-form>
      </div>

      <!-- 表格区域 -->
      <el-table :data="tableData" v-loading="loading" border style="width: 100%">
        <el-table-column prop="deviceName" label="设备名称" min-width="120"></el-table-column>
        <el-table-column prop="deviceCode" label="设备编号" min-width="100"></el-table-column>
        <el-table-column prop="deviceType" label="设备类型" min-width="100"></el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{getStatusText(scope.row.status)}}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="purchaseDate" label="购买日期" min-width="110">
          <template slot-scope="scope">
            {{formatDate(scope.row.purchaseDate)}}
          </template>
        </el-table-column>
        <el-table-column prop="price" label="价格" min-width="100">
          <template slot-scope="scope">
            ¥{{formatPrice(scope.row.price)}}
          </template>
        </el-table-column>
        <el-table-column prop="dept.dname" label="所属部门" min-width="100"></el-table-column>
        <el-table-column prop="manager.ename" label="管理者" min-width="100">
          <template slot-scope="scope">
            {{scope.row.manager ? scope.row.manager.ename : '-'}}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right" v-if="isAdmin">
          <template slot-scope="scope">
            <el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
          background
          align="center"
          style="margin: 8px"
          layout="total, prev, pager, next"
          :total="total"
          :page-size="pageSize"
          @prev-click="handleCurrentChange"
          @next-click="handleCurrentChange"
          @current-change="handleCurrentChange"
      >
      </el-pagination>

      <!-- 新增/编辑对话框 -->
      <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="50%">
        <el-form :model="deviceForm" :rules="rules" ref="deviceForm" label-width="100px">
          <el-form-item label="设备名称" prop="deviceName">
            <el-input v-model="deviceForm.deviceName"></el-input>
          </el-form-item>
          <el-form-item label="设备编号" prop="deviceCode">
            <el-input v-model="deviceForm.deviceCode" :disabled="isEdit"></el-input>
          </el-form-item>
          <el-form-item label="设备类型" prop="deviceType">
            <el-input v-model="deviceForm.deviceType"></el-input>
          </el-form-item>
          <el-form-item label="状态" prop="status">
            <el-select v-model="deviceForm.status">
              <el-option label="正常" :value="1"></el-option>
              <el-option label="维修中" :value="2"></el-option>
              <el-option label="报废" :value="3"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="购买日期" prop="purchaseDate">
            <el-date-picker
              v-model="deviceForm.purchaseDate"
              type="date"
              value-format="yyyy-MM-dd"
              format="yyyy-MM-dd"
              placeholder="选择日期">
            </el-date-picker>
          </el-form-item>
          <el-form-item label="价格" prop="price">
            <el-input v-model="deviceForm.price" type="number"></el-input>
          </el-form-item>
          <el-form-item label="所属部门" prop="deptId">
            <el-select v-model="deviceForm.deptId">
              <el-option
                v-for="item in depts"
                :key="item.id"
                :label="item.dname"
                :value="item.id">
              </el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="管理者" prop="managerId">
            <el-select v-model="deviceForm.managerId" filterable placeholder="请选择管理者">
              <el-option
                v-for="item in users"
                :key="item.id"
                :label="item.ename"
                :value="item.id">
              </el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="备注" prop="remark">
            <el-input type="textarea" v-model="deviceForm.remark"></el-input>
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible = false">取 消</el-button>
          <el-button type="primary" @click="submitForm">确 定</el-button>
        </div>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'

export default {
  name: 'Device',
  data() {
    return {
      searchForm: {
        deviceName: '',
        deviceType: ''
      },
      deviceTypes: [],
      tableData: [],
      loading: true,
      currentPage: 1,
      pageSize: 7,
      total: 0,
      dialogVisible: false,
      isEdit: false,
      deviceForm: {
        id: null,
        deviceName: '',
        deviceCode: '',
        deviceType: '',
        status: 1,
        purchaseDate: '',
        price: '',
        deptId: '',
        managerId: '',
        remark: ''
      },
      depts: [],
      users: [],
      rules: {
        deviceName: [
          { required: true, message: '请输入设备名称', trigger: 'blur' }
        ],
        deviceCode: [
          { required: true, message: '请输入设备编号', trigger: 'blur' }
        ],
        deviceType: [
          { required: true, message: '请输入设备类型', trigger: 'blur' }
        ],
        status: [
          { required: true, message: '请选择设备状态', trigger: 'change' }
        ],
        purchaseDate: [
          { required: true, message: '请选择购买日期', trigger: 'change' }
        ],
        deptId: [
          { required: true, message: '请选择所属部门', trigger: 'change' }
        ],
        managerId: [
          { required: true, message: '请选择管理者', trigger: 'change' }
        ]
      }
    }
  },
  computed: {
    ...mapGetters(['isAdmin']),
    dialogTitle() {
      return this.isEdit ? '编辑设备' : '新增设备'
    }
  },
  methods: {
    // 添加返回方法
    goBack() {
      this.$router.go(-1)
    },
    // 获取设备类型列表
    getDeviceTypes() {
      this.loading = true
      this.$request.post('/device/types').then(response => {
        if(response.status === 0) {
          this.deviceTypes = response.data
        }
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    // 获取部门列表
    getDepts() {
      this.loading = true
      this.$request.post('/dept/queryall').then(response => {
        if(response.status === 0) {
          this.depts = response.data
        }
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    // 获取员工列表
    getUsers() {
      this.loading = true
      this.$request.post('/emp/queryall').then(response => {
        if(response.status === 0) {
          this.users = response.data
        }
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    // 查询设备列表
    search() {
      this.loading = true
      this.currentPage = 1
      this.getDeviceList()
    },
    getDeviceList() {
      this.loading = true;
      this.$request.post('/device/page', {
        pageNum: this.currentPage,
        deviceName: this.searchForm.deviceName,
        deviceType: this.searchForm.deviceType
      }).then(response => {
        this.loading = false;
        if (response.status === 0) {
          this.tableData = response.list;
          this.total = response.total;
          this.pageSize = response.pageSize;
        } else if (response.status === 401) {
          this.handleLoginExpired();
        }
      }).catch(() => {
        this.loading = false;
        this.$message.error('获取数据失败');
      });
    },
    // 状态显示
    getStatusType(status) {
      const types = {
        1: 'success',
        2: 'warning',
        3: 'danger'
      }
      return types[status] || ''
    },
    getStatusText(status) {
      const texts = {
        1: '正常',
        2: '维修中',
        3: '报废'
      }
      return texts[status] || '未知'
    },
    // 分页
    handleCurrentChange(val) {
      this.currentPage = val
      this.getDeviceList()
    },
    // 新增
    handleAdd() {
      this.isEdit = false
      this.deviceForm = {
        id: null,
        deviceName: '',
        deviceCode: '',
        deviceType: '',
        status: 1,
        purchaseDate: '',
        price: '',
        deptId: '',
        managerId: '',
        remark: ''
      }
      this.dialogVisible = true
    },
    // 编辑
    handleEdit(row) {
      this.isEdit = true
      this.deviceForm = {
        ...row,
        purchaseDate: this.formatDate(row.purchaseDate)
      }
      this.dialogVisible = true
    },
    // 删除
    handleDelete(row) {
      this.$confirm('确认删除该设备?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$request.post('/device/delete', {
          id: row.id
        }).then(response => {
          if(response.status === 0) {
            this.$message.success(response.message)
            this.getDeviceList()
          } else {
            this.$message.error(response.message)
          }
        })
      })
    },
    // 处理登录过期
    handleLoginExpired() {
      // 检查当前路由是否已经是登录页
      if (this.$route.path === '/login') return;
      
      this.$alert('登录过期,请重新登录', 'error', {
        confirmButtonText: '确定',
        callback: () => {
          // 清除相关状态
          this.$store.commit('setToken', '');
          this.$store.commit('setUserInfo', null);
          // 使用replace而不是push，并添加错误处理
          this.$router.replace('/login').catch(err => {
            // 忽略重复导航错误
            if (err.name !== 'NavigationDuplicated') {
              console.error('导航错误:', err);
            }
          });
        }
      });
    },
    // 提交表单
    submitForm() {
      this.$refs.deviceForm.validate((valid) => {
        if (valid) {
          const url = this.isEdit ? '/device/update' : '/device/add';
          this.$request.post(url, this.deviceForm).then(response => {
            if (response.status === 0) {
              this.$message.success(response.message);
              this.dialogVisible = false;
              this.getDeviceList();
            } else {
              this.$message.error(response.message || '操作失败');
            }
          }).catch(() => {
            this.$message.error('操作失败');
          });
        }
      });
    },
    // 格式化日期
    formatDate(date) {
      if (!date) return '';
      try {
        const d = new Date(date);
        if (isNaN(d.getTime())) return ''; // 无效日期返回空字符串
        const year = d.getFullYear();
        const month = String(d.getMonth() + 1).padStart(2, '0');
        const day = String(d.getDate()).padStart(2, '0');
        return `${year}-${month}-${day}`;
      } catch (e) {
        console.error('日期格式化错误:', e);
        return '';
      }
    },
    // 格式化价格
    formatPrice(price) {
      if (!price) return '0.00';
      return Number(price).toFixed(2);
    }
  },
  mounted() {
    this.loading = true
    this.getDeviceList()
    this.getDeviceTypes()
    this.getDepts()
    this.getUsers()
  }
}
</script>

<style lang="less" scoped>
.device-container {
  padding: 20px;
  
  .search-area {
    margin-bottom: 20px;
    
    .search-form {
      .el-form-item {
        margin-bottom: 0;
      }
    }
  }
  
  .pagination {
    margin-top: 20px;
    text-align: right;
  }
}

// 添加页面头部样式
.el-page-header {
  padding: 20px;
  
  .el-page-header__title,
  .el-page-header__content {
    font-size: 16px;
    color: #303133;
  }
}

.el-divider {
  margin: 0;
}
</style> 