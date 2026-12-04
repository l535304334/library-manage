package com.ncu.library.mapper;

import com.ncu.library.pojo.Book;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/*
 * 图书数据访问层接口
 */
@Mapper
public interface BookMapper {
    // 1. 添加图书
    int addBook(Book book);

    // 2. 根据图书号修改图书
    int updateBook(Book book);

    // 3. 根据图书号删除图书
    int deleteBookById(Integer bookId);

    // 4. 查询全部图书
    List<Book> selectAllBooks();

    // 5. 多条件动态查询图书
    List<Book> selectBooksByCondition(Book book);
}