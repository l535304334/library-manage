package com.ncu.library.service.impl;

import com.ncu.library.mapper.BookMapper;
import com.ncu.library.pojo.Book;
import com.ncu.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/*
 * 图书业务实现类
 */
@Service
public class BookServiceImpl implements BookService {
    // 注入Mapper接口
    @Autowired
    private BookMapper bookMapper;

    @Override
    @Transactional(rollbackFor = Exception.class) // 新增：事务注解，异常回滚
    public boolean addBook(Book book) {
        // 受影响行数>0，说明操作成功
        return bookMapper.addBook(book) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateBook(Book book) {
        return bookMapper.updateBook(book) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteBookById(Integer bookId) {
        return bookMapper.deleteBookById(bookId) > 0;
    }

    @Override
    public List<Book> selectAllBooks() {
        return bookMapper.selectAllBooks();
    }

    @Override
    public List<Book> selectBooksByCondition(Book book) {
        return bookMapper.selectBooksByCondition(book);
    }
}