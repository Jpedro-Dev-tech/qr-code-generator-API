package br.com.joaopedro.gerador_qrcode_api.dto.response;

import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
public class QRCodeDto {
    private UUID id;
    private String url;
    private String image;
}
