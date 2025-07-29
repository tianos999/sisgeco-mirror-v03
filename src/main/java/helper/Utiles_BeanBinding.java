/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package helper;

import java.util.ArrayList;
import java.util.List;
import pojo.entity.TableBeanBinding_BuscarMedidor;
import pojo.entity.TableBeanBinding_CabPlanMantenimiento;
import pojo.entity.TableBeanBinding_DetalleClienteMedidor;
import pojo.TableBeanBinding_DetalleMedidorRegionZona;
import pojo.entity.TableBeanBinding_DetalleMedidorZonaSICI;
import pojo.TableBeanBinding_DetallePrevioPlanManttoCorrectivo;
import pojo.TableBeanBinding_DetallePrevioPlanManttoPreventivo;
import pojo.entity.TableBeanBinding_LugarContrastacion;
import pojo.entity.TableBeanBinding_MantenimientoMedidor;
import pojo.entity.TableBeanBinding_MovimientoMedidor;
import pojo.entity.TableBeanBinding_PlanMantenimiento;
import pojo.entity.TableBeanBinding_PlanMantenimientoMedidor;
import pojo.entity.TableBeanBinding_Precinto;
import pojo.entity.TableBeanBinding_PruebaCMedidor;
import pojo.entity.TableBeanBinding_TablaTipo;

/**
 *
 *
 */
public class Utiles_BeanBinding {

    public static List<TableBeanBinding_BuscarMedidor> convertirToTableBeanBindingListaBuscarMedidor(List datos){
        List<TableBeanBinding_BuscarMedidor> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

            Integer d2, d3,d4;
            String d1,d5,d6, d7,d8;

            try {
               d1 =  array[0].toString();
           } catch (Exception e) {
               d1 = null;
           }

            try {
               d2 =  new Integer(array[1].toString());
           } catch (Exception e) {
               d2 = null;
           }

            try {
                d3 =  new Integer(array[2].toString());
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = new Integer(array[3].toString());
            } catch (Exception e) {
                d4 = null;
            }
           try {
                d5 = array[4].toString();
            } catch (Exception e) {
                d5 = null;
            }
           try {
                d6 = array[5].toString();
            } catch (Exception e) {
                d6 = null;
            }

            try {
                d7 = array[6].toString();
            } catch (Exception e) {
                d7 = null;
            }
            try {
                d8 = array[7].toString();
            } catch (Exception e) {
                d8 = null;
            }

           lista.add(new TableBeanBinding_BuscarMedidor(d1, d2,d3, d4,d5,d6,d7, d8));
        }
        return lista;
    }

    public static List<TableBeanBinding_DetalleMedidorZonaSICI> convertirToTableBeanBindingListaDetalleClienteMedidor(List datos){
        List<TableBeanBinding_DetalleMedidorZonaSICI> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();
            Integer d1, d2;
            String d3,d4,d5,d6,d8,d9,d10,d11,d12;
            Integer d7;
            try {
               d1 =  new Integer(array[0].toString());
           } catch (Exception e) {
               d1 = null;
           }

            try {
               d2 =  new Integer(array[1].toString());
           } catch (Exception e) {
               d2 = null;
           }

            try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = array[3].toString();
            } catch (Exception e) {
                d4 = null;
            }
           try {
                d5 = array[4].toString();
            } catch (Exception e) {
                d5 = null;
            }
           try {
                d6 = array[5].toString();
            } catch (Exception e) {
                d6 = null;
            }

            try {
                d7 = Integer.parseInt(array[6].toString());
            } catch (Exception e) {
                d7 = null;
            }
            try {
                d8 = array[7].toString();
            } catch (Exception e) {
                d8 = null;
            }
            try {
                d9 = array[8].toString();
            } catch (Exception e) {
                d9 = null;
            }
            try {
                d10 = array[9].toString();
            } catch (Exception e) {
                d10 = null;
            }
            try {
                d11 = array[10].toString();
            } catch (Exception e) {
                d11 = null;
            }
            try {
                d12 = array[11].toString();
            } catch (Exception e) {
                d12 = null;
            }

           lista.add(new TableBeanBinding_DetalleMedidorZonaSICI(d1, d2, d3,d4, d5,d6,d7,d8,d9,d10,d11,d12));
        }
        return lista;
    }

    public static List<TableBeanBinding_MantenimientoMedidor> convertirToTableBeanBindingListaMantenimientoMedidor(List datos){
        List<TableBeanBinding_MantenimientoMedidor> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

           String d3,d4,d5, d6;
           Integer d1,d2;
            try {
               d1 =  new Integer(array[0].toString());
           } catch (Exception e) {
               d1 = null;
           }

            try {
               d2 =  new Integer(array[1].toString());
           } catch (Exception e) {
               d2 = null;
           }

            try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = array[3].toString();
            } catch (Exception e) {
                d4 = null;
            }
           try {
                d5 = array[4].toString();
            } catch (Exception e) {
                d5 = null;
            }
           try {
                d6 = array[5].toString();
            } catch (Exception e) {
                d6 = null;
            }

           lista.add(new TableBeanBinding_MantenimientoMedidor(d1, d2, d3, d4,d5,d6));
        }
        return lista;
    }
    
     public static List<TableBeanBinding_DetallePrevioPlanManttoCorrectivo> convertirToTableBeanBindingListaPrevioPlanManttoCorrectivo(List datos){
        List<TableBeanBinding_DetallePrevioPlanManttoCorrectivo> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

           String d1,d2, d3, d4, d6, d7, d8, d9,d10, d11, d12, d13, d5, d15, d16;
           boolean d14;

           try {
               d1 =  array[0].toString();
           } catch (Exception e) {
               d1 = null;
           }

            try {
                d2 = array[1].toString();
            } catch (Exception e) {
                d2 = null;
            }

           try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = array[3].toString();
            } catch (Exception e) {
                d4 = null;
            }
           try {
                d5 = array[4].toString();
            } catch (Exception e) {
                d5 = null;
            }
           try {
                d6 = array[5].toString();
            } catch (Exception e) {
                d6 = null;
            }
           try {
                d7 = array[6].toString();
            } catch (Exception e) {
                d7 = null;
            }
           try {
                d8 = array[7].toString();
            } catch (Exception e) {
                d8 = null;
            }
           try {
                d9 = array[8].toString();
            } catch (Exception e) {
                d9 = null;
            }
           try {
                d10 = array[9].toString();
            } catch (Exception e) {
                d10 = null;
            }
           try {
                d11 = array[10].toString();
            } catch (Exception e) {
                d11 = null;
            }
           try {
                d12 = array[11].toString();
            } catch (Exception e) {
                d12 = null;
            }
           try {
                d13 = array[12].toString();
            } catch (Exception e) {
                d13 = null;
            }
           try {
                d14 = Boolean.parseBoolean(array[13].toString());
            } catch (Exception e) {
                d14 = false;
            }
           try {
                d15 = array[14].toString();
            } catch (Exception e) {
                d15 = null;
            }
           try {
                d16 = array[15].toString();
            } catch (Exception e) {
                d16 = null;
            }

           lista.add(new TableBeanBinding_DetallePrevioPlanManttoCorrectivo(d1, d2, d3, d4,d5, d6,
                   d7, d8, d9,d10, d11, d12, d13, d14, d15, d16));
        }
        return lista;
    }

    public static List<TableBeanBinding_DetallePrevioPlanManttoPreventivo> convertirToTableBeanBindingListaPrevioPlanManttoPreventivo(List datos){
        List<TableBeanBinding_DetallePrevioPlanManttoPreventivo> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

           String d1,d2, d3, d4, d5, d6, d7, d8, d9,d10, d11, d12, d13, d14;

           try {
               d1 =  array[0].toString();
           } catch (Exception e) {
               d1 = null;
           }

            try {
                d2 = array[1].toString();
            } catch (Exception e) {
                d2 = null;
            }

           try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = array[3].toString();
            } catch (Exception e) {
                d4 = null;
            }
           try {
                d5 = array[4].toString();
            } catch (Exception e) {
                d5 = null;
            }
           try {
                d6 = array[5].toString();
            } catch (Exception e) {
                d6 = null;
            }
           try {
                d7 = array[6].toString();
            } catch (Exception e) {
                d7 = null;
            }
           try {
                d8 = array[7].toString();
            } catch (Exception e) {
                d8 = null;
            }
           try {
                d9 = array[8].toString();
            } catch (Exception e) {
                d9 = null;
            }
           try {
                d10 = array[9].toString();
            } catch (Exception e) {
                d10 = null;
            }
           try {
                d11 = array[10].toString();
            } catch (Exception e) {
                d11 = null;
            }
           try {
                d12 = array[11].toString();
            } catch (Exception e) {
                d12 = null;
            }
           try {
                d13 = array[12].toString();
            } catch (Exception e) {
                d13 = null;
            }
           try {
                d14 = array[13].toString();
            } catch (Exception e) {
                d14 = null;
            }

           lista.add(new TableBeanBinding_DetallePrevioPlanManttoPreventivo(d1, d2, d3, d4,d5, d6, d7, d8, d9,d10, d11, d12, d13, d14));
        }
        return lista;
    }

    public static List<TableBeanBinding_DetalleMedidorRegionZona> convertirToTableBeanBinding_DetalleMedidorRegionZona( List datos ){
        List<TableBeanBinding_DetalleMedidorRegionZona> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

            String d1, d2, d3, d4, d5, d6, d7,d8, d9, d10, d11, d12, d13, d14, d15, d16, d17, d18, d19;

           try {
               d1 = array[0].toString();
           } catch (Exception e) {
               d1 = "";
           }

            try {
                d2 = array[1].toString();
            } catch (Exception e) {
                d2 = null;
            }

           try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = array[3].toString();
            } catch (Exception e) {
                d4 = null;
            }

            try {
                d5 = array[4].toString();
            } catch (Exception e) {
                d5 = null;
            }
            try {
                d6 = array[5].toString();
            } catch (Exception e) {
                d6 = null;
            }
            try {
                d7 = array[6].toString();
            } catch (Exception e) {
                d7 = null;
            }
            try {
                d8 = array[7].toString();
            } catch (Exception e) {
                d8 = null;
            }
            try {
                d9 = array[8].toString();
            } catch (Exception e) {
                d9 = null;
            }
            try {
                d10 = array[9].toString();
            } catch (Exception e) {
                d10 = null;
            }
            try {
                d11= array[10].toString();
            } catch (Exception e) {
                d11 = null;
            }
            try {
                d12 = array[11].toString();
            } catch (Exception e) {
                d12 = null;
            }
            try {
                d13 = array[12].toString();
            } catch (Exception e) {
                d13 = null;
            }
            try {
                d14 = array[13].toString();
            } catch (Exception e) {
                d14 = null;
            }
            try {
                d15 = array[14].toString();
            } catch (Exception e) {
                d15 = null;
            }
            try {
                d16 = array[15].toString();
            } catch (Exception e) {
                d16 = null;
            }
            try {
                d17 = array[16].toString();
            } catch (Exception e) {
                d17 = null;
            }
            try {
                d18 = array[17].toString();
            } catch (Exception e) {
                d18 = null;
            }
            try {
                d19 = array[18].toString();
            } catch (Exception e) {
                d19 = null;
            }

            lista.add(new TableBeanBinding_DetalleMedidorRegionZona( d1, d2, d3, d4, d5, d6, d7,d8, d9, d10, d11, d12, d13, d14, d15, d16, d17, d18, d19));
        }
        return lista;
    }
    
    public static List<TableBeanBinding_CabPlanMantenimiento> convertirToTableBeanBinding_CabPlanMantenimientoMedidor( List datos ){
        List<TableBeanBinding_CabPlanMantenimiento> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

            Integer d1, d4/*,d5, d6*/;
            String d2, d3/*, d7, d8*/;
         

           try {
               d1 =  new Integer(array[0].toString());
           } catch (Exception e) {
               d1 = null;
           }

            try {
                d2 = array[1].toString();
            } catch (Exception e) {
                d2 = null;
            }

           try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = new Integer(array[3].toString()).intValue();
            } catch (Exception e) {
                d4 = 0;
            }

            /*try {
                d5 = new Integer(array[4].toString()).intValue();
            } catch (Exception e) {
                d5 = 0;
            }

            try {
                d6 = new Integer(array[5].toString()).intValue();
            } catch (Exception e) {
                d6 = 0;
            }

            try {
                d7 = array[6].toString();
            } catch (Exception e) {
                d7 = "";
            }

            try {
                d8 = array[5].toString();
            } catch (Exception e) {
                d8 = "";
            }*/
          
            lista.add(new TableBeanBinding_CabPlanMantenimiento(d1, d2, d3, d4/*, d5, d6, d7, d8*/));
        }
        return lista;
    }

    public static List<TableBeanBinding_PlanMantenimientoMedidor> convertirToTableBeanBinding_ListaPlanMantenimientoMedidor( List datos ){
        List<TableBeanBinding_PlanMantenimientoMedidor> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

             Integer d1;
             String d2, d3, d4, d6, d7,d8;
             int d5;
             boolean d9;

           try {
               d1 =  new Integer(array[0].toString());
           } catch (Exception e) {
               d1 = null;
           }

            try {
                d2 = array[1].toString();
            } catch (Exception e) {
                d2 = null;
            }

           try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }
           
           try {
                d4 =  array[3].toString();
            } catch (Exception e) {
                d4 = null;
            }

            try {
                d5 = new Integer(array[4].toString()).intValue();
            } catch (Exception e) {
                d5 = 0;
            }
           try {
                d6 = array[5].toString();
            } catch (Exception e) {
                d6 = null;
            }
            try {
                d7 = array[6].toString();
            } catch (Exception e) {
                d7 = null;
            }
             try {
                d8 = array[7].toString();
            } catch (Exception e) {
                d8 = null;
            }
             try {
                d9 = new Boolean(array[8].toString()).booleanValue();
            } catch (Exception e) {
                d9 = false;
            }
            lista.add(new TableBeanBinding_PlanMantenimientoMedidor(d1, d2, d3, d4, d5, d6, d7, d8, d9));
        }
        return lista;
    }

    public static List<TableBeanBinding_PlanMantenimiento> convertirToTableBeanBinding_ListaDetallePlanMantenimiento( List datos ){
        List<TableBeanBinding_PlanMantenimiento> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

            Integer d1;
            String d2, d3,d4, d5, d6;

           try {
               d1 =  new Integer(array[0].toString());
           } catch (Exception e) {
               d1 = null;
           }

            try {
                d2 = array[1].toString();
            } catch (Exception e) {
                d2 = null;
            }

           try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = array[3].toString();
            } catch (Exception e) {
                d4 = null;
            }
           try {
                d5 = array[4].toString();
            } catch (Exception e) {
                d5 = null;
            }
            try {
                d6 = array[5].toString();
            } catch (Exception e) {
                d6 = null;
            }
            //lista.add(new TableBeanBinding_PlanMantenimiento(d1, d2, d3, d4, d5, d6));
        }
        return lista;
    }

    public static List<TableBeanBinding_TablaTipo> convertirToTableBeanBinding_ListaObjetosTablaTipo( List datos ){
        List<TableBeanBinding_TablaTipo> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

           String d1, d2, d3, d4;
           try {
               d1 =  array[0].toString();
           } catch (Exception e) {
               d1 = null;
           }

            try {
                d2 = array[1].toString();
            } catch (Exception e) {
                d2 = null;
            }

           try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = array[3].toString();
            } catch (Exception e) {
                d4 = null;
            }
            
            lista.add(new TableBeanBinding_TablaTipo(d1,d3, d4));
        }
        return lista;
    }

    public static List<TableBeanBinding_LugarContrastacion> convertitToTableBeanBindingListaLugarContrastacion(List datos){
        List<TableBeanBinding_LugarContrastacion> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

           String d1,d2, d3, d4,d5;

           try {
               d1 =  array[0].toString();
           } catch (Exception e) {
               d1 = null;
           }

            try {
                d2 = array[1].toString();
            } catch (Exception e) {
                d2 = null;
            }

           try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = array[3].toString();
            } catch (Exception e) {
                d4 = null;
            }
           try{
               d5=array[4].toString();
           } catch(Exception e){
               d5 = null;
           }
           lista.add(new TableBeanBinding_LugarContrastacion(d1, d2, d3, d4,d5));
        }
        return lista;
    }

    public static List<TableBeanBinding_Precinto> convertirToTableBeanBindingListaPrecintoMedidor(List datos){
        List<TableBeanBinding_Precinto> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

           String d1,d2, d3, d4;

           try {
               d1 =  array[0].toString();
           } catch (Exception e) {
               d1 = null;
           }

            try {
                d2 = array[1].toString();
            } catch (Exception e) {
                d2 = null;
            }

           try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = array[3].toString();
            } catch (Exception e) {
                d4 = null;
            }
           lista.add(new TableBeanBinding_Precinto(d1, d2, d3, d4));
        }
        return lista;
    }

    public static List<TableBeanBinding_MovimientoMedidor> convertirToTableBeanBinding_ListaMovimientosMedidor( List datos ){
        List<TableBeanBinding_MovimientoMedidor> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

           Integer d1;
           String d2, d3, d4, d5, d6;

           try {
               d1 =  new Integer(array[0].toString());
           } catch (Exception e) {
               d1 = null;
           }

            try {
                d2 = array[1].toString();
            } catch (Exception e) {
                d2 = null;
            }

           try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = array[3].toString();
            } catch (Exception e) {
                d4 = null;
            }
           try {
                d5 = array[4].toString();
            } catch (Exception e) {
                d5 = null;
            }
           try {
                d6 = array[5].toString();
            } catch (Exception e) {
                d6 = null;
            }

            lista.add(new TableBeanBinding_MovimientoMedidor(d1, d2, d3, d4, d5, d6));
        }
        return lista;
    }

    public static List<TableBeanBinding_DetalleClienteMedidor> convertirToTableBeanBinding_ListaDetalleClienteMedidor( List datos ){
        List<TableBeanBinding_DetalleClienteMedidor> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

            Integer d1;
            String d2, d3,d5, d6, d8,d9,d10;
            Integer d4;
            Boolean d7;

           try {
               d1 =  new Integer(array[0].toString());
           } catch (Exception e) {
               d1 = null;
           }

            try {
                d2 = array[1].toString();
            } catch (Exception e) {
                d2 = null;
            }

           try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = new Integer(array[3].toString());
            } catch (Exception e) {
                d4 = null;
            }
           try {
                d5 = array[4].toString();
            } catch (Exception e) {
                d5 = null;
            }

            try {
                d6 = array[5].toString();
            } catch (Exception e) {
                d6 = null;
            }

            try {
                d7 =  Boolean.parseBoolean(array[6].toString());
            } catch (Exception e) {
                d7 = null;
            }
            try {
                d8 = array[7].toString();
            } catch (Exception e) {
                d8 = null;
            }
            try {
                d9 = array[8].toString();
            } catch (Exception e) {
                d9 = null;
            }
            try {
                d10 = array[9].toString();
            } catch (Exception e) {
                d10 = null;
            }
            lista.add(new TableBeanBinding_DetalleClienteMedidor(d1, d2, d3, d4, d5, d6,d7, d8, d9, d10));
        }
        return lista;
    }

    public static List<TableBeanBinding_PruebaCMedidor> convertirToTableBeanBinding_ListaPruebasContrastacion( List datos ){
        List<TableBeanBinding_PruebaCMedidor> lista = new ArrayList(1);
        for( Object obj : datos ){
            Object[] array = ((List) obj).toArray();

           int d1;
           String d2, d3, d4, d5, d7;
           Boolean d6 ,d8;
           try {
               d1 =  new Integer(array[0].toString()).intValue();
           } catch (Exception e) {
               d1 = 0;
           }

            try {
                d2 = array[1].toString();
            } catch (Exception e) {
                d2 = null;
            }

           try {
                d3 =  array[2].toString();
            } catch (Exception e) {
                d3 = null;
            }

            try {
                d4 = array[3].toString();
            } catch (Exception e) {
                d4 = null;
            }
           try {
                d5 = array[4].toString();
            } catch (Exception e) {
                d5 = null;
            }
           try {
                d6 = new Boolean(array[5].toString());
            } catch (Exception e) {
                d6 = null;
            }
           try {
                d7 = array[6].toString();
            } catch (Exception e) {
                d7 = null;
            }
           try {
                d8 = new Boolean(array[7].toString());
            } catch (Exception e) {
                d8 = null;
            }

            lista.add(new TableBeanBinding_PruebaCMedidor(d1, d2, d3, d4, d5, d6, d7,d8));
        }
        return lista;
    }
}
