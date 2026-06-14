
<template>
  <div class="login">
    <div class="login-container">
      <h2>用户登录</h2>
      <form @submit.prevent="handleLogin">
        <div class="form-group">
          <label>用户名</label>
          <input v-model="username" placeholder="请输入用户名" />
        </div>
        <div class="form-group">
          <label>密码</label>
          <input type="password" v-model="password" placeholder="请输入密码" />
        </div>
        <button type="submit" class="login-btn">登录</button>
      </form>
      <p class="register-link" @click="goToRegister">没有账号？点击注册</p>
    </div>
  </div>
</template>

<script setup>import { ref } from 'vue';
import request from '../utils/request';
const username = ref('');
const password = ref('');
const handleLogin = async () => {
 try {
 const result = await request.post('/auth/login', {
 username: username.value,
 password: password.value
 });
 localStorage.setItem('token', result.data.token);
 alert('登录成功');
 window.location.href = '/';
 }
 catch (error) {
 alert('登录失败：用户名或密码错误');
 }
};
const goToRegister = () => {
 alert('注册功能：用户名和密码设置为您喜欢的值即可');
};
</script>

<style scoped>
.login {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background-color: #f5f5f5;
}

.login-container {
  background-color: white;
  padding: 40px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
  width: 400px;
}

.login-container h2 {
  text-align: center;
  margin-bottom: 30px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
}

.form-group input {
  width: 100%;
  padding: 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  box-sizing: border-box;
}

.login-btn {
  width: 100%;
  padding: 12px;
  background-color: #409eff;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
}

.register-link {
  text-align: center;
  margin-top: 20px;
  color: #409eff;
  cursor: pointer;
}
</style>
