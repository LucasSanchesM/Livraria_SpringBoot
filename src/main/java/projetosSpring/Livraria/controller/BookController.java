package projetosSpring.Livraria.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import projetosSpring.Livraria.dtos.CreateBookDto;
import projetosSpring.Livraria.entity.Book;
import projetosSpring.Livraria.services.BookService;



@RestController
@RequestMapping("/v1/book")
public class BookController {
    private BookService bookService;

    

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }



    @PostMapping
    public ResponseEntity registrarLivro(@RequestBody CreateBookDto createBookDto) {
        var bookcreated = bookService.registrarLivro(createBookDto);
        return ResponseEntity.created(URI.create("v1/book/" + bookcreated.toString())).build();
    }
    
    @GetMapping("/{bookId}")
    public ResponseEntity<Book> etMethodName(@PathVariable("bookId") String bookId) {
        var book = bookService.getBookById(bookId);
        return ResponseEntity.ok(book);
    }
    
}
