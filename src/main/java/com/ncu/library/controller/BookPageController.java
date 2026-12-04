package com.ncu.library.controller;

import com.ncu.library.pojo.Book;
import com.ncu.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.List;

/**
 * 图书页面Controller，返回表格形式的网页
 */
@Controller
@RequestMapping("/page") // 修正：从/book改为/page，避免路径冲突
public class BookPageController {
    @Autowired
    private BookService bookService;

    /**
     * 访问地址：http://localhost:8080/page/table
     * 直接返回带表格的网页
     */
    @GetMapping("/table")
    @ResponseBody
    public String getBookTable() {
        // 1. 查询全部图书数据
        List<Book> bookList = bookService.selectAllBooks();
        // 2. 拼接带美化样式的HTML表格
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>");
        html.append("<html lang=\"zh-CN\">");
        html.append("<head>");
        html.append("<meta charset=\"UTF-8\">");
        html.append("<title>图书管理系统-图书列表</title>");
        // 表格美化样式，适配实验报告截图
        html.append("<style>");
        html.append("* {margin: 0;padding: 0;box-sizing: border-box;font-family: 微软雅黑, sans-serif;}");
        html.append("body {padding: 30px;background-color: #f5f5f5;}");
        html.append("h1 {text-align: center;color: #333;margin-bottom: 20px;}");
        html.append("table {width: 100%;border-collapse: collapse;background: white;box-shadow: 0 2px 10px rgba(0,0,0,0.1);border-radius: 8px;overflow: hidden;}");
        html.append("thead {background-color: #2c3e50;color: white;}");
        html.append("th, td {padding: 15px;text-align: center;}");
        html.append("tbody tr {border-bottom: 1px solid #eee;}");
        html.append("tbody tr:hover {background-color: #f8f9fa;}");
        html.append("tbody tr:last-child {border-bottom: none;}");
        html.append("</style>");
        html.append("</head>");
        html.append("<body>");
        html.append("<h1>图书信息列表</h1>");
        html.append("<table>");
        // 表头
        html.append("<thead>");
        html.append("<tr>");
        html.append("<th>图书号</th>");
        html.append("<th>图书名</th>");
        html.append("<th>作者</th>");
        html.append("<th>价格(元)</th>");
        html.append("<th>出版社</th>");
        html.append("<th>出版时间</th>");
        html.append("</tr>");
        html.append("</thead>");
        // 表格内容
        html.append("<tbody>");
        for (Book book : bookList) {
            html.append("<tr>");
            html.append("<td>").append(book.getBookId()).append("</td>");
            html.append("<td>").append(book.getBookName()).append("</td>");
            html.append("<td>").append(book.getAuthor()).append("</td>");
            html.append("<td>").append(book.getPrice()).append("</td>");
            html.append("<td>").append(book.getPublisher()).append("</td>");
            html.append("<td>").append(book.getPublishTime()).append("</td>");
            html.append("</tr>");
        }
        html.append("</tbody>");
        html.append("</table>");
        html.append("</body>");
        html.append("</html>");
        return html.toString();
    }
}