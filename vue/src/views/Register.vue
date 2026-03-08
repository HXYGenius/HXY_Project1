<template>
  <div class="register_container">
    <div class="register_box register-card">
      <h2 class="title">员工注册</h2>
      <el-form :model="registerForm" :rules="registerRules" ref="registerForm" label-width="80px" class="register_form">
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="registerForm.phone" placeholder="请输入手机号"></el-input>
        </el-form-item>
        <el-form-item label="姓名" prop="ename">
          <el-input v-model="registerForm.ename" placeholder="请输入姓名"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input type="password" v-model="registerForm.password" placeholder="请输入密码"></el-input>
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input type="password" v-model="registerForm.confirmPassword" placeholder="请确认密码"></el-input>
        </el-form-item>
        <el-form-item class="btn_area">
          <el-button type="primary" @click="handleRegister" class="register_btn">注册</el-button>
        </el-form-item>
        <el-form-item>
          <el-button type="text" @click="goToLogin" class="login_link">已有账号？去登录</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Register',
  data() {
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
    // 密码确认验证规则
    const validateConfirmPassword = (rule, value, callback) => {
      if (value !== this.registerForm.password) {
        callback(new Error('两次输入的密码不一致'));
      } else {
        callback();
      }
    };
    return {
      registerForm: {
        phone: '',
        ename: '',
        password: '',
        confirmPassword: ''
      },
      registerRules: {
        phone: [
          { required: true, validator: validatePhone, trigger: 'blur' }
        ],
        ename: [
          { required: true, message: '请输入姓名', trigger: 'blur' },
          { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 6, max: 16, message: '长度在 6 到 16 个字符', trigger: 'blur' }
        ],
        confirmPassword: [
          { required: true, message: '请确认密码', trigger: 'blur' },
          { validator: validateConfirmPassword, trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    handleRegister() {
      this.$refs.registerForm.validate((valid) => {
        if (valid) {
          this.$request.post('/emp/register', {
            phone: this.registerForm.phone,
            password: this.registerForm.password,
            ename: this.registerForm.ename
          }).then(response => {
            if (response.status === 0) {
              this.$message.success(response.message);
              // 注册成功后跳转到登录页
              this.$router.push({
                path: '/login',
                query: { phone: this.registerForm.phone }
              });
            } else {
              this.$message.error(response.message || '注册失败');
            }
          })
        }
      });
    },
    goToLogin() {
      this.$router.push('/login');
    }
  }
}
</script>

<style lang="less" scoped>
.register_container {
  height: 100%;
  background: linear-gradient(135deg, #00B4DB, #0083B0);
  display: flex;
  justify-content: center;
  align-items: center;
}

.register_box {
  width: 450px;
  padding: 40px;
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0,0,0,.1);
}

.register-card {
  background: rgba(255,255,255,0.5);
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
  border-radius: 12px;
  padding: 40px 40px 30px 40px;
}

.title {
  text-align: center;
  margin-bottom: 30px;
  color: #303133;
}

.register_form {
  .el-form-item {
    margin-bottom: 25px;
  }
}

.btn_area {
  margin-top: 30px;
  display: flex;
  justify-content: center; // 居中注册按钮
  align-items: center;

  .register_btn {
    width: 120px;
  }
}

.login_link {
  display: block;
  text-align: center; // 居中“已有账号？去登录”
  width: 100%;
  margin: 0 auto;
  color: #409EFF;
  font-size: 16px;
}
</style>