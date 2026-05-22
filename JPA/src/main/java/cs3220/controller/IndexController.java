package cs3220.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import cs3220.model.GuestBookEntity;
import cs3220.model.UserEntity;
import cs3220.repository.GuestBookEntityRepository;
import cs3220.repository.UserEntityRepository;
import jakarta.servlet.http.HttpSession;

@Controller
public class IndexController {
	
	@Autowired
	private final GuestBookEntityRepository guestBookEntityRepository;
	private final UserEntityRepository userEntityRepository;
	
	public IndexController(GuestBookEntityRepository guestBookEntityRepository, UserEntityRepository userEntityRepository) {
		this.guestBookEntityRepository = guestBookEntityRepository;
		this.userEntityRepository = userEntityRepository;
		
		UserEntity n = new UserEntity();
		n.setName("John");
		n.setEmail("john@gmail.com");
		n.setPassword("pass123");
		userEntityRepository.save(n);
		
		
	}
	
	@GetMapping("/")
	public String login() {
		return "index";
	}
	
	@PostMapping("/")
	public String loginPost(@RequestParam String email, @RequestParam String password, Model model, HttpSession session) {
		
		if (email.isBlank() || password.isBlank()) {
			model.addAttribute("emailFieldError", "Email is required");
			model.addAttribute("passwordFieldError", "Password is required");
			
			return "index";
		}
		
		
		Optional<UserEntity> n = userEntityRepository.findByEmailAndPassword(email, password);
		
		if (n.isPresent()) {
			session.setAttribute("loggedInUser", n.get());
			session.setAttribute("name_of_user", n.get().getName());
			return "redirect:/guestBook";
		}
		
		return "index";
	}
	
	@GetMapping("/register")
	public String register() {
		return "register";
	}
	
	@PostMapping("/register")
	public String registerPost(@RequestParam String email, @RequestParam String name, @RequestParam String password, Model model) {
		
		if (email.isBlank() || name.isBlank() || password.isBlank()) {
			model.addAttribute("emailFieldError", "Email is required");
			model.addAttribute("passwordFieldError", "Password is required");
			
			return "register";
		}
		
		UserEntity n = new UserEntity();
		n.setEmail(email);
		n.setName(name);
		n.setPassword(password);
		userEntityRepository.save(n);
		
		return "redirect:/";
	}
	
	@GetMapping("/guestBook")
	public String guestbook(Model model, HttpSession session) {
		
		model.addAttribute("name_of_user", session.getAttribute("name_of_user"));
		model.addAttribute("sql_table", guestBookEntityRepository.findAll());
		return "guestBook";
	}
	
	@GetMapping("/addmessage")
	public String addMessage() {
		return "addMessage";
	}
	
	@PostMapping("/addmessage")
	public String addMessagePost(@RequestParam String message, Model model, HttpSession session) {
		
		if (message.isBlank()) {
			model.addAttribute("messageFieldError", "Message is required");
			return "addMessage";

		}
		
		UserEntity loggedInUser = (UserEntity) session.getAttribute("loggedInUser");
		GuestBookEntity n = new GuestBookEntity();
		n.setMessage(message);
		n.setDate(LocalDate.now());
		n.setUser(loggedInUser);
		guestBookEntityRepository.save(n);
		
		return "redirect:/guestBook";
	}
	
	@GetMapping("/editmessage/{id}")
	public String editMessage(@PathVariable int id, Model model) {
		
		String message = guestBookEntityRepository.findMessageById(id);
		model.addAttribute("message", message);
		model.addAttribute("id", id);
		return "editMessage";
	}
	
	@PostMapping("/editmessage")
	public String editMessagePost(@RequestParam String message, @RequestParam int id, Model model) {
		
		if (message.isBlank() || message == null) {
			model.addAttribute("id", id);
			model.addAttribute("message", message);
			model.addAttribute("messageFieldError", "Message is required");
			return "editMessage";

		}
		
		guestBookEntityRepository.updateMessageById(message, id);
		return "redirect:/guestBook";
	}
	
	@GetMapping("/deletemessage/{id}")
	public String deleteMessage(@PathVariable int id) {
				
		//guestBookEntityRepository.deleteAll();
		guestBookEntityRepository.deleteById(id);
		return "redirect:/guestBook";
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}
}
