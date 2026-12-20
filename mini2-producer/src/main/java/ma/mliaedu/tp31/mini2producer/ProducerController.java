package ma.mliaedu.tp31.mini2producer;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")
public class ProducerController {
 private final RabbitTemplate rabbit;
 public ProducerController(RabbitTemplate rabbit){this.rabbit=rabbit;}
 @PostMapping("/produce") public ResponseEntity<String> produce(@RequestBody UserMessage user){
  rabbit.convertAndSend("user.exchange","user.routingkey",user);
  return ResponseEntity.ok("user sent: "+user);
 }
}
