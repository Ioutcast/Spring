package com.example.books;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository repo;

    public BookServiceImpl(BookRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> findAll() {
        return repo.findAll().stream()
                .map(BookMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public BookResponse findById(Long id) {
        Book b = repo.findById(id).orElseThrow(() -> new NotFoundException("Book not found with id: " + id));
        return BookMapper.toResponse(b);
    }

    @Override
    public BookResponse create(BookRequest request) {
        Book book = BookMapper.toEntity(request);
        Book saved = repo.save(book);
        return BookMapper.toResponse(saved);
    }

    @Override
    public BookResponse update(Long id, BookRequest request) {
        Book existing = repo.findById(id).orElseThrow(() -> new NotFoundException("Book not found with id: " + id));
        BookMapper.updateEntity(existing, request);
        Book saved = repo.save(existing);
        return BookMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        Book existing = repo.findById(id).orElseThrow(() -> new NotFoundException("Book not found with id: " + id));
        repo.delete(existing);
    }
}
