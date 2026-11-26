package com.estoque;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProdutoController {
    private final ProdutoRepository repository;

    public ProdutoController(ProdutoRepository repository) {
        this.repository = repository;
    }

    // Lista os produtos ou pesquisa pelo nome.
    @GetMapping("/")
    public String listar(@RequestParam(name = "busca", defaultValue = "") String busca, Model model) {
        if (busca.isBlank()) {
            model.addAttribute("produtos", repository.findAll());
        } else {
            model.addAttribute("produtos", repository.findByNomeContainingIgnoreCase(busca.trim()));
        }
        model.addAttribute("busca", busca);
        return "index";
    }

    // Abre o formulário de cadastro.
    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("produto", new Produto());
        return "form";
    }

    // Busca o produto para preencher o formulário.
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model) {
        Produto produto = repository.findById(id).orElse(null);
        if (produto == null) {
            return "redirect:/";
        }
        model.addAttribute("produto", produto);
        return "form";
    }

    // O mesmo método serve para cadastrar e atualizar.
    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("produto") Produto produto, BindingResult resultado) {
        if (resultado.hasErrors()) {
            return "form";
        }
        if (produto.getId() != null && !repository.existsById(produto.getId())) {
            return "redirect:/";
        }
        repository.save(produto);
        return "redirect:/";
    }

    // Exclui o produto pelo ID.
    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}
