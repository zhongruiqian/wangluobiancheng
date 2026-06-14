
<template>
  <div class="promo-tag">
    <span class="tag">限时特惠</span>
    <span class="save">立省 ¥{{ savedAmount }}</span>
  </div>
</template>

<script setup>import { computed } from 'vue';
const props = defineProps({
 discount: {
 type: Number,
 required: true
 },
 original: {
 type: Number,
 required: true
 }
});
const savedAmount = computed(() => {
 return (props.original - props.discount).toFixed(2);
});
</script>

<style scoped>
.promo-tag {
  display: inline-flex;
  align-items: center;
  gap: 10px;
  background-color: #fff7e6;
  border: 1px solid #ffe58f;
  border-radius: 4px;
  padding: 8px 15px;
  margin-bottom: 15px;
}

.tag {
  background-color: #f56c6c;
  color: white;
  padding: 3px 8px;
  border-radius: 4px;
  font-size: 12px;
}

.save {
  color: #f56c6c;
  font-weight: bold;
}
</style>
