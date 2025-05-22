/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao;


import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionException;
import org.hibernate.transform.Transformers;
import pojo.TableBeanBinding_HistoricoConsumoDiario;
import pojo.TableBeanBinding_PeriodosProcesados;


/**
 *
 * @author programador1
 */

public class ConsumosBeanBindingDAO  implements ConsumosBeanBindingDAOLocal {
    
    @Override
     public List<TableBeanBinding_HistoricoConsumoDiario> getListaHistoricoLecturasDiarias(Session s,String numInscrip,String periodo) {

        List<TableBeanBinding_HistoricoConsumoDiario> lista=null ;
        //String cad = numInscrip.concat(periodo);
        String queryString = "exec spGetHistoricoLecturasDiarias '"+ numInscrip +"'"+", '"+ periodo +"'";
        String cadenita ="";
        Session session = s;
        Query consulta = session.createSQLQuery(cadenita).setResultTransformer(Transformers.aliasToBean(TableBeanBinding_PeriodosProcesados.class));
        
        lista=consulta.list();//listTemp = consulta.list();
        try{session.close();}catch(SessionException e){}
        return lista;
    }

    @Override
     public List<TableBeanBinding_PeriodosProcesados> getTableBeanBinding_PeriodosProcesados(Session s,String periodo) {
        List<TableBeanBinding_PeriodosProcesados> lista=null ;        
        periodo = periodo.replace("/","");
        String cadenita ="select * from sp_ac_getPeriodosProcesados('"+periodo+"');";
        Session session = s;
        Query consulta = session.createSQLQuery(cadenita).setResultTransformer(Transformers.aliasToBean(TableBeanBinding_PeriodosProcesados.class));
        //System.out.println(cadenita);
        
        lista=consulta.list();
        try{session.close();}catch(SessionException e){
            //System.out.println("ERROR AL CERRAR SESION");e.printStackTrace();
        }
        return lista;
    }
}
