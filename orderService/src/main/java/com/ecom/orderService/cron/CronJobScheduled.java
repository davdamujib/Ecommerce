package com.ecom.orderService.cron;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Cart;
import com.ecom.commonEntity.entity.CartItem;
import com.ecom.commonEntity.entity.User;
import com.ecom.orderService.dao.MasterDao;
import com.ecom.orderService.service.impl.RabbitMQProducer;
import com.ecom.orderService.utills.RabbitMQConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class CronJobScheduled {

    @Autowired
    private MasterDao masterDao;

    @Autowired
    private RabbitMQProducer rabbitMQProducer;

    @Autowired
    private ObjectMapper objectMapper;

    @Scheduled(cron = "0 */1 * * * *")
    public void cartItemNotification() {

        try {

            List<Cart> existCart = masterDao.getCartRepo().findAllUser(Status.ACTIVE);

            if (existCart.isEmpty()) {
                System.out.println("No active carts found.");
                return;
            }

            for (Cart cart : existCart) {
                User user = cart.getUser();

                List<CartItem> existCartItem = masterDao.getCartItemsRepo().findByCartId(cart.getCartId());

                List<Map<String, String>> productList = existCartItem.stream()
                        .map(cartItem -> Map.of(
                                "Image", cartItem.getProduct().getImageUrl(),
                                "ProductName", cartItem.getProduct().getProductName(),
                                "Quantity", String.valueOf(cartItem.getQuantity()),
                                "Price", String.valueOf(cartItem.getPrice())
                        )).toList();

                Map<String, Object> map = Map.of(
                        "UserName", user.getFirstName() + " " + user.getLastName(),
                        "Email", user.getEmail(),
                        "Products", productList
                );

                try {
                    String json = objectMapper.writeValueAsString(map);

                    rabbitMQProducer.sendMessage(
                            json,
                            RabbitMQConfig.ECOMMERCE_MAIL_EXCHANGE,
                            RabbitMQConfig.ROUTING_KEY_CART_PROCESSOR
                    );
                } catch (Exception e) {
                    System.err.println("Failed to serialize message: " + e.getMessage());
                }
            }
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }
}
