package com.fiserv.lab.model;

import jakarta.validation.constraints.NotBlank;

public class ConfirmarPixRequest {

    @NotBlank(message = "TXID é obrigatório")
    private String txid;

    private String protocoloComprovante;

    private Boolean confirmacao;

    // CONSTRUTORES
    public ConfirmarPixRequest() {
    }

    public ConfirmarPixRequest(String txid, String protocoloComprovante, Boolean confirmacao) {
        this.txid = txid;
        this.protocoloComprovante = protocoloComprovante;
        this.confirmacao = confirmacao;
    }

    // GETTERS E SETTERS
    public String getTxid() {
        return txid;
    }

    public void setTxid(String txid) {
        this.txid = txid;
    }

    public String getProtocoloComprovante() {
        return protocoloComprovante;
    }

    public void setProtocoloComprovante(String protocoloComprovante) {
        this.protocoloComprovante = protocoloComprovante;
    }

    public Boolean getConfirmacao() {
        return confirmacao;
    }

    public void setConfirmacao(Boolean confirmacao) {
        this.confirmacao = confirmacao;
    }

    // BUILDER
    public static ConfirmarPixRequestBuilder builder() {
        return new ConfirmarPixRequestBuilder();
    }

    public static class ConfirmarPixRequestBuilder {
        private String txid;
        private String protocoloComprovante;
        private Boolean confirmacao;

        public ConfirmarPixRequestBuilder txid(String txid) {
            this.txid = txid;
            return this;
        }

        public ConfirmarPixRequestBuilder protocoloComprovante(String protocoloComprovante) {
            this.protocoloComprovante = protocoloComprovante;
            return this;
        }

        public ConfirmarPixRequestBuilder confirmacao(Boolean confirmacao) {
            this.confirmacao = confirmacao;
            return this;
        }

        public ConfirmarPixRequest build() {
            return new ConfirmarPixRequest(txid, protocoloComprovante, confirmacao);
        }
    }
}