package com.ecom.orderService.utills;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String ECOMMERCE_MAIL_EXCHANGE = "ecommerce.mail.exchange";
    public static final String ROUTING_KEY_ORDER_PROCESSOR = "ecommerce.mail.order";
    public static final String QUEUE_PLACE_ORDER = "ecommerce.mail.placed.order";

    public static final String ROUTING_KEY_CART_PROCESSOR = "ecommerce.mail.cart";
    public static final String QUEUE_REMINDER_CART = "ecommerce.mail.reminder.cart";


    @Bean(name = "ecommerceMailExchange")
    public DirectExchange ecommerceMailExchange() {
        return new DirectExchange(ECOMMERCE_MAIL_EXCHANGE);
    }

    @Bean(name = "placeOrderQueue")
    public Queue placeOrderQueue() {
        return new Queue(QUEUE_PLACE_ORDER, false);
    }

    @Bean
    public Binding placeOrderBinding(
            @Qualifier("placeOrderQueue") Queue queue,
            @Qualifier("ecommerceMailExchange") DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(ROUTING_KEY_ORDER_PROCESSOR);
    }

    @Bean(name = "reminderCartQueue")
    public Queue reminderCartQueue() {
        return new Queue(QUEUE_REMINDER_CART, false);
    }

    @Bean
    public Binding reminderCartBinding(
            @Qualifier("reminderCartQueue") Queue queue,
            @Qualifier("ecommerceMailExchange") DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(ROUTING_KEY_CART_PROCESSOR);
    }
}
