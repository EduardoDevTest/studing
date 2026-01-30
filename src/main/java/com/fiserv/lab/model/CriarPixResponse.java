package com.fiserv.lab.model;

public class CriarPixResponse {

    private String codResp;
    private String msgResp;
    private String codRespHost;
    private Integer origemResp;
    private String msgDisplay;
    private String statusOriginalPsp;
    private String cnpjPspRecebedor;
    private InfoPix infoPix;

    // CONSTRUTORES
    public CriarPixResponse() {
    }

    public CriarPixResponse(String codResp, String msgResp, String codRespHost,
                            Integer origemResp, String msgDisplay, String statusOriginalPsp,
                            String cnpjPspRecebedor, InfoPix infoPix) {
        this.codResp = codResp;
        this.msgResp = msgResp;
        this.codRespHost = codRespHost;
        this.origemResp = origemResp;
        this.msgDisplay = msgDisplay;
        this.statusOriginalPsp = statusOriginalPsp;
        this.cnpjPspRecebedor = cnpjPspRecebedor;
        this.infoPix = infoPix;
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

    public String getCodRespHost() {
        return codRespHost;
    }

    public void setCodRespHost(String codRespHost) {
        this.codRespHost = codRespHost;
    }

    public Integer getOrigemResp() {
        return origemResp;
    }

    public void setOrigemResp(Integer origemResp) {
        this.origemResp = origemResp;
    }

    public String getMsgDisplay() {
        return msgDisplay;
    }

    public void setMsgDisplay(String msgDisplay) {
        this.msgDisplay = msgDisplay;
    }

    public String getStatusOriginalPsp() {
        return statusOriginalPsp;
    }

    public void setStatusOriginalPsp(String statusOriginalPsp) {
        this.statusOriginalPsp = statusOriginalPsp;
    }

    public String getCnpjPspRecebedor() {
        return cnpjPspRecebedor;
    }

    public void setCnpjPspRecebedor(String cnpjPspRecebedor) {
        this.cnpjPspRecebedor = cnpjPspRecebedor;
    }

    public InfoPix getInfoPix() {
        return infoPix;
    }

    public void setInfoPix(InfoPix infoPix) {
        this.infoPix = infoPix;
    }

    // BUILDER MANUAL
    public static CriarPixResponseBuilder builder() {
        return new CriarPixResponseBuilder();
    }

    public static class CriarPixResponseBuilder {
        private String codResp;
        private String msgResp;
        private String codRespHost;
        private Integer origemResp;
        private String msgDisplay;
        private String statusOriginalPsp;
        private String cnpjPspRecebedor;
        private InfoPix infoPix;

        public CriarPixResponseBuilder codResp(String codResp) {
            this.codResp = codResp;
            return this;
        }

        public CriarPixResponseBuilder msgResp(String msgResp) {
            this.msgResp = msgResp;
            return this;
        }

        public CriarPixResponseBuilder codRespHost(String codRespHost) {
            this.codRespHost = codRespHost;
            return this;
        }

        public CriarPixResponseBuilder origemResp(Integer origemResp) {
            this.origemResp = origemResp;
            return this;
        }

        public CriarPixResponseBuilder msgDisplay(String msgDisplay) {
            this.msgDisplay = msgDisplay;
            return this;
        }

        public CriarPixResponseBuilder statusOriginalPsp(String statusOriginalPsp) {
            this.statusOriginalPsp = statusOriginalPsp;
            return this;
        }

        public CriarPixResponseBuilder cnpjPspRecebedor(String cnpjPspRecebedor) {
            this.cnpjPspRecebedor = cnpjPspRecebedor;
            return this;
        }

        public CriarPixResponseBuilder infoPix(InfoPix infoPix) {
            this.infoPix = infoPix;
            return this;
        }

        public CriarPixResponse build() {
            return new CriarPixResponse(codResp, msgResp, codRespHost, origemResp,
                    msgDisplay, statusOriginalPsp, cnpjPspRecebedor, infoPix);
        }
    }

    // CLASSE INTERNA InfoPix
    public static class InfoPix {
        private String txid;
        private String valorFinal;
        private String qrCode;
        private String uriAproximacao;
        private String aidPrimario;
        private String aidSecundario;

        public InfoPix() {
        }

        public InfoPix(String txid, String valorFinal, String qrCode,
                       String uriAproximacao, String aidPrimario, String aidSecundario) {
            this.txid = txid;
            this.valorFinal = valorFinal;
            this.qrCode = qrCode;
            this.uriAproximacao = uriAproximacao;
            this.aidPrimario = aidPrimario;
            this.aidSecundario = aidSecundario;
        }

        public String getTxid() {
            return txid;
        }

        public void setTxid(String txid) {
            this.txid = txid;
        }

        public String getValorFinal() {
            return valorFinal;
        }

        public void setValorFinal(String valorFinal) {
            this.valorFinal = valorFinal;
        }

        public String getQrCode() {
            return qrCode;
        }

        public void setQrCode(String qrCode) {
            this.qrCode = qrCode;
        }

        public String getUriAproximacao() {
            return uriAproximacao;
        }

        public void setUriAproximacao(String uriAproximacao) {
            this.uriAproximacao = uriAproximacao;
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

        public static InfoPixBuilder builder() {
            return new InfoPixBuilder();
        }

        public static class InfoPixBuilder {
            private String txid;
            private String valorFinal;
            private String qrCode;
            private String uriAproximacao;
            private String aidPrimario;
            private String aidSecundario;

            public InfoPixBuilder txid(String txid) {
                this.txid = txid;
                return this;
            }

            public InfoPixBuilder valorFinal(String valorFinal) {
                this.valorFinal = valorFinal;
                return this;
            }

            public InfoPixBuilder qrCode(String qrCode) {
                this.qrCode = qrCode;
                return this;
            }

            public InfoPixBuilder uriAproximacao(String uriAproximacao) {
                this.uriAproximacao = uriAproximacao;
                return this;
            }

            public InfoPixBuilder aidPrimario(String aidPrimario) {
                this.aidPrimario = aidPrimario;
                return this;
            }

            public InfoPixBuilder aidSecundario(String aidSecundario) {
                this.aidSecundario = aidSecundario;
                return this;
            }

            public InfoPix build() {
                return new InfoPix(txid, valorFinal, qrCode, uriAproximacao, aidPrimario, aidSecundario);
            }
        }
    }
}