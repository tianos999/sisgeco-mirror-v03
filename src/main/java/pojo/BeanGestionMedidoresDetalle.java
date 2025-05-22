/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author root
 */
@Entity
@NamedNativeQuery(name = "BeanGestionMedidoresDetalle.getDetalleGestionMedidores",
query = "select * from sp_cmed_gestion_medidores_detalle(?,?,?,?,?)",
resultSetMapping = "mappingBeanGestionMedidoresDetalle")
@SqlResultSetMapping(name = "mappingBeanGestionMedidoresDetalle", entities = {
    @EntityResult(entityClass = BeanGestionMedidoresDetalle.class, fields = {
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"), 
        @FieldResult(name = "nombreCliente", column = "nombre_cliente"),         
        @FieldResult(name = "direccion", column = "direccion"), 
        @FieldResult(name = "numMedidor", column = "num_medidor"), 
        @FieldResult(name = "fechaInstalacion", column = "fecha_instalacion"), 
        @FieldResult(name = "diametroMedidor", column = "diametro_medidor"),
        @FieldResult(name = "estadoTomaLectura", column = "estado_toma_lectura")
    })})
public class BeanGestionMedidoresDetalle implements Serializable{
    
    @Id
    private Long numInscripcion;
    private String nombreCliente;
    private String direccion;
    private String numMedidor;
    private String fechaInstalacion;
    private String diametroMedidor;
    private String estadoTomaLectura;

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNumMedidor() {
        return numMedidor;
    }

    public void setNumMedidor(String numMedidor) {
        this.numMedidor = numMedidor;
    }

    public String getFechaInstalacion() {
        return fechaInstalacion;
    }

    public void setFechaInstalacion(String fechaInstalacion) {
        this.fechaInstalacion = fechaInstalacion;
    }

    public String getDiametroMedidor() {
        return diametroMedidor;
    }

    public void setDiametroMedidor(String diametroMedidor) {
        this.diametroMedidor = diametroMedidor;
    }      

    public String getEstadoTomaLectura() {
        return estadoTomaLectura;
    }

    public void setEstadoTomaLectura(String estadoTomaLectura) {
        this.estadoTomaLectura = estadoTomaLectura;
    }
   
}
