package com.example.books;

public final class BookMapper {

    private BookMapper() {
    }

    public static BookResponse toResponse(Book b) {
        if (b == null) return null;
        return new BookResponse(b.getId(), b.getTitle(), b.getAuthor(), b.getYear(), b.getDescription());
    }

    public static Book toEntity(BookRequest req) {
        if (req == null) return null;
        Book b = new Book();
        b.setTitle(req.getTitle());
        b.setAuthor(req.getAuthor());
        b.setYear(req.getYear());
        b.setDescription(req.getDescription());
        return b;
    }

    public static void updateEntity(Book book, BookRequest req) {
        if (req.getTitle() != null) book.setTitle(req.getTitle());
        if (req.getAuthor() != null) book.setAuthor(req.getAuthor());
        book.setYear(req.getYear());
        book.setDescription(req.getDescription());
    }
}
