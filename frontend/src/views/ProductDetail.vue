
<template>
  <div class="product-detail" v-if="product">
    <div class="header">
      <div class="logo">电商购物平台</div>
      <div class="nav">
        <router-link to="/">首页</router-link>
        <router-link to="/cart">购物车 ({{ cartStore.totalCount }})</router-link>
      </div>
    </div>

    <div class="content">
      <div class="product-image">
        <img :src="product.imageUrl" :alt="product.name" />
      </div>
      <div class="product-info">
        <h1>{{ product.name }}</h1>
        <p class="description">{{ product.description }}</p>
        
        <PromoTag 
          v-if="product.discountPrice" 
          :discount="product.discountPrice"
          :original="product.price"
        />
        
        <Countdown 
          v-if="product.discountEndTime" 
          :end-time="product.discountEndTime"
        />
        
        <div class="price-section">
          <span v-if="product.discountPrice" class="discount">¥{{ product.discountPrice }}</span>
          <span :class="{ 'original': product.discountPrice }">¥{{ product.price }}</span>
        </div>
        
        <div class="stock">库存：{{ product.stock }}件</div>
        
        <div class="quantity-control">
          <button @click="decrease">-</button>
          <span>{{ quantity }}</span>
          <button @click="increase">+</button>
        </div>
        
        <button class="add-cart" @click="addToCart">加入购物车</button>
        <button class="buy-now" @click="buyNow">立即购买</button>
      </div>
    </div>
  </div>
</template>

<script setup>import { ref, onMounted } from 'vue';
import { useRoute } from 'vue-router';
import { useCartStore } from '../stores/cart';
import request from '../utils/request';
import PromoTag from '../components/PromoTag.vue';
import Countdown from '../components/Countdown.vue';
const route = useRoute();
const cartStore = useCartStore();
const product = ref(null);
const quantity = ref(1);
const fetchProduct = async () => {
 const id = route.params.id;
 const result = await request.get(`/products/query/${id}`);
 product.value = result.data.data;
};
const decrease = () => {
 if (quantity.value > 1)
 quantity.value--;
};
const increase = () => {
 if (product.value && quantity.value < product.value.stock)
 quantity.value++;
};
const addToCart = () => {
 for (let i = 0; i < quantity.value; i++) {
 cartStore.addItem(product.value);
 }
 alert('已加入购物车');
};
const buyNow = () => {
 for (let i = 0; i < quantity.value; i++) {
 cartStore.addItem(product.value);
 }
 window.location.href = '/cart';
};
onMounted(fetchProduct);
</script>

<style scoped>
.product-detail {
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

.content {
  display: flex;
  gap: 40px;
}

.product-image {
  flex: 1;
}

.product-image img {
  width: 100%;
  max-width: 500px;
  border-radius: 8px;
}

.product-info {
  flex: 1;
}

.product-info h1 {
  font-size: 28px;
  margin-bottom: 20px;
}

.description {
  color: #666;
  margin-bottom: 20px;
  line-height: 1.6;
}

.price-section {
  display: flex;
  gap: 15px;
  align-items: baseline;
  margin-bottom: 20px;
}

.discount {
  color: #f56c6c;
  font-size: 32px;
  font-weight: bold;
}

.original {
  color: #999;
  text-decoration: line-through;
  font-size: 20px;
}

.stock {
  color: #67c23a;
  margin-bottom: 20px;
}

.quantity-control {
  display: flex;
  align-items: center;
  gap: 20px;
  margin-bottom: 20px;
}

.quantity-control button {
  width: 40px;
  height: 40px;
  font-size: 20px;
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
}

.quantity-control span {
  font-size: 20px;
  min-width: 40px;
  text-align: center;
}

.add-cart {
  padding: 15px 40px;
  background-color: #e6a23c;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
  margin-right: 10px;
}

.buy-now {
  padding: 15px 40px;
  background-color: #f56c6c;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
}
</style>
