package com.fiserv.lab.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CriarPixRequest {

    @NotNull(message = "Valor final é obrigatório")
    private String valorFinal;

    @NotBlank(message = "CNPJ PSP recebedor é obrigatório")
    private String cnpjPspRecebedor;

    private String contaPagadora;

    private String descricao;

    // CONSTRUTORES
    public CriarPixRequest() {
    }

    public CriarPixRequest(String valorFinal, String cnpjPspRecebedor,
                           String contaPagadora, String descricao) {
        this.valorFinal = valorFinal;
        this.cnpjPspRecebedor = cnpjPspRecebedor;
        this.contaPagadora = contaPagadora;
        this.descricao = descricao;
    }

    // GETTERS E SETTERS
    public String getValorFinal() {
        return valorFinal;
    }

    public void setValorFinal(String valorFinal) {
        this.valorFinal = valorFinal;
    }

    public String getCnpjPspRecebedor() {
        return cnpjPspRecebedor;
    }

    public void setCnpjPspRecebedor(String cnpjPspRecebedor) {
        this.cnpjPspRecebedor = cnpjPspRecebedor;
    }

    public String getContaPagadora() {
        return contaPagadora;
    }

    public void setContaPagadora(String contaPagadora) {
        this.contaPagadora = contaPagadora;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // BUILDER
    public static CriarPixRequestBuilder builder() {
        return new CriarPixRequestBuilder();
    }

    public static class CriarPixRequestBuilder {
        private String valorFinal;
        private String cnpjPspRecebedor;
        private String contaPagadora;
        private String descricao;

        public CriarPixRequestBuilder valorFinal(String valorFinal) {
            this.valorFinal = valorFinal;
            return this;
        }

        public CriarPixRequestBuilder cnpjPspRecebedor(String cnpjPspRecebedor) {
            this.cnpjPspRecebedor = cnpjPspRecebedor;
            return this;
        }

        public CriarPixRequestBuilder contaPagadora(String contaPagadora) {
            this.contaPagadora = contaPagadora;
            return this;
        }

        public CriarPixRequestBuilder descricao(String descricao) {
            this.descricao = descricao;
            return this;
        }

        public CriarPixRequest build() {
            return new CriarPixRequest(valorFinal, cnpjPspRecebedor, contaPagadora, descricao);
        }
    }
}