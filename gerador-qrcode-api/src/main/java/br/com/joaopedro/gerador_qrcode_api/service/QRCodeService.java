package br.com.joaopedro.gerador_qrcode_api.service;

import br.com.joaopedro.gerador_qrcode_api.domain.QRCode;
import br.com.joaopedro.gerador_qrcode_api.repository.QRCodeRepository;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.UUID;

@Service
public class QRCodeService {
    private final QRCodeRepository qrCodeRepository;

    public QRCodeService(QRCodeRepository qrCodeRepository) {
        this.qrCodeRepository = qrCodeRepository;
    }

    public QRCode gerarQRCode(String url) {
        if (url == null || url.isBlank()) {
            System.out.println("Erro ao gerar QR code: conteúdo inválido!");
            return null;
        }

        try {
            QRCodeWriter writer = new QRCodeWriter();
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            BitMatrix matrix = writer.encode(url, BarcodeFormat.QR_CODE, 300, 300);
            MatrixToImageWriter.writeToStream(matrix, "PNG", stream);

            QRCode qrCode = new QRCode();
            qrCode.setId(UUID.randomUUID());
            qrCode.setURL(url);
            qrCode.setImagem(stream.toByteArray());
            qrCodeRepository.save(qrCode);

            System.out.println("QR code gerado com sucesso!");
            return qrCodeRepository.save(qrCode);
        } catch (WriterException | IOException e) {
            System.out.println("Erro ao gerar QR code: " + e.getMessage());
            return null;
        }
    }
}
