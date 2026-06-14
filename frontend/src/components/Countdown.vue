
<template>
  <div class="countdown">
    <span class="label">距结束</span>
    <div class="time">
      <span class="unit">{{ days }}</span>
      <span class="sep">天</span>
      <span class="unit">{{ hours }}</span>
      <span class="sep">:</span>
      <span class="unit">{{ minutes }}</span>
      <span class="sep">:</span>
      <span class="unit">{{ seconds }}</span>
    </div>
  </div>
</template>

<script setup>import { ref, computed, onMounted, onUnmounted } from 'vue';
const props = defineProps({
 endTime: {
 type: String,
 required: true
 }
});
const now = ref(new Date().getTime());
let timer = null;
const end = computed(() => {
 return new Date(props.endTime).getTime();
});
const remaining = computed(() => {
 return Math.max(0, end.value - now.value);
});
const days = computed(() => {
 return String(Math.floor(remaining.value / (1000 * 60 * 60 * 24))).padStart(2, '0');
});
const hours = computed(() => {
 return String(Math.floor((remaining.value % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60))).padStart(2, '0');
});
const minutes = computed(() => {
 return String(Math.floor((remaining.value % (1000 * 60 * 60)) / (1000 * 60))).padStart(2, '0');
});
const seconds = computed(() => {
 return String(Math.floor((remaining.value % (1000 * 60)) / 1000)).padStart(2, '0');
});
onMounted(() => {
 timer = setInterval(() => {
 now.value = new Date().getTime();
 }, 1000);
});
onUnmounted(() => {
 if (timer) {
 clearInterval(timer);
 }
});
</script>

<style scoped>
.countdown {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 20px;
}

.label {
  color: #f56c6c;
  font-weight: bold;
}

.time {
  display: flex;
  align-items: center;
}

.unit {
  background-color: #333;
  color: white;
  padding: 5px 10px;
  border-radius: 4px;
  font-size: 16px;
  font-weight: bold;
}

.sep {
  color: #333;
  margin: 0 3px;
}
</style>
