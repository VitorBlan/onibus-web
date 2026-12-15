package com.desafio.onibus.controllers;

import com.desafio.onibus.dto.CartaoForm;
import com.desafio.onibus.entities.CartaoTransporte;
import com.desafio.onibus.services.CartaoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CartaoController {

    private final CartaoService service;

    public CartaoController(CartaoService service) {
        this.service = service;
    }

    // Abre a tela principal
    @GetMapping("/")
    public String index(Model model) {
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", new CartaoForm());
        }
        return carregarTela(model);
    }

    // Recebe o formulário de cadastro
    @PostMapping("/cartoes")
    public String criar(@Valid @ModelAttribute("form") CartaoForm form, BindingResult erros,
                        Model model, RedirectAttributes redirect) {
        if (erros.hasErrors()) {
            return carregarTela(model);
        }
        try {
            CartaoTransporte cartao = service.criar(form);
            redirect.addFlashAttribute("sucesso", "Cartão " + cartao.getNumero() + " criado para " + cartao.getPassageiro() + ".");
        } catch (IllegalArgumentException e) {
            erros.rejectValue("numero", "duplicado", e.getMessage());
            return carregarTela(model);
        }
        return "redirect:/";
    }

    @PostMapping("/cartoes/{id}/recarga")
    public String recarregar(@PathVariable Long id, @RequestParam double valor, RedirectAttributes redirect) {
        try {
            CartaoTransporte cartao = service.recarregar(id, valor);
            redirect.addFlashAttribute("sucesso", String.format("Recarga de R$ %.2f feita no cartão %d.", valor, cartao.getNumero()));
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/cartoes/{id}/passagem")
    public String pagarPassagem(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            CartaoTransporte cartao = service.pagarPassagem(id);
            redirect.addFlashAttribute("sucesso", String.format("Passagem paga com o cartão %d. Boa viagem!", cartao.getNumero()));
        } catch (IllegalArgumentException | IllegalStateException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/cartoes/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            service.excluir(id);
            redirect.addFlashAttribute("sucesso", "Cartão excluído.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/";
    }

    private String carregarTela(Model model) {
        model.addAttribute("cartoes", service.listar());
        model.addAttribute("tarifa", CartaoTransporte.TARIFA);
        return "index"; // procura o arquivo templates/index.html
    }
}
