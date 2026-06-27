package projetosSpring.Livraria.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import projetosSpring.Livraria.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, UUID> {

}
