package in.prachicyra;

import in.prachicyra.payment.CardPayment;
import in.prachicyra.payment.PaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;

@Configuration
@ComponentScan("in.prachicyra")
public class AppConfig {
    @Bean
   public User createUser(){
       return new User("Prachi",21);
   }

   @Bean
    public CartService createCartService(){
        return new CartService();
   }

   @Bean
    public PaymentService createCardPayment(){
        return new CardPayment();
   }

   @Bean
    public OrderService createOrderService(PaymentService paymentService){
//        PaymentService payment = createCardPayment();
//        OrderService order = new OrderService();
//        order.setPaymentService(payment);
       //return order;
       //if autowired not used then doo all above
       //else

       return new OrderService();


   }
}
