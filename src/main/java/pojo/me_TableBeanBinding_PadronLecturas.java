/*
 * To change this template, choose Tools | Templates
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

@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_PadronLecturas.getPrevioPadronLect",
        query = "select * from sp_me_previospadron_lect(?,?,?,?);",
        resultSetMapping = "mappingMedidcionPreviosPadron")
@SqlResultSetMapping(name = "mappingMedidcionPreviosPadron", entities = {
	    @EntityResult(entityClass = me_TableBeanBinding_PadronLecturas.class, fields = {
	        @FieldResult(name = "sec_lectura", column = "sec_lectura"),
                @FieldResult(name = "num_inscripcion", column = "num_inscrip"),
                @FieldResult(name = "nombre_cliente", column = "nombre_cliente"),
                @FieldResult(name = "direccion", column = "direccion"),
                @FieldResult(name = "id_medidor", column = "id_medi")
                
            }) })
public class me_TableBeanBinding_PadronLecturas implements Serializable {

   
    
    private int sec_lectura;
     @Id
    private Long num_inscripcion;
    private String nombre_cliente;
    private String direccion;
    private String id_medidor;

    public me_TableBeanBinding_PadronLecturas() {
    }

    public me_TableBeanBinding_PadronLecturas(int sec_lectura, Long num_inscripcion, String nombre_cliente, String direccion, String id_medidor) {
        this.sec_lectura = sec_lectura;
        this.num_inscripcion = num_inscripcion;
        this.nombre_cliente = nombre_cliente;
        this.direccion = direccion;
        this.id_medidor = id_medidor;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getId_medidor() {
        return id_medidor;
    }

    public void setId_medidor(String id_medidor) {
        this.id_medidor = id_medidor;
    }

    public String getNombre_cliente() {
        return nombre_cliente;
    }

    public void setNombre_cliente(String nombre_cliente) {
        this.nombre_cliente = nombre_cliente;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public int getSec_lectura() {
        return sec_lectura;
    }

    public void setSec_lectura(int sec_lectura) {
        this.sec_lectura = sec_lectura;
    }

    

}
