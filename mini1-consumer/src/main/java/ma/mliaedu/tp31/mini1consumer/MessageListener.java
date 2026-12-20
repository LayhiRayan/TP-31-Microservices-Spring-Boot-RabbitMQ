package ma.mliaedu.tp31.mini1consumer;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
@Component
public class MessageListener {
 @RabbitListener(queues=MqConfig.QUEUE) public void receive(CustomMessage message){System.out.println("Message reçu: "+message);}
}
