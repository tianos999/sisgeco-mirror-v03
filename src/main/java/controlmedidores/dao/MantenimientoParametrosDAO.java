/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

//import controlmedidores.dao.entity.TbParametrosFacadeLocal;
//import comercial.entity.TbParametros;
public class MantenimientoParametrosDAO implements MantenimientoParametrosDAOLocal {

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    @Override
    public int getContadorArchivoSICI() throws RuntimeException {
//         int contador = 0;
//         String codParametro = "10";
//         TbParametros tbParametros = null;
//         //Obtenemos el parametro
//         try{
//             tbParametros = tbParametrosFacadeLocal.find(Session s,codParametro);
//         }catch( Exception e ){
//             contador = -1;
//             
//         }
//         //Obtnemos el contador
//         try{
//             contador = tbParametros.getParamEntero().intValue() + 1 ;
//         }catch( Exception ex ){
//             contador = -1;
//             
//         }
//         //actualizamos el parametro
//         try{
//             tbParametros.setParamEntero(contador);
//             tbParametrosFacadeLocal.edit(tbParametros);
//         }catch( Exception ex ){
//             contador = -1;
//             
//         }
//         return contador;
        return 0;
    }
//    public TbParametrosFacadeLocal getTbParametrosFacadeLocal() {
//        return tbParametrosFacadeLocal;
//    }
//
//    public void setTbParametrosFacadeLocal(TbParametrosFacadeLocal tbParametrosFacadeLocal) {
//        this.tbParametrosFacadeLocal = tbParametrosFacadeLocal;
//    }
//
//
//    TbParametrosFacadeLocal tbParametrosFacadeLocal;
}
