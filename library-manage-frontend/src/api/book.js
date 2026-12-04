import request from './request'

// 查询全部图书
export function getBookList() {
    return request({
        url: '/book/list',
        method: 'get'
    })
}

// 多条件查询
export function getBooksByCondition(params) {
    return request({
        url: '/book/condition',
        method: 'get',
        params
    })
}

// 添加图书
export function addBook(data) {
    return request({
        url: '/book/add',
        method: 'post',
        data
    })
}

// 修改图书
export function updateBook(data) {
    return request({
        url: '/book/update',
        method: 'put',
        data
    })
}

// 删除图书
export function deleteBook(bookId) {
    return request({
        url: `/book/delete/${bookId}`,
        method: 'delete'
    })
}
