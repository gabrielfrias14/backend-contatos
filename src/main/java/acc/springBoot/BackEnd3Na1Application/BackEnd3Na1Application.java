package acc.springBoot.BackEnd3Na1Application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class BackEnd3Na1Application {
	
	@PostMapping("/contato")
	public String criarContato() {
		return "contato enviado com sucesso";
	}
	
	public static void main(String[] args) {
		SpringApplication.run(BackEnd3Na1Application.class, args);
	}
	
	@GetMapping("/contato")
	public String listaContato() {
		return "Lista de contatos";
	}
	
	@PutMapping("/contato")
	public String atualizarContato() {
		return "contato atualizado";
	}
	
	@DeleteMapping("/contato")
	public String deletarContato() {
		return "contato deletado";
	}
	
}
