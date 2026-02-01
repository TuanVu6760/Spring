package com.example.Bai2.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Book {
    private int id;
    private String title;
    private String author;
    // KHÔNG viết thêm constructor hay getter/setter thủ công ở đây nữa
}