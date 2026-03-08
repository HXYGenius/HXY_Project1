<template>
<div class="header">
  <div class="l-content">
    <el-button
      type="text"
      icon="el-icon-s-fold"
      @click="handleMenu"
      class="menu-btn"
    ></el-button>
  </div>

  <div class="r-content">
    <el-dropdown trigger="click" @command="handleCommand">
      <span class="user-info">
        <span class="username">欢迎您 {{ username }}</span>
        <i class="el-icon-user"></i>
        <i class="el-icon-caret-bottom"></i>
      </span>
      <el-dropdown-menu slot="dropdown">
        <el-dropdown-item command="logout">退出登录</el-dropdown-item>
      </el-dropdown-menu>
    </el-dropdown>
  </div>
</div>
</template>

<script>
export default {
  name: "componentHeader",
  methods:{
    handleMenu(){
      this.$store.commit("menuCollapse")
    },
    handleCommand(command){
      if(command === 'logout'){
        this.$store.commit("clearToken")
        this.$store.commit("clearUserInfo")
        this.$message({
          message: '退出成功',
          type: 'success'
        });
        this.$router.push({name:'login'})
      }
    }
  },
  computed:{
    username() {
      const userInfo = this.$store.state.user.userInfo;
      return userInfo.username || '未登录';
    }
  }
}
</script>

<style lang="less" scoped>
.header {
  display: flex;
  height: 100%;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  background: #fff;
  box-shadow: 0 1px 4px rgba(0,21,41,.08);
}

.l-content {
  .menu-btn {
    color: #001529;
    font-size: 20px;
    &:hover {
      color: #1890ff;
    }
  }
}

.r-content {
  .user-info {
    cursor: pointer;
    color: #666;
    display: flex;
    align-items: center;
    gap: 8px;

    .username {
      font-size: 14px;
    }

    &:hover {
      color: #1890ff;
    }

    .el-icon-user {
      font-size: 20px;
    }
  }
}
</style>
