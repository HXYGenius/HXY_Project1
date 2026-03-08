<template>
<div class="aside-container">
  <el-menu
      default-active="1-4-1"
      class="el-menu-vertical"
      @open="handleOpen"
      @close="handleClose"
      :collapse="isCollapse"
      background-color="#001529"
      text-color="#fff"
      active-text-color="#409EFF"
  >
    <div class="menu-header">
      <span class="system-title" v-show="!isCollapse">员工管理系统</span>
      <span class="system-title-collapsed" v-show="isCollapse">系统</span>
    </div>

    <el-menu-item
        v-for="item in menuItems"
        :index="item.path"
        :key="item.path"
        @click="goPage(item)"
    >
      <i :class="item.icon"></i>
      <span slot="title">{{ item.label }}</span>
    </el-menu-item>
  </el-menu>
</div>
</template>

<script>
export default {
  name: "componentAside",
  data() {
    return {
      menuItems: [
            {
              path: "/emp",
              name: "emp",
              label: "员工管理",
              icon: "el-icon-user-solid",
              url: "/emp",
            },
            {
              path: "/dept",
              name: "dept",
              label: "部门管理",
              icon: "el-icon-office-building",
              url: "/dept",
        },
        {
          path: "/device",
          name: "device",
          label: "设备管理",
          icon: "el-icon-monitor",
          url: "/device",
        },
        // 新增可视化菜单项
        {
          path: "/visualization",
          name: "visualization",
          label: "可视化",
          icon: "el-icon-data-analysis",
          url: "/visualization",
        }
      ],
    };
  },
  methods: {
    handleOpen(key, keyPath) {
      console.log(key, keyPath);
    },
    handleClose(key, keyPath) {
      console.log(key, keyPath);
    },
    goPage(item){
      if(this.$route.name === item.name) return;
      
      this.$router.push({
        name: item.name
      }).catch(err => {
        if(err.name !== 'NavigationDuplicated') {
          throw err;
        }
      });
    }
  },
  computed: {
    isCollapse(){
      return this.$store.state.tab.isCollapse
    }
  },
}
</script>

<style lang="less" scoped>
.aside-container {
  height: 100%;
  .el-menu-vertical {
    height: 100%;
    &:not(.el-menu--collapse) {
  width: 200px;
    }
  }
}

.menu-header {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  
  .system-title {
    font-size: 16px;
    font-weight: 500;
  }
  
  .system-title-collapsed {
    font-size: 14px;
  }
}

:deep(.el-menu-item) {
  &:hover {
    background-color: #1890ff !important;
}

  &.is-active {
    background-color: #1890ff !important;
    &::before {
      content: '';
      position: absolute;
      left: 0;
      top: 0;
      bottom: 0;
      width: 3px;
      background: #fff;
    }
  }
}
</style>
