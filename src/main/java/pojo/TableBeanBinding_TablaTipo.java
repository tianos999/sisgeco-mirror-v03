/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import helper.Funciones;
import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_TablaTipo.buscarListaObjeto",
query = "select * from sp_cmed_getlistaobjetostablastipo(?);",
resultSetMapping = "mapping12")
@SqlResultSetMapping(name = "mapping12", entities = {
    @EntityResult(entityClass = TableBeanBinding_TablaTipo.class, fields = {
        @FieldResult(name = "idObjeto", column = "pidobjeto"),
        @FieldResult(name = "descCampo", column = "pdescampo"),
        @FieldResult(name = "idTabla", column = "ptabla"),
        @FieldResult(name = "abrev", column = "pabrev")
    })})
public class TableBeanBinding_TablaTipo implements Serializable, Comparable<TableBeanBinding_TablaTipo> {
    
    public TableBeanBinding_TablaTipo() {
    }

    public TableBeanBinding_TablaTipo(String idObjeto, String descCampo, String idTabla) {
        this.idObjeto = idObjeto;
        this.descCampo = descCampo;
        this.idTabla = idTabla;
    }

    public String getDescCampo() {
        return descCampo;
    }

    public void setDescCampo(String descCampo) {
        this.descCampo = descCampo;
    }

    public String getIdObjeto() {
        return idObjeto;
    }

    public void setIdObjeto(String idObjeto) {
        this.idObjeto = idObjeto;
    }

    public String getIdTabla() {
        return idTabla;
    }

    public void setIdTabla(String idTabla) {
        this.idTabla = idTabla;
    }

    public String getAbrev() {
        return abrev;
    }

    public void setAbrev(String abrev) {
        this.abrev = abrev;
    }
    
    
    @Id
    @GeneratedValue
    private String idObjeto;
    private String descCampo;
    private String idTabla;
    private String abrev;

    @Override
    public int compareTo(TableBeanBinding_TablaTipo o) {
        return (Funciones.isNumeric(this.idObjeto)?Integer.parseInt(this.idObjeto):0) - (Funciones.isNumeric(o.idObjeto)?Integer.parseInt(o.idObjeto):0);
    }
}
