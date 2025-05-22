/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.pojo;

import to.*;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author denyl
 */
public class TO_FichaCatastralListas_Otass implements Serializable{
    
    // DATOS DEL CLIENTE
    List<TO_ObjetoTipo> listaTipoDocumento;
    List<TO_ObjetoTipo> listaTipoResponsable;
    // DATOS DEL PREDIO
    List<TO_Provincia> listaProvincias;
    List<TO_ObjetoTipo> listaEstadoPredio;
    List<TO_ObjetoTipo> listaTipoPropiedad;
    List<TO_ObjetoTipo> listaSituacionPredio;
    List<TO_ObjetoTipo> listaTipoMaterialConstruccion;    
    List<TO_ObjetoTipo> listaTipoReservorio;    
    List<TO_ObjetoTipo> listaTipoAbasteAgua;    
    List<TO_ObjetoTipo> listaTipoColectorDesague;    
    List<TO_ObjetoTipo> listaTipoHuertoJardin;    
    // DATOS DEL SUMINISTRO
    List<TO_ObjetoTipo> listaTipoObservacionSuministroT;
    List<TO_ObjetoTipo> listaTipoSuministro;    
    List<TO_ObjetoTipo> listaCategorias;    
    List<TO_ObjetoTipo> listaTipoServicio;  
    // DATOS UNIDADES DE USO
    List<TO_ObjetoTipo> listaCIIU;    
    // DATOS DEL MEDIDOR
    List<TO_ObjetoTipo> listaDiametroMedidor;  
    List<TO_ObjetoTipo> listaEstadoMedidor;  
    List<TO_ObjetoTipo> listaLlavesPasoMedidor;  
    List<TO_ObjetoTipo> listaSeguridadMedidor;  
    List<TO_ObjetoTipo> listaPosicionMedidor;  
    List<TO_ObjetoTipo> listaMarcaMedidor;      
    // DATOS VMA
    List<TO_ObjetoTipo> listaTipoLocalizacion;  // PARA TRAMPA GRASA Y PUNTO MUESTREO
    // DATOS DE CONEXION AGUA
    List<TO_ObjetoTipo> listaSituacionConAgua;
    List<TO_ObjetoTipo> listaSituacionCajaAgua;
    List<TO_ObjetoTipo> listaUbicacionConCajaAgua;
    List<TO_ObjetoTipo> listaDiametroConAgua;
    List<TO_ObjetoTipo> listaMarcoTapaConAgua;
    List<TO_ObjetoTipo> listaMaterialCajaConAgua;
    List<TO_ObjetoTipo> listaMaterialesMarcoTapaConAgua;
    List<TO_ObjetoTipo> listaEstadoMarcoTapaConAgua;
    List<TO_ObjetoTipo> listaMaterialConagua;
    List<TO_ObjetoTipo> listaEstadoCajaAgua;
    List<TO_ObjetoTipo> listaExistenFugasConAgua;
    // DATOS DE CONEXION DESAGUE
    List<TO_ObjetoTipo> listaSituacionConDesague; // = listaSituacionConAgua
    List<TO_ObjetoTipo> listaUbicacionCajaConDesa;
    List<TO_ObjetoTipo> listaDiametroConDesa;
    List<TO_ObjetoTipo> listaMarcoTapaConDesague; // = listaMarcoTapaConAgua
    List<TO_ObjetoTipo> listaMaterialCajaConDesa;
    List<TO_ObjetoTipo> listaMaterialTapaConDesa;
    List<TO_ObjetoTipo> listaEstadoTapaConDesa;
    List<TO_ObjetoTipo> listaEstadoCajaDesague;
    // DATOS COMPLEMENTARIOS
    List<TO_ObjetoTipo> listaRespuestaBasica; // PISTA, VEREDA, PISCINA, 1. CONEXIÓN DE AGUA CONECTADA AL INTERIOR, 2. CONEXIÓN DE DESAGUE CONECTADA AL INTERIOR, 3. LA CASA U HOGAR TAMBIÉN SIRVE PARA NEGOCIO, 4. ÁREA DONDE ESTA EL NEGOCIO TIENE PUNTO AGUA
    List<TO_ObjetoTipo> listaTipoMaterialPista;
    List<TO_ObjetoTipo> listaNivelPresionConAgua;

    public List<TO_ObjetoTipo> getListaTipoDocumento() {
        return listaTipoDocumento;
    }

    public void setListaTipoDocumento(List<TO_ObjetoTipo> listaTipoDocumento) {
        this.listaTipoDocumento = listaTipoDocumento;
    }

    public List<TO_ObjetoTipo> getListaTipoResponsable() {
        return listaTipoResponsable;
    }

    public void setListaTipoResponsable(List<TO_ObjetoTipo> listaTipoResponsable) {
        this.listaTipoResponsable = listaTipoResponsable;
    }

    public List<TO_Provincia> getListaProvincias() {
        return listaProvincias;
    }

    public void setListaProvincias(List<TO_Provincia> listaProvincias) {
        this.listaProvincias = listaProvincias;
    }

    public List<TO_ObjetoTipo> getListaEstadoPredio() {
        return listaEstadoPredio;
    }

    public void setListaEstadoPredio(List<TO_ObjetoTipo> listaEstadoPredio) {
        this.listaEstadoPredio = listaEstadoPredio;
    }

    public List<TO_ObjetoTipo> getListaTipoPropiedad() {
        return listaTipoPropiedad;
    }

    public void setListaTipoPropiedad(List<TO_ObjetoTipo> listaTipoPropiedad) {
        this.listaTipoPropiedad = listaTipoPropiedad;
    }

    public List<TO_ObjetoTipo> getListaSituacionPredio() {
        return listaSituacionPredio;
    }

    public void setListaSituacionPredio(List<TO_ObjetoTipo> listaSituacionPredio) {
        this.listaSituacionPredio = listaSituacionPredio;
    }

    public List<TO_ObjetoTipo> getListaTipoMaterialConstruccion() {
        return listaTipoMaterialConstruccion;
    }

    public void setListaTipoMaterialConstruccion(List<TO_ObjetoTipo> listaTipoMaterialConstruccion) {
        this.listaTipoMaterialConstruccion = listaTipoMaterialConstruccion;
    }

    public List<TO_ObjetoTipo> getListaTipoReservorio() {
        return listaTipoReservorio;
    }

    public void setListaTipoReservorio(List<TO_ObjetoTipo> listaTipoReservorio) {
        this.listaTipoReservorio = listaTipoReservorio;
    }

    public List<TO_ObjetoTipo> getListaTipoAbasteAgua() {
        return listaTipoAbasteAgua;
    }

    public void setListaTipoAbasteAgua(List<TO_ObjetoTipo> listaTipoAbasteAgua) {
        this.listaTipoAbasteAgua = listaTipoAbasteAgua;
    }

    public List<TO_ObjetoTipo> getListaTipoColectorDesague() {
        return listaTipoColectorDesague;
    }

    public void setListaTipoColectorDesague(List<TO_ObjetoTipo> listaTipoColectorDesague) {
        this.listaTipoColectorDesague = listaTipoColectorDesague;
    }

    public List<TO_ObjetoTipo> getListaTipoHuertoJardin() {
        return listaTipoHuertoJardin;
    }

    public void setListaTipoHuertoJardin(List<TO_ObjetoTipo> listaTipoHuertoJardin) {
        this.listaTipoHuertoJardin = listaTipoHuertoJardin;
    }

    public List<TO_ObjetoTipo> getListaTipoSuministro() {
        return listaTipoSuministro;
    }

    public void setListaTipoSuministro(List<TO_ObjetoTipo> listaTipoSuministro) {
        this.listaTipoSuministro = listaTipoSuministro;
    }

    public List<TO_ObjetoTipo> getListaCategorias() {
        return listaCategorias;
    }

    public void setListaCategorias(List<TO_ObjetoTipo> listaCategorias) {
        this.listaCategorias = listaCategorias;
    }

    public List<TO_ObjetoTipo> getListaTipoServicio() {
        return listaTipoServicio;
    }

    public void setListaTipoServicio(List<TO_ObjetoTipo> listaTipoServicio) {
        this.listaTipoServicio = listaTipoServicio;
    }

    public List<TO_ObjetoTipo> getListaCIIU() {
        return listaCIIU;
    }

    public void setListaCIIU(List<TO_ObjetoTipo> listaCIIU) {
        this.listaCIIU = listaCIIU;
    }

    public List<TO_ObjetoTipo> getListaDiametroMedidor() {
        return listaDiametroMedidor;
    }

    public void setListaDiametroMedidor(List<TO_ObjetoTipo> listaDiametroMedidor) {
        this.listaDiametroMedidor = listaDiametroMedidor;
    }

    public List<TO_ObjetoTipo> getListaEstadoMedidor() {
        return listaEstadoMedidor;
    }

    public void setListaEstadoMedidor(List<TO_ObjetoTipo> listaEstadoMedidor) {
        this.listaEstadoMedidor = listaEstadoMedidor;
    }

    public List<TO_ObjetoTipo> getListaLlavesPasoMedidor() {
        return listaLlavesPasoMedidor;
    }

    public void setListaLlavesPasoMedidor(List<TO_ObjetoTipo> listaLlavesPasoMedidor) {
        this.listaLlavesPasoMedidor = listaLlavesPasoMedidor;
    }

    public List<TO_ObjetoTipo> getListaSeguridadMedidor() {
        return listaSeguridadMedidor;
    }

    public void setListaSeguridadMedidor(List<TO_ObjetoTipo> listaSeguridadMedidor) {
        this.listaSeguridadMedidor = listaSeguridadMedidor;
    }

    public List<TO_ObjetoTipo> getListaPosicionMedidor() {
        return listaPosicionMedidor;
    }

    public void setListaPosicionMedidor(List<TO_ObjetoTipo> listaPosicionMedidor) {
        this.listaPosicionMedidor = listaPosicionMedidor;
    }

    public List<TO_ObjetoTipo> getListaMarcaMedidor() {
        return listaMarcaMedidor;
    }

    public void setListaMarcaMedidor(List<TO_ObjetoTipo> listaMarcaMedidor) {
        this.listaMarcaMedidor = listaMarcaMedidor;
    }

    public List<TO_ObjetoTipo> getListaTipoLocalizacion() {
        return listaTipoLocalizacion;
    }

    public void setListaTipoLocalizacion(List<TO_ObjetoTipo> listaTipoLocalizacion) {
        this.listaTipoLocalizacion = listaTipoLocalizacion;
    }

    public List<TO_ObjetoTipo> getListaSituacionConAgua() {
        return listaSituacionConAgua;
    }

    public void setListaSituacionConAgua(List<TO_ObjetoTipo> listaSituacionConAgua) {
        this.listaSituacionConAgua = listaSituacionConAgua;
    }

    public List<TO_ObjetoTipo> getListaSituacionCajaAgua() {
        return listaSituacionCajaAgua;
    }

    public void setListaSituacionCajaAgua(List<TO_ObjetoTipo> listaSituacionCajaAgua) {
        this.listaSituacionCajaAgua = listaSituacionCajaAgua;
    }

    public List<TO_ObjetoTipo> getListaUbicacionConCajaAgua() {
        return listaUbicacionConCajaAgua;
    }

    public void setListaUbicacionConCajaAgua(List<TO_ObjetoTipo> listaUbicacionConCajaAgua) {
        this.listaUbicacionConCajaAgua = listaUbicacionConCajaAgua;
    }

    public List<TO_ObjetoTipo> getListaDiametroConAgua() {
        return listaDiametroConAgua;
    }

    public void setListaDiametroConAgua(List<TO_ObjetoTipo> listaDiametroConAgua) {
        this.listaDiametroConAgua = listaDiametroConAgua;
    }

    public List<TO_ObjetoTipo> getListaMarcoTapaConAgua() {
        return listaMarcoTapaConAgua;
    }

    public void setListaMarcoTapaConAgua(List<TO_ObjetoTipo> listaMarcoTapaConAgua) {
        this.listaMarcoTapaConAgua = listaMarcoTapaConAgua;
    }

    public List<TO_ObjetoTipo> getListaMaterialCajaConAgua() {
        return listaMaterialCajaConAgua;
    }

    public void setListaMaterialCajaConAgua(List<TO_ObjetoTipo> listaMaterialCajaConAgua) {
        this.listaMaterialCajaConAgua = listaMaterialCajaConAgua;
    }

    public List<TO_ObjetoTipo> getListaMaterialesMarcoTapaConAgua() {
        return listaMaterialesMarcoTapaConAgua;
    }

    public void setListaMaterialesMarcoTapaConAgua(List<TO_ObjetoTipo> listaMaterialesMarcoTapaConAgua) {
        this.listaMaterialesMarcoTapaConAgua = listaMaterialesMarcoTapaConAgua;
    }

    public List<TO_ObjetoTipo> getListaEstadoMarcoTapaConAgua() {
        return listaEstadoMarcoTapaConAgua;
    }

    public void setListaEstadoMarcoTapaConAgua(List<TO_ObjetoTipo> listaEstadoMarcoTapaConAgua) {
        this.listaEstadoMarcoTapaConAgua = listaEstadoMarcoTapaConAgua;
    }

    public List<TO_ObjetoTipo> getListaMaterialConagua() {
        return listaMaterialConagua;
    }

    public void setListaMaterialConagua(List<TO_ObjetoTipo> listaMaterialConagua) {
        this.listaMaterialConagua = listaMaterialConagua;
    }

    public List<TO_ObjetoTipo> getListaEstadoCajaAgua() {
        return listaEstadoCajaAgua;
    }

    public void setListaEstadoCajaAgua(List<TO_ObjetoTipo> listaEstadoCajaAgua) {
        this.listaEstadoCajaAgua = listaEstadoCajaAgua;
    }

    public List<TO_ObjetoTipo> getListaExistenFugasConAgua() {
        return listaExistenFugasConAgua;
    }

    public void setListaExistenFugasConAgua(List<TO_ObjetoTipo> listaExistenFugasConAgua) {
        this.listaExistenFugasConAgua = listaExistenFugasConAgua;
    }

    public List<TO_ObjetoTipo> getListaSituacionConDesague() {
        return listaSituacionConDesague;
    }

    public void setListaSituacionConDesague(List<TO_ObjetoTipo> listaSituacionConDesague) {
        this.listaSituacionConDesague = listaSituacionConDesague;
    }

    public List<TO_ObjetoTipo> getListaUbicacionCajaConDesa() {
        return listaUbicacionCajaConDesa;
    }

    public void setListaUbicacionCajaConDesa(List<TO_ObjetoTipo> listaUbicacionCajaConDesa) {
        this.listaUbicacionCajaConDesa = listaUbicacionCajaConDesa;
    }

    public List<TO_ObjetoTipo> getListaDiametroConDesa() {
        return listaDiametroConDesa;
    }

    public void setListaDiametroConDesa(List<TO_ObjetoTipo> listaDiametroConDesa) {
        this.listaDiametroConDesa = listaDiametroConDesa;
    }

    public List<TO_ObjetoTipo> getListaMarcoTapaConDesague() {
        return listaMarcoTapaConDesague;
    }

    public void setListaMarcoTapaConDesague(List<TO_ObjetoTipo> listaMarcoTapaConDesague) {
        this.listaMarcoTapaConDesague = listaMarcoTapaConDesague;
    }

    public List<TO_ObjetoTipo> getListaMaterialCajaConDesa() {
        return listaMaterialCajaConDesa;
    }

    public void setListaMaterialCajaConDesa(List<TO_ObjetoTipo> listaMaterialCajaConDesa) {
        this.listaMaterialCajaConDesa = listaMaterialCajaConDesa;
    }

    public List<TO_ObjetoTipo> getListaMaterialTapaConDesa() {
        return listaMaterialTapaConDesa;
    }

    public void setListaMaterialTapaConDesa(List<TO_ObjetoTipo> listaMaterialTapaConDesa) {
        this.listaMaterialTapaConDesa = listaMaterialTapaConDesa;
    }

    public List<TO_ObjetoTipo> getListaEstadoTapaConDesa() {
        return listaEstadoTapaConDesa;
    }

    public void setListaEstadoTapaConDesa(List<TO_ObjetoTipo> listaEstadoTapaConDesa) {
        this.listaEstadoTapaConDesa = listaEstadoTapaConDesa;
    }

    public List<TO_ObjetoTipo> getListaEstadoCajaDesague() {
        return listaEstadoCajaDesague;
    }

    public void setListaEstadoCajaDesague(List<TO_ObjetoTipo> listaEstadoCajaDesague) {
        this.listaEstadoCajaDesague = listaEstadoCajaDesague;
    }

    public List<TO_ObjetoTipo> getListaRespuestaBasica() {
        return listaRespuestaBasica;
    }

    public void setListaRespuestaBasica(List<TO_ObjetoTipo> listaRespuestaBasica) {
        this.listaRespuestaBasica = listaRespuestaBasica;
    }

    public List<TO_ObjetoTipo> getListaTipoMaterialPista() {
        return listaTipoMaterialPista;
    }

    public void setListaTipoMaterialPista(List<TO_ObjetoTipo> listaTipoMaterialPista) {
        this.listaTipoMaterialPista = listaTipoMaterialPista;
    }

    public List<TO_ObjetoTipo> getListaNivelPresionConAgua() {
        return listaNivelPresionConAgua;
    }

    public void setListaNivelPresionConAgua(List<TO_ObjetoTipo> listaNivelPresionConAgua) {
        this.listaNivelPresionConAgua = listaNivelPresionConAgua;
    }
    
}
