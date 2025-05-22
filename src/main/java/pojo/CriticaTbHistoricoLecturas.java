/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbHistoricoLecturas;
import comercial.helper.Parametro;
import java.util.List;

/**
 *
 * @author pablojesus
 */
public class CriticaTbHistoricoLecturas {

    private int cantidadCriticas = 0;
    private int cantidadAtipicas = 0;
    private int cantidadAprobadas = 0;
    private TbHistoricoLecturas tbHistoricoLecturas = null;
    private boolean consumoCero;
    private boolean consumoNegativo;
    private boolean considerarLecturasConImpedimento;
    private me_TableBeanBinding_lecturas_para_criticar_por_ruta tbb = null;
    private List<String> listaObservaciones = null;
    private int porcentaje = 0;
    private Integer diferenciaConsumoActualConPromedio;

    public CriticaTbHistoricoLecturas(me_TableBeanBinding_lecturas_para_criticar_por_ruta tbb, TbHistoricoLecturas tbHistoricoLecturas, List<String> listaObservaciones) {
        this.listaObservaciones = listaObservaciones;
        this.tbb = tbb;
        this.tbHistoricoLecturas = tbHistoricoLecturas;
    }

    public void asignarCantidades(int cantidadAprobadas, int cantidadAtipicas, int cantidadCriticas) {
        this.cantidadAprobadas = cantidadAprobadas;
        this.cantidadAtipicas = cantidadAtipicas;
        this.cantidadCriticas = cantidadCriticas;
    }

    public void asignarParametros(int porcentaje, boolean consumoCero, boolean consumoNegativo, boolean considerarLecturasConImpedimento, Integer diferenciaConsumo) {
        this.porcentaje = porcentaje;
        this.consumoCero = consumoCero;
        this.consumoNegativo = consumoNegativo;
        this.considerarLecturasConImpedimento = considerarLecturasConImpedimento;
        this.diferenciaConsumoActualConPromedio = diferenciaConsumo;
    }

    private Parametro getTipoCritica() {
        if (tbb == null) {
            throw new NullPointerException("PARAMETRO NULO");
        }
        String idTipoSuministro = tbb.getId_tipo_suministro_t();
        String suministroMultifamiliarPrincipal = Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getVal();
        int volumenConsiderarRangoMaximo = 10;
        double porcentajePromedio = tbb.getProm_consu() * porcentaje * 0.01;
        double porcMin = tbb.getProm_consu() - porcentajePromedio;
        double porcMax = tbb.getProm_consu() + porcentajePromedio;
        int promedioRedondeado = (int)Math.round(tbb.getProm_consu());
        if ((tbb.getId_impedimento() == Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getInt() && tbb.getId_impedimento_anterior() == Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getInt()) && (tbb.getId_tipo_lectura() == Parametro.idTipoLectura_MEDICION_NORMAL.getInt() || tbb.getId_tipo_lectura() == Parametro.idTipoLectura_MEDICION_INICIAL.getInt())) {
            int diasLectura = tbb.getNum_dias();
            if(diasLectura>= Parametro.idDiaLecturaMedidor_MINIMO.getInt()&& diasLectura<=Parametro.idDiaLecturaMedidor_MAXIMO.getInt()){
                int consumo = tbb.getLectur() - tbb.getLect_anterior();
                if (tbb.getTiene_unidad_uso_clase_residencial()) {//si es 0, esto kiere decir ke no tiene unidad de uso,por causa d ke es un Sum. Mult o Sum.AreaC
                    if (((consumo > (2*promedioRedondeado)) && (consumo >= (2 * tbb.getVolumen_asignado()))) && promedioRedondeado >= 0 && (idTipoSuministro.compareTo(suministroMultifamiliarPrincipal)!=0)) {
                        return Parametro.IdTipoLecturaCriticaT_ATIPICA;
                    }
                }
                if ((consumo < porcMin || (consumo > porcMax &&  consumo>volumenConsiderarRangoMaximo)) && tbb.getProm_consu() > 0 && porcentaje > 0 && consumo > 0) {
                    if(this.diferenciaConsumoActualConPromedio != null){
                        double diferenciaConsumoSuministro = (double)consumo - tbb.getProm_consu();
                        diferenciaConsumoSuministro = Math.abs(diferenciaConsumoSuministro);
                        if(diferenciaConsumoSuministro >= this.diferenciaConsumoActualConPromedio){
                            return Parametro.IdTipoLecturaCriticaT_MAYOR_MENOR;
                        }
                    }else{
                        return Parametro.IdTipoLecturaCriticaT_MAYOR_MENOR;
                    }
                }
                if (consumo == 0) {
                    return Parametro.IdTipoLecturaCriticaT_DIFERENCIA_CERO;
                }
                if (consumo < 0) {
                    return Parametro.IdTipoLecturaCriticaT_DIFERENCIA_NEGATIVA;
                }
                return Parametro.IdTipoLecturaCriticaT_APROBADA;
            }else{
                return Parametro.IdTipoLecturaCriticaT_DIAS_NO_VALIDOS;
            }
        } else {
            if(tbb.getId_impedimento() != Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getInt()){
                return Parametro.IdTipoLecturaCriticaT_IMPEDIMENTO;
            }
            return Parametro.IdTipoLecturaCriticaT_APROBADA;
        }
    }

    public void criticar() {
        Parametro tipoCritica = getTipoCritica();
        switch (tipoCritica) {
            case IdTipoLecturaCriticaT_ATIPICA: {
                if (tbb.getYa_sido_criticada()) {
                    if(tbHistoricoLecturas.getIdLecturaTipoCriticaT() != null && tbHistoricoLecturas.getIdLecturaTipoCriticaT().equals(Parametro.IdTipoLecturaCriticaT_ATIPICA.getVal())) {
                        cantidadCriticas--;
                        cantidadAtipicas--;
                        tbHistoricoLecturas.setLecturaFlagCriticada(false);
                        tbHistoricoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_SEGUNDA_ATIPICA.getVal());
                        tbHistoricoLecturas.setLecturaFlagFinal(true);
                        tbHistoricoLecturas.setLecturaFacturable(true);
                    } else {
                        cantidadAtipicas++;
                        tbHistoricoLecturas.setLecturaFlagCriticada(true);
                        tbHistoricoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_ATIPICA.getVal());
                        tbHistoricoLecturas.setLecturaFlagFinal(false);
                    }
                } else {
                    cantidadAtipicas++;
                    tbHistoricoLecturas.setLecturaFlagCriticada(true);
                    tbHistoricoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_ATIPICA.getVal());
                    tbHistoricoLecturas.setLecturaFlagFinal(false);
                }
            }
            break;
            case IdTipoLecturaCriticaT_MAYOR_MENOR: {
                /*if (obj.getYa_sido_criticada()) {
                cant_crit--;
                historicoLecturas.setLecturaFlagCriticada(false);
                historicoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_NOTIFICACION.getVal());
                historicoLecturas.setLecturaFlagFinal(true);
                } else {*/
                tbHistoricoLecturas.setLecturaFlagCriticada(true);
                tbHistoricoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_MAYOR_MENOR.getVal());
                tbHistoricoLecturas.setLecturaFlagFinal(false);

                //}
            }
            break;
            case IdTipoLecturaCriticaT_IMPEDIMENTO: {
                if(considerarLecturasConImpedimento){
                    tbHistoricoLecturas.setLecturaFlagCriticada(true);
                    tbHistoricoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_IMPEDIMENTO.getVal());
                    tbHistoricoLecturas.setLecturaFlagFinal(false);
                }else{
                    tbHistoricoLecturas.setLecturaFlagCriticada(false);
                    tbHistoricoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_APROBADA.getVal());
                    tbHistoricoLecturas.setLecturaFlagFinal(true);
                    tbHistoricoLecturas.setLecturaFacturable(true);
                    cantidadAprobadas++;
                }
            }
            break;
            case IdTipoLecturaCriticaT_DIFERENCIA_CERO: {
                if (consumoCero) {
                    tbHistoricoLecturas.setLecturaFlagCriticada(true);
                    tbHistoricoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_DIFERENCIA_CERO.getVal());
                    tbHistoricoLecturas.setLecturaFlagFinal(false);
                } else {
                    tbHistoricoLecturas.setLecturaFlagCriticada(false);
                    tbHistoricoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_APROBADA.getVal());
                    tbHistoricoLecturas.setLecturaFlagFinal(true);
                    tbHistoricoLecturas.setLecturaFacturable(true);
                    cantidadAprobadas++;
                }

            }
            break;
            case IdTipoLecturaCriticaT_DIFERENCIA_NEGATIVA: {
                if (consumoNegativo) {
                    tbHistoricoLecturas.setLecturaFlagCriticada(true);
                    tbHistoricoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_DIFERENCIA_NEGATIVA.getVal());
                    tbHistoricoLecturas.setLecturaFlagFinal(false);
                } else {
                    tbHistoricoLecturas.setLecturaFlagCriticada(false);
                    tbHistoricoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_APROBADA.getVal());
                    tbHistoricoLecturas.setLecturaFlagFinal(true);
                    tbHistoricoLecturas.setLecturaFacturable(true);
                    cantidadAprobadas++;
                }
            }
            break;
            case IdTipoLecturaCriticaT_DIAS_NO_VALIDOS: {
                tbHistoricoLecturas.setLecturaFlagCriticada(false);
                tbHistoricoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_DIAS_NO_VALIDOS.getVal());
                tbHistoricoLecturas.setLecturaFlagFinal(true);
                tbHistoricoLecturas.setLecturaFacturable(true);
            }
            break;
            case IdTipoLecturaCriticaT_APROBADA: {
                tbHistoricoLecturas.setLecturaFlagCriticada(false);
                tbHistoricoLecturas.setIdLecturaTipoCriticaT(Parametro.IdTipoLecturaCriticaT_APROBADA.getVal());
                tbHistoricoLecturas.setLecturaFlagFinal(true);
                tbHistoricoLecturas.setLecturaFacturable(true);
                if (tbHistoricoLecturas.getEstadoLectura() == 1) {
                    cantidadAprobadas++;
                }
            }
            break;
        }
    }

    public int getCantidadAprobadas() {
        return cantidadAprobadas;
    }

    public int getCantidadAtipicas() {
        return cantidadAtipicas;
    }

    public int getCantidadCriticas() {
        return cantidadCriticas;
    }

    public TbHistoricoLecturas getTbHistoricoLecturas() {
        return tbHistoricoLecturas;
    }
}
