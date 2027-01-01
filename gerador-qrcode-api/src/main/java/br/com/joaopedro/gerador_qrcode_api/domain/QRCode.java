package br.com.joaopedro.gerador_qrcode_api.domain;

import jakarta.persistence.Entity;

import java.util.UUID;

@Entity
public class QRCode {
    private UUID id;
    private String URL;
    private  byte[] imagem;

    public QRCode() {
    }

    public QRCode(UUID id, String URL, byte[] imagem) {
        this.id = id;
        this.URL = URL;
        this.imagem = imagem;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getURL() {
        return URL;
    }

    public void setURL(String URL) {
        this.URL = URL;
    }

    public byte[] getImagem() {
        return imagem;
    }

    public void setImagem(byte[] imagem) {
        this.imagem = imagem;
    }
}
