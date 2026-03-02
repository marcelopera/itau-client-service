package br.com.truta.models;

import java.math.BigDecimal;

public record RequisicaoAdesaoCliente(
        String nome,
        String cpf,
        String email,
        BigDecimal valorMensal) {

}
