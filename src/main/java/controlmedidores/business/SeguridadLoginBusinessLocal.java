package controlmedidores.business;


public interface SeguridadLoginBusinessLocal {

    public String loguear(String idSistema, String idSubsistema, String login, String password) throws Exception;

    public String actualizaEstado(String login, boolean estado) throws Exception;
}
