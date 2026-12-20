package ma.mliaedu.tp31.mini2consumer;
import jakarta.persistence.*;
@Entity
@Table(name="users")
public class UserEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String userId;
 @Column(nullable=false) private String userName;
 protected UserEntity(){}
 public UserEntity(String userId,String userName){this.userId=userId;this.userName=userName;}
 public Long getId(){return id;} public String getUserId(){return userId;} public String getUserName(){return userName;}
 @Override public String toString(){return "UserEntity(id="+id+", userId="+userId+", userName="+userName+")";}
}
