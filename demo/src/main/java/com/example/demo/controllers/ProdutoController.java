package com.example.demo.controllers;

import com.example.demo.models.ProdutoModel;
import com.example.demo.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public ResponseEntity<List<ProdutoModel>> findall(){
        List<ProdutoModel> request =  produtoService.findall();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public Optional<ProdutoModel> findById(@PathVariable Long id){
        return produtoService.findById(id);
    }

    @PostMapping
    ResponseEntity<ProdutoModel> cadastroProduto(@RequestBody ProdutoModel produtoModel){
        ProdutoModel request = produtoService.cadastroProduto(produtoModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri().path("/{id}").buildAndExpand(request.getId()).toUri();
        return ResponseEntity.created(uri).body(request);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProdutoModel> atualizaProduto(@PathVariable Long id, @RequestBody ProdutoModel produtoModel){
        ProdutoModel produto = produtoService.atualizarProduto(id, produtoModel);
        return  ResponseEntity.ok().body(produto);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?>  deletarProduto(@PathVariable Long id){
        produtoService.DeletarProduto(id);
        return ResponseEntity.noContent().build();
    }

}
