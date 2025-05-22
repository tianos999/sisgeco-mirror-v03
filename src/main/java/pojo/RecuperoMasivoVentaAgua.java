/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "RecuperoMasivoVentaAgua.getRecuperosPendientesMasivo",
    query = "select * from sp_mac_recuperos_masivo_pendientes(?,?,?)",
    resultSetMapping = "mappingRecuperoMasivoVentaAgua")
})
@SqlResultSetMapping(name = "mappingRecuperoMasivoVentaAgua", entities = {
    @EntityResult(entityClass = RecuperoMasivoVentaAgua.class, fields = {
        @FieldResult(name = "numInscripcion", column = "v_num_inscripcion"),
        @FieldResult(name = "numRecupero", column = "v_cantidad_recuperar"),
        @FieldResult(name = "monto", column = "v_num_monto")
    })})
public class RecuperoMasivoVentaAgua implements Serializable{
    @Id
    private long numInscripcion;
    private int numRecupero;
    private BigDecimal monto;

    public RecuperoMasivoVentaAgua() {
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public int getNumRecupero() {
        return numRecupero;
    }

    public void setNumRecupero(int numRecupero) {
        this.numRecupero = numRecupero;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
    
}
