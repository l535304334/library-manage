package com.ncu.library.controller;

import com.ncu.library.common.Result;
import com.ncu.library.pojo.Book;
import com.ncu.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * 图书控制层，对外提供RESTful接口
 */
@RestController
@RequestMapping("/book")
@Validated // 新增：开启参数校验
public class BookController {
    // 注入Service
    @Autowired
    private BookService bookService;

    /*
     * 1. 添加图书接口
     * 请求方式：POST
     * 地址：http://localhost:8080/book/add
     */
    @PostMapping("/add")
    public Result addBook(@RequestBody @Valid Book book) { // 新增@Valid开启校验
        boolean isSuccess = bookService.addBook(book);
        if (isSuccess) {
            return Result.success(book.getBookId()); // 返回新增的图书ID
        }
        return Result.error("添加图书失败");
    }

    /*
     * 2. 修改图书接口
     * 请求方式：PUT
     * 地址：http://localhost:8080/book/update
     */
    @PutMapping("/update")
    public Result updateBook(@RequestBody @Valid Book book) {
        if (book.getBookId() == null) {
            return Result.error("图书号不能为空");
        }
        boolean isSuccess = bookService.updateBook(book);
        if (isSuccess) {
            return Result.success();
        }
        return Result.error("修改图书失败");
    }

    /*
     * 3. 删除图书接口
     * 请求方式：DELETE
     * 地址：http://localhost:8080/book/delete/{图书号}
     */
    @DeleteMapping("/delete/{bookId}")
    public Result deleteBook(@PathVariable Integer bookId) {
        if (bookId == null || bookId <= 0) {
            return Result.error("图书号不合法");
        }
        boolean isSuccess = bookService.deleteBookById(bookId);
        if (isSuccess) {
            return Result.success();
        }
        return Result.error("删除图书失败");
    }

    /*
     * 4. 查询全部图书接口
     * 请求方式：GET
     * 地址：http://localhost:8080/book/list
     */
    @GetMapping("/list")
    public Result getAllBooks() {
        List<Book> bookList = bookService.selectAllBooks();
        return Result.success(bookList);
    }

    /*
     * 5. 多条件动态查询接口
     * 请求方式：GET
     * 地址：http://localhost:8080/book/condition?参数名=参数值
     */
    @GetMapping("/condition")
    public Result getBooksByCondition(Book book) {
        List<Book> bookList = bookService.selectBooksByCondition(book);
        return Result.success(bookList);
    }
}