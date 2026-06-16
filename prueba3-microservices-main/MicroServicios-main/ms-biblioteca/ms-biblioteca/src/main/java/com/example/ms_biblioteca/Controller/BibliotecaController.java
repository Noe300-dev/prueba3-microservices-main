package com.example.ms_biblioteca.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ms_biblioteca.Model.Biblioteca;
import com.example.ms_biblioteca.Service.BibliotecaService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v1/biblioteca")
public class BibliotecaController {
    @Autowired
    private BibliotecaService serv;
    
    //Listar
    @GetMapping
    @Operation(summary = "obtener todos la biblioteca", description = "obten una lista de todos la biblioteca")
    public List<Biblioteca> listar(){
        return serv.listarBiblioteca();
    }

    //Guardar
    @PostMapping
    @Operation(summary = "crea una nueva biblioteca", description = "creacion de biblioteca")
    public Biblioteca guardar(@RequestBody Biblioteca biblio){
        return serv.guardar(biblio);
    }

    //Actualizar
    @PutMapping("/{id}")
    @Operation(summary = "actualiza una biblioteca", description = "obten una actualizacion de la/s bibliotecas")
    public Biblioteca actualizar(@PathVariable Long id, @RequestBody Biblioteca biblio){
        return serv.actualizarBiblioteca(biblio);
    }

    //Conexiones
    @GetMapping("/completa/{id}")
    @Operation(summary = "obtener todos las bibliotecas completas", description = "obten una lista de las biblioteca completa")
    public Map<String, Object> completa(@PathVariable Long id){
        return serv.obtenerBibliotecaCompleta(id);
    }
    @GetMapping("/{id}")
    @Operation(summary = "busca el Id de la biblioteca", description = "buscar biblioteca")
    public Biblioteca buscar(@PathVariable Long id){
        return serv.buscarPorId(id);
}

}
