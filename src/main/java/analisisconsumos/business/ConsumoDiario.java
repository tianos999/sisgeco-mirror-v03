/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.business;

public class ConsumoDiario implements ConsumoDiarioLocal {
    
    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method" or "Web Service > Add Operation")


//    public void actualizarTbHistoricoConsumoDiario(TbHistoricoConsumoDiario tbHistoricoConsumoDiario) {
//
//        consumoDiarioDAOLocal.actualizarTbHistoricoConsumoDiario(tbHistoricoConsumoDiario);
//    }

//    public void insertarHistConsumoDiario(TbHistoricoConsumoDiario tbHistoricoConsumoDiario, TbDurPeriodo tbPeriodo) throws Exception {
//      boolean existe = false;
//      boolean tieneRegistro=false;
//
//
//      String periodo = tbHistoricoConsumoDiario.getFechaIngreso().toString();
//
//      for( TableBeanBinding_HistoricoConsumoDiario tbb_hcm: beanBindingDAOLocal.getListaHistoricoLecturasDiarias(tbHistoricoConsumoDiario.getInscrinro(),tbPeriodo.getPeriodo())){
//          tieneRegistro=true;
//          Fecha x= new Fecha(tbHistoricoConsumoDiario.getFechaIngreso());
//          if(tbb_hcm.getFechaConsumoDiario().equalsIgnoreCase(x.getFecha())){
//               existe = true;
//           }
//
//
//        }
//
//       if(existe==false){
//         //  if(tieneRegistro==true)
//         //  {
//                consumoDiarioDAOLocal.insertarHistConsumoDiario(tbHistoricoConsumoDiario);
//                consumoDiarioDAOLocal.actualizaConsumoAnterior(tbHistoricoConsumoDiario);
//         //  }
//           // else{
//          //  consumoDiarioDao.insertarHistConsumoDiario(tbHistoricoConsumoDiario);
//          //  }
//       }
//       else{
//           throw new Exception("Usuario ya cuenta con lectura para este día");
//       }
//    }
//
//    public Double obtenerConsumoMensual(TbHistoricoConsumoDiario tbHistoricoConsumoDiario, TbDurPeriodo tbPeriodo) {
//
//      Double consumo = 0.0;
//      Double consumoPromedio= 0.0;
//      Integer nroDiasNormal=0;
//      Integer nroDiasPromedio = 0;
//
//          for( TableBeanBinding_HistoricoConsumoDiario tbb_hcm: beanBindingDAOLocal.getListaHistoricoLecturasDiarias(tbHistoricoConsumoDiario.getInscrinro(),tbPeriodo.getPeriodo())){
//            if(tbb_hcm.getPromedio().equals("Si")){
//              nroDiasPromedio++;
//
//            }
//            else
//            {
//                consumo=consumo+tbb_hcm.getConsumoDiario();
//                nroDiasNormal++;
//            }
//
//        }
//          if(nroDiasPromedio>0){
//            consumoPromedio=consumo/nroDiasNormal;
//            consumo=consumoPromedio*nroDiasPromedio+consumo;
//       }
//         consumo=Math.rint(consumo*100)/100;
//
//
//         return consumo;
//    }
//
//    public TbDurPeriodo buscarPeriodo(String periodo){
//        return consultaTipoDAOLocal.buscarPeriodo(periodo);
//    }

//    public ConsumosBeanBindingDAOLocal getBeanBindingDAOLocal() {
//        return beanBindingDAOLocal;
//    }
//
//    public void setBeanBindingDAOLocal(ConsumosBeanBindingDAOLocal beanBindingDAOLocal) {
//        this.beanBindingDAOLocal = beanBindingDAOLocal;
//    }
//
//    public ConsumosConsultaTipoDAOLocal getConsultaTipoDAOLocal() {
//        return consultaTipoDAOLocal;
//    }
//
//    public void setConsultaTipoDAOLocal(ConsumosConsultaTipoDAOLocal consultaTipoDAOLocal) {
//        this.consultaTipoDAOLocal = consultaTipoDAOLocal;
//    }
//
//    public ConsumoDiarioDAOLocal getConsumoDiarioDAOLocal() {
//        return consumoDiarioDAOLocal;
//    }
//
//    public void setConsumoDiarioDAOLocal(ConsumoDiarioDAOLocal consumoDiarioDAOLocal) {
//        this.consumoDiarioDAOLocal = consumoDiarioDAOLocal;
//    }
//
//    ConsumoDiarioDAOLocal consumoDiarioDAOLocal;
//
//    ConsumosBeanBindingDAOLocal beanBindingDAOLocal;
//
//    ConsumosConsultaTipoDAOLocal consultaTipoDAOLocal;
}

