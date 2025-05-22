/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author USUARIO
 */
public class TO_BuscMedi_AdminHistMed {

    private String idMedidor;
    private String fechaFabMedidor;
    private String capacidad;
    private String modelo;
    private String marca;
    private String condicion;
    private String diametro;
    private String estado;
    private Long num_inscripcion_ult;

    public TO_BuscMedi_AdminHistMed(String idMedidor, String fechaFabMedidor, String capacidad, String modelo, String marca, String condicion, String diametro, String estado, Long num_inscripcion_ult) {
        this.idMedidor = idMedidor;
        this.fechaFabMedidor = fechaFabMedidor;
        this.capacidad = capacidad;
        this.modelo = modelo;
        this.marca = marca;
        this.condicion = condicion;
        this.diametro = diametro;
        this.estado = estado;
        this.num_inscripcion_ult = num_inscripcion_ult;
    }

    public Long getNum_inscripcion_ult() {
        return num_inscripcion_ult;
    }

    public void setNum_inscripcion_ult(Long num_inscripcion_ult) {
        this.num_inscripcion_ult = num_inscripcion_ult;
    }

    public TO_BuscMedi_AdminHistMed() {
    }

    public String getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        this.condicion = condicion;
    }

    public String getDiametro() {
        return diametro;
    }

    public void setDiametro(String diametro) {
        this.diametro = diametro;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaFabMedidor() {
        return fechaFabMedidor;
    }

    public void setFechaFabMedidor(String fechaFabMedidor) {
        this.fechaFabMedidor = fechaFabMedidor;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
}
