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
    @NamedNativeQuery(name = "TableBeanBinding_PlanMantenimiento.getDetalleMante",
        query = "select * from sp_cmed_detalleplanmantenimiento (?);",resultSetMapping = "mapping14"),
     @NamedNativeQuery(name = "TableBeanBinding_PlanMantenimiento.getDetalleMantePagi",
        query = "select * from sp_cmed_getdetalleplanmantenimientopagi (?,?,?);",resultSetMapping = "mapping14")
})
@SqlResultSetMapping(name = "mapping14", entities = {
	    @EntityResult(entityClass = TableBeanBinding_PlanMantenimiento.class, fields = {
	        @FieldResult(name = "numPlanMantenimiento", column = "pnumplan"),
	        @FieldResult(name = "idTipoPlanT", column = "pidtipoplan"),
                @FieldResult(name = "idMedidor", column = "pcodmedidor"),
	        @FieldResult(name = "numInscrip", column = "numincri"),
                @FieldResult(name = "nombre", column = "pnomcliente"),
                @FieldResult(name = "fecha", column = "pfecgene"),
                @FieldResult(name = "desregion", column = "pregi"),
                @FieldResult(name = "deszona", column = "pzona"),
                @FieldResult(name = "direcc", column = "pdireccion"),
                @FieldResult(name = "sector", column = "psectorcom"),
                @FieldResult(name = "desloca", column = "pdesloca"),
                @FieldResult(name = "descalle", column = "pdescalle"),
                @FieldResult(name = "desurba", column = "pdesurba"),
                @FieldResult(name = "desestado", column = "pdesestado"),
                @FieldResult(name = "dessitu", column = "pdessitu"),
                @FieldResult(name = "flagReclamo", column = "pflagreclamo")
            }) })
public class TableBeanBinding_PlanMantenimiento implements Serializable {
//pregi character varying, OUT pzona character varying, OUT pdireccion character varying, OUT psectorcom integer, OUT pdesloca character varying, OUT pdescalle character varying, OUT pdesurba character varying, OUT pdesestado character varying, OUT pdessitu character varying, OUT pflagreclamo
    public TableBeanBinding_PlanMantenimiento(){
        
    }

    public TableBeanBinding_PlanMantenimiento(Integer numPlanMantenimiento, String idTipoPlanT, String idMedidor, String numInscrip, String nombre, String fecha, String deszona, String desregion, String direcc, Integer sector, String desloca, String descalle, String desurba, String desestado, String dessitu, Boolean flagReclamo) {
        this.numPlanMantenimiento = numPlanMantenimiento;
        this.idTipoPlanT = idTipoPlanT;
        this.idMedidor = idMedidor;
        this.numInscrip = numInscrip;
        this.nombre = nombre;
        this.fecha = fecha;
        this.deszona = deszona;
        this.desregion = desregion;
        this.direcc = direcc;
        this.sector = sector;
        this.desloca = desloca;
        this.descalle = descalle;
        this.desurba = desurba;
        this.desestado = desestado;
        this.dessitu = dessitu;
        this.flagReclamo = flagReclamo;
    }
    

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdTipoPlanT() {
        return idTipoPlanT;
    }

    public void setIdTipoPlanT(String idTipoPlanT) {
        this.idTipoPlanT = idTipoPlanT;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumInscrip() {
        return numInscrip;
    }

    public void setNumInscrip(String numInscrip) {
        this.numInscrip = numInscrip;
    }

    public Integer getNumPlanMantenimiento() {
        return numPlanMantenimiento;
    }

    public void setNumPlanMantenimiento(Integer numPlanMantenimiento) {
        this.numPlanMantenimiento = numPlanMantenimiento;
    }

    public String getDescalle() {
        return descalle;
    }

    public void setDescalle(String descalle) {
        this.descalle = descalle;
    }

    public String getDesestado() {
        return desestado;
    }

    public void setDesestado(String desestado) {
        this.desestado = desestado;
    }

    public String getDesloca() {
        return desloca;
    }

    public void setDesloca(String desloca) {
        this.desloca = desloca;
    }

    public String getDesregion() {
        return desregion;
    }

    public void setDesregion(String desregion) {
        this.desregion = desregion;
    }

    public String getDessitu() {
        return dessitu;
    }

    public void setDessitu(String dessitu) {
        this.dessitu = dessitu;
    }

    public String getDesurba() {
        return desurba;
    }

    public void setDesurba(String desurba) {
        this.desurba = desurba;
    }

    public String getDeszona() {
        return deszona;
    }

    public void setDeszona(String deszona) {
        this.deszona = deszona;
    }

    public String getDirecc() {
        return direcc;
    }

    public void setDirecc(String direcc) {
        this.direcc = direcc;
    }

    public Boolean getFlagReclamo() {
        return flagReclamo;
    }

    public void setFlagReclamo(Boolean flagReclamo) {
        this.flagReclamo = flagReclamo;
    }

    public Integer getSector() {
        return sector;
    }

    public void setSector(Integer sector) {
        this.sector = sector;
    }
    
     private Integer numPlanMantenimiento;
     private String idTipoPlanT;
     @Id
    @GeneratedValue
     private String idMedidor;
     private String numInscrip;
     private String nombre;
     private String fecha;
     private String deszona;
     private String desregion;
     private String direcc;
     private Integer sector;
     private String desloca;
     private String descalle;
     private String desurba;
     private String desestado;
     private String dessitu;
     private Boolean flagReclamo;
}
