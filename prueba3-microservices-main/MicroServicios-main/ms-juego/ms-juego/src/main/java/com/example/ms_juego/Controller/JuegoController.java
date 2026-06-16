package com.example.ms_juego.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ms_juego.Model.Juego;
import com.example.ms_juego.Service.JuegoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
@Slf4j
@RestController
@RequestMapping("/api/v1/juego")
@Tag(name = "Carreras", description = "operaciones relacionadas con los juegos")
public class JuegoController {

    @Autowired
    private JuegoService serv;

    // LISTAR
    @GetMapping
    @Operation(summary = "obtener todos los juegos", description = "obten una lista de todos los juegos")
    public List<Juego> listar(){

        return serv.listarJuego();
    }
    //Buscar ID
    @DeleteMapping("/{id}")
    @Operation(summary = "busca el Id de un juego", description = "buscar juegos")
    @GetMapping("/{id}")
    public Juego buscar(@PathVariable Long id){
        return serv.buscarPorId(id);
    }

    // GUARDAR
    @PostMapping
    @Operation(summary = "crea un nuevo juego", description = "creacion de juegos")
    public Juego guardar(@RequestBody Juego juego){
        return serv.guardarJuego(juego);
    }


    // ACTUALIZAR
    @PutMapping("/{id}")
    @Operation(summary = "actualiza de a un juego", description = "obten una actualizacion de todos los juegos")
    public Juego actualizar(@PathVariable Long id, @RequestBody Juego jue){
        log.info("INFORMACION: Alguien actualiza un juego"); 
        return serv.actualizarJuego(jue);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    @Operation(summary = "elimina de a un juego", description = "eliminacion de juegos")
    public void eliminar(@PathVariable Long id){
            log.info("INFORMACION: Alguien elimina algún juego"); 
        serv.eliminar(id);
    }

    // DISPONIBLES
    @GetMapping("/disponibles")
    @Operation(summary = "busca los juegoa disponibles", description = "obten una lista de todos los juegos disponibles")
    public List<Juego> disponibles(){
       log.debug("DEBUG: Buscando juegos con disponible={}");
        return serv.getJuegoByDisponible(true);
    }

    // CONEXIONES
    @GetMapping("/completo/{id}")
    @Operation(summary = "obtener todos los juegos completos", description = "obten una lista de todos los juegos completos")
    public Map<String, Object> completo(
        @PathVariable Long id){
        log.info("INFORMACION: Alguien solicita juegos completos");
        return serv.obtenerJuegoCompleto(id);
    }
}

