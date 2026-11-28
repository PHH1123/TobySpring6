package tobyspring.tobyspring6;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import tobyspring.tobyspring6.data.JdbcOrderRepository;
import tobyspring.tobyspring6.order.OrderRepository;
import tobyspring.tobyspring6.order.OrderService;
import tobyspring.tobyspring6.order.OrderServiceImpl;

import javax.sql.DataSource;

@Configuration
@Import(DataConfig.class)
@EnableTransactionManagement
public class OrderConfig {
    @Bean
    public OrderRepository orderRepository(DataSource dataSource) {
        return new JdbcOrderRepository(dataSource);
    }

    @Bean
    public OrderService orderService(
            OrderRepository orderRepository
    ) {
        return new OrderServiceImpl(orderRepository);
    }
}
