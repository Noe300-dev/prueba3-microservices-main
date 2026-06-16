package com.example.ms_factorizacion.Controller;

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

import com.example.ms_factorizacion.Model.Factura;
import com.example.ms_factorizacion.Service.FacturaService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v1/factura")
public class FacturaController {
    @Autowired
    private FacturaService serv;

    // Listar
    @GetMapping
    @Operation(summary = "obtener todas las facturas", description = "obten una lista de todas las facturas")
    public List<Factura> listar(){
        return serv.listarFactura();
    }

    //Guardar
    @PostMapping
    @Operation(summary = "crea un nueva factura", description = "creacion de factura")
    public Factura guardar(@RequestBody Factura fac){
        return serv.guardarFactura(fac);
    }

    //Actualizar
    @PutMapping("/{id}")
    @Operation(summary = "actualiza el id de una factura", description = "obten una actualizacion de todas las facturas")
    public Factura actualizar(@PathVariable Long id, @RequestBody Factura fac){
        return serv.actualizarFactura(fac);
    }
    //buscar por Id
    @GetMapping("/{id}")
    @Operation(summary = "busca el Id de una factura", description = "buscar factura")
    public Factura buscar(@PathVariable Long id){
        return serv.buscarPorId(id);
}

    //Metodo pago
    @GetMapping("/metodo/{metodo}")
    public List<Factura> metodo(@PathVariable String metodo){
        return serv.metodoPago(metodo);
    }

    //Conexion
    @GetMapping("/completa/{id}")
    @Operation(summary = "obtener la factura completa", description = "obten una lista de la factura")
    public Map<String, Object> completa(@PathVariable Long id){
        return serv.obtenerFacturaCompleta(id);
    }

}
