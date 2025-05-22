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
 * @author jacostap
 */
@Entity
@NamedNativeQuery(name = "Table_Lecturas_Telemetria_Suministro.getLecturasTelemetriaSuministro",
        query = "select * from gis.fn_lecturas_telemetria_suministro(?,?,?,?,?);",
        resultSetMapping = "mappingTable_Lecturas_Telemetria_Suministro")
@SqlResultSetMapping(name = "mappingTable_Lecturas_Telemetria_Suministro", entities = {
	    @EntityResult(entityClass = Table_Lecturas_Telemetria_Suministro.class, fields = {
                @FieldResult(name = "respuesta_ok", column = "ok"),
                @FieldResult(name = "mensaje", column = "msg"),
                @FieldResult(name = "data", column = "data")
            }) })
public class Table_Lecturas_Telemetria_Suministro implements Serializable{
    @Id
    private int respuesta_ok;
    private String mensaje;
    private String data;

    public Table_Lecturas_Telemetria_Suministro() {
    }

    public int getRespuesta_ok() {
        return respuesta_ok;
    }

    public void setRespuesta_ok(int respuesta_ok) {
        this.respuesta_ok = respuesta_ok;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}
