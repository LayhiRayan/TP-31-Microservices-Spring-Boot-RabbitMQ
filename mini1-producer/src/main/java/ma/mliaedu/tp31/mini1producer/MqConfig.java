package ma.mliaedu.tp31.mini1producer;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class MqConfig {
 public static final String QUEUE="2ite_micro_message_queue", EXCHANGE="2ite_micro_message_exchange", ROUTING_KEY="message_routingKey";
 @Bean Queue messageQueue(){return new Queue(QUEUE,true);}
 @Bean TopicExchange messageExchange(){return new TopicExchange(EXCHANGE,true,false);}
 @Bean Binding messageBinding(Queue messageQueue,TopicExchange messageExchange){return BindingBuilder.bind(messageQueue).to(messageExchange).with(ROUTING_KEY);}
 @Bean Jackson2JsonMessageConverter jsonConverter(){return new Jackson2JsonMessageConverter();}
 @Bean RabbitTemplate rabbitTemplate(ConnectionFactory cf, Jackson2JsonMessageConverter converter){var t=new RabbitTemplate(cf);t.setMessageConverter(converter);return t;}
}
