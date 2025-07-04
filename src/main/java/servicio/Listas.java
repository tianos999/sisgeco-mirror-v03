/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import comercial.dao.entity.TbCisternaPlacasFacadeLocal;
import comercial.dao.entity.facturacionelectronica.TbMotivoNotaFacadeLocal;
import comercial.dao.entity.facturacionelectronica.TbUbigeoFacadeLocal;
import comercial.entity.TbAmbitoTarifario;
import comercial.entity.TbAvanceCicloConsumoImporte;
import comercial.entity.TbCartera;
import comercial.entity.TbCategoria;
import comercial.entity.TbCiclo;
import comercial.entity.TbCisternaPlacas;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbLocalidad;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPozo;
import comercial.entity.TbProvincia;
import comercial.entity.TbRecaudador;
import comercial.entity.TbReclamoMedioProbatorio;
import comercial.entity.TbResponsableReclamosProblemas;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbServicio;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.entity.TbZonal;
import comercial.entity.TbZonalCoordinadorComercial;
import comercial.entity.TbZonalJefe;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.OrdenaListas;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import otass.dao.TbProyectoOtassFacadeLocal;
import otass.dao.TbProyectoOtassPersonalFacadeLocal;
import otass.dao.TbProyectoOtassPersonalMetaFacadeLocal;
import otass.dao.TbProyectoOtassZonalFacadeLocal;
import otass.entity.TbProyectoOtass;
import otass.entity.TbProyectoOtassPersonal;
import otass.entity.TbProyectoOtassPersonalMeta;
import otass.entity.TbProyectoOtassZonal;
import seguridad.servicios.ServicioUsuario;
import to.TO_AvanceCicloConsumoImporte;
import to.TO_Cartera;
import to.TO_Categoria;
import to.TO_Ciclo;
import to.TO_ConsultaAvanceConsumoImporte;
import to.TO_Grupo_Mant;
import to.TO_Localidad;
import to.TO_MotivoNota;
import to.TO_ObjetoTipo;
import to.TO_Pozo;
import to.TO_Recaudador;
import to.TO_Ubigeo;

/**
 *
 * @author pablojesus
 */
@Service
public class Listas {

    @Autowired
    private ConsultasListasDAOLocal consultasDAOLocal;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private TbCisternaPlacasFacadeLocal tbCisternaPlacasFacadeLocal;
    @Autowired
    private TbUbigeoFacadeLocal tbUbigeoFacadeLocal;
    @Autowired
    private TbMotivoNotaFacadeLocal tbMotivoNotaFacadeLocal;
    @Autowired
    private TbProyectoOtassFacadeLocal tbProyectoOtassFacadeLocal;
    @Autowired
    private TbProyectoOtassZonalFacadeLocal tbProyectoOtassZonalFacadeLocal;
    @Autowired
    private TbProyectoOtassPersonalFacadeLocal tbProyectoOtassPersonalFacadeLocal;
    @Autowired
    private TbProyectoOtassPersonalMetaFacadeLocal tbProyectoOtassPersonalMetaFacadeLocal;
    
    private static Logger verlog = LoggerFactory.getLogger(Listas.class);

    public List<TbCategoria> obtenerListaCategorias_E() {
        List<TbCategoria> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultasDAOLocal.obtenerListaCategorias_E(s);
        } catch (Exception he) {
            verlog.warn("obtenerListaCategorias_E --- ", he);
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }

    public List<TO_Categoria> obtenerListaCategorias_E_TO() {
        Session s = null;
        List<TO_Categoria> lista = new ArrayList();
        try {
            s = Sesion.getSesionComercial();
            List<TbCategoria> listaTbCategorias = consultasDAOLocal.obtenerListaCategorias_E(s);
            for (TbCategoria tbCategoria : listaTbCategorias) {
                TO_Categoria to_Categoria = new TO_Categoria();
                to_Categoria.setId(tbCategoria.getIdCorrCategoria());//antes setIdCategoria
                to_Categoria.setAbreviatura(tbCategoria.getAbreviatura());
                to_Categoria.setDescripcion(tbCategoria.getDescripcionCategoria());
                to_Categoria.setIdClaseUnidUso(tbCategoria.getIdClaseUnidadUsoT());
                TbObjetoTipo obtenerOT = obtenerOT(servicioListas.getListaClaseUnidadUso(), tbCategoria.getIdClaseUnidadUsoT());
                to_Categoria.setDescClaseUnidUso(obtenerOT.getDescripcion());
//                TbAmbitoTarifarioCategoriaVolumenMinimo tbAmbitoTarifarioCategoriaVolumenMinimo = tbCategoria.getTbCategoriaVolumenMinimo();
//                if (tbAmbitoTarifarioCategoriaVolumenMinimo != null) {
//                    to_Categoria.setVolumenMinimo(tbAmbitoTarifarioCategoriaVolumenMinimo.getVolumenMinimo());
//                }
//                List<TbCategoriaVolumenesAsignados> listTbCategoriaVolumenesAsignados = (List<TbCategoriaVolumenesAsignados>) tbCategoria.getTbCategoriaVolumenesAsignadosCollection();
//                if (listTbCategoriaVolumenesAsignados != null) {
//                    String volumenesAsignados = "";
//                    for (TbCategoriaVolumenesAsignados TbCategoriaVolumenesAsignados : listTbCategoriaVolumenesAsignados) {
//                        volumenesAsignados = String.valueOf(TbCategoriaVolumenesAsignados.getVolumenAsignado()).concat(!volumenesAsignados.isEmpty() ? " , " + volumenesAsignados : "");
//                    }
//                    to_Categoria.setVolumenesAsignados(volumenesAsignados);
//                }
                lista.add(to_Categoria);
            }
        } catch (Exception e) {
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }

        return lista;
    }

    public List<TbServicio> obtenerListaServicioMantenimiento() {
        List<TbServicio> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultasDAOLocal.obtenerListaServicioMantenimiento(s);
        } catch (Exception e) {
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }

    public List<TbResponsableReclamosProblemas> obtenerListasResponsablesReclamosProblemas() {
        List<TbResponsableReclamosProblemas> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultasDAOLocal.obtenerListasResponsablesReclamosProblemas(s);
        } catch (Exception e) {
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }
    
    public static TbObjetoTipo obtenerOT(List<TbObjetoTipo> lista, String idObjetoTipo) {
        TbObjetoTipo tbObjetoTipo = null;
        for (TbObjetoTipo tbObjTipo : lista) {
            if (tbObjTipo.getTbObjetoTipoPK().getIdObjetoTipo().trim().equals(idObjetoTipo.trim())) {
                tbObjetoTipo = tbObjTipo;
                break;
            }
        }
        return tbObjetoTipo;
    }

    public List<TO_Ciclo> obtenerCiclos_TO(int id_provincia_user, int id_distrito_user) throws Exception {
        List<TO_Ciclo> lista_to = new ArrayList<TO_Ciclo>();
        try {
            servicioListas.cargaListaCiclo();
            List<TbCiclo> lista = servicioListas.getListaCiclo();
            for (TbCiclo tbCiclo : lista) {
                String id = tbCiclo.getTbCicloPK().getIdProvinciaCiclo() + "-" + tbCiclo.getTbCicloPK().getIdDistritoCiclo() + "-" + tbCiclo.getTbCicloPK().getIdCiclo();
                if (id_provincia_user == 0) {
                    lista_to.add(new TO_Ciclo(id, "" + tbCiclo.getTbCicloPK().getIdCiclo(), tbCiclo.getDescripcion(), tbCiclo.getTbDistrito().getTbProvincia().getDescripcionProvincia() + "-" + tbCiclo.getTbDistrito().getDescripcionDistrito(), "" + tbCiclo.getTbDistrito().getTbProvincia().getIdProvincia(), "" + tbCiclo.getTbDistrito().getTbDistritoPK().getIdDistrito(),tbCiclo.getVigente()));
                } else {
                    if (id_distrito_user == 0) {
                        if (id_provincia_user == tbCiclo.getTbCicloPK().getIdProvinciaCiclo()) {
                            lista_to.add(new TO_Ciclo(id, "" + tbCiclo.getTbCicloPK().getIdCiclo(), tbCiclo.getDescripcion(), tbCiclo.getTbDistrito().getTbProvincia().getDescripcionProvincia() + "-" + tbCiclo.getTbDistrito().getDescripcionDistrito(), "" + tbCiclo.getTbDistrito().getTbProvincia().getIdProvincia(), "" + tbCiclo.getTbDistrito().getTbDistritoPK().getIdDistrito(),tbCiclo.getVigente()));
                        }

                    } else {
                        if (id_provincia_user == tbCiclo.getTbCicloPK().getIdProvinciaCiclo() && id_distrito_user == tbCiclo.getTbCicloPK().getIdDistritoCiclo()) {
                            lista_to.add(new TO_Ciclo(id, "" + tbCiclo.getTbCicloPK().getIdCiclo(), tbCiclo.getDescripcion(), tbCiclo.getTbDistrito().getTbProvincia().getDescripcionProvincia() + "-" + tbCiclo.getTbDistrito().getDescripcionDistrito(), "" + tbCiclo.getTbDistrito().getTbProvincia().getIdProvincia(), "" + tbCiclo.getTbDistrito().getTbDistritoPK().getIdDistrito(),tbCiclo.getVigente()));
                        }
                    }
                }
            }
        } catch (Exception e) {
            throw e;
        }

        return lista_to;
    }

    public List<TO_Grupo_Mant> obtenerGrupos_TO(int id_provincia_user, int id_distrito_user) throws Exception {
        List<TO_Grupo_Mant> listaTo = new ArrayList<TO_Grupo_Mant>();
        try {
            servicioListas.cargaListaGrupo();
            List<TbGrupo> lista = servicioListas.getListaGrupo();
            for (TbGrupo tbGrupo : lista) {
                listaTo.add(new TO_Grupo_Mant(tbGrupo.getNumGrupo(), tbGrupo.getDescripcionGrupo(), "" + tbGrupo.getNumGrupoAntes(), "", "", "", "", tbGrupo.getFlagHabilitado()));
            }
        } catch (Exception e) {
            throw e;
        }

        return listaTo;
    }

    public List<TbSectorComercial> obtenerSectoresComerciales() {
        List<TbSectorComercial> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            lista = consultasDAOLocal.obtenerSectoresComerciales(s, idProvincia, idDistrito);
        } catch (Exception he) {
            verlog.warn("obtenerSectoresComerciales --- ", he);
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }

    public List<TO_Pozo> obtenerPozosAgua() {
        List<TbPozo> lista = null;
        List<TO_Pozo> lista2 = new ArrayList<TO_Pozo>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            lista = consultasDAOLocal.obtenerPozosAgua(s, idProvincia, idDistrito);
            for (TbPozo pozo : lista) {
                TO_Pozo o = new TO_Pozo();
                TbProvincia provincia = (TbProvincia) s.get(TbProvincia.class, pozo.getIdProvincia());
                TbDistrito distrito = (TbDistrito) s.get(TbDistrito.class, new TbDistritoPK(pozo.getIdProvincia(), pozo.getIdDistrito()));
                o.setDescDistrito(distrito.getDescripcionDistrito());
                o.setDescProvincia(provincia.getDescripcionProvincia());
                o.setDescripcion(pozo.getDescripcion());
                o.setIdCorrPozo(pozo.getIdCorrPozo());
                o.setIdDistrito(pozo.getIdDistrito());
                o.setIdProvincia(pozo.getIdProvincia());
                o.setEstado(pozo.isHabilitado() ? "HABILITADO" : "DESHABILITADO");
                lista2.add(o);

            }
        } catch (Exception he) {
            verlog.warn("obtenerPozosAgua --- ", he);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista2;
    }

    public List<TbPozo> obtenerPozosAguaPorDespachador() {
        List<TbPozo> lPozos = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            String dniDespachador = servicioUsuario.getDniUsuario();
            lPozos = consultasDAOLocal.obtenerPozosAguaNoLiquidadosPorDespachador(s, dniDespachador, idProvincia, idDistrito, "");//SIN FECHA
        } catch (Exception he) {
            verlog.warn("obtenerPozosAguaPorDespachador --- ", he);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lPozos;
    }

    public List<TbPozo> obtenerPozosAguaNoLiquidadosPorDespachador() {
        List<TbPozo> lPozos = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            String dniDespachador = servicioUsuario.getDniUsuario();
            lPozos = consultasDAOLocal.obtenerPozosAguaNoLiquidadosPorDespachador(s, dniDespachador, idProvincia, idDistrito, new Fecha().getFecha());
        } catch (Exception he) {
            verlog.warn("obtenerPozosAguaNoLiquidadosPorDespachador --- ", he);
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lPozos;
    }

    public List<TO_ObjetoTipo> obtenerCisternasEPS_TO() {
        List<TO_ObjetoTipo> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbCisternaPlacas> findAll = tbCisternaPlacasFacadeLocal.findAll(s);
            if (findAll != null) {
                lista = new ArrayList<TO_ObjetoTipo>(findAll.size());
                for (TbCisternaPlacas tbCisternaPlacas : findAll) {
                    lista.add(new TO_ObjetoTipo(String.valueOf(tbCisternaPlacas.getIdCorrCisternaPlaca()), tbCisternaPlacas.getNumeroPlaca()));
                }
                OrdenaListas.ordenarTO_ObjetoTipoPorId(lista, true);
            }
        } catch (Exception he) {
            verlog.warn("obtenerCisternasEPS --- ", he);
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }
    
    public List<TO_Ubigeo> obtenerUbigeos_TO(String tipo){
        List<TO_Ubigeo> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbUbigeoFacadeLocal.findAllTOByTipo(s,tipo);
        } catch (Exception he) {
            verlog.warn("obtenerUbigeos_TO --- ", he);
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }
    
    public List<TO_MotivoNota> obtenerMotivoNota_TO(String tipoNota){
        List<TO_MotivoNota> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbMotivoNotaFacadeLocal.findAllTOByTipoNota(s, tipoNota);
        } catch (Exception he) {
            verlog.warn("obtenerMotivoNota_TO --- ", he);
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }

    public List<TbAmbitoTarifario> obtenerAmbitosTarifarios() {
        List<TbAmbitoTarifario> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultasDAOLocal.obtenerListaAmbitosTarifarios(s);
        } catch (Exception he) {
            verlog.warn("obtenerAmbitosTarifarios --- ", he);
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }

    public TO_ConsultaAvanceConsumoImporte obtenerListaAvanceCicloConsumoImportes_TO() {
        List<TO_AvanceCicloConsumoImporte> lista = new ArrayList<TO_AvanceCicloConsumoImporte>();
        TO_ConsultaAvanceConsumoImporte consultaAvanceConsumoImporte = new TO_ConsultaAvanceConsumoImporte();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbPeriodo tbPeriodo = consultasDAOLocal.obtenerPeriodoActual(s);//obtenerPeriodoActual();
            consultaAvanceConsumoImporte.setPeriodo(tbPeriodo);
            int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            if (idProvincia == 0 && idDistrito == 0) {
                throw new ExceptionComercial("SU USUARIO NO PUEDE CONSULTAR TODOS LOS AVANCES DE CICLOS");
            }
            List<TbAvanceCicloConsumoImporte> listaAvanceCicloConsumoImportes = consultasDAOLocal.obtenerListaAvanceCicloConsumoImportes(s, idProvincia, idDistrito, tbPeriodo);
            if (listaAvanceCicloConsumoImportes != null) {
                if (listaAvanceCicloConsumoImportes.size() > 0) {
                    for (TbAvanceCicloConsumoImporte tbAvanceCicloConsumoImporte : listaAvanceCicloConsumoImportes) {
                        TO_AvanceCicloConsumoImporte toacci = new TO_AvanceCicloConsumoImporte(tbAvanceCicloConsumoImporte);
                        TbProvincia tbProvincia = obtenerProvincia(tbAvanceCicloConsumoImporte.getTbAvanceCicloConsumoImportePK().getIdProvincia());
                        TbDistrito tbDistrito = obtenerDistrito(tbAvanceCicloConsumoImporte.getTbAvanceCicloConsumoImportePK().getIdProvincia(), tbAvanceCicloConsumoImporte.getTbAvanceCicloConsumoImportePK().getIdDistrito());
                        if (tbProvincia != null) {
                            toacci.setProvincia(tbProvincia.getDescripcionProvincia());
                        }
                        if (tbDistrito != null) {
                            toacci.setDistrito(tbDistrito.getDescripcionDistrito());
                        }
                        lista.add(toacci);
                    }
                    consultaAvanceConsumoImporte.setAvanceCicloConsumoImportes(lista);
                    consultaAvanceConsumoImporte.setExito(true);
                    consultaAvanceConsumoImporte.setMensaje("SE ENCONTRARON " + lista.size() + " AVANCE(S) DE CICLO(S)");
                } else {
                    consultaAvanceConsumoImporte.setExito(false);
                    consultaAvanceConsumoImporte.setMensaje("NO ENCONTRO NINGUN PROCESO EN EJECUCION ");
                }
            } else {
                consultaAvanceConsumoImporte.setExito(false);
                consultaAvanceConsumoImporte.setMensaje("NO ENCONTRO NINGUN PROCESO EN EJECUCION ");
            }
        } catch (ExceptionComercial ec) {
            consultaAvanceConsumoImporte.setExito(false);
            consultaAvanceConsumoImporte.setMensaje(ec.getMessage());
        } catch (Exception he) {
            verlog.warn("obtenerListaAvanceCicloConsumoImportes_TO --- ", he);
            consultaAvanceConsumoImporte.setExito(false);
            consultaAvanceConsumoImporte.setMensaje(he.getMessage());
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return consultaAvanceConsumoImporte;
    }

    public TbPeriodo obtenerPeriodoActual() {
        TbPeriodo tbPeriodo = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbPeriodo = consultasDAOLocal.obtenerPeriodoActual(s);
        } catch (Exception he) {
            verlog.warn("obtenerPeriodoActual --- ", he);
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return tbPeriodo;
    }

    /*public TbValeGuiaRemision obtenerValeGuiaRemision(){
     TbValeGuiaRemision tbValeGuiaRemision= null;
     Session s  = null;
     try {
     s = Sesion.getSesionComercial();
     tbPeriodo = consultasDAOLocal.
     } catch (Exception he) {
     verlog.warn("obtenerPeriodoActual --- ", he);
     } finally {
     if (s != null && s.isOpen()) {
     s.close();
     }
     }
     return tbPeriodo;
     }*/
    public TbProvincia obtenerProvincia(int idProvincia) {
        TbProvincia tbProvincia = new TbProvincia(idProvincia);
        List<TbProvincia> listadoProvincias = servicioListas.getListadoProvincias();
        int binarySearch = Collections.binarySearch(listadoProvincias, tbProvincia, new Comparator<TbProvincia>() {

            @Override
            public int compare(TbProvincia o1, TbProvincia o2) {
                return o1.getIdProvincia() - o2.getIdProvincia();
            }
        });

        if (binarySearch < 0) {
            tbProvincia = null;
        } else {
            tbProvincia = listadoProvincias.get(binarySearch);
        }

        return tbProvincia;
    }

    public TbDistrito obtenerDistrito(int idProvincia, int idDistrito) {
        TbDistrito tbDistrito = new TbDistrito(idProvincia, idDistrito);
        List<TbDistrito> listadoProvincias = servicioListas.getListadoDistritos();
        int binarySearch = Collections.binarySearch(listadoProvincias, tbDistrito, new Comparator<TbDistrito>() {

            @Override
            public int compare(TbDistrito o1, TbDistrito o2) {
                return (o1.getTbDistritoPK().getIdProvincia() * 100 + o1.getTbDistritoPK().getIdDistrito()) - (o2.getTbDistritoPK().getIdProvincia() * 100 + o2.getTbDistritoPK().getIdDistrito());
            }
        });

        if (binarySearch < 0) {
            tbDistrito = null;
        } else {
            tbDistrito = listadoProvincias.get(binarySearch);
        }
        return tbDistrito;
    }

    public TbZona obtenerZona(int numZona) {
        TbZona tbZona = new TbZona(numZona);
        List<TbZona> listaZona = servicioListas.getListaZona();
        int binarySearch = Collections.binarySearch(listaZona, tbZona, new Comparator<TbZona>() {

            @Override
            public int compare(TbZona o1, TbZona o2) {
                return o1.getNumZona() - o2.getNumZona();
            }
        });
        if (binarySearch < 0) {
            tbZona = null;
        } else {
            tbZona = listaZona.get(binarySearch);
        }
        return tbZona;
    }

    public TbVia obtenerVia(int numVia) {
        TbVia tbVia = new TbVia(numVia);
        List<TbVia> listaVia = servicioListas.getListaVia();
        int binarySearch = Collections.binarySearch(listaVia, tbVia, new Comparator<TbVia>() {

            @Override
            public int compare(TbVia o1, TbVia o2) {
                return o1.getNumVia() - o2.getNumVia();
            }
        });
        if (binarySearch < 0) {
            tbVia = null;
        } else {
            tbVia = listaVia.get(binarySearch);
        }
        return tbVia;
    }

    public List<TO_Cartera> obtenerCartera_TO() {
        List<TO_Cartera> listaTo = new ArrayList<TO_Cartera>();
        List<TbCartera> lista = servicioListas.getListaCartera();
        for (TbCartera tbCartera : lista) {
            listaTo.add(new TO_Cartera(tbCartera.getIdCorrCartera(), tbCartera.getIdClaseUnidadUsoT(), tbCartera.getIdTipoCarteraT()));
        }
        return listaTo;
    }

    public List<TbZonalJefe> obtenerJefesZonales() {
        List<TbZonalJefe> listatbZonalJefe = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listatbZonalJefe = consultasDAOLocal.obtenerListaJefesZonales(s);
        } catch (Exception ex) {
            verlog.warn("Listas.java obtenerJefesZonales(): " + ex.toString());
        } finally {
            if (s != null || s.isOpen()) {
                s.close();
            }
        }
        return listatbZonalJefe;
    }

    public List<TbZonalCoordinadorComercial> obtenerCoordinadoresComercialesZonales() {

        List<TbZonalCoordinadorComercial> listaTbZonalCoordinadorComercial = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaTbZonalCoordinadorComercial = consultasDAOLocal.obtenerCoordinadoresComercialesZonales(s);
        } catch (Exception ex) {
            verlog.warn("Listas.java obtenerCoordinadoresComercialesZonales(): " + ex.toString());
        } finally {
            if (s != null || s.isOpen()) {
                s.close();
            }
        }
        return listaTbZonalCoordinadorComercial;
    }

    public List<TbZonal> obtenerListaZonales() {
        verlog.debug("obtenerListaZonales: ");
        List<TbZonal> listaTbZonal = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaTbZonal = consultasDAOLocal.obtenerListaZonales(s);
        } catch (Exception ex) {
            verlog.warn("Listas.java obtenerListaZonales(): " + ex.toString());
        } finally {
            if (s != null || s.isOpen()) {
                s.close();
            }
        }
        return listaTbZonal;
    }

    public List<TbLocalidad> obtenerListaLocalidades() {
        verlog.debug("obtenerListaLocalidades: ");
        List<TbLocalidad> rpta = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            String hql = "select distinct l from TbLocalidad l ";
            rpta = s.createQuery(hql,TbLocalidad.class).list();
        } catch (Exception ex) {
            verlog.warn("Listas.java obtenerListaLocalidades(): " + ex.toString());
        } finally {
            if (s != null || s.isOpen()) {
                s.close();
            }
        }
        return rpta;
    }

    public List<TO_Localidad> obtenerListaLocalidadesDeZonal(Long idZonal) {
        verlog.debug("obtenerListaLocalidadesDeZonal: ");
        //List<TO_Localidad> rpta = null;
        List<TO_Localidad> rpta = new ArrayList<>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            rpta = s.createNativeQuery("select distinct on (td.id_corr_localidad) td.id_corr_localidad as id,tl.descripcion_localidad as descripcion from tb_distrito td inner join tb_localidad tl on td.id_corr_localidad=tl.id_corr_localidad where td.id_corr_zonal=" + idZonal + " order by 1;").addScalar("id", StandardBasicTypes.LONG).addScalar("descripcion", StandardBasicTypes.STRING).setResultTransformer(Transformers.aliasToBean(TO_Localidad.class)).list();
        } catch (Exception ex) {
            verlog.warn("Listas.java obtenerListaLocalidadesDeZonal(): " + ex.toString());
        } finally {
            if (s != null || s.isOpen()) {
                s.close();
            }
        }
        return rpta;
    }
    
     public List<TbReclamoMedioProbatorio> obtenerListaMediosProbatorios() {
        List<TbReclamoMedioProbatorio> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultasDAOLocal.obtenerListaMediosProbatorios(s);
        } catch (Exception e) {
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }
     
     public List<TO_Recaudador> obtenerRecaudadores() {
        List<TbRecaudador> lista = null;
        List<TO_Recaudador> lista2 = new ArrayList<TO_Recaudador>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultasDAOLocal.obtenerRecaudadores(s);
            for (TbRecaudador recaudador : lista) {
                TO_Recaudador r = new TO_Recaudador();
                r.setIdCorrOficinaRecaudacion(recaudador.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion());
                r.setDescOficinaRecaudacion(recaudador.getTbOficinaRecaudacion().getDescripcion());
                r.setDniRecaudador(recaudador.getTbRecaudadorPK().getDniRecaudador());
                r.setNombres(recaudador.getNombres());
                r.setFlagHabilitado(recaudador.isFlagHabilitado());
                r.setFlagCars(recaudador.getFlagCars());
                r.setFlagAdministradorCars(recaudador.getFlagAdministradorCars());
                r.setFlagRecaudadorElectronico(recaudador.getFlagRecaudadorElectronico());
                r.setIdTipoRecaudadorElectronico(recaudador.getIdTipoRecaudadorElectronico());
                r.setIdGrupoRecaudadorT(recaudador.getIdGrupoRecaudadorT());
                lista2.add(r);
            }
        } catch (Exception he) {
            verlog.warn("obtenerRecaudador --- ", he);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista2;
    }
     
     public List<TO_Recaudador> obtenerRecaudadoresElectronicos() {
        List<TbRecaudador> lista = null;
        List<TO_Recaudador> lista2 = new ArrayList<TO_Recaudador>();
        Session s = null;
        try {
             s = Sesion.getSesionComercial();
             lista = consultasDAOLocal.obtenerRecaudadores(s);
             for (TbRecaudador recaudador : lista) {
                 if (recaudador.getFlagRecaudadorElectronico()) {
                     TO_Recaudador r = new TO_Recaudador();
                     r.setIdCorrOficinaRecaudacion(recaudador.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion());
                     r.setDescOficinaRecaudacion(recaudador.getTbOficinaRecaudacion().getDescripcion());
                     r.setDniRecaudador(recaudador.getTbRecaudadorPK().getDniRecaudador());
                     r.setNombres(recaudador.getNombres());
                     r.setFlagHabilitado(recaudador.isFlagHabilitado());
                     r.setFlagCars(recaudador.getFlagCars());
                     r.setFlagAdministradorCars(recaudador.getFlagAdministradorCars());
                     r.setFlagRecaudadorElectronico(recaudador.getFlagRecaudadorElectronico());
                     r.setIdTipoRecaudadorElectronico(recaudador.getIdTipoRecaudadorElectronico());
                     r.setIdGrupoRecaudadorT(recaudador.getIdGrupoRecaudadorT());
                     lista2.add(r);
                 }
             }
         } catch (Exception he) {
            verlog.warn("obtenerRecaudadoresElectronicos --- ", he);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista2;
    }
    
    // FUNCIOM LLAMADA EN MAPA PARA LLENAR EL PERSONAL EN LA TABLA AL CARGAR PAGINA, AHORA SE USARA MISMA UNCION DE OTASS BUSINESS
    public List<TbProyectoOtass> obtenerProyectosOtass() {
        List<TbProyectoOtass> lista = null;
        Session s = null;
        try {
            System.out.println("xxxxxxxxxxx obtenerProyectosOtass xxxxxxxxxx");
            s = Sesion.getSesionComercial();
            lista = tbProyectoOtassFacadeLocal.findAll(s);
        } catch (Exception he) {
            verlog.warn("obtenerProyectosOtass --- ", he);
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }
    
     // FUNCIOM LLAMADA EN MAPA PARA LLENAR LOS PROYECTOS ZONAL EN LA TABLA AL CARGAR PAGINA, AHORA SE USARA MISMA UNCION DE OTASS BUSINESS
     public List<TbProyectoOtassZonal> obtenerProyectosOtassZonal() {
        List<TbProyectoOtassZonal> lista = null;
        Session s = null;
        try {
            System.out.println("xxxxxxxxxxx obtenerProyectosOtassZonal xxxxxxxxxx");
            s = Sesion.getSesionComercial();
            lista = tbProyectoOtassZonalFacadeLocal.findAll(s);
        } catch (Exception he) {
            verlog.warn("obtenerProyectosOtassZonal --- ", he);
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }
     
    // FUNCIOM LLAMADA EN MAPA PARA LLENAR EL PERSONAL EN LA TABLA AL CARGAR PAGINA. AHORA SE USARA MISMA UNCION DE OTASS BUSINESS
    public List<TbProyectoOtassPersonal> obtenerProyectosOtassPersonal() {
        List<TbProyectoOtassPersonal> lista = null;
        Session s = null; 
        try {
            System.out.println("xxxxxxxxxxx obtenerProyectosOtassPersonal xxxxxxxxxx");
            s = Sesion.getSesionComercial();
            lista = tbProyectoOtassPersonalFacadeLocal.findAll(s);
        } catch (Exception he) {
            verlog.warn("obtenerProyectosOtassPersonal --- ", he);
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }        
        return lista;
    }
    
    public List<TbProyectoOtassPersonalMeta> obtenerProyectosOtassPersonalMeta() {
        List<TbProyectoOtassPersonalMeta> lista = null;
        Session s = null; 
        try {
            System.out.println("xxxxxxxxxxx obtenerProyectosOtassPersonalMeta xxxxxxxxxx");
            s = Sesion.getSesionComercial();
            lista = tbProyectoOtassPersonalMetaFacadeLocal.findAll(s);
        } catch (Exception he) {
            verlog.warn("obtenerProyectosOtassPersonalMeta --- ", he);
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }        
        return lista;
    }

}
