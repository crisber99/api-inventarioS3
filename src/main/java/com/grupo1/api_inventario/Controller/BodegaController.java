package com.grupo1.api_inventario.Controller;

import com.grupo1.api_inventario.Model.Bodega;
import com.grupo1.api_inventario.Repository.BodegaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bodegas")
public class BodegaController {

    @Autowired
    private BodegaRepository bodegaRepository;

    @GetMapping
    public List<Bodega> getAllBodegas() {
        return bodegaRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Bodega> getOneProductos(@PathVariable Long id) {
        return bodegaRepository.findById(id);
    }

    @PostMapping
    public Bodega createBodega(@RequestBody Bodega Bodega) {
        return bodegaRepository.save(Bodega);
    }

    @PutMapping("/{id}")
    public Bodega updateBodega(@PathVariable Long id, @RequestBody Bodega BodegaDetails) {
        Bodega Bodega = bodegaRepository.findById(id).orElseThrow();
        Bodega.setNombre(BodegaDetails.getNombre());
        Bodega.setUbicacion(BodegaDetails.getUbicacion());
        return bodegaRepository.save(Bodega);
    }

    @DeleteMapping("/{id}")
    public void deleteBodega(@PathVariable Long id) {
        bodegaRepository.deleteById(id);
    }
}
