/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package catastro.dao;

import comercial.entity.TbCliente;
import comercial.helper.Parametro;
import org.hibernate.Session;
/**
 *
 * @author Propietario
 */
public class BeanBindingCatastroDAO implements BeanBindingCatastroDAOLocal{
    

//    @Override
//     public List<TbSubcategoria> getTbSubcategoriaFacadeLocal(int num_cat, int num_ambito) {
//        return tbSubcategoriaFacadeLocal.retornarSubCat_byCat(num_cat, num_ambito);
//    }
    
    @Override
    public TbCliente getTbClienteTitularSuministro(Session s, Long numInscripcion)throws Exception{
        TbCliente tbCliente = null;
        try{
            tbCliente = (TbCliente)s.createQuery("SELECT tc FROM TbSuministroTitular st INNER JOIN st.tbCliente tc"+
                    " WHERE st.tbSuministro.numInscripcion = :numInscripcion AND st.idTipoResponsableT = :idTipoResponsableT AND st.habilitado IS TRUE")
                    .setLong("numInscripcion", numInscripcion)
                    .setString("idTipoResponsableT", Parametro.IdTipoResponsableT_PROPIETARIO.getVal()).uniqueResult();
        }catch(Exception e){
            throw  e;
        }
        return tbCliente;
    }

}
