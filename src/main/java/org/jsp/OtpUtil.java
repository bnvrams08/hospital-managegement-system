package org.jsp;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;
import java.util.Random;
public class OtpUtil {
    private static final String FROM_EMAIL = "bnvramanjaneyulu2002@gmail.com";
    private static final String APP_PASSWORD = "pncs ekra nqyj pzmr"; // your Gmail app password
    public static int generateOtp() {
        return 100000 + new Random().nextInt(900000);
    }
    public static void sendOtpEmail(String toEmail, int otp) throws MessagingException {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, APP_PASSWORD);
            }
        });
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(FROM_EMAIL));
        message.setRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
        message.setSubject("Your OTP Code");
        message.setContent(
            "<div style='font-family:Arial;padding:20px;'>" +
            "<h2 style='color:#4CAF50;'>Verification Code</h2>" +
            "<p>Your OTP is:</p>" +
            "<h1 style='letter-spacing:5px;'>" + otp + "</h1>" +
            "<p>Valid for 5 minutes. Do not share this code.</p>" +
            "</div>", "text/html");
        Transport.send(message);
    }
}