package pojo;

import java.io.Serializable;
import java.util.List;
import net.sf.json.JSONArray;
import to.TO_ReciboFacturacionParaSolicitudAplicacion;
//import java.sql.Date;

public class QuejaResolucionSunass implements Serializable {

    private int idcorrtbquejaresolucionsunass;
    private String numero;
    private String anio;
    private String idTipoSalaT;
    private Long idCorrQueja;
    private String fechaEmision;
    private String fechaRecepcion;
    private String visto;
    private String materiaControvertida;
    private String analisis;
    private String observacion;
    private Boolean reingreso;
    private String resolucionSunass;
    private JSONArray resolucionSunassArticulos;
    private String tipoDocumentoQueja;
    List<TO_ReciboFacturacionParaSolicitudAplicacion> listaRecibosFacturacionParaQueja;


    public QuejaResolucionSunass() {
    }

    public int getIdcorrtbquejaresolucionsunass() {
        return idcorrtbquejaresolucionsunass;
    }

    public void setIdcorrtbquejaresolucionsunass(int idcorrtbquejaresolucionsunass) {
        this.idcorrtbquejaresolucionsunass = idcorrtbquejaresolucionsunass;
    }

    public Long getIdCorrQueja() {
        return idCorrQueja;
    }

    public void setIdCorrQueja(Long idCorrQueja) {
        this.idCorrQueja = idCorrQueja;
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

    public List<TO_ReciboFacturacionParaSolicitudAplicacion> getListaRecibosFacturacionParaQueja() {
        return listaRecibosFacturacionParaQueja;
    }

    public void setListaRecibosFacturacionParaQueja(List<TO_ReciboFacturacionParaSolicitudAplicacion> listaRecibosFacturacionParaQueja) {
        this.listaRecibosFacturacionParaQueja = listaRecibosFacturacionParaQueja;
    }

    public String getTipoDocumentoQueja() {
        return tipoDocumentoQueja;
    }

    public void setTipoDocumentoQueja(String tipoDocumentoQueja) {
        this.tipoDocumentoQueja = tipoDocumentoQueja;
    }
    
}
