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

	import com.sistemaPetShop.Entity.Raça;
	import com.sistemaPetShop.Service.RaçaService;

	@RestController
	@RequestMapping("/raça")
	public class RaçaController {

	    private final RaçaService RaçaService;

	    public RaçaController (RaçaService raçaService) {
	        this.RaçaService = raçaService;
	    }

	    @GetMapping("/")
	    public ResponseEntity<List<Raça>> getAllRaça() {
	    List<Raça> raça = RaçaService.getAlRaça();
	    return ResponseEntity.ok(raça);
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Raça> getRaçaById(@PathVariable long id) {
	    Raça raça = RaçaService.getRaçaById(id);
	    if (raça != null) {
	    return ResponseEntity.ok(raça);
	    } else {
	    return ResponseEntity.notFound().build();
	    }

	    }

	    @PostMapping("/")
	    public ResponseEntity<Raça> criarPet(@RequestBody Raça raça) {
	    Raça criarRaça = RaçaService.saveRaça(raça);
	    return ResponseEntity.status(HttpStatus.CREATED).body(criarRaça);
	    }

	    @PutMapping("/")
	    public ResponseEntity<Raça> alteraRaça(@PathVariable long id, @RequestBody Raça raça) {
	    Raça alteraRaça = RaçaService.alteraRaça(id, raça);
	    if (alteraRaça != null) {
	    return ResponseEntity.ok(alteraRaça);
	    } else {
	    return ResponseEntity.notFound().build();
	    }
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteRaça(@PathVariable Long id) {
	        boolean deleted = RaçaService.deleteRaça(id);
	        if (deleted) {
	            return ResponseEntity.ok().body("Usuário apagado com Sucesso!");
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }


}

