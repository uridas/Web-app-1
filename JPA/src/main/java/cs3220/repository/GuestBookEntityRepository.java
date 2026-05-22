package cs3220.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import cs3220.model.GuestBookEntity;

public interface GuestBookEntityRepository extends CrudRepository<GuestBookEntity, Integer> {

	@Query(value = "SELECT message FROM guest_book_entities WHERE id = :id", nativeQuery = true)
	String findMessageById(@Param("id") Integer id);
	
	@Modifying
	@Transactional
	@Query(value = "UPDATE guest_book_entities SET message = :message WHERE id = :id", nativeQuery = true)
	void updateMessageById(@Param("message") String message, @Param("id") Integer id);
}
