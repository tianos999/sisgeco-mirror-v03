/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
/**
 *
 * @author pk
 */

@Entity
@NamedNativeQuery(name = "mac_TableBeanBinding_Deudas_Cliente.getDeudasCliente",
query = "select * from sp_mac_buscar_deudas_cliente(?,?)",
resultSetMapping = "mappingMac_DeudaCliente")
@SqlResultSetMapping(name = "mappingMac_DeudaCliente", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_Deudas_Cliente.class, fields = {
        @FieldResult(name = "num_inscripcion", column = "num_inscripcion"),
        @FieldResult(name = "nombre_cliente", column = "nombre_cliente"),
        @FieldResult(name = "direccion_predio", column = "direccion_predio"),
        @FieldResult(name = "cod_catastral", column = "cod_catastral"),
        @FieldResult(name = "monto_deuda", column = "monto_deuda")
    })})
public class mac_TableBeanBinding_Deudas_Cliente implements Serializable{
    @Id
    private BigInteger num_inscripcion;
    private String nombre_cliente;
    private String direccion_predio;    
    private String cod_catastral;
    private BigDecimal monto_deuda;

    public mac_TableBeanBinding_Deudas_Cliente() {
    }

    public BigInteger getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(BigInteger num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

     

    public String getNombre_cliente() {
        return nombre_cliente;
    }

    public void setNombre_cliente(String nombre_cliente) {
        this.nombre_cliente = nombre_cliente;
    }

    public String getDireccion_predio() {
        return direccion_predio;
    }

    public void setDireccion_predio(String direccion_predio) {
        this.direccion_predio = direccion_predio;
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

    public BigDecimal getMonto_deuda() {
        return monto_deuda;
    }

    public void setMonto_deuda(BigDecimal monto_deuda) {
        this.monto_deuda = monto_deuda;
    }

 
}
