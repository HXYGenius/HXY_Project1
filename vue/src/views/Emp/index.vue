<template>
  <div>
    <el-page-header @back="goBack" content="员工管理">
    </el-page-header>
    <el-divider></el-divider>

    <div>
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="员工姓名">
          <el-input v-model="searchForm.ename" placeholder="请输入员工姓名"></el-input>
        </el-form-item>
        <el-form-item label="部门名称">
          <el-select v-model="searchForm.deptno" filterable placeholder="请选择" clearable>
            <el-option
                v-for="item in depts"
                :key="item.id"
                :label="item.dname"
                :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-edit" @click="handleAdd" v-if="isAdmin">新增</el-button>
          <el-button type="primary" icon="el-icon-search" @click="search(searchForm)">搜索</el-button>
        </el-form-item>
      </el-form>
    </div>






    <el-table
        v-loading="loading"
        :data="tableData">
      <el-table-column prop="id" label="ID" width="50">
      </el-table-column>
      <el-table-column prop="ename" label="姓名" width="80">
      </el-table-column>
      <el-table-column prop="phone" label="手机号" width="120">
      </el-table-column>
      <el-table-column prop="sal" label="工资" width="100" v-if="isAdmin">
      </el-table-column>
      <el-table-column prop="job" label="岗位" width="120">
      </el-table-column>
      <el-table-column prop="dept.dname" label="部门名称" width="120">
      </el-table-column>
      <el-table-column prop="inaugural" label="入职日期" width="140">
        <template slot-scope="scope">
          <span>{{ formatDate(scope.row.inaugural) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="carno" label="身份证" width="180" v-if="isAdmin">
      </el-table-column>
      <el-table-column prop="password" label="密码" width="110" v-if="isAdmin">
      </el-table-column>
      <el-table-column prop="accesslevel" label="访问权限" width="100" v-if="isAdmin">
        <template slot-scope="scope">
          <span v-if="scope.row.accesslevel == 1">管理员</span>
          <span v-else-if="scope.row.accesslevel == 2">普通员工</span>
          <span v-else>未知</span>
        </template>
      </el-table-column>




      <el-table-column label="操作" v-if="isAdmin" width="150">
        <template slot-scope="scope">
          <div style="display: flex; gap: 8px; align-items: center;">
            <el-button size="mini" @click="handleEdit(scope)">编辑</el-button>
            <el-button size="mini" type="danger" @click="open_delete(scope.row.id)">删除</el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
        background
        align="center"
        style="margin: 8px"
        layout="total, prev, pager, next"
        :total="this.page.total"
        :page-size="this.page.pagesize"
        @prev-click="handlePage"
        @next-click="handlePage"
        @current-change="handlePage"
    >
    </el-pagination>



    <el-dialog 
      :title="dialog_name"
      width="50%"
               :close-on-click-modal="false"
      :visible.sync="editdialogFormVisible"
      custom-class="emp-dialog">
      <el-form 
        :model="updataForm" 
        :rules="updataRules" 
        ref="updataForm"
        label-width="80px"
        class="emp-form">
        <el-input v-model="updataForm.id"
                  placeholder="id"
                  autocomplete="off" type="hidden"></el-input>
        <div class="form-row">
          <el-form-item label="姓名" prop="ename">
          <el-input v-model="updataForm.ename"
                    placeholder="请输入员工姓名"
                    autocomplete="off"></el-input>
        </el-form-item>
          <el-form-item label="手机号" prop="phone">
          <el-input v-model="updataForm.phone"
                    placeholder="请输入员工手机号"
                    autocomplete="off"></el-input>
        </el-form-item>
        </div>
        <div class="form-row">
          <el-form-item label="职位" prop="job">
          <el-input v-model="updataForm.job"
                    placeholder="请输入员工职位"
                    autocomplete="off"></el-input>
        </el-form-item>
          <el-form-item label="工资" prop="sal">
            <el-input v-model.number="updataForm.sal"
                      type="number"
                      placeholder="请输入员工工资"
                      autocomplete="off"></el-input>
          </el-form-item>
        </div>
        <div class="form-row">
          <el-form-item label="入职日期" prop="inaugural">
          <el-date-picker
              v-model="updataForm.inaugural"
              type="date"
              value-format="yyyy-MM-dd"
              style="width: 100%"
              placeholder="选择日期">
          </el-date-picker>
        </el-form-item>
          <el-form-item label="部门" prop="deptno">
            <el-select v-model="updataForm.deptno" filterable placeholder="请选择" style="width: 100%">
            <el-option
                v-for="item in depts"
                :key="item.id"
                :label="item.dname"
                :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        </div>
        <div class="form-row">
          <el-form-item label="身份证" prop="carno">
            <el-input v-model="updataForm.carno"
                      placeholder="请输入员工身份证"
                      autocomplete="off"></el-input>
          </el-form-item>
          <el-form-item label="密码" prop="password" v-if="isAdmin">
            <el-input v-model="updataForm.password"
                      placeholder="请输入密码"
                      autocomplete="off"></el-input>
          </el-form-item>
        </div>
        <!-- 新增访问权限输入框，仅管理员可见 -->
        <div class="form-row" v-if="isAdmin">
          <el-form-item label="访问权限" prop="accesslevel" style="width: 50%;">
            <el-select v-model="updataForm.accesslevel" placeholder="请选择访问权限" style="width: 100%">
              <el-option label="管理员" :value="1"></el-option>
              <el-option label="普通员工" :value="2"></el-option>
            </el-select>
          </el-form-item>
          <div style="width: 50%"></div>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="editdialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitForm('updataForm')">确 定</el-button>
      </div>
    </el-dialog>





  </div>
</template>

<script>
import { mapGetters } from 'vuex'

export default {
  inject: ["reload"],
  name: "index",
  data(){
    // 手机号验证规则
    const validatePhone = (rule, value, callback) => {
      if (!value) {
        callback(new Error('请输入手机号'));
      } else if (!/^1[3-9]\d{9}$/.test(value)) {
        callback(new Error('请输入正确的手机号'));
      } else {
        callback();
      }
    };
    // 身份证验证规则
    const validateIdCard = (rule, value, callback) => {
      if (!value) {
        callback(new Error('请输入身份证号'));
      } else if (!/^\d{17}[\dX]$/.test(value)) {
        callback(new Error('请输入正确的身份证号'));
      } else {
        callback();
      }
    };
    return {
      dialog_name:'',
      depts:[],
      tableData: [],
      loading: true,
      editdialogFormVisible:false,
      updataForm:{
        id: null,
        ename:'',
        phone:'',
        job:'',
        inaugural:'',
        sal:null,
        carno:'',
        deptno:null,
        password: '',
        accesslevel: 2
      },
      insertForm:{
        ename:'',
        phone:'',
        job:'',
        inaugural:'',
        sal:null,
        carno:'',
        deptno:null
      },
      updataRules:{
        ename:[
          { required: true, message: '请输入员工姓名', trigger: 'blur' },
          { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
        ],
        phone:[
          { required: true, validator: validatePhone, trigger: 'blur' }
        ],
        job:[{ required: true, message: '请输入部门职位', trigger: 'blur' }],
        sal:[{ required: true, message: '请输入部门工资', trigger: 'blur' }],
        carno:[{ required: true, validator: validateIdCard, trigger: 'blur' }],
      },
      page:{
        pagesize:0,
        total:0,
      },
      searchForm:{
        ename:null,
        deptno:null
      }
    }
  },
  computed: {
    ...mapGetters(['isAdmin'])
  },
  created() {
    // 从token中获取用户信息
    const token = this.$store.state.token;
    if (token) {
      const tokenData = JSON.parse(atob(token.split('.')[1]));
      // 判断是否为admin用户
      this.isAdmin = tokenData.username === 'admin';
    }
  },
  methods:{
    formatDate(val) {
      if (!val) return '';
      // 支持时间戳和字符串
      let dateObj = val;
      if (typeof val === 'number' && val > 10000) {
        dateObj = new Date(val);
      } else if (typeof val === 'string' && /^\d{13}$/.test(val)) {
        dateObj = new Date(Number(val));
      } else if (typeof val === 'string' && /^\d{4}-\d{2}-\d{2}/.test(val)) {
        return val;
      } else {
        return val;
      }
      const y = dateObj.getFullYear();
      const m = (dateObj.getMonth() + 1).toString().padStart(2, '0');
      const d = dateObj.getDate().toString().padStart(2, '0');
      return `${y}-${m}-${d}`;
    },
    search(rdata){
      const that = this
      this.$request.post('/emp/page',{
          ename:rdata.ename,
          deptno:rdata.deptno
      }).then(response =>{
        this.loading = false
        if(response.status === 0){
          this.tableData = response.list
          this.page.total = response.total
          this.page.pagesize = response.pageSize
        }else if(response.status === 401){
          that.$alert('登录过期,请重新登录', 'error', {
            confirmButtonText: '确定',
            callback: action => {
              that.$router.push({name:'login'})
            }
          });
          return
        }
      })
    },
    changeInfo(rdata){
      const that = this
      if(rdata.id != null || rdata.id > 0){
        this.$request.post('/emp/changeInfo',{
            ename:rdata.ename,
            phone:rdata.phone,
            job:rdata.job,
            birdate:rdata.birdate,
            sal:rdata.sal,
            carno:rdata.carno,
            deptno:rdata.deptno,
            id:rdata.id
        }).then(response => {
          if(response.status === 0){
            this.$message({
              message: response.message,
              type: 'success'
            });
            this.reload()
          }else if(response.status === 401){
            that.$alert('登录过期,请重新登录', 'error', {
              confirmButtonText: '确定',
              callback: action => {
                that.$router.push({name:'login'})
              }
            });
            return
          }else {
            this.$message.error(response.message);
          }
        })
      }
      this.editdialogFormVisible = false
    },
    handlePage(pages){
      const that = this
      this.$request.post('/emp/page',{
          pageNum:pages,
          ename:this.searchForm.ename,
          deptno:this.searchForm.deptno
      }).then(response =>{
        this.loading = false
        if(response.status == 0){
          this.tableData = response.list
          this.page.total = response.total
          this.page.pagesize = response.pageSize
        }else if(response.status == 401){
          that.$alert('登录过期,请重新登录', 'error', {
            confirmButtonText: '确定',
            callback: action => {
              that.$router.push({name:'login'})
            }
          });
          return
        }
      })
    },
    handleEdit(item){
      this.dialog_name = "编辑员工信息"
      const that = this
      this.$request.post('/dept/queryall',{

      }).then(response =>{
        if(response.status == 0){
          that.depts = response.data
        }else if(response.status == 401){
          that.$alert('登录过期,请重新登录', 'error', {
            confirmButtonText: '确定',
            callback: action => {
              that.$router.push({name:'login'})
            }
          });
          return
        }
      })
      this.editdialogFormVisible = true
      this.updataForm.id = item.row.id
      this.updataForm.ename = item.row.ename
      this.updataForm.phone = item.row.phone
      this.updataForm.job = item.row.job
      // 修正入职日期格式
      this.updataForm.inaugural = this.formatDate(item.row.inaugural)
      this.updataForm.sal = item.row.sal
      this.updataForm.carno = item.row.carno
      this.updataForm.password = item.row.password
      this.updataForm.accesslevel = item.row.accesslevel
      this.$request.post('/emp/queryid',{
          id:item.row.id
      }).then(response =>{
        if(response.status == 0){
          this.updataForm.deptno = response.data.deptno
        }else if(response.status == 401){
          that.$alert('登录过期,请重新登录', 'error', {
            confirmButtonText: '确定',
            callback: action => {
              that.$router.push({name:'login'})
            }
          });
          return
        }
      })
    },
    queryed(){
      this.tableData =[]
      const that = this
      //设置较短的加载延迟
      setTimeout(function () {
        that.$request.post('/emp/page',{

        }).then(response =>{
          that.loading = false
          if(response.status == 0) {
            that.tableData = response.list
            that.page.total = response.total
            that.page.pagesize = response.pageSize
          }else if(response.status == 401){
            that.$alert('登录过期,请重新登录', 'error', {
              confirmButtonText: '确定',
              callback: action => {
                that.$router.push({name:'login'})
              }
            });
            return
          }
        })
      },500) // 将2000ms改为500ms
    },
    open_delete(id){
      // 首先检查要删除的员工是否是 admin
      const targetEmployee = this.tableData.find(emp => emp.id === id);
      if (targetEmployee && targetEmployee.ename === 'admin') {
        this.$message.error('不能删除管理员账户！');
        return;
      }

      const that = this;
      this.$confirm('该操作将会删除这个员工, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        //确认删除
        that.$request.post('/emp/delete',{
            'id':id,
        }).then(response =>{
          if(response.status == 0){
            this.$message({
              message: response.message,
              type: 'success'
            });
            this.reload()
          }else if(response.status == 401){
            that.$alert('登录过期,请重新登录', 'error', {
              confirmButtonText: '确定',
              callback: action => {
                that.$router.push({name:'login'})
              }
            });
            return
          }else{
            this.$message.error(response.message);
          }
        })
      }).catch(() => {
        //取消
        this.$message({
          type: 'info',
          message: '已取消删除'
        });
      });
    },
    goBack() {
      this.$router.go(-1)
    },
    // 处理新增按钮点击
    handleAdd() {
      this.dialog_name = "新增员工信息"
      this.editdialogFormVisible = true
      // 重置表单
      this.updataForm = {
        id: null,
        ename: '',
        phone: '',
        job: '',
        birdate: '',
        sal: '',
        carno: '',
        deptno: null,
        password: '',
        accesslevel: 2
      }
      // 重置表单验证
      if (this.$refs.updataForm) {
        this.$refs.updataForm.resetFields()
      }
    },
    // 提交表单
    submitForm(formName) {
      this.$refs[formName].validate((valid) => {
        if (valid) {
          const url = this.updataForm.id ? '/emp/changeInfo' : '/emp/addInfo'
          this.$request.post(url, this.updataForm).then(response => {
            if (response.status === 0) {
              this.$message.success(response.message)
              this.editdialogFormVisible = false
              this.search(this.searchForm)
            } else if (response.status === 401) {
              this.handleLoginExpired()
            } else {
              this.$message.error(response.message || '操作失败')
            }
          }).catch(() => {
            this.$message.error('操作失败')
          })
        }
      })
    },
    // 处理登录过期
    handleLoginExpired() {
      if (this.$route.path === '/login') return
      
      this.$alert('登录过期,请重新登录', 'error', {
        confirmButtonText: '确定',
        callback: () => {
          this.$store.commit('setToken', '')
          this.$store.commit('setUserInfo', null)
          this.$router.replace('/login').catch(err => {
            if (err.name !== 'NavigationDuplicated') {
              console.error('导航错误:', err)
            }
          })
        }
      })
    },
  },
  mounted() {
    const that = this
    this.queryed()
    this.$request.post('/dept/queryall',{

    }).then(response =>{
      if(response.status == 0){
        this.depts = response.data
      }else if(response.status == 401){
        that.$alert('登录过期,请重新登录', 'error', {
          confirmButtonText: '确定',
          callback: action => {
            that.$router.push({name:'login'})
          }
        });
        return
      }
    })
  }
}
</script>

<style>
.emp-dialog .el-dialog__body {
  padding: 20px 30px;
}

.emp-form .form-row {
  display: flex;
  justify-content: space-between;
  gap: 20px;
  margin-bottom: 10px;
}

.emp-form .form-row .el-form-item {
  width: 50%;
  margin-bottom: 15px;
}

.emp-form .form-row .full-width {
  width: 100%;
}

.emp-form .el-input__inner {
  border-radius: 4px;
}

.emp-form .el-form-item__label {
  font-weight: 500;
  color: #606266;
}

.emp-dialog .dialog-footer {
  text-align: right;
  padding-top: 10px;
}

.emp-dialog .dialog-footer .el-button {
  padding: 9px 20px;
  font-size: 13px;
  border-radius: 4px;
}

.emp-dialog .el-dialog__title {
  font-size: 16px;
  font-weight: 500;
}

.emp-dialog .el-dialog__header {
  padding: 15px 20px;
  border-bottom: 1px solid #eee;
}
</style>