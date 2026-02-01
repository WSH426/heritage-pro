<template>
    <div class="user-management">
      <!-- 登录表单 -->
      <div v-if="!isLoggedIn" class="login-form">
        <h2>用户登录</h2>
        <el-form :model="loginForm" label-width="80px">
          <el-form-item label="用户名">
            <el-input v-model="loginForm.username"></el-input>
          </el-form-item>
          <el-form-item label="密码">
            <el-input v-model="loginForm.password" type="password"></el-input>
          </el-form-item>
          <el-button type="primary" @click="handleLogin">登录</el-button>
        </el-form>
      </div>
  
      <!-- 用户管理主界面 -->
      <div v-else>
        <!-- 用户列表 -->
        <el-table :data="users" border style="width: 100%">
          <el-table-column prop="userId" label="ID"></el-table-column>
          <el-table-column prop="username" label="用户名"></el-table-column>
          <el-table-column prop="status" label="状态">
            <template #default="{row}">
              <el-tag :type="row.status === 1 ? 'success' : 'danger'">
                {{ row.status === 1 ? '启用' : '禁用' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作">
            <template #default="{row}">
              <el-button size="mini" @click="showEditDialog(row)">编辑</el-button>
              <el-button size="mini" type="danger" @click="deleteUser(row.userId)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
  
        <!-- 分页 -->
        <el-pagination
          background
          layout="prev, pager, next"
          :total="totalUsers"
          :page-size="pageSize"
          @current-change="handlePageChange"
        ></el-pagination>
  
        <!-- 新增/编辑对话框 -->
        <el-dialog :title="dialogTitle" v-model="dialogVisible">
          <el-form :model="currentUser" label-width="100px">
            <el-form-item label="用户名">
              <el-input v-model="currentUser.username"></el-input>
            </el-form-item>
            <el-form-item label="密码" v-if="isNewUser">
              <el-input v-model="currentUser.password" type="password"></el-input>
            </el-form-item>
            <el-form-item label="状态">
              <el-select v-model="currentUser.status">
                <el-option label="启用" :value="1"></el-option>
                <el-option label="禁用" :value="0"></el-option>
              </el-select>
            </el-form-item>
          </el-form>
          <template #footer>
            <el-button @click="dialogVisible = false">取消</el-button>
            <el-button type="primary" @click="submitUserForm">提交</el-button>
          </template>
        </el-dialog>
      </div>
    </div>
  </template>
  
  <script>
import axios from '@utils/request';
  
  export default {
    data() {
      return {
        isLoggedIn: false,
        loginForm: {
          username: '',
          password: ''
        },
        users: [],
        totalUsers: 0,
        pageSize: 10,
        currentPage: 1,
        dialogVisible: false,
        currentUser: {},
        isNewUser: false,
        authToken: ''
      };
    },
    computed: {
      dialogTitle() {
        return this.isNewUser ? '新增用户' : '编辑用户';
      }
    },
    methods: {
      async handleLogin() {
        try {
          const response = await axios.post('/api/users/login', this.loginForm);
          this.authToken = response.data.token;
          this.isLoggedIn = true;
          this.loadUsers();
        } catch (error) {
          this.$message.error('登录失败');
        }
      },
  
      async loadUsers() {
        try {
          const response = await axios.get('/api/users/count');
          this.totalUsers = response.data.userCount;
          
          const usersResponse = await axios.get(`/api/users?page=${this.currentPage}&size=${this.pageSize}`);
          this.users = usersResponse.data;
        } catch (error) {
          this.$message.error('加载用户列表失败');
        }
      },
  
      showEditDialog(user) {
        this.currentUser = { ...user };
        this.isNewUser = false;
        this.dialogVisible = true;
      },
  
      async deleteUser(userId) {
        try {
          await axios.delete(`/api/users/${userId}`);
          this.$message.success('删除成功');
          this.loadUsers();
        } catch (error) {
          this.$message.error('删除失败');
        }
      },
  
      async submitUserForm() {
        try {
          if (this.isNewUser) {
            await axios.post('/api/users/register', this.currentUser);
          } else {
            await axios.put(`/api/users/${this.currentUser.userId}`, this.currentUser);
          }
          this.dialogVisible = false;
          this.loadUsers();
          this.$message.success('操作成功');
        } catch (error) {
          this.$message.error('操作失败');
        }
      },
  
      handlePageChange(newPage) {
        this.currentPage = newPage;
        this.loadUsers();
      }
    }
  };
  </script>
  
  <style scoped>
  .user-management {
    padding: 20px;
  }
  .login-form {
    max-width: 400px;
    margin: 50px auto;
  }
  .el-pagination {
    margin-top: 20px;
    text-align: center;
  }
  </style>
  