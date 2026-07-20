package com.talentotech.zapateria.controller;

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

import com.talentotech.zapateria.model.Zapato;
import com.talentotech.zapateria.service.ZapatoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/zapatos")
public class ZapatoController {
    private final ZapatoService service;
    public ZapatoController(ZapatoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Zapato>> listarTodo() {
        return ResponseEntity.ok(service.listarTodo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Zapato> obtenerZapatoPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Zapato> crearZapato(@Valid @RequestBody Zapato zapatoNuevo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(zapatoNuevo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Zapato> actualizarZapato(
            @PathVariable Integer id, @Valid @RequestBody Zapato datos) {
        return ResponseEntity.ok(service.actualizar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarZapato(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.ok().build();
    }
}
