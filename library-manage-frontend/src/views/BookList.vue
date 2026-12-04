<template>
    <div class="book-list-page">
        <!-- 页面标题 -->
        <h1 class="page-title">图书信息管理</h1>

        <!-- 搜索区域 -->
        <el-card class="search-card" shadow="hover">
            <el-form :inline="true" :model="searchParams" size="large">
                <el-form-item label="图书名称">
                    <el-input
                        v-model="searchParams.bookName"
                        placeholder="请输入图书名称"
                        clearable
                        @keyup.enter="handleSearch"
                    />
                </el-form-item>
                <el-form-item label="作者">
                    <el-input
                        v-model="searchParams.author"
                        placeholder="请输入作者"
                        clearable
                        @keyup.enter="handleSearch"
                    />
                </el-form-item>
                <el-form-item>
                    <el-button type="primary" @click="handleSearch">
                        <el-icon><Search /></el-icon>
                        查询
                    </el-button>
                    <el-button @click="handleReset">
                        <el-icon><Refresh /></el-icon>
                        重置
                    </el-button>
                    <el-button type="success" @click="handleAdd">
                        <el-icon><Plus /></el-icon>
                        添加图书
                    </el-button>
                </el-form-item>
            </el-form>
        </el-card>

        <!-- 图书表格 -->
        <el-card class="table-card" shadow="hover">
            <el-table
                :data="bookList"
                stripe
                border
                highlight-current-row
                v-loading="loading"
                style="width: 100%"
            >
                <el-table-column prop="bookId" label="图书号" width="80" align="center" />
                <el-table-column prop="bookName" label="图书名" min-width="160" />
                <el-table-column prop="author" label="作者" width="140" />
                <el-table-column prop="price" label="价格（元）" width="120" align="center" />
                <el-table-column prop="publisher" label="出版社" min-width="180" />
                <el-table-column prop="publishTime" label="出版时间" width="140" align="center" />
                <el-table-column label="操作" width="200" align="center" fixed="right">
                    <template #default="scope">
                        <el-button size="small" type="primary" @click="handleEdit(scope.row)">
                            <el-icon><Edit /></el-icon>
                            编辑
                        </el-button>
                        <el-button size="small" type="danger" @click="handleDelete(scope.row)">
                            <el-icon><Delete /></el-icon>
                            删除
                        </el-button>
                    </template>
                </el-table-column>
                <!-- 空数据提示 -->
                <template #empty>
                    <el-empty description="暂无图书数据" />
                </template>
            </el-table>
        </el-card>

        <!-- 添加/编辑对话框 -->
        <BookFormDialog
            v-model:visible="dialogVisible"
            :form-data="currentBook"
            :is-edit="isEdit"
            @success="fetchBookList"
        />
    </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getBookList, getBooksByCondition, deleteBook } from '../api/book'
import BookFormDialog from '../components/BookFormDialog.vue'

// 图书列表
const bookList = ref([])
const loading = ref(false)

// 搜索参数
const searchParams = reactive({
    bookName: '',
    author: ''
})

// 对话框控制
const dialogVisible = ref(false)
const isEdit = ref(false)
const currentBook = ref({})

// 查询全部图书
const fetchBookList = async () => {
    loading.value = true
    try {
        const res = await getBookList()
        bookList.value = res.data
    } catch (e) {
        ElMessage.error('获取图书列表失败')
    } finally {
        loading.value = false
    }
}

// 条件查询
const handleSearch = async () => {
    // 如果两个搜索条件都为空，则查询全部
    if (!searchParams.bookName && !searchParams.author) {
        return fetchBookList()
    }
    loading.value = true
    try {
        const res = await getBooksByCondition(searchParams)
        bookList.value = res.data
    } catch (e) {
        ElMessage.error('查询失败')
    } finally {
        loading.value = false
    }
}

// 重置搜索
const handleReset = () => {
    searchParams.bookName = ''
    searchParams.author = ''
    fetchBookList()
}

// 打开添加对话框
const handleAdd = () => {
    isEdit.value = false
    currentBook.value = {}
    dialogVisible.value = true
}

// 打开编辑对话框
const handleEdit = (row) => {
    isEdit.value = true
    currentBook.value = { ...row }
    dialogVisible.value = true
}

// 删除图书
const handleDelete = (row) => {
    ElMessageBox.confirm(
        `确认删除图书《${row.bookName}》吗？`,
        '删除确认',
        {
            confirmButtonText: '确认删除',
            cancelButtonText: '取消',
            type: 'warning'
        }
    ).then(async () => {
        try {
            await deleteBook(row.bookId)
            ElMessage.success('删除成功')
            await fetchBookList()
        } catch (e) {
            ElMessage.error('删除失败')
        }
    }).catch(() => {
        // 取消删除，不做操作
    })
}

// 初始化加载
onMounted(() => {
    fetchBookList()
})
</script>

<style scoped>
.book-list-page {
    padding: 0;
}

.page-title {
    text-align: center;
    color: #2c3e50;
    margin-bottom: 24px;
    font-size: 28px;
}

.search-card {
    margin-bottom: 20px;
}

.table-card {
    margin-bottom: 20px;
}
</style>
