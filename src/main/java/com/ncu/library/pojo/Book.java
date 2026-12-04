package com.ncu.library.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

/*
 * 图书实体类，对应数据库book表
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    private Integer bookId;     // 图书号（主键）

    @NotBlank(message = "图书名不能为空")
    private String bookName;    // 图书名

    @NotBlank(message = "作者不能为空")
    private String author;      // 作者

    @NotNull(message = "价格不能为空")
    @DecimalMin(value = "0", message = "价格不能为负数")
    @JsonFormat(shape = JsonFormat.Shape.STRING) // 避免前端JS精度丢失
    private BigDecimal price;   // 价格

    @NotBlank(message = "出版社不能为空")
    private String publisher;   // 出版社

    // 日期格式化：接收前端参数+返回JSON格式化
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date publishTime;   // 出版时间
}