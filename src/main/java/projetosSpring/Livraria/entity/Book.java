package projetosSpring.Livraria.entity;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "tb_books")
public class Book {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private UUID bookId;

    @Column(name = "titulo")
    private String titulo;
    
    @Column(name = "autor")
    private String autor;

    @Column(name = "ano")
    private Integer ano;

    @Column(name= "estoque")
    private Integer estoque;

    @Column(name = "dataDeCriacao")
    private Instant creationDate;

    @Column(name = "dataDeAtualizacao")
    private Instant updateDate;


    

    


    public Book(UUID bookId, String titulo, String autor, Integer ano, Integer estoque, Instant creationDate,
            Instant updateDate) {
        this.bookId = bookId;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.estoque = estoque;
        this.creationDate = creationDate;
        this.updateDate = updateDate;
    }


    public Book() {
    }


    public UUID getBookId() {
        return bookId;
    }

    public void setBookId(UUID bookId) {
        this.bookId = bookId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public Instant getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Instant creationDate) {
        this.creationDate = creationDate;
    }

    public Instant getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Instant updateDate) {
        this.updateDate = updateDate;
    }


    public void setAno(Integer ano) {
        this.ano = ano;
    }


    public Integer getEstoque() {
        return estoque;
    }


    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }

    

}
