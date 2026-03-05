package com.sistemaPetShop.Controller;

	import java.util.List;

	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.DeleteMapping;
	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.PathVariable;
	import org.springframework.web.bind.annotation.PostMapping;
	import org.springframework.web.bind.annotation.PutMapping;
	import org.springframework.web.bind.annotation.RequestBody;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RestController;

	import com.sistemaPetShop.Entity.Endereço;
import com.sistemaPetShop.Service.EndereçoService;

	@RestController
	@RequestMapping("/chip")
	public class EndereçoController {

	    private final EndereçoService endereçoService;

	    public EndereçoController (EndereçoService endereçoService) {
	        this.endereçoService = endereçoService;
	    }

	    @GetMapping("/")
	    public ResponseEntity<List<Endereço>> getAllEndereço() {
	    List<Endereço> endereços = endereçoService.getAlEndereço();
	    return ResponseEntity.ok(endereços);
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Endereço> getEndereçoById(@PathVariable long id) {
	    Endereço endereço = endereçoService.getUsuarioById(id);
	    if (endereço != null) {
	    return ResponseEntity.ok(endereço);
	    } else {
	    return ResponseEntity.notFound().build();
	    }

	    }

	    @PostMapping("/")
	    public ResponseEntity<Endereço> criarChip(@RequestBody Endereço endereço) {
	    Endereço criarEndereço = endereçoService.saveChip(endereço);
	    return ResponseEntity.status(HttpStatus.CREATED).body(criarEndereço);
	    }

	    @PutMapping("/")
	    public ResponseEntity<Endereço> alteraEndereço(@PathVariable long id, @RequestBody Endereço endereço) {
	    Endereço alteraEndereço = endereçoService.alteraEndereço(id, endereço);
	    if (alteraEndereço != null) {
	    return ResponseEntity.ok(alteraEndereço);
	    } else {
	    return ResponseEntity.notFound().build();
	    }
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteChip(@PathVariable Long id) {
	        boolean deleted = endereçoService.deleteEndereço(id);
	        if (deleted) {
	            return ResponseEntity.ok().body("Usuário apagado com Sucesso!");
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }

}