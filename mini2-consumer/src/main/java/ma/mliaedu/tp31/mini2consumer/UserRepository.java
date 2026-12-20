package ma.mliaedu.tp31.mini2consumer;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<UserEntity,Long> { }
