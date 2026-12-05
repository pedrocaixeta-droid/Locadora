package com.mycompany.locarfilmes.servico;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Envio de recuperação de senha pelo Brevo (API HTTPS) ou SMTP local. */
public class EmailServico {

    private static final Logger LOG = Logger.getLogger(EmailServico.class.getName());

    private EmailServico() {
    }

    public static boolean enviarLinkRecuperacao(String destino, String nomeUsuario, String link, int validadeMinutos) {
        String chaveBrevo = AppConfig.get("BREVO_API_KEY", null);
        if (chaveBrevo != null) {
            return enviarViaBrevo(chaveBrevo, destino, nomeUsuario, link, validadeMinutos);
        }

        // Fallback para desenvolvimento local. Em hospedagens, prefira a API HTTPS do Brevo.
        String usuarioSmtp = AppConfig.get("MAIL_USER", null);
        String senhaSmtp = AppConfig.get("MAIL_PASS", null);
        if (usuarioSmtp == null || senhaSmtp == null) {
            LOG.warning("[DEV] BREVO_API_KEY/MAIL_USER/MAIL_PASS não configurados. E-mail não enviado. Link: " + link);
            return false;
        }

        String host = AppConfig.get("MAIL_HOST", "smtp.gmail.com");
        int porta = Integer.parseInt(AppConfig.get("MAIL_PORT", "587"));
        String remetente = AppConfig.get("MAIL_FROM", usuarioSmtp);
        Properties props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", String.valueOf(porta));
        props.put("mail.smtp.auth", "true");
        if (porta == 465) {
            props.put("mail.smtp.ssl.enable", "true");
        } else {
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.starttls.required", "true");
        }
        props.put("mail.smtp.ssl.checkserveridentity", "true");
        props.put("mail.smtp.connectiontimeout", "10000");
        props.put("mail.smtp.timeout", "10000");
        props.put("mail.smtp.writetimeout", "10000");

        Session sessao = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(usuarioSmtp, senhaSmtp);
            }
        });

        try {
            MimeMessage msg = new MimeMessage(sessao);
            msg.setFrom(new InternetAddress(remetente, "LocarFilmes"));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destino, false));
            msg.setSubject("Recuperação de senha - LocarFilmes", "UTF-8");
            msg.setText(montarCorpo(nomeUsuario, link, validadeMinutos), "UTF-8");
            Transport.send(msg);
            return true;
        } catch (MessagingException | UnsupportedEncodingException e) {
            LOG.log(Level.SEVERE, "Falha ao enviar e-mail SMTP via " + host + ":" + porta, e);
            return false;
        }
    }

    private static boolean enviarViaBrevo(String chave, String destino, String nomeUsuario,
            String link, int validadeMinutos) {
        String remetente = AppConfig.get("MAIL_FROM", null);
        if (remetente == null) {
            LOG.severe("MAIL_FROM não configurado. Informe um remetente verificado no Brevo.");
            return false;
        }

        String json = "{\"sender\":{\"name\":\"LocarFilmes\",\"email\":\"" + jsonEscape(remetente) + "\"},"
                + "\"to\":[{\"email\":\"" + jsonEscape(destino) + "\"}],"
                + "\"subject\":\"Recuperação de senha - LocarFilmes\","
                + "\"textContent\":\"" + jsonEscape(montarCorpo(nomeUsuario, link, validadeMinutos)) + "\"}";
        try {
            HttpClient cliente = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
            HttpRequest req = HttpRequest.newBuilder(URI.create("https://api.brevo.com/v3/smtp/email"))
                    .timeout(Duration.ofSeconds(20))
                    .header("accept", "application/json")
                    .header("content-type", "application/json; charset=utf-8")
                    .header("api-key", chave)
                    .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8))
                    .build();
            HttpResponse<String> resp = cliente.send(req, HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() >= 200 && resp.statusCode() < 300) {
                LOG.info("Brevo aceitou o e-mail de recuperação para " + destino + ".");
                return true;
            }
            LOG.severe("Brevo recusou o envio. HTTP " + resp.statusCode() + ": " + resp.body());
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOG.log(Level.SEVERE, "Envio via Brevo interrompido", e);
            return false;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Falha ao enviar e-mail via API do Brevo", e);
            return false;
        }
    }

    private static String montarCorpo(String nomeUsuario, String link, int validadeMinutos) {
        return "Olá, " + nomeUsuario + "!\n\n"
                + "Recebemos um pedido para redefinir a senha da sua conta no LocarFilmes.\n"
                + "Acesse o link abaixo para escolher uma nova senha (válido por " + validadeMinutos
                + " minutos e utilizável uma única vez):\n\n"
                + link + "\n\n"
                + "Se você não fez esse pedido, ignore este e-mail.\n";
    }

    private static String jsonEscape(String texto) {
        StringBuilder sb = new StringBuilder(texto.length() + 16);
        for (char c : texto.toCharArray()) {
            switch (c) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
                    else sb.append(c);
            }
        }
        return sb.toString();
    }
}
