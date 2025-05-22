package pojo;

import java.io.Serializable;

/**
 *
 * @author edwinrogger
 */
public class RecursoApelacionResolucionSunassArticulos implements Serializable{
    
    private Long id_corr_recurso_apelacion_resolucion_sunass_articulos;
    private Long id_corr_tb_recurso_apelacion_resolucion_sunass;
    private String art_numero;
    private String art_descripcion;
    private String id_tipo_estado_articulo_sunass;
    
    public RecursoApelacionResolucionSunassArticulos(){}

    public Long getId_corr_recurso_apelacion_resolucion_sunass_articulos() {
        return id_corr_recurso_apelacion_resolucion_sunass_articulos;
    }

    public void setId_corr_recurso_apelacion_resolucion_sunass_articulos(Long id_corr_recurso_apelacion_resolucion_sunass_articulos) {
        this.id_corr_recurso_apelacion_resolucion_sunass_articulos = id_corr_recurso_apelacion_resolucion_sunass_articulos;
    }

    public Long getId_corr_tb_recurso_apelacion_resolucion_sunass() {
        return id_corr_tb_recurso_apelacion_resolucion_sunass;
    }

    public void setId_corr_tb_recurso_apelacion_resolucion_sunass(Long id_corr_tb_recurso_apelacion_resolucion_sunass) {
        this.id_corr_tb_recurso_apelacion_resolucion_sunass = id_corr_tb_recurso_apelacion_resolucion_sunass;
    }

    public String getArt_numero() {
        return art_numero;
    }

    public void setArt_numero(String art_numero) {
        this.art_numero = art_numero;
    }

    public String getArt_descripcion() {
        return art_descripcion;
    }

    public void setArt_descripcion(String art_descripcion) {
        this.art_descripcion = art_descripcion;
    }

    public String getId_tipo_estado_articulo_sunass() {
        return id_tipo_estado_articulo_sunass;
    }

    public void setId_tipo_estado_articulo_sunass(String id_tipo_estado_articulo_sunass) {
        this.id_tipo_estado_articulo_sunass = id_tipo_estado_articulo_sunass;
    }
    
}
