package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import pojo.fac_TableBeanBinding_Baja_QR_Visa_SuministroPK;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({@NamedNativeQuery(
    name = "fac_TableBeanBinding_Baja_QR_Visa_Suministro.bajarQRVisaSuministroSector",
    query = "select * from a_cmop_baja_qr_visa_suministro_sector(:anio,:mes,:id_provincia,:id_distrito,:id_ciclo,:idSector) offset :offset limit :limit;",
    resultSetMapping = "mappingQRVisaSuministro"),
    @NamedNativeQuery(
        name = "fac_TableBeanBinding_Baja_QR_Visa_Suministro.bajarQRVisaSuministroDirecto",
        query = "select * from a_cmop_baja_qr_visa_suministro_sector(:anio,:mes,:id_provincia,:id_distrito,:id_ciclo,:idSector);",
        resultSetMapping = "mappingQRVisaSuministro"),
    @NamedNativeQuery(
        name = "fac_TableBeanBinding_Baja_QR_Visa_Suministro.bajarQRVisaSuministroIndividual",
        query = "select * from a_cmop_baja_qr_visa_suministro_individual(:anio,:mes,:suministros);",
        resultSetMapping = "mappingQRVisaSuministro")})
@SqlResultSetMapping(name = "mappingQRVisaSuministro",
    entities = {@EntityResult(entityClass = fac_TableBeanBinding_Baja_QR_Visa_Suministro.class,
        fields = {
            @FieldResult(name = "qrVisaSuministroPK.numInscripcion", column = "v_num_inscripcion"),
            @FieldResult(name = "qrVisaSuministroPK.idPeriodoAnio", column = "v_id_periodo_anio"),
            @FieldResult(name = "qrVisaSuministroPK.idPeriodoMes", column = "v_id_periodo_mes"),
            @FieldResult(name = "imagenQRVIsa", column = "v_imagen_qr")})})
public class fac_TableBeanBinding_Baja_QR_Visa_Suministro implements Serializable {
	
  @EmbeddedId
  fac_TableBeanBinding_Baja_QR_Visa_SuministroPK qrVisaSuministroPK;
  private String imagenQRVIsa;

  public fac_TableBeanBinding_Baja_QR_Visa_Suministro() {}

  public fac_TableBeanBinding_Baja_QR_Visa_SuministroPK getQrVisaSuministroPK() {
    return qrVisaSuministroPK;
  }

  public void setQrVisaSuministroPK(
      fac_TableBeanBinding_Baja_QR_Visa_SuministroPK qrVisaSuministroPK) {
    this.qrVisaSuministroPK = qrVisaSuministroPK;
  }

  public String getImagenQRVIsa() {
    return imagenQRVIsa;
  }

  public void setImagenQRVIsa(String imagenQRVIsa) {
    this.imagenQRVIsa = imagenQRVIsa;
  }

}
