
<template>
  <div class="not-found">
    <div class="content">
      <h1>404</h1>
      <p>页面未找到</p>
      <p>您访问的页面不存在或已被删除</p>
      <router-link to="/" class="btn">返回首页</router-link>
    </div>
  </div>
</template>

<script setup>
</script>

<style scoped>
.not-found {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background-color: #f5f5f5;
}

.content {
  text-align: center;
}

h1 {
  font-size: 120px;
  color: #409eff;
  margin-bottom: 20px;
}

p {
  margin-bottom: 10px;
  color: #666;
}

.btn {
  display: inline-block;
  margin-top: 30px;
  padding: 12px 40px;
  background-color: #409eff;
  color: white;
  text-decoration: none;
  border-radius: 4px;
}
</style>
