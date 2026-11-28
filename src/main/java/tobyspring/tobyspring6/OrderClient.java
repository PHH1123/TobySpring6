package tobyspring.tobyspring6;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import tobyspring.tobyspring6.order.Order;
import tobyspring.tobyspring6.order.OrderService;

import java.math.BigDecimal;

public class OrderClient {

    static void main() {
        BeanFactory beanFactory = new AnnotationConfigApplicationContext(OrderConfig.class);
        OrderService service = beanFactory.getBean(OrderService.class);

        Order order = service.createOrder("0100", BigDecimal.TEN);

        System.out.println(order);
    }
}
