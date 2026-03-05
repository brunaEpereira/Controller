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

import com.sistemaPetShop.Entity.Vacinação;
import com.sistemaPetShop.Service.VacinaçãoService;

@RestController
@RequestMapping("/vacinação")
public class VacinaçãoController {

	   private final VacinaçãoService vacinaçãoService;

	   public VacinaçãoController (VacinaçãoService vacinaçãoService) {
	       this.vacinaçãoService = vacinaçãoService;
	   }

	    @GetMapping("/")
	    public ResponseEntity<List<Vacinação>> getAllVacinação() {
	    List<Vacinação> vacinação = vacinaçãoService.getAlVacinação();
	    return ResponseEntity.ok(vacinação);
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Vacinação> getVacinaçãoById(@PathVariable long id) {
	    Vacinação vacinação = vacinaçãoService.getVacinaçãoById(id);
	    if (vacinação != null) {
	    return ResponseEntity.ok(vacinação);
	    } else {
	    return ResponseEntity.notFound().build();
	    }

	    }

	    @PostMapping("/")
	    public ResponseEntity<Vacinação> criarVacinação(@RequestBody Vacinação vacinação) {
	    Vacinação criarVacinação = vacinaçãoService.saveVacinação(vacinação);
	    return ResponseEntity.status(HttpStatus.CREATED).body(criarVacinação);
	    }

	    @PutMapping("/")
	    public ResponseEntity<Vacinação> alteraVacinação(@PathVariable long id, @RequestBody Vacinação vacinação) {
	    Vacinação alteraVacinação = vacinaçãoService.alteraVacinação(id, vacinação);
	    if (alteraVacinação != null) {
	    return ResponseEntity.ok(alteraVacinação);
	    } else {
	    return ResponseEntity.notFound().build();
	    }
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteVacinação(@PathVariable Long id) {
	        boolean deleted = vacinaçãoService.deleteVacinação(id);
	        if (deleted) {
	            return ResponseEntity.ok().body("Vacinação apagado com Sucesso!");
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }

}