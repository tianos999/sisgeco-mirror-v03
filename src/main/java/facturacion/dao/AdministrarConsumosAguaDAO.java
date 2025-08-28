package facturacion.dao;

import comercial.dao.entity.TbAvanceCicloConsumoImporteFacade;
import comercial.entity.TbAvanceCicloConsumoImporte;
import comercial.entity.TbAvanceCicloConsumoImportePK;
import java.util.List;
import javax.sql.DataSource;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Repository;


/**
 *
 * @author kelly
 */
@Repository
public class AdministrarConsumosAguaDAO  implements AdministrarConsumosAguaDAOLocal {

  private static Logger verlog = LoggerFactory.getLogger(AdministrarTablasDAO.class);
    private Session sesion;
    private Transaction transaccion;
    private DataSourceTransactionManager traComercial;
    @Autowired
    @Qualifier("comercialDs")
    private DataSource dsComercial;
    private TbAvanceCicloConsumoImporteFacade tbAvanceCicloConsumoImporteFacade;

    public TbAvanceCicloConsumoImporteFacade getTbAvanceCicloConsumoImporteFacade() {
        return tbAvanceCicloConsumoImporteFacade;
    }

    public void setTbAvanceCicloConsumoImporteFacade(TbAvanceCicloConsumoImporteFacade tbAvanceCicloConsumoImporteFacade) {
        this.tbAvanceCicloConsumoImporteFacade = tbAvanceCicloConsumoImporteFacade;
    }

    public DataSource getDsComercial() {
        return dsComercial;
    }

    public void setDsComercial(DataSource dsComercial) {
        this.dsComercial = dsComercial;
    }

    public Session getSesion() {
        return sesion;
    }

    public void setSesion(Session sesion) {
        this.sesion = sesion;
    }

    public DataSourceTransactionManager getTraComercial() {
        return traComercial;
    }

    public void setTraComercial(DataSourceTransactionManager traComercial) {
        this.traComercial = traComercial;
    }

    public Transaction getTransaccion() {
        return transaccion;
    }

    public void setTransaccion(Transaction transaccion) {
        this.transaccion = transaccion;
    }

   
    @Override
    public TbAvanceCicloConsumoImporte consultarAvanceConsumoAgua(Session s, int provincia, int distrito, int ciclo, int anio, int mes) throws Exception {
        return tbAvanceCicloConsumoImporteFacade.find(s, new TbAvanceCicloConsumoImportePK(anio, mes, provincia, distrito, ciclo));

    }

    @Override
    public List<TbAvanceCicloConsumoImporte> consultarAvanceConsumoAguaTodosDistritos(Session s, int anio, int mes, int provincia) throws Exception {

        List<TbAvanceCicloConsumoImporte> ListTbAvanceCicloConsumoImporte = null;
        try {
        	
        	String hql = """
    			from TbAvanceCicloConsumoImporte 
    			where tbAvanceCicloConsumoImportePK.periodoAnio=:anio 
    			and tbAvanceCicloConsumoImportePK.periodoMes=:mes 
    			and tbAvanceCicloConsumoImportePK.idProvincia=:provincia
			""";
        	
        	Query query = s.createQuery(hql)
        		.setParameter("anio", anio)
        		.setParameter("mes", mes)
        		.setParameter("provincia", provincia);
            
            if (query != null) {
                ListTbAvanceCicloConsumoImporte = query.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarConsumosAguaDAO.class-------->" + e.getMessage());
            throw e;
        }
        
        return ListTbAvanceCicloConsumoImporte;
    }
}
