package com.fiserv.lab.model;

import java.time.LocalDateTime;

public class ComprovanteResponse {

    private String codResp;
    private String msgResp;
    private String txid;
    private String status;
    private String valor;
    private LocalDateTime dataCriacao;
    private String cnpjPspRecebedor;
    private Comprovante comprovante;
    private Integer origemResp;

    // CONSTRUTORES
    public ComprovanteResponse() {
    }

    public ComprovanteResponse(String codResp, String msgResp, String txid, String status,
                               String valor, LocalDateTime dataCriacao, String cnpjPspRecebedor,
                               Comprovante comprovante, Integer origemResp) {
        this.codResp = codResp;
        this.msgResp = msgResp;
        this.txid = txid;
        this.status = status;
        this.valor = valor;
        this.dataCriacao = dataCriacao;
        this.cnpjPspRecebedor = cnpjPspRecebedor;
        this.comprovante = comprovante;
        this.origemResp = origemResp;
    }

    // GETTERS E SETTERS
    public String getCodResp() {
        return codResp;
    }

    public void setCodResp(String codResp) {
        this.codResp = codResp;
    }

    public String getMsgResp() {
        return msgResp;
    }

    public void setMsgResp(String msgResp) {
        this.msgResp = msgResp;
    }

    public String getTxid() {
        return txid;
    }

    public void setTxid(String txid) {
        this.txid = txid;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getCnpjPspRecebedor() {
        return cnpjPspRecebedor;
    }

    public void setCnpjPspRecebedor(String cnpjPspRecebedor) {
        this.cnpjPspRecebedor = cnpjPspRecebedor;
    }

    public Comprovante getComprovante() {
        return comprovante;
    }

    public void setComprovante(Comprovante comprovante) {
        this.comprovante = comprovante;
    }

    public Integer getOrigemResp() {
        return origemResp;
    }

    public void setOrigemResp(Integer origemResp) {
        this.origemResp = origemResp;
    }

    // BUILDER
    public static ComprovanteResponseBuilder builder() {
        return new ComprovanteResponseBuilder();
    }

    public static class ComprovanteResponseBuilder {
        private String codResp;
        private String msgResp;
        private String txid;
        private String status;
        private String valor;
        private LocalDateTime dataCriacao;
        private String cnpjPspRecebedor;
        private Comprovante comprovante;
        private Integer origemResp;

        public ComprovanteResponseBuilder codResp(String codResp) {
            this.codResp = codResp;
            return this;
        }

        public ComprovanteResponseBuilder msgResp(String msgResp) {
            this.msgResp = msgResp;
            return this;
        }

        public ComprovanteResponseBuilder txid(String txid) {
            this.txid = txid;
            return this;
        }

        public ComprovanteResponseBuilder status(String status) {
            this.status = status;
            return this;
        }

        public ComprovanteResponseBuilder valor(String valor) {
            this.valor = valor;
            return this;
        }

        public ComprovanteResponseBuilder dataCriacao(LocalDateTime dataCriacao) {
            this.dataCriacao = dataCriacao;
            return this;
        }

        public ComprovanteResponseBuilder cnpjPspRecebedor(String cnpjPspRecebedor) {
            this.cnpjPspRecebedor = cnpjPspRecebedor;
            return this;
        }

        public ComprovanteResponseBuilder comprovante(Comprovante comprovante) {
            this.comprovante = comprovante;
            return this;
        }

        public ComprovanteResponseBuilder origemResp(Integer origemResp) {
            this.origemResp = origemResp;
            return this;
        }

        public ComprovanteResponse build() {
            return new ComprovanteResponse(codResp, msgResp, txid, status, valor,
                    dataCriacao, cnpjPspRecebedor, comprovante, origemResp);
        }
    }

    // CLASSE INTERNA
    public static class Comprovante {
        private String protocolo;
        private String qrCode;
        private String aidPrimario;
        private String aidSecundario;

        public Comprovante() {
        }

        public Comprovante(String protocolo, String qrCode, String aidPrimario, String aidSecundario) {
            this.protocolo = protocolo;
            this.qrCode = qrCode;
            this.aidPrimario = aidPrimario;
            this.aidSecundario = aidSecundario;
        }

        public String getProtocolo() {
            return protocolo;
        }

        public void setProtocolo(String protocolo) {
            this.protocolo = protocolo;
        }

        public String getQrCode() {
            return qrCode;
        }

        public void setQrCode(String qrCode) {
            this.qrCode = qrCode;
        }

        public String getAidPrimario() {
            return aidPrimario;
        }

        public void setAidPrimario(String aidPrimario) {
            this.aidPrimario = aidPrimario;
        }

        public String getAidSecundario() {
            return aidSecundario;
        }

        public void setAidSecundario(String aidSecundario) {
            this.aidSecundario = aidSecundario;
        }

        public static ComprovanteBuilder builder() {
            return new ComprovanteBuilder();
        }

        public static class ComprovanteBuilder {
            private String protocolo;
            private String qrCode;
            private String aidPrimario;
            private String aidSecundario;

            public ComprovanteBuilder protocolo(String protocolo) {
                this.protocolo = protocolo;
                return this;
            }

            public ComprovanteBuilder qrCode(String qrCode) {
                this.qrCode = qrCode;
                return this;
            }

            public ComprovanteBuilder aidPrimario(String aidPrimario) {
                this.aidPrimario = aidPrimario;
                return this;
            }

            public ComprovanteBuilder aidSecundario(String aidSecundario) {
                this.aidSecundario = aidSecundario;
                return this;
            }

            public Comprovante build() {
                return new Comprovante(protocolo, qrCode, aidPrimario, aidSecundario);
            }
        }
    }
}