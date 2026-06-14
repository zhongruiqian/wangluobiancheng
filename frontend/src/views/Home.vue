
<template>
  <div class="home">
    <header class="header">
      <div class="logo">电商购物平台</div>
      <div class="search-box">
        <input v-model="keyword" placeholder="搜索商品" @keyup.enter="handleSearch" />
        <button @click="handleSearch">搜索</button>
      </div>
      <div class="nav">
        <router-link to="/">首页</router-link>
        <router-link to="/cart">购物车 ({{ cartStore.totalCount }})</router-link>
        <router-link to="/orders">订单列表</router-link>
        <button v-if="!isLoggedIn" @click="goToLogin">登录</button>
        <button v-else @click="handleLogout">退出</button>
      </div>
    </header>

    <div class="category-filter">
      <button 
        v-for="cat in categories" 
        :key="cat"
        :class="{ active: selectedCategory === cat }"
        @click="selectedCategory = cat"
      >
        {{ cat }}
      </button>
    </div>

    <div class="product-list">
      <div 
        v-for="product in products" 
        :key="product.id" 
        class="product-card"
        @click="goToDetail(product.id)"
      >
        <img :src="product.imageUrl" :alt="product.name" />
        <h3>{{ product.name }}</h3>
        <p class="price">
          <span v-if="product.discountPrice" class="discount-price">¥{{ product.discountPrice }}</span>
          <span :class="{ 'original-price': product.discountPrice }">¥{{ product.price }}</span>
        </p>
        <p class="description">{{ product.description }}</p>
        <button class="add-cart" @click.stop="addToCart(product)">加入购物车</button>
      </div>
    </div>

    <div class="pagination" v-if="totalPages > 1">
      <button @click="prevPage" :disabled="currentPage === 1">上一页</button>
      <span>{{ currentPage }} / {{ totalPages }}</span>
      <button @click="nextPage" :disabled="currentPage === totalPages">下一页</button>
    </div>
  </div>
</template>

<script setup>import { ref, onMounted } from 'vue';
import { useCartStore } from '../stores/cart';
import request from '../utils/request';
const cartStore = useCartStore();
const products = ref([]);
const keyword = ref('');
const selectedCategory = ref('全部');
const currentPage = ref(1);
const totalPages = ref(1);
const categories = ['全部', '手机', '电脑', '平板', '数码配件', '智能穿戴'];
const isLoggedIn = ref(!!localStorage.getItem('token'));
const fetchProducts = async () => {
 const params = {
 pageNum: currentPage.value,
 pageSize: 8
 };
 if (selectedCategory.value !== '全部') {
 const result = await request.get(`/products/category/${selectedCategory.value}`);
 products.value = result.data;
 totalPages.value = 1;
 }
 else if (keyword.value) {
 const result = await request.get(`/products/search?keyword=${keyword.value}`);
 products.value = result.data;
 totalPages.value = 1;
 }
 else {
 const result = await request.get('/products/query', { params });
 products.value = result.data.records;
 totalPages.value = result.data.pages || 1;
 }
};
const handleSearch = () => {
 currentPage.value = 1;
 fetchProducts();
};
const prevPage = () => {
 if (currentPage.value > 1) {
 currentPage.value--;
 fetchProducts();
 }
};
const nextPage = () => {
 if (currentPage.value < totalPages.value) {
 currentPage.value++;
 fetchProducts();
 }
};
const goToDetail = (id) => {
 window.location.href = `/product/${id}`;
};
const addToCart = (product) => {
 cartStore.addItem(product);
};
const goToLogin = () => {
 window.location.href = '/login';
};
const handleLogout = () => {
 localStorage.removeItem('token');
 isLoggedIn.value = false;
};
onMounted(fetchProducts);
</script>

<style scoped>
.home {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 20px;
  border-bottom: 1px solid #eee;
}

.logo {
  font-size: 24px;
  font-weight: bold;
  color: #409eff;
}

.search-box {
  display: flex;
  gap: 10px;
}

.search-box input {
  width: 300px;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
}

.search-box button {
  padding: 10px 20px;
  background-color: #409eff;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.nav {
  display: flex;
  gap: 20px;
}

.nav a {
  text-decoration: none;
  color: #333;
}

.nav button {
  padding: 8px 16px;
  background-color: #409eff;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.category-filter {
  display: flex;
  gap: 10px;
  margin-bottom: 20px;
  flex-wrap: wrap;
}

.category-filter button {
  padding: 8px 16px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background-color: white;
  cursor: pointer;
}

.category-filter button.active {
  background-color: #409eff;
  color: white;
  border-color: #409eff;
}

.product-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 20px;
}

.product-card {
  border: 1px solid #eee;
  border-radius: 8px;
  padding: 15px;
  cursor: pointer;
  transition: all 0.3s;
}

.product-card:hover {
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}

.product-card img {
  width: 100%;
  height: 200px;
  object-fit: cover;
  border-radius: 4px;
}

.product-card h3 {
  margin: 10px 0;
  font-size: 16px;
}

.price {
  display: flex;
  gap: 10px;
  align-items: baseline;
}

.discount-price {
  color: #f56c6c;
  font-size: 20px;
  font-weight: bold;
}

.original-price {
  color: #999;
  text-decoration: line-through;
}

.description {
  color: #666;
  font-size: 14px;
  margin: 10px 0;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.add-cart {
  width: 100%;
  padding: 10px;
  background-color: #67c23a;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 20px;
  margin-top: 30px;
}

.pagination button {
  padding: 8px 16px;
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
}

.pagination button:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}
</style>
