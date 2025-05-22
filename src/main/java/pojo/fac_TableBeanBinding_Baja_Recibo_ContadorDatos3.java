/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author martin
 */
import java.math.BigInteger;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Entity
@NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_ContadorDatos3.ContarDatos",
query = "select count(*) as contador from (select * from a_cmop_baja_recibos_datos3(?,?,?,?,?)) f ",
resultSetMapping = "mapping_ReciboFacturacionDatos3")
@SqlResultSetMapping(name = "mapping_ReciboFacturacionDatos3", entities = {
    @EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibo_ContadorDatos3.class, fields = {
        @FieldResult( name = "contador", column = "contador")})})

public class fac_TableBeanBinding_Baja_Recibo_ContadorDatos3 {

    private static Logger verlog = LoggerFactory.getLogger(fac_TableBeanBinding_Baja_Recibo_ContadorDatos3.class);

    public fac_TableBeanBinding_Baja_Recibo_ContadorDatos3() {
    }

    public BigInteger getContador() {
        return contador;
    }

    public void setContador(BigInteger contador) {
        this.contador = contador;
    }
    
    @Id
    private BigInteger contador;
}
