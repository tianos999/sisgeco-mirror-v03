/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_QR_Visa_Suministro.bajarQRVisaSuministroSector",
    query = "select * from a_cmop_baja_qr_visa_suministro_sector(?,?,?,?,?,?) offset ? limit ?;",
    resultSetMapping = "mappingQRVisaSuministro"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_QR_Visa_Suministro.bajarQRVisaSuministroDirecto",
    query = "select * from a_cmop_baja_qr_visa_suministro_sector(?,?,?,?,?,?);",
    resultSetMapping = "mappingQRVisaSuministro"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_QR_Visa_Suministro.bajarQRVisaSuministroIndividual",
    query = "select * from a_cmop_baja_qr_visa_suministro_individual(?,?,?);",
    resultSetMapping = "mappingQRVisaSuministro")
})
@SqlResultSetMapping(name = "mappingQRVisaSuministro", entities = {
    @EntityResult(entityClass = fac_TableBeanBinding_Baja_QR_Visa_Suministro.class, fields = {
        @FieldResult(name = "qrVisaSuministroPK.numInscripcion", column = "v_num_inscripcion"),
        @FieldResult(name = "qrVisaSuministroPK.idPeriodoAnio", column = "v_id_periodo_anio"),
        @FieldResult(name = "qrVisaSuministroPK.idPeriodoMes", column = "v_id_periodo_mes"),
        @FieldResult(name = "imagenQRVIsa", column = "v_imagen_qr")}
    )}
)
public class fac_TableBeanBinding_Baja_QR_Visa_Suministro implements Serializable{
    @EmbeddedId
    fac_TableBeanBinding_Baja_QR_Visa_SuministroPK qrVisaSuministroPK;
    private String imagenQRVIsa;

    public fac_TableBeanBinding_Baja_QR_Visa_Suministro() {
    }

    public fac_TableBeanBinding_Baja_QR_Visa_SuministroPK getQrVisaSuministroPK() {
        return qrVisaSuministroPK;
    }

    public void setQrVisaSuministroPK(fac_TableBeanBinding_Baja_QR_Visa_SuministroPK qrVisaSuministroPK) {
        this.qrVisaSuministroPK = qrVisaSuministroPK;
    }

    public String getImagenQRVIsa() {
        return imagenQRVIsa;
    }

    public void setImagenQRVIsa(String imagenQRVIsa) {
        this.imagenQRVIsa = imagenQRVIsa;
    }
    
}
