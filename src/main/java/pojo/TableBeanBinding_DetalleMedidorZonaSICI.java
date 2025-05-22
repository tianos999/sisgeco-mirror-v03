/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQueries({
@NamedNativeQuery(name = "TableBeanBinding_DetalleMedidorZonaSICI.getActualizacionSici1",
        query = "select * from sp_cmed_obteneractualizacionessici( ?,?,?);",resultSetMapping = "mapping9"),
@NamedNativeQuery(name = "TableBeanBinding_DetalleMedidorZonaSICI.getActualizacionSici2",
        query = "select * from sp_cmed_obteneractualizacionessici( ?,?,?,?);",
        resultSetMapping = "mapping9"),
@NamedNativeQuery(name = "TableBeanBinding_DetalleMedidorZonaSICI.getActualizacionSici3",
        query = "select * from sp_cmed_obteneractualizacionessiciporfechainstalacion( ?,?,?,?);",
        resultSetMapping = "mapping9")        
})
@SqlResultSetMapping(name = "mapping9", entities = {
	    @EntityResult(entityClass = TableBeanBinding_DetalleMedidorZonaSICI.class, fields = {
	        @FieldResult(name = "region", column = "pregiono"),
	        @FieldResult(name = "zona", column = "pzonao"),
	        @FieldResult(name = "numInscrip", column = "pnuminscrip"),
                @FieldResult(name = "medidor", column = "pidmedidor"),
                @FieldResult(name = "diametro", column = "pdiametro_t"),
                @FieldResult(name = "fechaInstalacion", column = "pfechainstalacion"),
                @FieldResult(name = "lectura", column = "plect_inicial"),
                @FieldResult(name = "capacidad", column = "pid_capacidad_medidor"),
                @FieldResult(name = "usuario", column = "pnombre"),
                @FieldResult(name = "tipoMov", column = "pid_tipo_mov_t"),
                @FieldResult(name = "fechaProceso", column = "pfechaproceso"),
                @FieldResult(name = "rutaLectura", column = "prutaLectura"),
                @FieldResult(name = "num", column = "pnum_detalle")
            }) })
public class TableBeanBinding_DetalleMedidorZonaSICI implements Serializable {
    
     private int region;
     private int  zona;
     private String  numInscrip;     
     private String medidor;
     private String diametro;
     private String fechaInstalacion;
     private int lectura;
     private String capacidad;
     private String usuario;
     private String tipoMov;
     private String fechaProceso;
     private String rutaLectura;
     @Id
     @GeneratedValue     
     private int num;

    public TableBeanBinding_DetalleMedidorZonaSICI(){
        
    }
    public TableBeanBinding_DetalleMedidorZonaSICI(int region, int zona, String numInscrip, String medidor, String diametro, String fechaInstalacion, int lectura, String capacidad, String usuario, String tipoMov, String fechaProceso, String rutaLec) {
        this.region = region;//
        this.zona = zona;//
        this.numInscrip = numInscrip;
        this.medidor = medidor;//
        this.diametro = diametro;
        this.fechaInstalacion = fechaInstalacion;//
        this.lectura = lectura;//
        this.capacidad = capacidad;
        this.usuario = usuario;
        this.tipoMov = tipoMov;//
        this.fechaProceso = fechaProceso;//
        this.rutaLectura = rutaLec;
    }

    public String getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }

    public String getDiametro() {
        return diametro;
    }

    public void setDiametro(String diametro) {
        this.diametro = diametro;
    }

    public String getFechaInstalacion() {
        return fechaInstalacion;
    }

    public void setFechaInstalacion(String fechaInstalacion) {
        this.fechaInstalacion = fechaInstalacion;
    }

    public String getFechaProceso() {
        return fechaProceso;
    }

    public void setFechaProceso(String fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    public int getLectura() {
        return lectura;
    }

    public void setLectura(int lectura) {
        this.lectura = lectura;
    }

    public String getMedidor() {
        return medidor;
    }

    public void setMedidor(String medidor) {
        this.medidor = medidor;
    }

    public String getNumInscrip() {
        return numInscrip;
    }

    public void setNumInscrip(String numInscrip) {
        this.numInscrip = numInscrip;
    }

    public int getRegion() {
        return region;
    }

    public void setRegion(int region) {
        this.region = region;
    }

    public String getTipoMov() {
        return tipoMov;
    }

    public void setTipoMov(String tipoMov) {
        this.tipoMov = tipoMov;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public int getZona() {
        return zona;
    }

    public void setZona(int zona) {
        this.zona = zona;
    }

    public String getRutaLectura() {
        return rutaLectura;
    }

    public void setRutaLectura(String rutaLectura) {
        this.rutaLectura = rutaLectura;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }   
    
}
