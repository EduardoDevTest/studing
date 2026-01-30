package com.fiserv.lab.service;

import com.fiserv.lab.model.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PixService {

    // Simula banco de dados em memória (Map = chave-valor)
    private final Map<String, PixTransaction> transactions = new ConcurrentHashMap<>();

    /**
     * Cria um novo PIX
     */
    public CriarPixResponse criarPix(CriarPixRequest request) {
        String txid = gerarTxid();

        // Valida CNPJ
        if (request.getCnpjPspRecebedor() == null || request.getCnpjPspRecebedor().isEmpty()) {
            return criarRespostaErro("12", "Invalid transaction", "INVALIDA");
        }

        // Cria a ENTIDADE e salva
        PixTransaction transaction = PixTransaction.builder()
                .txid(txid)
                .valor(request.getValorFinal())
                .cnpjPspRecebedor(request.getCnpjPspRecebedor())
                .contaPagadora(request.getContaPagadora() != null ? request.getContaPagadora() : "CONTA_DEFAULT")
                .status("ATIVA")
                .dataCriacao(LocalDateTime.now())
                .build();

        transactions.put(txid, transaction);

        String qrCode = gerarQRCode(txid);

        // Retorna o DTO Response
        return CriarPixResponse.builder()
                .codResp("00")
                .msgResp("Transaction OK")
                .codRespHost("ativa")
                .origemResp(2)
                .msgDisplay("TRN_OK")
                .statusOriginalPsp("ATIVA")
                .cnpjPspRecebedor(request.getCnpjPspRecebedor())
                .infoPix(CriarPixResponse.InfoPix.builder()
                        .txid(txid)
                        .valorFinal(request.getValorFinal())
                        .qrCode(qrCode)
                        .uriAproximacao("pix://fiserv.com?qr=" + qrCode)
                        .aidPrimario("A00000047643276C1FDE7A39B9C05716")
                        .aidSecundario("B00000047643276C1FDE7A39B9C05717")
                        .build())
                .build();
    }

    /**
     * Confirma um PIX existente
     */
    public CriarPixResponse confirmarPix(ConfirmarPixRequest request) {
        PixTransaction transaction = transactions.get(request.getTxid());

        if (transaction == null) {
            return criarRespostaErro("14", "Transaction not found", "INVALIDA");
        }

        if ("CANCELADA".equals(transaction.getStatus())) {
            return criarRespostaErro("12", "Transaction already cancelled", "CANCELADA");
        }

        if ("CONCLUIDA".equals(transaction.getStatus())) {
            return criarRespostaErro("12", "Transaction already completed", "CONCLUIDA");
        }

        // Simula saldo insuficiente
        if ("CONTA_SEM_SALDO_TESTE".equals(transaction.getContaPagadora())) {
            transaction.setStatus("NEGADA");
            return criarRespostaErro("51", "Insufficient funds", "NEGADA");
        }

        // Confirma a transação
        transaction.setStatus("CONCLUIDA");
        transaction.setDataConfirmacao(LocalDateTime.now());

        return CriarPixResponse.builder()
                .codResp("00")
                .msgResp("Transaction OK")
                .statusOriginalPsp("CONCLUIDA")
                .origemResp(2)
                .infoPix(CriarPixResponse.InfoPix.builder()
                        .txid(transaction.getTxid())
                        .valorFinal(transaction.getValor())
                        .build())
                .build();
    }

    /**
     * Cancela um PIX
     */
    public CriarPixResponse cancelarPix(String txid) {
        PixTransaction transaction = transactions.get(txid);

        if (transaction == null) {
            return criarRespostaErro("14", "Transaction not found", "INVALIDA");
        }

        if ("CONCLUIDA".equals(transaction.getStatus())) {
            return criarRespostaErro("12", "Cannot cancel completed transaction", "CONCLUIDA");
        }

        if ("CANCELADA".equals(transaction.getStatus())) {
            return criarRespostaErro("12", "Transaction already cancelled", "CANCELADA");
        }

        transaction.setStatus("CANCELADA");
        transaction.setDataCancelamento(LocalDateTime.now());

        return CriarPixResponse.builder()
                .codResp("00")
                .msgResp("Transaction cancelled")
                .statusOriginalPsp("CANCELADA")
                .origemResp(2)
                .build();
    }

    /**
     * Obtém o comprovante de um PIX
     */
    public ComprovanteResponse obterComprovante(String txid) {
        PixTransaction transaction = transactions.get(txid);

        if (transaction == null) {
            return ComprovanteResponse.builder()
                    .codResp("14")
                    .msgResp("Transaction not found")
                    .build();
        }

        return ComprovanteResponse.builder()
                .codResp("00")
                .msgResp("Transaction OK")
                .txid(transaction.getTxid())
                .status(transaction.getStatus())
                .valor(transaction.getValor())
                .dataCriacao(transaction.getDataCriacao())
                .cnpjPspRecebedor(transaction.getCnpjPspRecebedor())
                .origemResp(2)
                .comprovante(ComprovanteResponse.Comprovante.builder()
                        .protocolo("COMP-" + txid.substring(0, 8))
                        .qrCode(gerarQRCode(txid))
                        .aidPrimario("A00000047643276C1FDE7A39B9C05716")
                        .aidSecundario("B00000047643276C1FDE7A39B9C05717")
                        .build())
                .build();
    }

    // ========== MÉTODOS AUXILIARES ==========

    private String gerarTxid() {
        return "SE" + UUID.randomUUID().toString().replace("-", "").substring(0, 30).toUpperCase();
    }

    private String gerarQRCode(String txid) {
        return "00020101021226500014br.gov.bcb.pix2528pix.fiserv.com/qr/" + txid.substring(0, 10) + "5802BR63040755";
    }

    private CriarPixResponse criarRespostaErro(String codigo, String mensagem, String status) {
        return CriarPixResponse.builder()
                .codResp(codigo)
                .msgResp(mensagem)
                .statusOriginalPsp(status)
                .origemResp(2)
                .build();
    }
}