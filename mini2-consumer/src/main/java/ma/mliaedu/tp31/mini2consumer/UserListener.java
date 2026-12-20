package ma.mliaedu.tp31.mini2consumer;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
@Component
public class UserListener {
 private final UserRepository repository;
 public UserListener(UserRepository repository){this.repository=repository;}
 @RabbitListener(queues=MqConfig.QUEUE) public void receive(UserMessage message){
  UserEntity saved=repository.save(new UserEntity(message.userId(),message.userName()));
  System.out.println("Utilisateur persisté: "+saved);
 }
}
