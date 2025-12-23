package com.example.notification_service.services;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import com.example.notification_service.domain.ClaimConfirmation;
import com.example.notification_service.domain.ContractConfirmation;
import com.example.notification_service.domain.EmailTemplate;
import com.example.notification_service.domain.PaymentConfirmation;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;

    @Async
    public void sendContractEmail(ContractConfirmation contractConfirmation) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(
            message,
            MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
            StandardCharsets.UTF_8.name()
        );

        HashMap<String, Object> variables = new HashMap<>();
        variables.put("contractId", contractConfirmation.contractId());
        variables.put("clientFirstname", contractConfirmation.clientFirstname());
        variables.put("clientLastname", contractConfirmation.clientLastname());
        variables.put("policyName", contractConfirmation.policyName());
        variables.put("coverageAmount", contractConfirmation.coverageAmount());
        variables.put("premiumAmount", contractConfirmation.premiumAmount());
        variables.put("durationInMonths", contractConfirmation.durationInMonths());

        Context context = new Context();
        context.setVariables(variables);
        helper.setSubject(EmailTemplate.CONTRACT_CONFIRMATION.getSubject());

        try {
            String htmlTemplate = templateEngine.process(EmailTemplate.CONTRACT_CONFIRMATION.getTemplate(), context);
            helper.setText(htmlTemplate, true);
            helper.setFrom("admin@example");
            helper.setTo(contractConfirmation.clientEmail());
            mailSender.send(message);
            log.info("Email sent successfully!");
            System.out.println("Email sent successfully to " + contractConfirmation.clientEmail());
        } catch (MessagingException exception) {
            log.warn("Can't send email to ", contractConfirmation.clientEmail());
        }
    }

    @Async
    public void sendPaymentEmail(PaymentConfirmation paymentConfirmation) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(
            message,
            MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
            StandardCharsets.UTF_8.name()
        );

        HashMap<String, Object> variables = new HashMap<>();
        variables.put("paymentId", paymentConfirmation.paymentId());
        variables.put("premiumAmount", paymentConfirmation.premiumAmount());
        variables.put("clientFirstname", paymentConfirmation.clientFirstname());
        variables.put("clientLastname", paymentConfirmation.clientLastname());

        Context context = new Context();
        context.setVariables(variables);
        helper.setSubject(EmailTemplate.PAYMENT_CONFIRMATION.getSubject());

        try {
            String htmlTemplate = templateEngine.process(EmailTemplate.PAYMENT_CONFIRMATION.getTemplate(), context);
            helper.setText(htmlTemplate, true);
            helper.setFrom("admin@example");
            helper.setTo(paymentConfirmation.clientEmail());
            mailSender.send(message);
            log.info("Email sent successfully!");
            System.out.println("Email sent successfully to " + paymentConfirmation.clientEmail());
        } catch (MessagingException exception) {
            log.warn("Can't send email to ", paymentConfirmation.clientEmail());
        }
    }

    @Async
    public void sendClaimEmail(ClaimConfirmation claimConfirmation) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(
            message,
            MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
            StandardCharsets.UTF_8.name()
        );

        HashMap<String, Object> variables = new HashMap<>();
        variables.put("claimId", claimConfirmation.claimId());
        variables.put("contractId", claimConfirmation.contractId());
        variables.put("clientFirstname", claimConfirmation.clientFirstname());
        variables.put("clientLastname", claimConfirmation.clientLastname());
        variables.put("policyName", claimConfirmation.policyName());
        variables.put("coverageAmount", claimConfirmation.coverageAmount());

        Context context = new Context();
        context.setVariables(variables);
        helper.setSubject(EmailTemplate.CLAIM_CONFIRMATION.getSubject());

        try {
            String htmlTemplate = templateEngine.process(EmailTemplate.CLAIM_CONFIRMATION.getTemplate(), context);
            helper.setText(htmlTemplate, true);
            helper.setFrom("admin@example");
            helper.setTo(claimConfirmation.clientEmail());
            mailSender.send(message);
            log.info("Email sent successfully!");
            System.out.println("Email sent successfully to " + claimConfirmation.clientEmail());
        } catch (MessagingException exception) {
            log.warn("Can't send email to ", claimConfirmation.clientEmail());
        }
    }
}
