package br.com.joaopedro.gerador_qrcode_api.controller;

import br.com.joaopedro.gerador_qrcode_api.domain.QRCode;
import br.com.joaopedro.gerador_qrcode_api.service.QRCodeService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/qrcode")
@RestController
public class QRCodeController {
    private final QRCodeService qrCodeService;

    public QRCodeController(QRCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }
    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<QRCode> gerar(@RequestBody String url) {
        QRCode qrCode = qrCodeService.gerarQRCode(url);

        if (qrCode == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(qrCode);
    }
}
