
<template>
  <div class="cart">
    <div class="header">
      <div class="logo">电商购物平台</div>
      <div class="nav">
        <router-link to="/">首页</router-link>
        <router-link to="/cart">购物车 ({{ cartStore.totalCount }})</router-link>
        <router-link to="/orders">订单列表</router-link>
      </div>
    </div>

    <h2>购物车</h2>

    <div v-if="cartStore.items.length === 0" class="empty-cart">
      <p>购物车为空</p>
      <router-link to="/" class="btn">去购物</router-link>
    </div>

    <div v-else class="cart-content">
      <div class="cart-items">
        <div v-for="item in cartStore.items" :key="item.id" class="cart-item">
          <img :src="item.imageUrl" :alt="item.name" />
          <div class="item-info">
            <h3>{{ item.name }}</h3>
            <p class="price">
              <span v-if="item.discountPrice" class="discount">¥{{ item.discountPrice }}</span>
              <span :class="{ 'original': item.discountPrice }">¥{{ item.price }}</span>
            </p>
            <div class="quantity-control">
              <button @click="cartStore.updateQuantity(item.id, item.quantity - 1)">-</button>
              <span>{{ item.quantity }}</span>
              <button @click="cartStore.updateQuantity(item.id, item.quantity + 1)">+</button>
            </div>
          </div>
          <div class="item-actions">
            <button class="delete" @click="cartStore.removeItem(item.id)">删除</button>
          </div>
        </div>
      </div>

      <div class="cart-summary">
        <button class="clear-cart" @click="cartStore.clearCart">清空购物车</button>
        <div class="total">
          <span>总价：</span>
          <span class="total-price">¥{{ cartStore.totalPrice.toFixed(2) }}</span>
        </div>
        <button class="checkout" @click="checkout">去结算</button>
      </div>
    </div>
  </div>
</template>

<script setup>import { useCartStore } from '../stores/cart';
const cartStore = useCartStore();
const checkout = () => {
 const token = localStorage.getItem('token');
 if (!token) {
 alert('请先登录');
 window.location.href = '/login';
 return;
 }
 alert('下单成功！');
 cartStore.clearCart();
 window.location.href = '/order-success';
};
</script>

<style scoped>
.cart {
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

.empty-cart {
  text-align: center;
  padding: 100px 0;
}

.empty-cart p {
  margin-bottom: 20px;
  font-size: 18px;
}

.empty-cart .btn {
  padding: 10px 30px;
  background-color: #409eff;
  color: white;
  text-decoration: none;
  border-radius: 4px;
}

.cart-content {
  display: flex;
  gap: 30px;
}

.cart-items {
  flex: 3;
}

.cart-item {
  display: flex;
  gap: 20px;
  padding: 20px;
  border: 1px solid #eee;
  border-radius: 8px;
  margin-bottom: 15px;
}

.cart-item img {
  width: 120px;
  height: 120px;
  object-fit: cover;
  border-radius: 4px;
}

.item-info {
  flex: 1;
}

.item-info h3 {
  margin-bottom: 10px;
}

.price {
  display: flex;
  gap: 10px;
  margin-bottom: 15px;
}

.discount {
  color: #f56c6c;
  font-size: 18px;
  font-weight: bold;
}

.original {
  color: #999;
  text-decoration: line-through;
}

.quantity-control {
  display: flex;
  align-items: center;
  gap: 15px;
}

.quantity-control button {
  width: 35px;
  height: 35px;
  font-size: 18px;
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
}

.item-actions {
  display: flex;
  align-items: flex-start;
}

.delete {
  padding: 8px 16px;
  background-color: #f56c6c;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.cart-summary {
  flex: 1;
  padding: 20px;
  border: 1px solid #eee;
  border-radius: 8px;
  height: fit-content;
}

.clear-cart {
  width: 100%;
  padding: 10px;
  background-color: #909399;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  margin-bottom: 20px;
}

.total {
  display: flex;
  justify-content: space-between;
  margin-bottom: 20px;
  font-size: 18px;
}

.total-price {
  color: #f56c6c;
  font-size: 24px;
  font-weight: bold;
}

.checkout {
  width: 100%;
  padding: 15px;
  background-color: #f56c6c;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
}
</style>
