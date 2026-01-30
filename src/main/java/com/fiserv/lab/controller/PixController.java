package com.fiserv.lab.controller;

import com.fiserv.lab.model.*;
import com.fiserv.lab.service.PixService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/pix")
@Tag(name = "PIX API", description = "API Mock para testes de PIX QR Code")
public class PixController {

    @Autowired
    private PixService pixService;

    @PostMapping("/qrcode")
    @Operation(summary = "Criar PIX QR Code", description = "Cria uma nova transação PIX e retorna o QR Code")
    public ResponseEntity<CriarPixResponse> criarPix(@Valid @RequestBody CriarPixRequest request) {
        CriarPixResponse response = pixService.criarPix(request);

        // Verifica se o código de resposta é sucesso
        if (response != null && "00".equals(response.getCodResp())) {
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @PostMapping("/confirmar")
    @Operation(summary = "Confirmar PIX", description = "Confirma o pagamento de um PIX")
    public ResponseEntity<CriarPixResponse> confirmarPix(@Valid @RequestBody ConfirmarPixRequest request) {
        CriarPixResponse response = pixService.confirmarPix(request);

        if ((response != null) && "00".equals(response.getCodResp())) {
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @DeleteMapping("/{txid}/cancelar")
    @Operation(summary = "Cancelar PIX", description = "Cancela uma transação PIX")
    public ResponseEntity<CriarPixResponse> cancelarPix(@PathVariable String txid) {
        CriarPixResponse response = pixService.cancelarPix(txid);

        if (response != null && "00".equals(response.getCodResp())) {
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @GetMapping("/comprovante/{txid}")
    @Operation(summary = "Obter Comprovante", description = "Retorna o comprovante de uma transação PIX")
    public ResponseEntity<ComprovanteResponse> obterComprovante(@PathVariable String txid) {
        ComprovanteResponse response = pixService.obterComprovante(txid);

        if (response != null && "00".equals(response.getCodResp())) {
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("/health")
    @Operation(summary = "Health Check", description = "Verifica se a API está funcionando")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok(" API PIX Mock está funcionando!");
    }
}