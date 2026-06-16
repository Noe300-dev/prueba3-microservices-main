package com.example.ms_amigos.Controller;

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

import com.example.ms_amigos.Model.Amigos;
import com.example.ms_amigos.Service.AmigosService;

@RestController
@RequestMapping("/api/v1/amigos")
public class AmigosController {

    @Autowired
    private AmigosService serv;

    @GetMapping
    @Operation(summary = "obtener todos los amigos", description = "obten una lista de todos tus amigos")
    public List<Amigos>listar(){
        return serv.listar();
    }

    @PostMapping
    @Operation(summary = "crea un nuevo amigo", description = "creacion de amigos")
    public Amigos guardar(@RequestBody Amigos amigos){
        return serv.agregar(amigos);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "elimina a un amigo", description = "eliminacion de amigos")
    public String eliminar(@PathVariable Long id){
        return serv.eliminar(id);
    }
    @GetMapping("/estado/{estado}")
    @Operation(summary = "busca estado de amigos", description = "busca estado de algun amigos")
    public List <Amigos>buscarEstado(@PathVariable String estado){
        return serv.buscarEstado(estado);
    }
    @PutMapping("/{id}")
    @Operation(summary = "actualiza a un amigo", description = "obten una actualizacion de todos los amigos")
    public Amigos actualizar(@PathVariable Long id, @RequestBody Amigos amigo) {
    return serv.actualizar(id, amigo);
}
    @GetMapping("/{id}")
    @Operation(summary = "busca el Id de un amigo", description = "buscar amigos")
    public Amigos buscar(@PathVariable Long id){
        return serv.buscarPorId(id);
}
}
