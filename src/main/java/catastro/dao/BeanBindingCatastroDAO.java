package catastro.dao;

import comercial.entity.TbCliente;
import comercial.helper.Parametro;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class BeanBindingCatastroDAO implements BeanBindingCatastroDAOLocal{

    @Override
    public TbCliente getTbClienteTitularSuministro(Session s, Long numInscripcion)throws Exception{
        TbCliente tbCliente = null;
        try{
            tbCliente = (TbCliente)s.createQuery("SELECT tc FROM TbSuministroTitular st INNER JOIN st.tbCliente tc"+
                    " WHERE st.tbSuministro.numInscripcion = :numInscripcion AND st.idTipoResponsableT = :idTipoResponsableT AND st.habilitado IS TRUE")
                    .setParameter("numInscripcion", numInscripcion)
                    .setParameter("idTipoResponsableT", Parametro.IdTipoResponsableT_PROPIETARIO.getVal()).uniqueResult();
        }catch(Exception e){
            throw  e;
        }
        return tbCliente;
    }

}
