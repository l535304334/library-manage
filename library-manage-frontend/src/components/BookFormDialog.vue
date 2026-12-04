<template>
    <el-dialog
        :model-value="visible"
        :title="isEdit ? '编辑图书' : '添加图书'"
        width="500px"
        :close-on-click-modal="false"
        @update:model-value="handleClose"
        @open="handleOpen"
    >
        <el-form
            ref="formRef"
            :model="form"
            :rules="rules"
            label-width="100px"
            label-position="right"
            size="large"
        >
            <el-form-item label="图书名称" prop="bookName">
                <el-input v-model="form.bookName" placeholder="请输入图书名称" />
            </el-form-item>

            <el-form-item label="作者" prop="author">
                <el-input v-model="form.author" placeholder="请输入作者" />
            </el-form-item>

            <el-form-item label="价格" prop="price">
                <el-input-number
                    v-model="form.price"
                    :min="0"
                    :precision="2"
                    :step="10"
                    controls-position="right"
                    style="width: 100%"
                />
            </el-form-item>

            <el-form-item label="出版社" prop="publisher">
                <el-input v-model="form.publisher" placeholder="请输入出版社" />
            </el-form-item>

            <el-form-item label="出版时间" prop="publishTime">
                <el-date-picker
                    v-model="form.publishTime"
                    type="date"
                    placeholder="选择出版时间"
                    value-format="YYYY-MM-DD"
                    style="width: 100%"
                />
            </el-form-item>
        </el-form>

        <template #footer>
            <el-button @click="handleClose">取消</el-button>
            <el-button type="primary" :loading="submitting" @click="handleSubmit">
                {{ submitting ? '提交中...' : '确认' }}
            </el-button>
        </template>
    </el-dialog>
</template>

<script setup>
import { ref, reactive, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { addBook, updateBook } from '../api/book'

const props = defineProps({
    visible: {
        type: Boolean,
        default: false
    },
    formData: {
        type: Object,
        default: () => ({})
    },
    isEdit: {
        type: Boolean,
        default: false
    }
})

const emit = defineEmits(['update:visible', 'success'])

const formRef = ref(null)
const submitting = ref(false)

// 表单数据
const form = reactive({
    bookName: '',
    author: '',
    price: undefined,
    publisher: '',
    publishTime: ''
})

// 表单校验规则
const rules = {
    bookName: [
        { required: true, message: '请输入图书名称', trigger: 'blur' }
    ],
    author: [
        { required: true, message: '请输入作者', trigger: 'blur' }
    ],
    price: [
        { required: true, message: '请输入价格', trigger: 'blur' }
    ],
    publisher: [
        { required: true, message: '请输入出版社', trigger: 'blur' }
    ],
    publishTime: [
        { required: true, message: '请选择出版时间', trigger: 'change' }
    ]
}

// 打开对话框时，将父组件的数据填充到表单
const handleOpen = () => {
    if (props.isEdit && props.formData) {
        Object.assign(form, {
            bookName: props.formData.bookName || '',
            author: props.formData.author || '',
            price: props.formData.price,
            publisher: props.formData.publisher || '',
            publishTime: props.formData.publishTime || ''
        })
    } else {
        // 添加模式：清空表单
        form.bookName = ''
        form.author = ''
        form.price = undefined
        form.publisher = ''
        form.publishTime = ''
    }
}

// 关闭对话框
const handleClose = () => {
    emit('update:visible', false)
}

// 提交表单
const handleSubmit = async () => {
    const valid = await formRef.value.validate().catch(() => false)
    if (!valid) return

    submitting.value = true
    try {
        if (props.isEdit) {
            await updateBook({ ...form, bookId: props.formData.bookId })
            ElMessage.success('修改成功')
        } else {
            await addBook(form)
            ElMessage.success('添加成功')
        }
        emit('success')
        handleClose()
    } catch (e) {
        ElMessage.error(props.isEdit ? '修改失败' : '添加失败')
    } finally {
        submitting.value = false
    }
}
</script>
