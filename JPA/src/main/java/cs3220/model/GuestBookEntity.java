package cs3220.model;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "guest_book_entities")
public class GuestBookEntity {

	@Id
	@GeneratedValue
    private Integer id;
	
    private String message;
	
    private LocalDate date;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    public GuestBookEntity() {
    	
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
    
    public UserEntity getUser() {
    	return this.user;
    }
    
    public void setUser(UserEntity user) {
    	this.user = user;
    }
}
