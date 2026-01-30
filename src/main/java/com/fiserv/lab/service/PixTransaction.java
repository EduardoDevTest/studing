package com.fiserv.lab.service;

import java.time.LocalDateTime;

public class PixTransaction {

    private String txid;
    private String valor;
    private String cnpjPspRecebedor;
    private String contaPagadora;
    private String status;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataConfirmacao;
    private LocalDateTime dataCancelamento;

    // CONSTRUTORES
    public PixTransaction() {
    }

    public PixTransaction(String txid, String valor, String cnpjPspRecebedor,
                          String contaPagadora, String status, LocalDateTime dataCriacao,
                          LocalDateTime dataConfirmacao, LocalDateTime dataCancelamento) {
        this.txid = txid;
        this.valor = valor;
        this.cnpjPspRecebedor = cnpjPspRecebedor;
        this.contaPagadora = contaPagadora;
        this.status = status;
        this.dataCriacao = dataCriacao;
        this.dataConfirmacao = dataConfirmacao;
        this.dataCancelamento = dataCancelamento;
    }

    // GETTERS E SETTERS
    public String getTxid() {
        return txid;
    }

    public void setTxid(String txid) {
        this.txid = txid;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public LocalDateTime getDataConfirmacao() {
        return dataConfirmacao;
    }

    public void setDataConfirmacao(LocalDateTime dataConfirmacao) {
        this.dataConfirmacao = dataConfirmacao;
    }

    public LocalDateTime getDataCancelamento() {
        return dataCancelamento;
    }

    public void setDataCancelamento(LocalDateTime dataCancelamento) {
        this.dataCancelamento = dataCancelamento;
    }

    // BUILDER
    public static PixTransactionBuilder builder() {
        return new PixTransactionBuilder();
    }

    public static class PixTransactionBuilder {
        private String txid;
        private String valor;
        private String cnpjPspRecebedor;
        private String contaPagadora;
        private String status;
        private LocalDateTime dataCriacao;
        private LocalDateTime dataConfirmacao;
        private LocalDateTime dataCancelamento;

        public PixTransactionBuilder txid(String txid) {
            this.txid = txid;
            return this;
        }

        public PixTransactionBuilder valor(String valor) {
            this.valor = valor;
            return this;
        }

        public PixTransactionBuilder cnpjPspRecebedor(String cnpjPspRecebedor) {
            this.cnpjPspRecebedor = cnpjPspRecebedor;
            return this;
        }

        public PixTransactionBuilder contaPagadora(String contaPagadora) {
            this.contaPagadora = contaPagadora;
            return this;
        }

        public PixTransactionBuilder status(String status) {
            this.status = status;
            return this;
        }

        public PixTransactionBuilder dataCriacao(LocalDateTime dataCriacao) {
            this.dataCriacao = dataCriacao;
            return this;
        }

        public PixTransactionBuilder dataConfirmacao(LocalDateTime dataConfirmacao) {
            this.dataConfirmacao = dataConfirmacao;
            return this;
        }

        public PixTransactionBuilder dataCancelamento(LocalDateTime dataCancelamento) {
            this.dataCancelamento = dataCancelamento;
            return this;
        }

        public PixTransaction build() {
            return new PixTransaction(txid, valor, cnpjPspRecebedor, contaPagadora, status,
                    dataCriacao, dataConfirmacao, dataCancelamento);
        }
    }
}