package com.ecom.orderService.utills;

import com.ecom.orderService.service.impl.MailService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class RabbitMQListener {

    @Autowired
    private MailService mailService;

    @Autowired
    private ObjectMapper objectMapper;

    @RabbitListener(queues = "ecommerce.mail.placed.order")
    public void placedOrder(String message) {
        try {
            if (message == null || message.trim().isEmpty()) {
                System.err.println("❌ Empty message received");
                return;
            }

            Map<String, Object> payload = objectMapper.readValue(message, Map.class);

            String userName = (String) payload.get("UserName");
            String toEmail = (String) payload.get("Email");
            List<Map<String, String>> products = (List<Map<String, String>>) payload.get("Products");

            StringBuilder productHtml = new StringBuilder();
            for (Map<String, String> product : products) {
                productHtml.append("""
                        <tr>
                            <td>%s</td>
                            <td>%s</td>
                            <td>%s</td>
                            <td>$%s</td>
                            <td>%s</td>
                        </tr>
                        """.formatted(
                        product.get("OrderId"),
                        product.get("ProductName"),
                        product.get("Quantity"),
                        product.get("Price"),
                        product.get("Message")
                ));
            }

            String subject = "Order Confirmation";
            String body = """
                    <html>
                        <body style="font-family: Arial, sans-serif; background-color: #f9f9f9; padding: 20px;">
                            <div style="max-width: 600px; margin: auto; background-color: #ffffff; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); padding: 20px;">
                                <h2 style="color: #4CAF50;">Thank you for your order!</h2>
                                <p>Dear %s,</p>
                                <p>Your order has been received and is now being processed. Here are your order details:</p>
                                <table style="width: 100%%; border-collapse: collapse;" border="1">
                                    <tr>
                                        <th>Order ID</th>
                                        <th>Product Name</th>
                                        <th>Quantity</th>
                                        <th>Total Price</th>
                                        <th>Status</th>
                                    </tr>
                                    %s
                                </table>
                                <p>If you have any questions, feel free to reply to this email.</p>
                                <p style="color: #888888;">This is an automated message, please do not reply directly.</p>
                            </div>
                        </body>
                    </html>
                    """.formatted(userName, productHtml.toString());

            mailService.sendMail(toEmail, subject, body, true);

        } catch (Exception e) {
            System.err.println("❌ Failed to process message: " + e.getMessage());
            e.printStackTrace();
        }
    }

    //Cart Reminder
    @RabbitListener(queues = "ecommerce.mail.reminder.cart")
    public void carReminder(String message) {
        try {

            System.out.println("📩 Received RabbitMQ message: " + message);

            if (message == null || message.trim().isEmpty()) {
                System.err.println("❌ Empty message received");
                return;
            }

            Map<String, Object> cart = objectMapper.readValue(message, Map.class);

            String userName = (String) cart.get("UserName");
            String userEmail = (String) cart.get("Email");
            String Subject = "Reminder to Checkout your Cart";

            List<Map<String, String>> products = (List<Map<String, String>>) cart.get("Products");

            StringBuilder productHtml = new StringBuilder();

            for (Map<String, String> product : products) {
                productHtml.append("""
                            <div style="margin-bottom: 20px;">
                                <img src="%s" alt="Product Image" class="product-image" />
                                <p><strong>Product:</strong> %s</p>
                                <p><strong>Quantity:</strong> %s</p>
                                <p><strong>Price:</strong> ₹%s</p>
                            </div>
                        """.formatted(
                        product.get("Image"),
                        product.get("ProductName"),
                        product.get("Quantity"),
                        product.get("Price")
                ));
            }

            String Body = """
                        <html>
                        <head>
                            <style>
                                body { font-family: Arial, sans-serif; background-color: #f4f4f4; padding: 20px; }
                                .container { background-color: #fff; padding: 20px; border-radius: 8px; }
                                .header { color: #4CAF50; font-size: 20px; font-weight: bold; margin-bottom: 20px; }
                                .details { font-size: 16px; line-height: 1.5; }
                                .footer { margin-top: 30px; font-size: 14px; color: #555; }
                            </style>
                        </head>
                        <body>
                            <div class="container">
                                <div class="header">Hello %s,</div>
                                <div class="details">
                                    <p style='color:blue;'>Looks like you left some delicious items in your cart!</p>
                                    %s
                                </div>
                                <div class="footer">
                                    Thank you for shopping with us!<br/>
                                    <strong>E-Commerce Team</strong>
                                </div>
                            </div>
                        </body>
                        </html>
                    """.formatted(
                    userName,
                    productHtml.toString()
            );
            mailService.sendMail(userEmail, Subject, Body, true);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            System.err.println("❌ Error handling cart reminder: " + e.getMessage());
            e.printStackTrace();
        }
    }
}