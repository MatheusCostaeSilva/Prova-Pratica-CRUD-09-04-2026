package com.example.demo.services;

import com.example.demo.models.ProdutoModel;
import com.example.demo.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;


    public List<ProdutoModel> findall(){
        return produtoRepository.findAll();
    }
    public Optional<ProdutoModel> findById(Long id){
        return produtoRepository.findById(id);
    }
    public ProdutoModel cadastroProduto(ProdutoModel produtoModel){
        return produtoRepository.save(produtoModel);
    }
    public ProdutoModel atualizarProduto (Long id ,ProdutoModel produtoModel){
        ProdutoModel newProduto = produtoRepository.getReferenceById(id);
        newProduto.setNome(produtoModel.getNome());
        newProduto.setPreco(produtoModel.getPreco());
        newProduto.setDescricao(produtoModel.getDescricao());
        newProduto.setStatus(produtoModel.getStatus());
        return produtoRepository.save(newProduto);
    }
    public void DeletarProduto(Long id){
        produtoRepository.deleteById(id);
    }


}
