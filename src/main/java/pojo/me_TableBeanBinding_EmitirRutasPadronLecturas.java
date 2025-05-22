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
@NamedNativeQuery(name = "me_TableBeanBinding_EmitirRutasPadronLecturas.getPrevioRutasPadronLect",
        query = "select * from sp_me_emitir_rutas_lect(?,?,?,?,?);",
        resultSetMapping = "mappingMedidcionEmitirRutasGenerarPadron")
@SqlResultSetMapping(name = "mappingMedidcionEmitirRutasGenerarPadron", entities = {
	    @EntityResult(entityClass = me_TableBeanBinding_EmitirRutasPadronLecturas.class, fields = {
                @FieldResult(name = "id_ruta_lectura", column = "id_ruta_lect"),
	        @FieldResult(name = "num_ruta_antes", column = "num_ruta_ant"),
                @FieldResult(name = "id_sector", column = "id_sector"),
                @FieldResult(name = "id_grupo", column = "id_grup"),
                @FieldResult(name = "descripcion", column = "desc_ruta"),               
                @FieldResult(name = "cantSumiLeidos", column = "nro_sumi_leidos"),
                @FieldResult(name = "cantSumiCriticados", column = "nro_sumi_criticados"),
                @FieldResult(name = "cantSumiAtipicos", column = "nro_sumi_atipicos"),
                @FieldResult(name = "cantSumiRegistrados", column = "nro_sumi_registrados"),
                @FieldResult(name = "cantSumiResueltos", column = "nro_sumi_resueltos")
            }) })
public class me_TableBeanBinding_EmitirRutasPadronLecturas implements Serializable {

    @Id
    private int id_ruta_lectura;
    private int num_ruta_antes;
    private int id_sector;
    private int id_grupo;
    private String descripcion;
    private int cantSumiLeidos;
    private int cantSumiCriticados;
    private int cantSumiAtipicos;
    private int cantSumiRegistrados;
    private int cantSumiResueltos;

    public me_TableBeanBinding_EmitirRutasPadronLecturas() {
    }
    

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getId_grupo() {
        return id_grupo;
    }

    public void setId_grupo(int id_grupo) {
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

    public int getCantSumiAtipicos() {
        return cantSumiAtipicos;
    }

    public void setCantSumiAtipicos(int cantSumiAtipicos) {
        this.cantSumiAtipicos = cantSumiAtipicos;
    }

    public int getCantSumiCriticados() {
        return cantSumiCriticados;
    }

    public void setCantSumiCriticados(int cantSumiCriticados) {
        this.cantSumiCriticados = cantSumiCriticados;
    }

    public int getCantSumiLeidos() {
        return cantSumiLeidos;
    }

    public void setCantSumiLeidos(int cantSumiLeidos) {
        this.cantSumiLeidos = cantSumiLeidos;
    }

    public int getCantSumiRegistrados() {
        return cantSumiRegistrados;
    }

    public void setCantSumiRegistrados(int cantSumiRegistrados) {
        this.cantSumiRegistrados = cantSumiRegistrados;
    }

    public int getCantSumiResueltos() {
        return cantSumiResueltos;
    }

    public void setCantSumiResueltos(int cantSumiResueltos) {
        this.cantSumiResueltos = cantSumiResueltos;
    }

    

    
}
