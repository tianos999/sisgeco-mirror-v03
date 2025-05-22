/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacos
 */

@Entity
@NamedNativeQuery(name = "DatosBasicosSuministro.getSuministroPorNumeroDocumento",
       query = "select * from sp_sis_buscar_suministros_tipo_documento(?,?);", 
       resultSetMapping = "mappingDatosBasicosSuministro")
@SqlResultSetMapping(name = "mappingDatosBasicosSuministro", entities = {
    @EntityResult(entityClass = DatosBasicosSuministro.class, fields = {
        @FieldResult(name = "numSuministro", column = "v_num_inscripcion"),
        @FieldResult(name = "provincia", column = "v_provincia"),
        @FieldResult(name = "distrito", column = "v_distrito"),
        @FieldResult(name = "direccionPredio", column = "v_direccion"),
        @FieldResult(name = "categoriaSuministro", column = "v_categorias")
    })})
public class DatosBasicosSuministro  implements Serializable {
    @Id
    private Long numSuministro;
    private String provincia;
    private String distrito;
    private String direccionPredio;
    private String categoriaSuministro;

    public DatosBasicosSuministro() {
    }

    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }
    
    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }
    
    public String getCategoriaSuministro() {
        return categoriaSuministro;
    }
    
    public void setCategoriaSuministro(String categoriaSuministro) {
        this.categoriaSuministro = categoriaSuministro;
    }
    
}
