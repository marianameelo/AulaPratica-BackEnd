package br.com.marianamelo.projeto_atividade;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@RestController
@SpringBootApplication
@RequestMapping("/Contato")

public class ProjetoAtividadeApplication {

	@PostMapping
	public String helloPost(){
		return "Post em funcionamento!";
	}

	@PutMapping
	public String helloPut(){
		return "Put em funcionamento!";
	}

	@GetMapping
	public String helloGet(){
		return "Get em funcionamento!";
	}

	@DeleteMapping
	public String helloDelete(){
		return "Delete em funcionamento!";
	}

	public static void main(String[] args) {
		SpringApplication.run(ProjetoAtividadeApplication.class, args);
	}

}
