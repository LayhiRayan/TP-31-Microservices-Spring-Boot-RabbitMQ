package ma.mliaedu.tp31.mini2consumer;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class MqConfig {
 public static final String QUEUE="user.queue",EXCHANGE="user.exchange",ROUTING_KEY="user.routingkey";
 @Bean Queue userQueue(){return new Queue(QUEUE,true);}
 @Bean DirectExchange userExchange(){return new DirectExchange(EXCHANGE,true,false);}
 @Bean Binding userBinding(Queue userQueue,DirectExchange userExchange){return BindingBuilder.bind(userQueue).to(userExchange).with(ROUTING_KEY);}
 @Bean Jackson2JsonMessageConverter jsonConverter(){return new Jackson2JsonMessageConverter();}
}
