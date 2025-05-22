package pojo;

import java.io.Serializable;
import java.util.Date;
import net.sf.json.JSONArray;
//import java.sql.Date;

public class RecursoApelacionResolucionSunass implements Serializable{
    
    private int idcorrtbrecursoapelacionresolucionsunass;
    private String numero;
    private String anio;
    private String idTipoSalaT;
    private Long id_corr_recurso_apelacion;
    private String fechaEmision;
    private String fechaRecepcion;
    private String visto;
    private String materiaControvertida;
    private String analisis;
    private String observacion;
    private Boolean reingreso;
    private String resolucionSunass;
    private Date fechaHoraInicioAtencion;
    private JSONArray resolucionSunassArticulos;
    
    
    public RecursoApelacionResolucionSunass(){}

    public int getIdcorrtbrecursoapelacionresolucionsunass() {
        return idcorrtbrecursoapelacionresolucionsunass;
    }

    public void setIdcorrtbrecursoapelacionresolucionsunass(int idcorrtbrecursoapelacionresolucionsunass) {
        this.idcorrtbrecursoapelacionresolucionsunass = idcorrtbrecursoapelacionresolucionsunass;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    public String getAnalisis() {
        return analisis;
    }

    public void setAnalisis(String analisis) {
        this.analisis = analisis;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Long getId_corr_recurso_apelacion() {
        return id_corr_recurso_apelacion;
    }

    public void setId_corr_recurso_apelacion(Long id_corr_recurso_apelacion) {
        this.id_corr_recurso_apelacion = id_corr_recurso_apelacion;
    }

    public JSONArray getResolucionSunassArticulos() {
        return resolucionSunassArticulos;
    }

    public void setResolucionSunassArticulos(JSONArray resolucionSunassArticulos) {
        this.resolucionSunassArticulos = resolucionSunassArticulos;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getIdTipoSalaT() {
        return idTipoSalaT;
    }

    public void setIdTipoSalaT(String idTipoSalaT) {
        this.idTipoSalaT = idTipoSalaT;
    }

    public String getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(String fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public String getVisto() {
        return visto;
    }

    public void setVisto(String visto) {
        this.visto = visto;
    }

    public String getMateriaControvertida() {
        return materiaControvertida;
    }

    public void setMateriaControvertida(String materiaControvertida) {
        this.materiaControvertida = materiaControvertida;
    }

    public Boolean getReingreso() {
        return reingreso;
    }

    public void setReingreso(Boolean reingreso) {
        this.reingreso = reingreso;
    }

    public String getResolucionSunass() {
        return resolucionSunass;
    }

    public void setResolucionSunass(String resolucionSunass) {
        this.resolucionSunass = resolucionSunass;
    }

    public Date getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(Date fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }
    
}
