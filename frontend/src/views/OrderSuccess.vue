
<template>
  <div class="success">
    <div class="success-container">
      <div class="icon">✓</div>
      <h2>下单成功！</h2>
      <p>感谢您的购买，订单正在处理中</p>
      <div class="actions">
        <router-link to="/" class="btn btn-primary">继续购物</router-link>
        <router-link to="/orders" class="btn btn-secondary">查看订单</router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
</script>

<style scoped>
.success {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background-color: #f5f5f5;
}

.success-container {
  background-color: white;
  padding: 60px 80px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
  text-align: center;
}

.icon {
  width: 80px;
  height: 80px;
  background-color: #67c23a;
  border-radius: 50%;
  color: white;
  font-size: 48px;
  line-height: 80px;
  margin: 0 auto 20px;
}

h2 {
  margin-bottom: 15px;
  font-size: 28px;
}

p {
  color: #666;
  margin-bottom: 30px;
}

.actions {
  display: flex;
  gap: 20px;
  justify-content: center;
}

.btn {
  padding: 12px 30px;
  text-decoration: none;
  border-radius: 4px;
  font-size: 16px;
}

.btn-primary {
  background-color: #409eff;
  color: white;
}

.btn-secondary {
  background-color: #eee;
  color: #333;
}
</style>
