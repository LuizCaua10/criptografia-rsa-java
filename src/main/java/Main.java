import service.CriptografiaService;
import util.RSAKeyGenerator;

import java.security.KeyPair;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try {

            Scanner scanner = new Scanner(System.in);

            System.out.println("=================================");
            System.out.println("   CRIPTOGRAFIA ASSIMÉTRICA RSA");
            System.out.println("=================================");

            // Entrada do usuário
            System.out.print("\nDigite a mensagem: ");
            String mensagem = scanner.nextLine();

            // Gerar chaves
            KeyPair keyPair =
                    RSAKeyGenerator.gerarParDeChaves();

            // Instanciar serviço
            CriptografiaService service =
                    new CriptografiaService();

            // Criptografar
            String mensagemCriptografada =
                    service.criptografar(
                            mensagem,
                            keyPair.getPublic()
                    );

            // Descriptografar
            String mensagemDescriptografada =
                    service.descriptografar(
                            mensagemCriptografada,
                            keyPair.getPrivate()
                    );

            // Exibir resultados
            System.out.println("\n========== RESULTADO ==========");

            System.out.println("\nMensagem original:");
            System.out.println(mensagem);

            System.out.println("\nMensagem criptografada:");
            System.out.println(mensagemCriptografada);

            System.out.println("\nMensagem descriptografada:");
            System.out.println(mensagemDescriptografada);

        } catch (Exception e) {

            System.out.println("\nErro durante o processo:");
            System.out.println(e.getMessage());
        }
    }
}