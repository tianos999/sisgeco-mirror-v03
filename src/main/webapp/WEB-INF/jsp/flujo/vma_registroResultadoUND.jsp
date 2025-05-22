<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR RESULTADOS UND</p>
        <div>
            <table class="w100" cellspacing="3">
                <tr><td align="center">INGRESE N&ordm; UND
                        <input id="txtIdCorrUND_VMA" type="text" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="11" size="20" />
                        <button type="button" id="btnBuscarUND_VMA" >BUSCAR</button>
                    </td>
                </tr>
                <tr><td><hr></td></tr>
                <tr><td align="center"><div id="mensajeRRUND_Vma"><span class="lbinfo">INGRESE EL N&Uacute;MERO DE UND A CONSULTAR</span></div></td></tr>
                <tr><td><hr></td></tr>
            </table>
        </div>
        <div>
            <table style="width: 80%">
                <thead>
                <th style="width: 10%"></th>
                <th style="width: 10%"></th>
                <th style="width: 3%"></th>
                <th style="width: 5%"></th>
                <th style="width: 10%"></th>
                <th style="width: 3%"></th>
                <th style="width: 10%"></th>
                <th style="width: 30%"></th>
                </thead>
                <tr>
                    <td colspan="8">
                        <b>DATOS DEL SUMINISTRO</b>
                        <hr>
                        <p></p>
                    </td>
                </tr>
                <tr>
                    <td>Suministro :</td>
                    <td colspan=4"><input type="text" id="lblSuministroRR_VMA" class="w100 txtLabel txtRR" name="lblSuministroRR_VMA" ></td>
                    <td></td>
                    <td>Categoria:</td>
                    <td colspan=4"><input type="text" id="lblCategoriaRR_VMA" class="w100 txtLabel txtRR" name="lblCategoriaRR_VMA" ></td>
                </tr>
                <tr>
                    <td>Titular:</td>
                    <td colspan=4"><input type="text" id="lblTitularRR_VMA" class="w100 txtLabel txtRR" name="lblTitularRR_VMA" ></td>
                    <td></td>
                    <td>Direccion:</td>
                    <td colspan="2"><input type="text" id="lblDireccionRR_VMA" class="w100 txtLabel txtRR" name="lblDireccionRR_VMA" ></td>
                </tr>
                <tr>
                    <td>CIIU:</td>
                    <td colspan=7"><input type="text" id="lblCiiuRR_VMA" class="w100 txtLabel txtRR" name="lblCiiuRR_VMA" ></td>
                </tr>
                <tr>
                    <td>Estado Actual:</td>
                    <td colspan=7"><input type="text" id="lblDescEstadoUndRR_VMA" class="w100 txtLabel txtRR" name="lblDescEstadoUndRR_VMA" ></td>
                </tr>
                <tr>
                    <td colspan="8">
                        <b>RESULTADOS DE LA TOMA DE MUESTRA</b>
                        <hr>
                        <p></p>
                    </td>
                </tr>

                <tr>
                    <td colspan="2">(*)TIPO DE TOMA DE MUESTRA</td>
                    <td colspan="6">
                        <input type="text"  id="txt_tipo_toma_muestraRR_VMA"  name="txt_tipo_toma_muestraRR_VMA" size="5"  class="tdCent textUpper"/>
                        <input type="text"  id="txt_tipo_toma_muestra_desc_desagueRR_VMA"  name="txt_tipo_toma_muestra_desc_desagueRR_VMA" disabled="disabled"  />
                    </td>
                </tr>
            </table>

            <div id="activarVentanaMuestra">
                <p class="titulo1 ui-widget-header ui-corner-all"><label id="titulo_ventana">RESULTADOS DE LA TOMA DE MUESTRA INOPINADA</label></p>
                <hr/><div class="mensaje" id="mensajeResultadoRR_VMA"><span class="lbinfo"></span></div><hr/>                       
                <br/>                    
                <table style="width: 60%">
                    <thead>
                    <th style="width: 10%"></th>
                    <th style="width: 10%"></th>
                    <th style="width: 5%"></th>
                    <th style="width: 10%"></th>
                    <th style="width: 20%"></th>
                    </thead>
                    <tr id="muestreo_inopinado">
                        <td>Costo Ins. inopinada (*)</td>
                        <td><input type="text" id="txtCostoInsInopinadaRR_VMA" name="txtCostoInsInopinadaRR_VMA" class="tdCent w100 textUpper" onkeydown="return permiteOnkeyDown(event, 'num');"></td>
                        <td></td>
                        <td>Laboratorio acreditado (*)</td>
                        <td ><input type="text" id="txtLaboratorioAcreditadoRR_VMA" class="w100 txtRR textUpper" name="txtLaboratorioAcreditadoRR_VMA" ></td>
                    </tr>
                    <tr>
                        <td>Fecha de muestra (*)</td>
                        <td><input type="text" id="txtFechaMuestraRR_VMA" class="w100 txtRR" name="txtFechaMuestraRR_VMA" readonly="" ></td>
                        <td></td>
                        <td>Hora(*) </td>
                        <td><input type="text" id="txtHoraInspeccionRR_VMA" name="txtHoraInspeccionRR_VMA" class="w100 tdCent"></td>
                    </tr>
                    <tr>
                        <td>Fecha comunicacion resultados(*)</td>
                        <td><input type="text" id="txtFechaComunicacionResultadosRR_VMA" class="w100 txtRR" name="txtFechaComunicacionResultadosRR_VMA" readonly="" ></td>
                        <td></td>
                        <td>N° informe de ensayo(*)</td>
                        <td ><input type="text" id="txtNumInformeEnsayoRR_VMA" class="w100 txtRR textUpper" name="txtNumInformeEnsayoRR_VMA" ></td>
                    </tr>
                    <tr id="camposFacturar">
                        <td class="tdIzq" id="facturar"><input type="checkbox" id="chkFacturarRR_VMA" disabled="disabled" name="chkFacturarRR_VMA"><label>Facturar</label></td>
                        <td id="facturar_inmediato"><input type="checkbox" id="chkFacturarInmediatoRR_VMA" name="chkFacturarInmediatoRR_VMA"><label>Inmediato</label></td>
                        <td class="tdIzq" colspan="2" id="excede1"><input type="checkbox" id="chkExcedeA1RR_VMA" disabled="disabled" name="chkExcedeA1RR_VMA"><label>Excede Anexo 1</label></td>
                        <td id="excede2"><input type="checkbox" id="chkExcedeA2RR_VMA" disabled="disabled" name="chkExcedeA2RR_VMA"><label>Excede Anexo 2</label></td>

                    </tr>
                </table>

                <div id="tablaAnexo1">

                    <div>
                        <table class="w100" id="tablasAnexo1RR_UND">
                        </table>
                        <div id="ptablasAnexo1RR_UND"></div>
                    </div>
                </div>
                <br><br>
                <div id="tablaAnexo2">
                    <div>
                        <table class="w100" id="tablasAnexo2RR_UND">
                        </table>
                        <div id="ptablasAnexo2RR_UND"></div>
                    </div>
                </div>
                <br/>
                <div>
                    <button type="button" id="btnNuevoRR_VMA" name="btnNuevoRR_VMA">NUEVO</button>           
                    <button type="button" id="btnGuardarRR_VMA" name="btnGuardarRR_VMA" disabled="true">GUARDAR</button>
                    <button type="button" id="btnImprimirRR_VMA" name="btnImprimirRR_VMA" hidden="true">IMPRIMIR</button>           
                </div>
            </div>

            <input type="text" id="idCorrUsuarioPotencialUnd" hidden="true" name="idCorrUsuarioPotencialUnd" readonly="">
            <input type="text" id="idCorrDesagueIndustrialInspeccion" hidden="true" name="idCorrDesagueIndustrialInspeccion" readonly="">

        </div>
    </div>
    <script type="text/javascript">
        console.log(${listaTipoTomaMuestra});
        inicializarComponentesRegistroResultadoUND(${listaTipoTomaMuestra});
    </script>
