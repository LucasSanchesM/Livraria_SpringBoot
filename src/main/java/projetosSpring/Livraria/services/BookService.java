package projetosSpring.Livraria.services;

import java.time.Instant;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import projetosSpring.Livraria.dtos.CreateBookDto;
import projetosSpring.Livraria.entity.Book;
import projetosSpring.Livraria.repository.BookRepository;
@Service
public class BookService {
    private BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public UUID registrarLivro(CreateBookDto createBookDto){

        var livro = new Book(
                    null,
                    createBookDto.titulo(),
                    createBookDto.autor(),
                    createBookDto.ano(),
                    createBookDto.estoque(),
                    Instant.now(),
                    null
        );
        var bookSaved = bookRepository.save(livro);
        return bookSaved.getBookId();
                
    }
    
    public Book getBookById(String bookId){
        UUID id = UUID.fromString(bookId);
        var book = bookRepository.findById(id)
                    .orElseThrow(()-> (new ResponseStatusException(HttpStatus.NOT_FOUND)));
        
        return book;
    }
}
