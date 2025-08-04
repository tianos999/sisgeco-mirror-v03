/*
 * To change this license header, choose License Headers in Project Properties. To change this
 * template file, choose Tools | Templates and open the template in the editor.
 */

package pojo;

import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author Nilson Pk
 */
public class DatosNegociacion {
  private Long idCorrNegociacion;
  private Date fechaNegociacion;
  private Date horaInicioNegociacion;
  private Date horaFinNegociacion;
  private long numInscripcion;
  private String nombresNegociador;
  private boolean flagClientePresente;
  private boolean flagClienteDesacuerdo;// Desacuerdo total del cliente
  private boolean flagNegociacionAFavorEps;
  private String propuestaEps;
  private String propuestaReclamante;
  private String puntosAcuerdo;
  private String puntosDesacuerdo;
  private boolean flagSubsisteReclamo;
  private String observaciones;
  private boolean flagFundado;
  private boolean flagImprocedente;
  private boolean flagClienteDesacuerdoParcial;
  private Boolean flagTieneResolucion;
  private Boolean flagLiberarRecibos;
  private Boolean flagClienteImpugna;
  private BigInteger idCorrNegociacionEdicionAutorizada;
  /*
   * private List<TO_ReciboFacturacion> tbRecursoReconsideracionMesesRefacturarCollection; private
   * TbReclamosResoluciones tbReclamosResoluciones;
   * 
   * @OneToMany(mappedBy = "tbNegociacion", fetch = FetchType.LAZY) private
   * Collection<TbReclamoMesesRefacturar> tbReclamoMesesRefacturarCollection;
   * 
   * @JoinColumn(name = "id_corr_recurso_reconsideracion", referencedColumnName =
   * "id_corr_recurso_reconsideracion")
   * 
   * @ManyToOne(fetch = FetchType.LAZY) private TbRecursoReconsideracion tbRecursoReconsideracion;
   * 
   * @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
   * 
   * @OneToOne private TbReclamo tbReclamo;
   * 
   * @JoinColumn(name = "dni_negociador", referencedColumnName = "dni_negociador")
   * 
   * @ManyToOne(optional = false, fetch = FetchType.LAZY) private TbNegociador tbNegociador;
   * 
   * @OneToMany(mappedBy = "tbNegociacion", fetch = FetchType.LAZY) private Collection<TbNota>
   * tbNotaCollection;
   * 
   * @OneToMany(cascade = CascadeType.ALL, mappedBy = "idCorrNegociacion") private
   * Collection<TbNegociacionEdicionAutorizada> tbNegociacionEdicionAutorizadaCollection;
   */
}
