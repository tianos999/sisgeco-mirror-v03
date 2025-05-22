/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author Luis Gabriel
 */
public class TO_ControlCalidadPuntos implements Serializable {

    private String idCodigoPunto;
    private String idCategoriaPuntoT;
    private int idZonal;
    private String descZonal;
    private int idLocalidad;
    private String descLocalidad;
    private int idProvincia;
    private String descProvincia;
    private int idDistrito;
    private String descDistrito;
    private long numSectorComercial;
    private long numSectorAgua;
    private long numInscripcion;
    private String descripcion;
    private String direccion;
    private String codigoSiccal;
    private String codigoSunass;

    public TO_ControlCalidadPuntos() {
    }

    public TO_ControlCalidadPuntos(String idCodigoPunto, String idCategoriaPuntoT, int idZonal, String descZonal, int idLocalidad, String descLocalidad, int idProvincia, String descProvincia, int idDistrito, String descDistrito, long numSectorComercial, long numSectorAgua, long numInscripcion, String descripcion, String direccion, String codigoSiccal, String codigoSunass) {
        this.idCodigoPunto = idCodigoPunto;
        this.idCategoriaPuntoT = idCategoriaPuntoT;
        this.idZonal = idZonal;
        this.descZonal = descZonal;
        this.idLocalidad = idLocalidad;
        this.descLocalidad = descLocalidad;
        this.idProvincia = idProvincia;
        this.descProvincia = descProvincia;
        this.idDistrito = idDistrito;
        this.descDistrito = descDistrito;
        this.numSectorComercial = numSectorComercial;
        this.numSectorAgua = numSectorAgua;
        this.numInscripcion = numInscripcion;
        this.descripcion = descripcion;
        this.direccion = direccion;
        this.codigoSiccal = codigoSiccal;
        this.codigoSunass = codigoSunass;
    }

    public String getIdCodigoPunto() {
        return idCodigoPunto;
    }

    public void setIdCodigoPunto(String idCodigoPunto) {
        this.idCodigoPunto = idCodigoPunto;
    }

    public String getIdCategoriaPuntoT() {
        return idCategoriaPuntoT;
    }

    public void setIdCategoriaPuntoT(String idCategoriaPuntoT) {
        this.idCategoriaPuntoT = idCategoriaPuntoT;
    }

    public int getIdZonal() {
        return idZonal;
    }

    public void setIdZonal(int idZonal) {
        this.idZonal = idZonal;
    }

    public String getDescZonal() {
        return descZonal;
    }

    public void setDescZonal(String descZonal) {
        this.descZonal = descZonal;
    }

    public int getIdLocalidad() {
        return idLocalidad;
    }

    public void setIdLocalidad(int idLocalidad) {
        this.idLocalidad = idLocalidad;
    }

    public String getDescLocalidad() {
        return descLocalidad;
    }

    public void setDescLocalidad(String descLocalidad) {
        this.descLocalidad = descLocalidad;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public long getNumSectorComercial() {
        return numSectorComercial;
    }

    public void setNumSectorComercial(long numSectorComercial) {
        this.numSectorComercial = numSectorComercial;
    }

    public long getNumSectorAgua() {
        return numSectorAgua;
    }

    public void setNumSectorAgua(long numSectorAgua) {
        this.numSectorAgua = numSectorAgua;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCodigoSiccal() {
        return codigoSiccal;
    }

    public void setCodigoSiccal(String codigoSiccal) {
        this.codigoSiccal = codigoSiccal;
    }

    public String getCodigoSunass() {
        return codigoSunass;
    }

    public void setCodigoSunass(String codigoSunass) {
        this.codigoSunass = codigoSunass;
    }

}
