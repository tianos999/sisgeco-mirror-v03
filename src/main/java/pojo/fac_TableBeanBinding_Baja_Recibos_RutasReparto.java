/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author martin
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_RutasReparto.bajarRutasReparto",
    query = "select * from a_cmop_baja_sectores_rutas_reparto_sector(?,?,?);",
    resultSetMapping = "mapping_ReciboRutasReparto"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_RutasReparto.bajarRutasRepartoTodas",
    query = "select * from a_cmop_baja_sectores_rutas_reparto();",
    resultSetMapping = "mapping_ReciboRutasReparto")
})
@SqlResultSetMapping(name = "mapping_ReciboRutasReparto", entities = {
    @EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibos_RutasReparto.class, fields = {
        @FieldResult( name = "id.idSectorComercial", column = "id_sector_comercial"),
        @FieldResult( name = "id.numRutaReparto", column = "num_ruta_reparto"),
        @FieldResult( name = "descripcionRuta", column = "descripcion_ruta")})})

public class fac_TableBeanBinding_Baja_Recibos_RutasReparto implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    private fac_TableBeanBinding_Baja_Recibos_RutasRepartoPK id;
    @Column(name = "descripcion_ruta", length = 20)
    private String descripcionRuta;

    public fac_TableBeanBinding_Baja_Recibos_RutasReparto() {
    }

    public String getDescripcionRuta() {
        return descripcionRuta;
    }

    public void setDescripcionRuta(String descripcionRuta) {
        this.descripcionRuta = descripcionRuta;
    }

    public void setId(fac_TableBeanBinding_Baja_Recibos_RutasRepartoPK id) {
        this.id = id;
    }

    public fac_TableBeanBinding_Baja_Recibos_RutasRepartoPK getId() {
        return id;
    }

}
