package br.com.joaopedro.gerador_qrcode_api.repository;

import br.com.joaopedro.gerador_qrcode_api.domain.QRCode;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface QRCodeRepository  {
        public Optional<QRCode> findById(UUID id);
        public boolean deleteById(UUID id);
        public QRCode save(QRCode qrCode);
    }
