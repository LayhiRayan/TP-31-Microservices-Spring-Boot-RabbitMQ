package ma.mliaedu.tp31.mini1producer;
import java.time.Instant;
import java.util.UUID;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.*;
@RestController
public class PublishController {
 private final RabbitTemplate rabbit;
 public PublishController(RabbitTemplate rabbit){this.rabbit=rabbit;}
 @PostMapping("/publish") public String publish(@RequestBody IncomingMessage body){
  rabbit.convertAndSend(MqConfig.EXCHANGE,MqConfig.ROUTING_KEY,new CustomMessage(UUID.randomUUID().toString(),body.message(),Instant.now()));
  return "Message Published";
 }
 public record IncomingMessage(String message){}
}
