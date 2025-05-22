/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author pablojesus
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_App_Gotita_Cliente.sp_app_gotita_cliente",
query = "select * from sp_app_gotita_cliente(?);",
resultSetMapping = "mapping_TableBeanBinding_App_Gotita_Cliente")
@SqlResultSetMapping(name = "mapping_TableBeanBinding_App_Gotita_Cliente", entities = {@EntityResult(entityClass = TableBeanBinding_App_Gotita_Cliente.class)})
public class TableBeanBinding_App_Gotita_Cliente implements Serializable {
   
    private String codsuc;
    private String codsector;
    @Id
    private Long nroinscripcion;
    private String razon_social;
    private String categoria;
    private String direccion;
    private String uu;
    private String estadoconexion;
    private String medidor;
    private String fechareg;
    private String lecturaultima;
    private String lecturapromedio;
    private String tipfac;
    private String tiposer;
    private String tipopredio;
    private String ult_fc;
    private String total;
    private String consumo;
    private String fechaemision;
    private String fechavencnormal;
    private String fechacorte;

    public TableBeanBinding_App_Gotita_Cliente() {
    }

    public String getCodsuc() {
        return codsuc;
    }

    public void setCodsuc(String codsuc) {
        this.codsuc = codsuc;
    }

    public String getCodsector() {
        return codsector;
    }

    public void setCodsector(String codsector) {
        this.codsector = codsector;
    }

    public Long getNroinscripcion() {
        return nroinscripcion;
    }

    public void setNroinscripcion(Long nroinscripcion) {
        this.nroinscripcion = nroinscripcion;
    }

    public String getRazon_social() {
        return razon_social;
    }

    public void setRazon_social(String razon_social) {
        this.razon_social = razon_social;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getUu() {
        return uu;
    }

    public void setUu(String uu) {
        this.uu = uu;
    }

    public String getEstadoconexion() {
        return estadoconexion;
    }

    public void setEstadoconexion(String estadoconexion) {
        this.estadoconexion = estadoconexion;
    }

    public String getMedidor() {
        return medidor;
    }

    public void setMedidor(String medidor) {
        this.medidor = medidor;
    }

    public String getFechareg() {
        return fechareg;
    }

    public void setFechareg(String fechareg) {
        this.fechareg = fechareg;
    }

    public String getLecturaultima() {
        return lecturaultima;
    }

    public void setLecturaultima(String lecturaultima) {
        this.lecturaultima = lecturaultima;
    }

    public String getLecturapromedio() {
        return lecturapromedio;
    }

    public void setLecturapromedio(String lecturapromedio) {
        this.lecturapromedio = lecturapromedio;
    }

    public String getTipfac() {
        return tipfac;
    }

    public void setTipfac(String tipfac) {
        this.tipfac = tipfac;
    }

    public String getTiposer() {
        return tiposer;
    }

    public void setTiposer(String tiposer) {
        this.tiposer = tiposer;
    }

    public String getTipopredio() {
        return tipopredio;
    }

    public void setTipopredio(String tipopredio) {
        this.tipopredio = tipopredio;
    }

    public String getUlt_fc() {
        return ult_fc;
    }

    public void setUlt_fc(String ult_fc) {
        this.ult_fc = ult_fc;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getConsumo() {
        return consumo;
    }

    public void setConsumo(String consumo) {
        this.consumo = consumo;
    }

    public String getFechaemision() {
        return fechaemision;
    }

    public void setFechaemision(String fechaemision) {
        this.fechaemision = fechaemision;
    }

    public String getFechavencnormal() {
        return fechavencnormal;
    }

    public void setFechavencnormal(String fechavencnormal) {
        this.fechavencnormal = fechavencnormal;
    }

    public String getFechacorte() {
        return fechacorte;
    }

    public void setFechacorte(String fechacorte) {
        this.fechacorte = fechacorte;
    }
    
    
}
