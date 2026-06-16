package com.example.ms_catalogo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ms_catalogo.Model.Catalogo;
import com.example.ms_catalogo.Service.CatalogoService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v1/catalogo")
public class CatalogoController {

    @Autowired
    private CatalogoService serv;

    @GetMapping
    @Operation(summary = "obtener todos los catalogos", description = "obten una lista de todos los catalogos")
    public List <Catalogo> listar(){
        return serv.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "busca el Id de un catalogo", description = "buscar catalogos")
    public Catalogo buscar(@PathVariable Long id){
        return serv.buscarPorId(id);
    }
    @PostMapping
    @Operation(summary = "crea un nuevo catalogo", description = "creacion de catalogos")
    public Catalogo guardar(@RequestBody Catalogo catalogo){
        return serv.guardar(catalogo);
    }
    @GetMapping ("/categoria/{categoria}")
    @Operation(summary = "busca las categorias del catalogo", description = "obten una lista de todos las categorias disponibles")
    public Catalogo buscarCategoria(@PathVariable String categoria){
        return serv.buscarCategoria(categoria);
    } 
    @GetMapping("/plataforma/{plataforma}")
    @Operation(summary = "busca las plataformas en el catalogo", description = "obten una lista de todos las plataformas disponibles")
    public Catalogo buscarPlataformas(@PathVariable String plataforma){
        return serv.buscarPlataformas(plataforma);
    }
}