/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadAguasResiduales;
import comercial.entity.TbFactibilidadCroquis;
import comercial.entity.TbFactibilidadDatosTecnicos;
import comercial.entity.TbFactibilidadEspeciales;
import comercial.entity.TbFactibilidadMat;
import comercial.entity.TbFactibilidadPredio;
import comercial.entity.TbFactibilidadUu;
import java.util.List;

/**
 *
 * @author test
 */
public class ObjetoRegistrarFactibilidad {
    
    private TbFactibilidad tbFactibilidad;
    private List<TbFactibilidadMat> listMateriales;
    private List<TbFactibilidadUu> listUnidUso;
    private TbFactibilidadPredio tbFactibilidadPredio;
    private TbFactibilidadEspeciales tbFactibilidadEspeciales;
    private TbFactibilidadAguasResiduales tbFactibilidadAguasResiduales;
    private TbFactibilidadDatosTecnicos tbFactibilidadDatosTecnicos;
    private TbFactibilidadCroquis tbFactibilidadCroquis;

    public ObjetoRegistrarFactibilidad() {
    }
    
    public ObjetoRegistrarFactibilidad(TbFactibilidad tbFactibilidad, List<TbFactibilidadMat> listMateriales, List<TbFactibilidadUu> listUnidUso, TbFactibilidadPredio tbFactibilidadPredio, TbFactibilidadEspeciales tbFactibilidadEspeciales, TbFactibilidadAguasResiduales tbFactibilidadAguasResiduales) {
        this.tbFactibilidad = tbFactibilidad;
        this.listMateriales = listMateriales;
        this.listUnidUso = listUnidUso;
        this.tbFactibilidadPredio = tbFactibilidadPredio;
        this.tbFactibilidadEspeciales = tbFactibilidadEspeciales;
        this.tbFactibilidadAguasResiduales = tbFactibilidadAguasResiduales;
    }

    public List<TbFactibilidadMat> getListMateriales() {
        return listMateriales;
    }

    public void setListMateriales(List<TbFactibilidadMat> listMateriales) {
        this.listMateriales = listMateriales;
    }

    public List<TbFactibilidadUu> getListUnidUso() {
        return listUnidUso;
    }

    public void setListUnidUso(List<TbFactibilidadUu> listUnidUso) {
        this.listUnidUso = listUnidUso;
    }

    public TbFactibilidad getTbFactibilidad() {
        return tbFactibilidad;
    }

    public void setTbFactibilidad(TbFactibilidad tbFactibilidad) {
        this.tbFactibilidad = tbFactibilidad;
    }

    public TbFactibilidadAguasResiduales getTbFactibilidadAguasResiduales() {
        return tbFactibilidadAguasResiduales;
    }

    public void setTbFactibilidadAguasResiduales(TbFactibilidadAguasResiduales tbFactibilidadAguasResiduales) {
        this.tbFactibilidadAguasResiduales = tbFactibilidadAguasResiduales;
    }

    public TbFactibilidadEspeciales getTbFactibilidadEspeciales() {
        return tbFactibilidadEspeciales;
    }

    public void setTbFactibilidadEspeciales(TbFactibilidadEspeciales tbFactibilidadEspeciales) {
        this.tbFactibilidadEspeciales = tbFactibilidadEspeciales;
    }

    public TbFactibilidadPredio getTbFactibilidadPredio() {
        return tbFactibilidadPredio;
    }

    public void setTbFactibilidadPredio(TbFactibilidadPredio tbFactibilidadPredio) {
        this.tbFactibilidadPredio = tbFactibilidadPredio;
    }

    public TbFactibilidadDatosTecnicos getTbFactibilidadDatosTecnicos() {
        return tbFactibilidadDatosTecnicos;
    }

    public void setTbFactibilidadDatosTecnicos(TbFactibilidadDatosTecnicos tbFactibilidadDatosTecnicos) {
        this.tbFactibilidadDatosTecnicos = tbFactibilidadDatosTecnicos;
    }

    public TbFactibilidadCroquis getTbFactibilidadCroquis() {
        return tbFactibilidadCroquis;
    }

    public void setTbFactibilidadCroquis(TbFactibilidadCroquis tbFactibilidadCroquis) {
        this.tbFactibilidadCroquis = tbFactibilidadCroquis;
    }
    
}
