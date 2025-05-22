/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao;
/**
 *
 * @author Cabina01
 */

public class ConsumoDiarioDAO implements ConsumoDiarioDAOLocal {
    
    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method" or "Web Service > Add Operation")

//     public void insertarHistConsumoDiario(TbHistoricoConsumoDiario tbHistoricoConsumoDiario)
//    {
//         consumoDiarioDAO.create(tbHistoricoConsumoDiario);
//
//    }
//     public void actualizarTbHistoricoConsumoDiario(TbHistoricoConsumoDiario tbHistoricoConsumoDiario){
//
//        consumoDiarioDAO.edit(tbHistoricoConsumoDiario);
//        try {
//            this.actualizaConsumoAnterior(tbHistoricoConsumoDiario);
//        } catch (SQLException ex) {
//            Logger.getLogger("Error al actualizar"+ConsumoDiarioDAO.class.getName()).log(Level.SEVERE, null, ex);
//        }
//     }
//
//    public String actualizaConsumoAnterior(TbHistoricoConsumoDiario tbHistoricoConsumoDiario)throws SQLException{
    
//        String ban = "";
//        Connection cn = null ;
//        CallableStatement cs = null;
//        try {
//            cn = this.dsComercial.getConnection();
//            cs = cn.prepareCall("{ call sp_D_actualizaConsumoDiarioAnt( ?,?,?,?,?,?) }");
//            cs.setString(1, tbHistoricoConsumoDiario.getInscrinro());
//            cs.setString(2,tbHistoricoConsumoDiario.getIdMedidor());
//            cs.setDouble(3, tbHistoricoConsumoDiario.getLectIni());
//            cs.setInt(4, tbHistoricoConsumoDiario.getFlagProm());
//            cs.setString(5, new Fecha(tbHistoricoConsumoDiario.getFechaIngreso()).getFecha());
//            cs.registerOutParameter(6, java.sql.Types.VARCHAR);
//            cs.execute();
//            ban = cs.getString(6);
//              cs.close();
//        } catch (SQLException ex) {
//            throw ex;
//        }
//        finally{
//           if(cn!=null && !cn.isClosed()){
//                cn.close();
//            }
//        }
//        return ban;
//
//    }


//    public TbHistoricoConsumoDiario buscaTbHistoricoConsumoDiario( Object id ) {
//        return tbHistoricoConsumoDiarioFacadeLocal.find(Session s, id );
//    }

//    public DriverManagerDataSource getDsComercial() {
//        return dsComercial;
//    }
//
//    public void setDsComercial(DriverManagerDataSource dsComercial) {
//        this.dsComercial = dsComercial;
//    }
//
//   TbHistoricoConsumoDiarioFacadeLocal consumoDiarioDAO;
//   TbDurPeriodoFacadeLocal tbPeriodoDAO;
//   DriverManagerDataSource dsComercial;
}