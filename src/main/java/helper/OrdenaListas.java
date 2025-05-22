/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import comercial.entity.TbCategoria;
import comercial.entity.TbConceptos;
import comercial.entity.TbConvenioCuotas;
import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbGrupo;
import comercial.entity.TbLocalidad;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorCalidadAgua;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbSeguimientoIncidencia;
import comercial.entity.TbSeguimientoProblema;
import comercial.entity.TbSeguimientoQuejas;
import comercial.entity.TbSeguimientoReclamos;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import otass.entity.TbProyectoOtass;
import otass.entity.TbProyectoOtassBienesServicios;
import otass.entity.TbProyectoOtassDocumentoSustento;
import otass.entity.TbProyectoOtassPersonal;
import otass.entity.TbProyectoOtassPersonalMeta;
import otass.entity.TbProyectoOtassPersonalMetaDetalle;
import otass.entity.TbProyectoOtassSaldo;
import otass.entity.TbProyectoOtassZonal;
import to.TO_ObjetoTipo;

/**
 *
 * @author pablojesus
 */
public class OrdenaListas {

    public static void ordenarTbSectorAgua(final List<TbSectorAgua> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbSectorAgua>() {

                @Override
                public int compare(TbSectorAgua o1, TbSectorAgua o2) {
                    return ((asc ? 1 : -1) * (o1.getTbSectorAguaPK().getIdProvincia() * 1000 + o1.getTbSectorAguaPK().getIdDistrito() * 100 + o1.getTbSectorAguaPK().getNumSectorAgua() - o2.getTbSectorAguaPK().getIdProvincia() * 1000 + o2.getTbSectorAguaPK().getIdDistrito() * 100 + o2.getTbSectorAguaPK().getNumSectorAgua()));
                }
            });
        }
    }

    public static void ordenarTbSectorDesague(final List<TbSectorDesague> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbSectorDesague>() {

                @Override
                public int compare(TbSectorDesague o1, TbSectorDesague o2) {
                    return ((asc ? 1 : -1) * (o1.getTbSectorDesaguePK().getIdProvincia() * 1000 + o1.getTbSectorDesaguePK().getIdDistrito() * 100 + o1.getTbSectorDesaguePK().getNumSectorDesague() - o2.getTbSectorDesaguePK().getIdProvincia() * 1000 + o2.getTbSectorDesaguePK().getIdDistrito() * 100 + o2.getTbSectorDesaguePK().getNumSectorDesague()));
                }
            });
        }
    }

    public static void ordenarTbCategoria(final List<TbCategoria> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbCategoria>() {

                @Override
                public int compare(TbCategoria o1, TbCategoria o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdCorrCategoria() - o2.getIdCorrCategoria());
                }
            });
        }
    }

    public static void ordenarTbGrupo(final List<TbGrupo> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbGrupo>() {

                @Override
                public int compare(TbGrupo o1, TbGrupo o2) {
                    return (asc ? 1 : -1) * (int) (o1.getNumGrupo() - o2.getNumGrupo());
                }
            });
        }
    }

    public static void ordenarTbConceptos(List<TbConceptos> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbConceptos>() {

                @Override
                public int compare(TbConceptos o1, TbConceptos o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdConcepto() - o2.getIdConcepto());
                }
            });
        }
    }

    public static void ordenarTbRutaLectura(List<TbRutaLectura> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbRutaLectura>() {

                @Override
                public int compare(TbRutaLectura o1, TbRutaLectura o2) {
                    return (asc ? 1 : -1) * (int) (o1.getNumCorrRutaLectura() - o2.getNumCorrRutaLectura());
                }
            });
        }
    }

    public static void ordenarTbRutaReparto(List<TbRutaReparto> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbRutaReparto>() {

                @Override
                public int compare(TbRutaReparto o1, TbRutaReparto o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdCorrRutaReparto() - o2.getIdCorrRutaReparto());
                }
            });
        }
    }

    public static void ordenarTbCronogramaFacturacion(List<TbCronogramaFacturacion> lista, final boolean asc) {

        if (lista != null) {
            Collections.sort(lista, new Comparator<TbCronogramaFacturacion>() {

                @Override
                public int compare(TbCronogramaFacturacion o1, TbCronogramaFacturacion o2) {
                    return (asc ? 1 : -1) * (int) (o1.getTbCronogramaFacturacionPK().getAnio() * 1000 + o1.getTbCronogramaFacturacionPK().getMes() * 100)
                            - (o2.getTbCronogramaFacturacionPK().getAnio() * 1000 + o2.getTbCronogramaFacturacionPK().getMes() * 100);
                }
            });
        }

    }

    public static void ordenarTbReciboFacturacionCargos(List<TbReciboFacturacionCargos> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbReciboFacturacionCargos>() {

                @Override
                public int compare(TbReciboFacturacionCargos o1, TbReciboFacturacionCargos o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdCorrReciboFacturacionCargos() - o2.getIdCorrReciboFacturacionCargos());
                }
            });
        }
    }

    public static void ordenarTbNotaDetalleCargos(List<TbNotaDetalleCargos> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbNotaDetalleCargos>() {

                @Override
                public int compare(TbNotaDetalleCargos o1, TbNotaDetalleCargos o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdCorrNotaDetalleCargos() - o2.getIdCorrNotaDetalleCargos());
                }
            });
        }
    }
    
    public static void ordenarTbConvenioCuotas(List<TbConvenioCuotas> lista, final boolean asc) {

        if (lista != null) {
            Collections.sort(lista, new Comparator<TbConvenioCuotas>() {

                @Override
                public int compare(TbConvenioCuotas o1, TbConvenioCuotas o2) {
                    return (asc ? 1 : -1) * (o1.getTbConvenioCuotasPK().getNumCuota() - o2.getTbConvenioCuotasPK().getNumCuota());
                }
            });
        }

    }

    public static void ordenarTbConvenioRecibos(List<TbConvenioRecibos> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbConvenioRecibos>() {

                @Override
                public int compare(TbConvenioRecibos o1, TbConvenioRecibos o2) {
                    return (asc ? 1 : -1) * (o1.getIdCorrConvenioDocumentos().intValue() - o2.getIdCorrConvenioDocumentos().intValue());
                }
            });
        }
    }

    public static void ordenarTO_ObjetoTipoPorId(List<TO_ObjetoTipo> lista, final boolean asc) {
        if (lista != null && !lista.isEmpty()) {
            Comparator<TO_ObjetoTipo> comparator = null;
            try {
                comparator = new Comparator<TO_ObjetoTipo>() {

                    @Override
                    public int compare(TO_ObjetoTipo o1, TO_ObjetoTipo o2) {
                        return (asc ? 1 : -1) * (Integer.valueOf(o1.getId()) - Integer.valueOf(o2.getId()));
                    }
                };

            } catch (NumberFormatException nfe) {
                comparator = new Comparator<TO_ObjetoTipo>() {

                    @Override
                    public int compare(TO_ObjetoTipo o1, TO_ObjetoTipo o2) {
                        return (asc ? 1 : -1) * (o1.getId().compareTo(o2.getId()));
                    }
                };
            }

            Collections.sort(lista, comparator);
        }
    }

    public static void ordenarTO_ObjetoTipoPorDesc(List<TO_ObjetoTipo> lista, final boolean asc) {
        if (lista != null && !lista.isEmpty()) {
            Comparator<TO_ObjetoTipo> comparator = null;
            comparator = new Comparator<TO_ObjetoTipo>() {

                @Override
                public int compare(TO_ObjetoTipo o1, TO_ObjetoTipo o2) {
                    return (asc ? 1 : -1) * (o1.getDescripcion().compareTo(o2.getDescripcion()));
                }
            };

            Collections.sort(lista, comparator);
        }
    }

    public static void ordenarTbSeguimientoReclamos(List<TbSeguimientoReclamos> lista, final boolean asc) {
        if (lista != null && !lista.isEmpty()) {
            Collections.sort(lista, new Comparator<TbSeguimientoReclamos>() {

                @Override
                public int compare(TbSeguimientoReclamos o1, TbSeguimientoReclamos o2) {
                    return (asc ? 1 : -1) * (o1.getIdCorrSeguimientoReclamos().compareTo(o2.getIdCorrSeguimientoReclamos()));
                }
            });
        }
    }

    public static void ordenarTbSeguimientoRecursoRecosideracion(List<TbSeguimientoRecursoReconsideracion> lista, final boolean asc) {
        if (lista != null && !lista.isEmpty()) {
            Collections.sort(lista, new Comparator<TbSeguimientoRecursoReconsideracion>() {

                @Override
                public int compare(TbSeguimientoRecursoReconsideracion o1, TbSeguimientoRecursoReconsideracion o2) {
                    return (asc ? 1 : -1) * (o1.getIdCorrSeguimientoRecursoReconsideracion().compareTo(o2.getIdCorrSeguimientoRecursoReconsideracion()));
                }
            });
        }
    }

    public static void ordenarTbSeguimientoRecursoApelacion(List<TbSeguimientoRecursoApelacion> lista, final boolean asc) {
        if (lista != null && !lista.isEmpty()) {
            Collections.sort(lista, new Comparator<TbSeguimientoRecursoApelacion>() {

                @Override
                public int compare(TbSeguimientoRecursoApelacion o1, TbSeguimientoRecursoApelacion o2) {
                    return (asc ? 1 : -1) * (o1.getIdCorrSeguimientoRecursoApelacion().compareTo(o2.getIdCorrSeguimientoRecursoApelacion()));
                }
            });
        }
    }

    public static void ordenarTbSeguimientoProblemas(List<TbSeguimientoProblema> lista, final boolean asc) {
        if (lista != null && !lista.isEmpty()) {
            Collections.sort(lista, new Comparator<TbSeguimientoProblema>() {

                @Override
                public int compare(TbSeguimientoProblema o1, TbSeguimientoProblema o2) {
                    return (asc ? 1 : -1) * (o1.getIdCorrSeguimientoProblemas().compareTo(o2.getIdCorrSeguimientoProblemas()));
                }
            });
        }
    }
    
    public static void ordenarTbSectorCalidadAgua(final List<TbSectorCalidadAgua> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbSectorCalidadAgua>() {

                @Override
                public int compare(TbSectorCalidadAgua o1, TbSectorCalidadAgua o2) {
                    return (asc ? 1 : -1) * (o1.getIdCorrSectorCalidadAgua()- o2.getIdCorrSectorCalidadAgua());
                }
            });
        }
    }
    
    public static void ordenarTbLocalidad(final List<TbLocalidad> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbLocalidad>() {
                @Override
                public int compare(TbLocalidad o1, TbLocalidad o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdCorrLocalidad() - o2.getIdCorrLocalidad());
                }
            });
        }
    }
    
    public static void ordenarTbSeguimientoQuejas(List<TbSeguimientoQuejas> lista, final boolean asc) {
        if (lista != null && !lista.isEmpty()) {
            Collections.sort(lista, new Comparator<TbSeguimientoQuejas>() {
                @Override
                public int compare(TbSeguimientoQuejas o1, TbSeguimientoQuejas o2) {
                    return (asc ? 1 : -1) * (o1.getIdCorrSeguimientoQuejas().compareTo(o2.getIdCorrSeguimientoQuejas()));
                }
            });
        }
    }
    
    public static void ordenarTbSeguimientoIncidencias(List<TbSeguimientoIncidencia> lista, final boolean asc) {
        if (lista != null && !lista.isEmpty()) {
            Collections.sort(lista, new Comparator<TbSeguimientoIncidencia>() {

                @Override
                public int compare(TbSeguimientoIncidencia o1, TbSeguimientoIncidencia o2) {
                    return (asc ? 1 : -1) * (o1.getIdCorrSeguimientoIncidencias().compareTo(o2.getIdCorrSeguimientoIncidencias()));
                }
            });
        }
    }
    
    public static void ordenarTbProyectoOtass(final List<TbProyectoOtass> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbProyectoOtass>() {
                @Override
                public int compare(TbProyectoOtass o1, TbProyectoOtass o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdProyectoOtass() - o2.getIdProyectoOtass());
                }
            });
        }
    }
    
    public static void ordenarTbProyectoOtassZonal(final List<TbProyectoOtassZonal> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbProyectoOtassZonal>() {
                @Override
                public int compare(TbProyectoOtassZonal o1, TbProyectoOtassZonal o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdProyectoOtassZonal() - o2.getIdProyectoOtassZonal());
                }
            });
        }
    }
    
    public static void ordenarTbProyectoOtassPersonal(final List<TbProyectoOtassPersonal> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbProyectoOtassPersonal>() {
                @Override
                public int compare(TbProyectoOtassPersonal o1, TbProyectoOtassPersonal o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdProyectoOtassPersonal()- o2.getIdProyectoOtassPersonal());
                }
            });
        }
    }
    
    public static void ordenarTbProyectoOtassPersonalMeta(final List<TbProyectoOtassPersonalMeta> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbProyectoOtassPersonalMeta>() {
                @Override
                public int compare(TbProyectoOtassPersonalMeta o1, TbProyectoOtassPersonalMeta o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdMeta()- o2.getIdMeta());
                }
            });
        }
    }
    
    public static void ordenarTbProyectoOtassPersonalMetaDetalle(final List<TbProyectoOtassPersonalMetaDetalle> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbProyectoOtassPersonalMetaDetalle>() {
                @Override
                public int compare(TbProyectoOtassPersonalMetaDetalle o1, TbProyectoOtassPersonalMetaDetalle o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdMetaDetalle()- o2.getIdMetaDetalle());
                }
            });
        }
    }
    
    public static void ordenarTbProyectoOtassDocumentoSustento(final List<TbProyectoOtassDocumentoSustento> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbProyectoOtassDocumentoSustento>() {
                @Override
                public int compare(TbProyectoOtassDocumentoSustento o1, TbProyectoOtassDocumentoSustento o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdDocumentoSustento()- o2.getIdDocumentoSustento());
                }
            });
        }
    }
    
    public static void ordenarTbProyectoOtassBienesServicios(final List<TbProyectoOtassBienesServicios> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbProyectoOtassBienesServicios>() {
                @Override
                public int compare(TbProyectoOtassBienesServicios o1, TbProyectoOtassBienesServicios o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdBienServicio()- o2.getIdBienServicio());
                }
            });
        }
    }
    
    public static void ordenarTbProyectoOtassSaldo(final List<TbProyectoOtassSaldo> lista, final boolean asc) {
        if (lista != null) {
            Collections.sort(lista, new Comparator<TbProyectoOtassSaldo>() {
                @Override
                public int compare(TbProyectoOtassSaldo o1, TbProyectoOtassSaldo o2) {
                    return (asc ? 1 : -1) * (int) (o1.getIdSaldo()- o2.getIdSaldo());
                }
            });
        }
    }
        
}
