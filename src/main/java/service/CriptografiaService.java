package service;

import javax.crypto.Cipher;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;

public class CriptografiaService {

    public String criptografar(String mensagem,
                               PublicKey chavePublica) throws Exception {

        Cipher cipher = Cipher.getInstance("RSA");

        cipher.init(Cipher.ENCRYPT_MODE, chavePublica);

        byte[] mensagemCriptografada =
                cipher.doFinal(mensagem.getBytes());

        return Base64.getEncoder()
                .encodeToString(mensagemCriptografada);
    }

    public String descriptografar(String mensagemCriptografada,
                                  PrivateKey chavePrivada) throws Exception {

        Cipher cipher = Cipher.getInstance("RSA");

        cipher.init(Cipher.DECRYPT_MODE, chavePrivada);

        byte[] mensagemDescriptografada =
                cipher.doFinal(
                        Base64.getDecoder()
                                .decode(mensagemCriptografada)
                );

        return new String(mensagemDescriptografada);
    }
}