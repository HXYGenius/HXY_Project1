<template>
  <!--登录表单的容器-->
  <div class="login_container">
    <!--登录区域-->
    <div class="login_box">
      <h2 class="title">欢迎登录员工管理系统</h2>

      <!--表单-->
      <el-form :model="loginForm" :rules="loginRules" ref="loginForm" label-width="0px" class="login_form">
        <el-form-item prop="account">
          <el-input
            v-model="loginForm.account"
            placeholder="请输入手机号或用户名"
            prefix-icon="el-icon-user">
          </el-input>
        </el-form-item>
        <el-form-item prop="password">
          <el-input
            type="password"
            v-model="loginForm.password"
            placeholder="请输入登录密码"
            prefix-icon="el-icon-lock">
          </el-input>
        </el-form-item>
        <el-form-item class="login_btn">
          <el-button
              :loading="isloading"
              type="primary"
              @click="submitForm('loginForm')"
              class="submit-btn"
          >登录</el-button>
        </el-form-item>
        <el-form-item class="register_text">
          <span class="register-link" @click="goToRegister">没有账号？去注册</span>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script>
import store from "../store";

export default {
  name: 'Login',
  data() {
    // 手机号或用户名验证规则
    const validateAccount = (rule, value, callback) => {
      if (!value) {
        callback(new Error('请输入手机号或用户名'));
      } else if (/^1[3-9]\d{9}$/.test(value)) {
        // 手机号格式验证
        callback();
      } else if (value.length >= 2) {
        // 用户名长度验证（至少2个字符）
        callback();
      } else {
        callback(new Error('请输入正确的手机号或至少2个字符的用户名'));
      }
    };
    return {
      isloading: false,
      loginForm: {
        account: '', // 统一使用account字段存储手机号或用户名
        password: ''
      },
      loginRules: {
        account: [
          { required: true, validator: validateAccount, trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入登录密码', trigger: 'blur' },
          { min: 3, max: 16, message: '长度在 3 到 16 个字符', trigger: 'blur' }
        ]
      }
    };
  },
  methods: {
    submitForm(formName) {
      this.isloading = true;
      this.$refs[formName].validate((valid) => {
        if (valid) {
          const isPhone = /^1[3-9]\d{9}$/.test(this.loginForm.account);
          
          this.$request.post('/emp/login', {
            phone: isPhone ? this.loginForm.account : null,
            ename: !isPhone ? this.loginForm.account : null,
            password: this.loginForm.password
          }).then(response => {
            this.handleLoginResponse(response);
          }).catch(error => {
            this.$message.error('登录请求失败');
          }).finally(() => {
            this.isloading = false;
          });
        } else {
          this.isloading = false;
        }
      });
    },
    handleLoginResponse(response) {
      if (response.status === 0) {
        this.$message({
          message: response.message,
          type: 'success'
        });
        store.commit('setToken', response.token);
        // 获取用户信息
        store.dispatch('getUserInfo').then(() => {
          setTimeout(() => {
            this.$router.push({
              path: "/"
            });
          }, 1000);
        });
      } else {
        this.$message.error(response.message || '登录失败');
      }
    },
    goToRegister() {
      this.$router.push('/register');
    }
  },
  created() {
    // 如果是从注册页面跳转来的，自动填充手机号
    const phone = this.$route.query.phone;
    if (phone) {
      this.loginForm.account = phone;
    }
  }
}
</script>

<style lang="less" scoped>
.login_container {
  height: 100%;
  background: linear-gradient(135deg, #00B4DB, #0083B0);
  display: flex;
  justify-content: center;
  align-items: center;
}

.login_box {
  width: 450px;
  padding: 40px;
  background: rgba(255,255,255,0.5);
  border-radius: 12px;
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
}

.login-card {
  background: rgba(255,255,255,0.85);
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
  border-radius: 12px;
  padding: 40px 40px 30px 40px;
}

.title {
  text-align: center;
  margin-bottom: 30px;
  color: #303133;
}

.login_form {
  .el-form-item {
    margin-bottom: 25px;
  }
}

.login_btn {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-bottom: 0;

  .submit-btn {
    width: 100%;
    max-width: 370px; // 保持与输入框宽度一致（450px - 2*40px padding）
    margin: 0 auto;
    display: block;
  }
}

.register_text {
  display: flex;
  justify-content: center;
  margin-top: 0;
  margin-bottom: 0;
  .register-link {
    color: #f56c6c;
    cursor: pointer;
    font-size: 16px;
    transition: text-decoration 0.2s;
    &:hover {
      text-decoration: underline;
    }
  }
}
.el-form-item__content {
  display: flex;
  justify-content: center;
}
</style>
