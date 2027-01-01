package br.com.joaopedro.gerador_qrcode_api.repository.memory;
import br.com.joaopedro.gerador_qrcode_api.domain.QRCode;
import br.com.joaopedro.gerador_qrcode_api.repository.QRCodeRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Repository
public class InMemoryQRCodeRepository implements QRCodeRepository {
    private Map <UUID, QRCode> map = new HashMap<>();

    public QRCode save(QRCode qrcode) {
        map.put(qrcode.getId(), qrcode);
        return qrcode;
    }

    public Optional<QRCode> findById(UUID id) {
        return Optional.ofNullable(map.get(id));
    }

    public boolean deleteById(UUID id) {
        return map.remove(id) != null;
    }
}
