package exercise1;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class OrderSpringTest {

    ApplicationContext context = new ClassPathXmlApplicationContext("mylab-order-di.xml");

    @Test
    void shoppingCartTest() {

        ShoppingCart shoppingCart = context.getBean("shoppingCart", ShoppingCart.class);

        assertNotNull(shoppingCart);
        assertEquals(2, shoppingCart.getProducts().size());
        assertEquals("노트북", shoppingCart.getProducts().get(0).getName());
        assertEquals("스마트폰", shoppingCart.getProducts().get(1).getName());
    }

    @Test
    void orderServiceTest() {

        OrderService orderService =
                context.getBean("orderService", OrderService.class);
        
        assertNotNull(orderService);
    }
}