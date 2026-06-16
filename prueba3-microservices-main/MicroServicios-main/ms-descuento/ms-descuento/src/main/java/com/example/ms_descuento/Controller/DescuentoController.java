package com.example.ms_descuento.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;

import com.example.ms_descuento.Model.Descuento;
import com.example.ms_descuento.Service.DescuentoService;
@Slf4j
@RestController
@RequestMapping("/api/v1/descuentos")
public class DescuentoController {
    @Autowired
    private DescuentoService serv;

    @GetMapping
    @Operation(summary = "obtener todos los descuentos", description = "obten una lista de todos los desceuntos")
    public List <Descuento>listar(){
        return serv.listar();
    }
    @GetMapping("/{id}")
    @Operation(summary = "busca el Id de un descuento", description = "buscar descuentos")
    public Descuento buscar(@PathVariable Long id){
        return serv.buscar(id);
    }

    @PostMapping
    public Descuento agregargarDescuento (@RequestBody Descuento descuento){
        return serv.agregarDescuento(descuento);
    }
    @PutMapping("*{id}")
    @Operation(summary = "actualiza de a un descuento", description = "obten una actualizacion de todos los descuentos")
    public Descuento actualizar(@PathVariable Long id, @RequestBody Descuento descuento){
        log.info("INFORMACION: Alguien actualiza un juego"); 
        return serv.actualizar(descuento);
    }
    @DeleteMapping("/{id}")
    @Operation(summary = "elimina de a un juego", description = "eliminacion de juegos")
    public void eliminar(@PathVariable Long id){
                    log.info("INFORMACION: Alguien elimina algún juego"); 
       serv.eliminar(id);
    }
    @GetMapping("/juego/{juego}")
    public List <Descuento> buscarPorJuego(@PathVariable Long juegoId){
        return serv.buscarPorJuego(juegoId);
    }
}