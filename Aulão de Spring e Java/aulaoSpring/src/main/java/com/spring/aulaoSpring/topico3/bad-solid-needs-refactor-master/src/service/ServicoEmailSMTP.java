package service;

public class ServicoEmailSMTP {
    public void enviarConfirmacao(String destinatario, String mensagem) {
        System.out.println("Enviando e-mail SMTP para " + destinatario + ": " + mensagem);
    }
}

