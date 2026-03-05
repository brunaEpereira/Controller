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

	import com.sistemaPetShop.Entity.Tipo;
	import com.sistemaPetShop.Service.TipoService;

	@RestController
	@RequestMapping("/tipo")
	public class TipoController {

	    private final TipoService tipoService;

	    public TipoController (TipoService tipoService) {
	        this.tipoService = tipoService;
	    }

	    @GetMapping("/")
	    public ResponseEntity<List<Tipo>> getAllTipo() {
	    List<Tipo> tipo = tipoService.getAlTipo();
	    return ResponseEntity.ok(tipo);
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Tipo> getTipoById(@PathVariable long id) {
	    Tipo tipo = tipoService.getTipoById(id);
	    if (tipo != null) {
	    return ResponseEntity.ok(tipo);
	    } else {
	    return ResponseEntity.notFound().build();
	    }

	    }

	    @PostMapping("/")
	    public ResponseEntity<Tipo> criarTipo(@RequestBody Tipo tipo) {
	    Tipo criarTipo = tipoService.saveTipo(tipo);
	    return ResponseEntity.status(HttpStatus.CREATED).body(criarTipo);
	    }

	    @PutMapping("/")
	    public ResponseEntity<Tipo> alteraTipo(@PathVariable long id, @RequestBody Tipo tipo) {
	    Tipo alteraTipo = tipoService.alteraTipo(id, tipo);
	    if (alteraTipo != null) {
	    return ResponseEntity.ok(alteraTipo);
	    } else {
	    return ResponseEntity.notFound().build();
	    }
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteTipo(@PathVariable Long id) {
	        boolean deleted = tipoService.deleteTipo(id);
	        if (deleted) {
	            return ResponseEntity.ok().body("Usuário apagado com Sucesso!");
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }
	
}