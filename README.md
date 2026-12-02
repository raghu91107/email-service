In Phase 1, we implemented:
- Spring Boot REST API
- ActiveMQ Artemis
- JMS Producer using JmsTemplate
- JMS Consumer using @JmsListener
- Asynchronous message processingIn Phase 1, we implemented:
- Spring Boot REST API
- ActiveMQ Artemis
- JMS Producer using JmsTemplate
- JMS Consumer using @JmsListener
- Asynchronous message processing

- Phase 2
- Why Mailpit?

Mailpit is a local email testing tool. It captures outgoing emails instead of delivering them to real recipients.

This means:
- No Gmail credentials required.
- No SMTP provider account required.
- No real emails sent to customers.
- We can simulate SMTP failures later.
- Understand JavaMailSender
JavaMailSender is a Spring abstraction for sending emails.

Internally:
1. Spring creates a JavaMailSender implementation.
2. It reads the SMTP configuration.
3. It establishes a connection to the SMTP server.
4. It sends the email.
5. It throws a MailException if sending fails.
We don't need to manually create SMTP connections.

Instead:

Controller → Producer → JMS Queue → Consumer → EmailService → SMTP
Understand the production failure scenario
Now let's think like a senior backend developer.

What happens if Mailpit/SMTP is unavailable?
1. JMS listener consumes the message.
2. JavaMailSender tries to connect to SMTP.
3. SMTP connection fails.
4. MailException is thrown.
5. Our listener rethrows the exception.
6. The JMS transaction must roll back for the broker to redeliver the message.
Important: We haven't configured an explicit retry policy or DLQ yet. We will implement that in Phase 3. Also, the listener's JMS transaction/acknowledgment configuration needs to be verified before relying on redelivery.
