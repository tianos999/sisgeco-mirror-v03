/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author jacosta
 */
import java.math.BigInteger;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_ContadorDatos4.ContarDatos",
query = "select count(*) as contador from (select * from a_cmop_baja_recibos_datos4(?,?,?,?,?)) f ",
resultSetMapping = "mapping_ReciboFacturacionDatos4")
@SqlResultSetMapping(name = "mapping_ReciboFacturacionDatos4", entities = {
    @EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibo_ContadorDatos4.class, fields = {
        @FieldResult( name = "contador", column = "contador")})})
public class fac_TableBeanBinding_Baja_Recibo_ContadorDatos4 {
    
    public BigInteger getContador() {
        return contador;
    }

    public void setContador(BigInteger contador) {
        this.contador = contador;
    }
    
    @Id
    private BigInteger contador;
}
