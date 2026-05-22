package cs3220.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import cs3220.model.UserEntity;

public interface UserEntityRepository extends CrudRepository<UserEntity, Integer> {
	
	boolean existsByEmailAndPassword(String email, String password);
	//String findByEmail(String email);
	
	Optional<UserEntity> findByEmailAndPassword(String email, String password);
}