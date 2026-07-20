package com.talentotech.zapateria.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.talentotech.zapateria.exception.ZapatoNoEncontradoException;
import com.talentotech.zapateria.model.Zapato;
import com.talentotech.zapateria.repository.ZapatoRepository;

@Service
public class ZapatoService {
    private final ZapatoRepository repository;
    public ZapatoService(ZapatoRepository repository) {
        this.repository = repository;
    }

    public Zapato guardar(Zapato zapatoNuevo) {
        return repository.save(zapatoNuevo);
    }

    public List<Zapato> listarTodo() {
        return repository.findAll();
    }

    public Zapato obtenerPorId(Integer id) {
        return repository.findById(id)
            .orElseThrow(() -> new ZapatoNoEncontradoException("No se encontró el zapato con el id " + id));
    }

    public Zapato actualizar(Integer id, Zapato datos) {
        Zapato zapato = obtenerPorId(id);
        zapato.setNombre(datos.getNombre());
        zapato.setPrecio(datos.getPrecio());
        zapato.setStock(datos.getStock());
        return repository.save(zapato);
    }

    public void eliminar(Integer id) {
        Zapato zapato = obtenerPorId(id);
        repository.delete(zapato);
    }
}
