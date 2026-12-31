package br.com.joaopedro.gerador_qrcode_api.service;

import br.com.joaopedro.gerador_qrcode_api.repository.QRCodeRepository;

public class QRCodeService {
    private QRCodeRepository qrCodeRepository;

    public QRCodeService(QRCodeRepository qrCodeRepository) {
        this.qrCodeRepository = qrCodeRepository;
    }
}
