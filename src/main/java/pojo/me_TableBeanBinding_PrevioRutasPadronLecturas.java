/*
 * To change this template, choose Tools | Templates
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

@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_DataPadronLecturas.getPrevioRutasPadronLect",
        query = "select * from sp_me_previo_rutas_padron_lect(?,?,?,?);",
        resultSetMapping = "mappingMedidcionPrevioRutasGenerarPadron")
@SqlResultSetMapping(name = "mappingMedidcionPrevioRutasGenerarPadron", entities = {
	    @EntityResult(entityClass = me_TableBeanBinding_PrevioRutasPadronLecturas.class, fields = {
                @FieldResult(name = "num_corr_ruta_lectura", column = "num_corr_ruta_lectura"),
                @FieldResult(name = "id_ruta_lectura", column = "id_ruta_lectura"),
	        @FieldResult(name = "num_ruta_antes", column = "num_ruta_antes"),
                @FieldResult(name = "id_sector", column = "id_sector"),
                @FieldResult(name = "id_grupo", column = "id_grupo"),
                @FieldResult(name = "descripcion", column = "descripcion"),
                @FieldResult(name = "cant_suministros", column = "cant_suministros")
            }) })
public class me_TableBeanBinding_PrevioRutasPadronLecturas implements Serializable {

    @Id
    private int num_corr_ruta_lectura;
    private int id_ruta_lectura;
    private int num_ruta_antes;
    private int id_sector;
    private Integer id_grupo;
    private String descripcion;
    private int cant_suministros ;

    public me_TableBeanBinding_PrevioRutasPadronLecturas() {
    }

    public me_TableBeanBinding_PrevioRutasPadronLecturas(int id_ruta_lectura, int num_ruta_antes, int id_sector, Integer id_grupo, String descripcion, int cant_suministros) {
        this.id_ruta_lectura = id_ruta_lectura;
        this.num_ruta_antes = num_ruta_antes;
        this.id_sector = id_sector;
        this.id_grupo = id_grupo;
        this.descripcion = descripcion;
        this.cant_suministros = cant_suministros;
    }

    public int getCant_suministros() {
        return cant_suministros;
    }

    public void setCant_suministros(int cant_suministros) {
        this.cant_suministros = cant_suministros;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getId_grupo() {
        return id_grupo;
    }

    public void setId_grupo(Integer id_grupo) {
        this.id_grupo = id_grupo;
    }

    public int getId_ruta_lectura() {
        return id_ruta_lectura;
    }

    public void setId_ruta_lectura(int id_ruta_lectura) {
        this.id_ruta_lectura = id_ruta_lectura;
    }

    public int getId_sector() {
        return id_sector;
    }

    public void setId_sector(int id_sector) {
        this.id_sector = id_sector;
    }

    public int getNum_ruta_antes() {
        return num_ruta_antes;
    }

    public void setNum_ruta_antes(int num_ruta_antes) {
        this.num_ruta_antes = num_ruta_antes;
    }

    public int getNum_corr_ruta_lectura() {
        return num_corr_ruta_lectura;
    }

    public void setNum_corr_ruta_lectura(int num_corr_ruta_lectura) {
        this.num_corr_ruta_lectura = num_corr_ruta_lectura;
    }

   
 

}
