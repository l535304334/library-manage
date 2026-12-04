package com.ncu.library.service;

import com.ncu.library.pojo.Book;

import java.util.List;

/*
 * 图书业务接口
 */
public interface BookService {
    // 添加图书
    boolean addBook(Book book);

    // 修改图书
    boolean updateBook(Book book);

    // 删除图书
    boolean deleteBookById(Integer bookId);

    // 查询全部图书
    List<Book> selectAllBooks();

    // 多条件动态查询
    List<Book> selectBooksByCondition(Book book);
}