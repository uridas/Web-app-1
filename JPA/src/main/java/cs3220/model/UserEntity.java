package cs3220.model;


import jakarta.persistence.*;

@Entity
@Table(name="user_entities")
public class UserEntity {

	@Id
	@GeneratedValue
    private Integer id;
	
    private String name;

    private String email;
	
    private String password;
    
    public UserEntity() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}