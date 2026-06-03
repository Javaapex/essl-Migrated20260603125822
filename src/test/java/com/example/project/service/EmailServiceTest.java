```java
package com.example.project.service;

import com.example.project.model.Log;
import jakarta.mail.MessagingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private MimeMessage message;

    @Mock
    private MimeMessageHelper helper;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    public void setup() {
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), any())).thenReturn(helper);
    }

    @Test
    public void sendHtmlEmail_NoBcc_SendEmail() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act
        emailService.sendHtmlEmail(to, cc, null, subject, htmlContent);

        // Assert
        assertThat(helper.getTo()).isEqualTo(to);
        assertThat(helper.getCc()).isEqualTo(cc);
        assertThat(helper.getSubject()).isEqualTo(subject);
        assertThat(helper.getText()).isEqualTo(htmlContent);
        assertThat(mailSender.send(message)).isNotNull();
    }

    @Test
    public void sendHtmlEmail_NullTo_ThrowsMessagingException() {
        // Arrange
        String[] to = null;
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, null, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void sendHtmlEmail_EmptyBcc_SendEmail() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act
        emailService.sendHtmlEmail(to, cc, new String[0], subject, htmlContent);

        // Assert
        assertThat(helper.getTo()).isEqualTo(to);
        assertThat(helper.getCc()).isEqualTo(cc);
        assertThat(helper.getSubject()).isEqualTo(subject);
        assertThat(helper.getText()).isEqualTo(htmlContent);
        assertThat(mailSender.send(message)).isNotNull();
    }

    @Test
    public void sendHtmlEmail_FromConfigured_SendEmail() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act
        emailService.sendHtmlEmail(to, cc, null, subject, htmlContent);

        // Assert
        assertThat(helper.getFrom()).isEqualTo("configured from address");
    }
}
```