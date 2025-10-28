package com.example.books;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class BookRequest {

    @NotBlank(message = "title must not be blank")
    @Size(max = 255)
    private String title;

    @NotBlank(message = "author must not be blank")
    @Size(max = 255)
    private String author;

    private Integer year;

    @Size(max = 2000)
    private String description;

    public BookRequest() {
    }

    public BookRequest(String title, String author, Integer year, String description) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.description = description;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
