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
@NamedNativeQuery(name = "me_TableBeanBinding_DataPadronLecturas.getDataPadronLect",
        query = "select * from sp_me_getdata_padron_lect(?,?,?);",
        resultSetMapping = "mappingMedidcionDataGenerarPadron")
@SqlResultSetMapping(name = "mappingMedidcionDataGenerarPadron", entities = {
	    @EntityResult(entityClass = me_TableBeanBinding_DataPadronLecturas.class, fields = {
                @FieldResult(name = "id_distrito", column = "id_distrito"),
	        @FieldResult(name = "id_ruta_lectura", column = "id_ruta_lectura"),
                @FieldResult(name = "sec_lectura", column = "sec_lectura"),
                @FieldResult(name = "num_inscripcion", column = "num_inscripcion"),
                @FieldResult(name = "nombre_cliente", column = "nombre_cliente"),
                @FieldResult(name = "direccion", column = "direccion"),
                @FieldResult(name = "id_medidor", column = "id_medidor"),
                @FieldResult(name = "sector", column = "sector"),
                @FieldResult(name = "num_grupo", column = "num_grupo"),                
                @FieldResult(name = "cod_catastral", column = "cod_catastral"),
                @FieldResult(name = "tieneConsumoAsignado", column = "vigente")
                
                
            }) })
public class me_TableBeanBinding_DataPadronLecturas implements Serializable {

    private int id_distrito;
    private int id_ruta_lectura;
    private int sec_lectura;
     @Id
    private Long num_inscripcion;
    private String nombre_cliente;
    private String direccion;
    private String id_medidor;
    private int sector ;
    private Integer num_grupo;
    private Boolean tieneConsumoAsignado;
    private String cod_catastral;

    public me_TableBeanBinding_DataPadronLecturas() {
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

   
    public int getId_distrito() {
        return id_distrito;
    }

    public void setId_distrito(int id_distrito) {
        this.id_distrito = id_distrito;
    }

    public String getId_medidor() {
        return id_medidor;
    }

    public void setId_medidor(String id_medidor) {
        this.id_medidor = id_medidor;
    }

    public int getId_ruta_lectura() {
        return id_ruta_lectura;
    }

    public void setId_ruta_lectura(int id_ruta_lectura) {
        this.id_ruta_lectura = id_ruta_lectura;
    }
    public String getNombre_cliente() {
        return nombre_cliente;
    }

    public void setNombre_cliente(String nombre_cliente) {
        this.nombre_cliente = nombre_cliente;
    }

    public Integer getNum_grupo() {
        return num_grupo;
    }

    public void setNum_grupo(Integer num_grupo) {
        this.num_grupo = num_grupo;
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

    public int getSector() {
        return sector;
    }

    public void setSector(int sector) {
        this.sector = sector;
    }

    public Boolean getTieneConsumoAsignado() {
        return tieneConsumoAsignado;
    }

    public void setTieneConsumoAsignado(Boolean tieneConsumoAsignado) {
        this.tieneConsumoAsignado = tieneConsumoAsignado;
    }

    
    

    
   

}
