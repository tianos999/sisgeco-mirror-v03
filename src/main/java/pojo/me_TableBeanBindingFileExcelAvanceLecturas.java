/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author kelly
 */
public class me_TableBeanBindingFileExcelAvanceLecturas {

    private long idHistoricoLecturas;
    private long numInscripcion;
    private String codCatastral;
    private String direccion;
    private String nombre;
    private String categoria;
    private String idMedidor;
    private Integer lectura;
    private Integer lecturaParalela;
    private String fechaLectura;
    private String codObservacion;
    private String codLectura;
    private boolean impedimento;
    private Integer ruta;
    private Integer sector;
    private String medidorEncontrado;

    public Integer getRuta() {
        return ruta;
    }

    public void setRuta(Integer ruta) {
        this.ruta = ruta;
    }

    public String getCodLectura() {
        return codLectura;
    }

    public void setCodLectura(String codLectura) {
        this.codLectura = codLectura;
    }

    public boolean isImpedimento() {
        return impedimento;
    }

    public void setImpedimento(boolean impedimento) {
        this.impedimento = impedimento;
    }    

    public long getIdHistoricoLecturas() {
        return idHistoricoLecturas;
    }

    public void setIdHistoricoLecturas(long idHistoricoLecturas) {
        this.idHistoricoLecturas = idHistoricoLecturas;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(String fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public void setCodObservacion(String codObservacion) {
        this.codObservacion = codObservacion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setLectura(Integer lectura) {
        this.lectura = lectura;
    }

    public void setLecturaParalela(Integer lecturaParalela) {
        this.lecturaParalela = lecturaParalela;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public String getCodObservacion() {
        return codObservacion;
    }

    public String getDireccion() {
        return direccion;
    }

    public Integer getLectura() {
        return lectura;
    }

    public Integer getLecturaParalela() {
        return lecturaParalela;
    }

    public String getNombre() {
        return nombre;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public String getMedidorEncontrado() {
        return medidorEncontrado;
    }

    public void setMedidorEncontrado(String medidorEncontrado) {
        this.medidorEncontrado = medidorEncontrado;
    }

    public Integer getSector() {
        return sector;
    }

    public void setSector(Integer sector) {
        this.sector = sector;
    }
}
