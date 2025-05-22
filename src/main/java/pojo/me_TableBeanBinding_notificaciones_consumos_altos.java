/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;

@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_notificaciones_consumos_altos.getnotificaciones_consumos",
query = "select * from sp_me_rep_notificaciones_inspecciones(?,?,?,?,?,?)",
resultSetMapping = "mappingMedidcionNotificaciones")
@SqlResultSetMapping(name = "mappingMedidcionNotificaciones", entities = {
    @EntityResult(entityClass = me_TableBeanBinding_notificaciones_consumos_altos.class, fields = {
        @FieldResult(name = "id_corr_notif", column = "id_corr_notif"),
        @FieldResult(name = "num_inscrip", column = "num_inscrip"),
        @FieldResult(name = "nombre", column = "nombre"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "cod_catastral", column = "cod_catastral"),
        @FieldResult(name = "fec_inspeccion", column = "fec_inspeccion"),
        @FieldResult(name = "hora_insp", column = "hora_insp"),
        @FieldResult(name = "mes", column = "mes"),
        @FieldResult(name = "fec_emision", column = "fec_emision"),
        @FieldResult(name = "id_usuar", column = "id_usuar")
    })})
public class me_TableBeanBinding_notificaciones_consumos_altos implements Serializable {

    @Id
    Long id_corr_notif;
    Long num_inscrip;
    String nombre;
    String direccion;
    String cod_catastral;
    String fec_inspeccion;
    String hora_insp;
    String mes;
    @Temporal(javax.persistence.TemporalType.DATE)
    Date fec_emision;
    String id_usuar;

    public me_TableBeanBinding_notificaciones_consumos_altos() {
    }

    public me_TableBeanBinding_notificaciones_consumos_altos(Long id_corr_notif, Long num_inscrip, String nombre, String direccion, String cod_catastral, String fec_inspeccion, String hora_insp, String mes, Date fec_emision, String id_usuar) {
        this.id_corr_notif = id_corr_notif;
        this.num_inscrip = num_inscrip;
        this.nombre = nombre;
        this.direccion = direccion;
        this.cod_catastral = cod_catastral;
        this.fec_inspeccion = fec_inspeccion;
        this.hora_insp = hora_insp;
        this.mes = mes;
        this.fec_emision = fec_emision;
        this.id_usuar = id_usuar;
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

    public Date getFec_emision() {
        return fec_emision;
    }

    public void setFec_emision(Date fec_emision) {
        this.fec_emision = fec_emision;
    }

    public String getFec_inspeccion() {
        return fec_inspeccion;
    }

    public void setFec_inspeccion(String fec_inspeccion) {
        this.fec_inspeccion = fec_inspeccion;
    }

    public String getHora_insp() {
        return hora_insp;
    }

    public void setHora_insp(String hora_insp) {
        this.hora_insp = hora_insp;
    }

    public Long getId_corr_notif() {
        return id_corr_notif;
    }

    public void setId_corr_notif(Long id_corr_notif) {
        this.id_corr_notif = id_corr_notif;
    }

    public String getId_usuar() {
        return id_usuar;
    }

    public void setId_usuar(String id_usuar) {
        this.id_usuar = id_usuar;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(Long num_inscrip) {
        this.num_inscrip = num_inscrip;
    }
}
