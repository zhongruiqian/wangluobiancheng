
<template>
  <div class="orders">
    <div class="header">
      <div class="logo">电商购物平台</div>
      <div class="nav">
        <router-link to="/">首页</router-link>
        <router-link to="/cart">购物车 ({{ cartStore.totalCount }})</router-link>
        <router-link to="/orders">订单列表</router-link>
      </div>
    </div>

    <h2>我的订单</h2>

    <div v-if="loading" class="loading">加载中...</div>

    <div v-else-if="orders.length === 0" class="empty-orders">
      <p>暂无订单</p>
      <router-link to="/" class="btn">去购物</router-link>
    </div>

    <div v-else class="order-list">
      <div v-for="order in orders" :key="order.id" class="order-item">
        <div class="order-header">
          <span>订单号：{{ order.orderNo }}</span>
          <span class="status">{{ getStatusText(order.status) }}</span>
        </div>
        <div class="order-info">
          <p>收货人：{{ order.receiver }} {{ order.phone }}</p>
          <p>收货地址：{{ order.address }}</p>
          <p>下单时间：{{ order.createTime }}</p>
        </div>
        <div class="order-total">
          订单总额：¥{{ order.totalAmount }}
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>import { ref, onMounted } from 'vue';
import { useCartStore } from '../stores/cart';
import request from '../utils/request';
const cartStore = useCartStore();
const orders = ref([]);
const loading = ref(true);
const fetchOrders = async () => {
 try {
 const result = await request.get('/orders/query');
 orders.value = result.data;
 }
 catch (error) {
 console.error('获取订单失败:', error);
 }
 finally {
 loading.value = false;
 }
};
const getStatusText = (status) => {
 const statusMap = {
 0: '待支付',
 1: '已支付',
 2: '已发货',
 3: '已完成',
 4: '已取消'
 };
 return statusMap[status] || '未知';
};
onMounted(fetchOrders);
</script>

<style scoped>
.orders {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 1px solid #eee;
}

.logo {
  font-size: 24px;
  font-weight: bold;
  color: #409eff;
}

.nav {
  display: flex;
  gap: 20px;
}

.nav a {
  text-decoration: none;
  color: #333;
}

h2 {
  margin-bottom: 20px;
}

.loading {
  text-align: center;
  padding: 50px 0;
}

.empty-orders {
  text-align: center;
  padding: 100px 0;
}

.empty-orders p {
  margin-bottom: 20px;
  font-size: 18px;
}

.empty-orders .btn {
  padding: 10px 30px;
  background-color: #409eff;
  color: white;
  text-decoration: none;
  border-radius: 4px;
}

.order-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.order-item {
  border: 1px solid #eee;
  border-radius: 8px;
  padding: 20px;
}

.order-header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 15px;
  padding-bottom: 15px;
  border-bottom: 1px solid #eee;
}

.status {
  color: #67c23a;
}

.order-info p {
  margin-bottom: 8px;
  color: #666;
}

.order-total {
  text-align: right;
  margin-top: 15px;
  font-size: 18px;
  font-weight: bold;
  color: #f56c6c;
}
</style>
