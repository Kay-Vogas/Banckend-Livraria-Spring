package com.biblioteca.backend.biblioteca.service;

import com.biblioteca.backend.biblioteca.entities.Livro;
import com.biblioteca.backend.biblioteca.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {
    @Autowired
    private LivroRepository livroRepository;

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public Livro salvar(Livro livro) {
        return livroRepository.save(livro);
    }

    public Livro atualizar(Long id, Livro livroAtualizado) {

        Optional<Livro> livroExistenteOpt = livroRepository.findById(id);

        if (livroExistenteOpt.isPresent()) {
            Livro livroExistente = livroExistenteOpt.get();
            livroExistente.setTitulo(livroAtualizado.getTitulo());
            livroExistente.setAutor(livroAtualizado.getAutor());
            livroExistente.setCategoria(livroAtualizado.getCategoria());
            livroExistente.setPreco(livroAtualizado.getPreco());
            livroExistente.setImagem(livroAtualizado.getImagem());

            return livroRepository.save(livroExistente);
        }
        return null;
    }

    public boolean deletar(Long id) {
        if (livroRepository.existsById(id)) {
            livroRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
