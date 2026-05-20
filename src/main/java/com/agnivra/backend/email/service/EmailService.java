package com.agnivra.backend.email.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${app.admin.email}")
    private String adminEmail;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendSimpleEmail(
            String to,
            String subject,
            String body
    ) {

        try {

            MimeMessage message =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true);

            helper.setFrom(fromEmail);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, true);

            mailSender.send(message);

        } catch (Exception ex) {
            System.out.println(
                    "Email sending failed: "
                            + ex.getMessage()
            );
        }
    }

    /*
     * Admin Notification
     */
    public void sendAdminNewRequestEmail(
            String requestId,
            String clientName,
            String clientEmail,
            String clientPhone,
            String serviceType,
            String budgetRange,
            String timeline,
            String description
    ) {

        String subject =
                "🚀 New Project Request Received - " + requestId;

        String body = """
                <h2>New Project Request Received</h2>

                <p><b>Request ID:</b> %s</p>
                <p><b>Client Name:</b> %s</p>
                <p><b>Email:</b> %s</p>
                <p><b>Phone:</b> %s</p>
                <p><b>Service:</b> %s</p>
                <p><b>Budget:</b> %s</p>
                <p><b>Timeline:</b> %s</p>

                <h3>Description</h3>
                <p>%s</p>
                """
                .formatted(
                        requestId,
                        clientName,
                        clientEmail,
                        clientPhone,
                        serviceType,
                        budgetRange,
                        timeline,
                        description
                );

        sendSimpleEmail(
                adminEmail,
                subject,
                body
        );
    }

    /*
     * Client Request Submitted
     */
    public void sendClientRequestSubmittedEmail(
            String clientEmail,
            String clientName,
            String requestId,
            String serviceType
    ) {

        String subject =
                "✅ Your Project Request Has Been Submitted";

        String body = """
                <h2>Hello %s,</h2>

                <p>Your request has been submitted successfully.</p>

                <p><b>Request ID:</b> %s</p>
                <p><b>Service:</b> %s</p>

                <p>You can track your request status anytime.</p>

                <br>

                <p>Thanks,<br>Agnivra Group</p>
                """
                .formatted(
                        clientName,
                        requestId,
                        serviceType
                );

        sendSimpleEmail(
                clientEmail,
                subject,
                body
        );
    }

    /*
     * Status Updated
     */
    public void sendClientStatusUpdatedEmail(
            String clientEmail,
            String clientName,
            String requestId,
            String status,
            String adminNote
    ) {

        String subject =
                "📢 Your Project Request Status Updated";

        String body = """
                <h2>Hello %s,</h2>

                <p>Your project request status has been updated.</p>

                <p><b>Request ID:</b> %s</p>
                <p><b>Status:</b> %s</p>

                <p><b>Admin Note:</b></p>
                <p>%s</p>

                <br>

                <p>Thanks,<br>Agnivra Group</p>
                """
                .formatted(
                        clientName,
                        requestId,
                        status,
                        adminNote == null
                                ? "No additional note"
                                : adminNote
                );

        sendSimpleEmail(
                clientEmail,
                subject,
                body
        );
    }

    /*
     * Employee Account Created
     */
    public void sendEmployeeCredentialsEmail(
            String employeeEmail,
            String employeeName,
            String password
    ) {

        String subject =
                "👨‍💻 Your Employee Account Has Been Created";

        String body = """
                <h2>Hello %s,</h2>

                <p>Your employee account has been created successfully.</p>

                <p><b>Email:</b> %s</p>
                <p><b>Password:</b> %s</p>

                <p>Please change your password after first login.</p>

                <br>

                <p>Thanks,<br>Agnivra Group</p>
                """
                .formatted(
                        employeeName,
                        employeeEmail,
                        password
                );

        sendSimpleEmail(
                employeeEmail,
                subject,
                body
        );
    }

    /*
     * Password Reset
     */
    public void sendPasswordResetEmail(
            String email,
            String otp
    ) {

        String subject =
                "🔐 Password Reset OTP";

        String body = """
                <h2>Password Reset Request</h2>

                <p>Your OTP for password reset is:</p>

                <h1>%s</h1>

                <p>This OTP is valid for 10 minutes.</p>

                <br>

                <p>Agnivra Group</p>
                """
                .formatted(otp);

        sendSimpleEmail(
                email,
                subject,
                body
        );
    }
}