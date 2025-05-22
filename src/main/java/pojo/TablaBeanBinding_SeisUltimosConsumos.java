/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author pk
 */
import java.io.Serializable;
import java.math.BigInteger;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Transient;

@Entity
@NamedNativeQuery(name = "TablaBeanBinding_SeisUltimosConsumos.getseisultimosconsumos",
query = "select * from sp_me_getseisultimosconsumos(?) ",
resultSetMapping = "mappingSeisUltimosConsumos")
@SqlResultSetMapping(name = "mappingSeisUltimosConsumos", entities = {
    @EntityResult(entityClass = TablaBeanBinding_SeisUltimosConsumos.class, fields = {
        @FieldResult(name = "mes", column = "mes"),
        @FieldResult(name = "nomMes", column = "nomMes"),        
        @FieldResult(name = "consumo", column = "consumo")

    })})
public class TablaBeanBinding_SeisUltimosConsumos implements Serializable{
    @Id
    private Integer mes;
    @Transient
    private Long numInscripcion;
    private String nomMes;
    private BigInteger consumo;

    public TablaBeanBinding_SeisUltimosConsumos() {
    }

    public BigInteger getConsumo() {
        return consumo;
    }

    public void setConsumo(BigInteger consumo) {
        this.consumo = consumo;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public String getNomMes() {
        return nomMes;
    }

    public void setNomMes(String nomMes) {
        this.nomMes = nomMes;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

}
