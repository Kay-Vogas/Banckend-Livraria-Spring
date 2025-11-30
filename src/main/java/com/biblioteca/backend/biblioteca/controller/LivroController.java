package com.biblioteca.backend.biblioteca.controller;

import com.biblioteca.backend.biblioteca.entities.Livro;
import com.biblioteca.backend.biblioteca.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @GetMapping("/")
    public String home() {
        return "ok";
    }

    @GetMapping("/livros")
    public ResponseEntity<List<Livro>> listarLivros() {
        try {
            List<Livro> livros = livroService.listarTodos();
            return new ResponseEntity<>(livros, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/livros")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<String> criarLivro(@RequestBody Livro livro) {
        try {
            livroService.salvar(livro);
            return new ResponseEntity<>("ok", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/livros/{id}")
    public ResponseEntity<String> atualizarLivro(@PathVariable Long id, @RequestBody Livro livro) {
        try {
            Livro atualizado = livroService.atualizar(id, livro);
            if (atualizado != null) {
                return new ResponseEntity<>("ok", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Livro não encontrado", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/livros/{id}")
    public ResponseEntity<String> deletarLivro(@PathVariable Long id) {
        try {
            boolean deletado = livroService.deletar(id);
            if (deletado) {
                return new ResponseEntity<>("ok", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Livro não encontrado", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
