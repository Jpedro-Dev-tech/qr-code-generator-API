package br.com.joaopedro.gerador_qrcode_api.controller;

import br.com.joaopedro.gerador_qrcode_api.domain.QRCode;
import br.com.joaopedro.gerador_qrcode_api.dto.response.QRCodeDto;
import br.com.joaopedro.gerador_qrcode_api.service.QRCodeService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Base64;
@RequestMapping("/qrcode")
@RestController
public class QRCodeController {
    private final QRCodeService qrCodeService;

    public QRCodeController(QRCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    /**
     * Essa implementação gera QrCode em formato String-Text apenas para teste logo a baixo
     * implementei outro Post para gerar Qrcode em formato PNG.
     *@PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
     *     public ResponseEntity<QRCodeDto> gerar(@RequestBody String url) {
     *         QRCode qrCode = qrCodeService.gerarQRCode(url);
     *         if (qrCode == null) {
     *             return ResponseEntity.badRequest().build();
     *         }
     *         QRCodeDto qrCodeDto = new QRCodeDto();
     *         qrCodeDto.setId(qrCode.getId());
     *         qrCodeDto.setUrl(url);
     *         qrCodeDto.setImage(Base64.getEncoder().encodeToString(qrCode.getImagem()));
     *         return ResponseEntity.ok(qrCodeDto);
     *     }
     */
    @PostMapping(produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> gerar(@RequestBody String url) {
        QRCode qrCode = qrCodeService.gerarQRCode(url);

        if (qrCode == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(qrCode.getImagem());
    }
}
