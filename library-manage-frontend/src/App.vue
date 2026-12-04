<template>
    <div id="app-container">
        <!-- 顶部导航栏 -->
        <el-menu
            :default-active="currentRoute"
            mode="horizontal"
            background-color="#2c3e50"
            text-color="#fff"
            active-text-color="#ffd04b"
            router
        >
            <el-menu-item index="/books">
                <el-icon><Reading /></el-icon>
                <span>图书列表</span>
            </el-menu-item>
        </el-menu>

        <!-- 页面内容区域 -->
        <div class="main-content">
            <router-view />
        </div>
    </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const currentRoute = computed(() => route.path)
</script>

<style>
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

html, body, #app, #app-container {
    height: 100%;
    font-family: 'Microsoft YaHei', sans-serif;
}

body {
    background-color: #f5f5f5;
}

.main-content {
    padding: 24px;
    max-width: 1200px;
    margin: 0 auto;
}
</style>
