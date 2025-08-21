package cas.dao;

/**
 *
 * @author jacosta
 */
public interface ConversacionCASSQLServer2005Local {
    
    public boolean registrarAccionCasSqlServer2005(String codArea,String fecGeneracion,String log_user,String observacion,int codTipoAccion, String codClasiAccion,long numInscrip,Long numSolicitud,String codMedidor) throws Exception;
}
