<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<div>
    <div class="toggler">
        <form action="generarReporteMedidores.htm"  name="formRep" method="post" id="formRep">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">REPORTES DEL SISTEMA DE CONTROL DE MEDIDORES</p>
                <div align="center" >
                    <table id="list48rep" ></table>
                    <div id="plist48rep"></div>
                </div>
                <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del Reporte</p>
                <label id="msjReporte"></label>
                <div align="center" >
                    <table width="85%" id="tbParametrosREP_MED">
                        <tr>
                            <td width="15%"></td>
                            <td width="35%"></td>
                            <td width="15%"></td>
                            <td width="35%"></td>
                        </tr>
                        <tr>
                            <td colspan="4">
                                <div id="div_Rep_CMed_OpcionesTipoBusqueda" class="w90 tdIzq" >
                                    <table align="center" cellspacing="5">
                                        <tr>
                                            <td id="item01_TipoBusqueda_Rep_CMed">
                                                <input type="radio" name="miRadioTipoBusqueda_CMed" id="rbtRadioLugarFechaPrueba_Rep_CMed" checked onclick="cargar_div_tipoBusqueda_CMed('1');"/>
                                                <label for="rbtRadioLugarFechaPrueba_Rep_CMed" onclick="cargar_div_tipoBusqueda_CMed('1');"> FECHA DE CONTRASTACI&Oacute;N</label>
                                            </td>
                                            <td id="item02_TipoBusqueda_Rep_CMed" >
                                                <input type="radio" name="miRadioTipoBusqueda_CMed" id="rbtRadioSuministroPrueba_Rep_CMed" onclick="cargar_div_tipoBusqueda_CMed('2');"/>
                                                <label for="rbtRadioSuministroPrueba_Rep_CMed" onclick="cargar_div_tipoBusqueda_CMed('2');"> SUMINISTRO</label>
                                            </td>
                                        </tr>
                                    </table>
                                    <input type="text" class="hidden" id="txtTipoBusqueda_Rep_CMed" name="txtTipoBusqueda_Rep_CMed" hidden>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <td><div class="divPD">(*)PROVINCIA </div></td>
                            <td>
                                <div id="cmb_provREP">
                                    <input type="text" id="txtIdProvinciaREP" name="txtIdProvinciaREP" size="5" class="tdCent" maxlength="3"  />
                                    <input type="text" id="txtDescProvinciaREP" name="txtDescProvinciaREP" size="20"  readonly />
                                </div>

                            </td>
                            <td><div class="divPD">(*)DISTRITO</div></td>
                            <td><div id="cmb_distREP">
                                    <input type="text" id="txtIdDistritoREP" name="txtIdDistritoREP" size="5" class="tdCent" maxlength="3"  />
                                    <input type="text" id="txtDescDistritoREP" name="txtDescDistritoREP" size="20"  readonly>
                                </div>
                            </td>                            
                        </tr>
                        <tr>
                            <td colspan="4">
                                <div class="divCicloPD tdCent marg5">
                                    <label for="txtIdCicloREP" class="left">(*)CICLO </label>
                                    <input type="text"  id="txtIdCicloREP" name="txtIdCicloREP" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescCicloREP" name="txtDescCicloREP" size="20" readonly />
                                </div>
                                <div class="divSectorREP_CMED tdCent marg5">
                                    <label for="txtIdSectorREP_CMED" class="left">(*)SECTOR </label>
                                    <input type="text"  id="txtIdSectorREP_CMED" name="txtIdSectorREP_CMED" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescSectorREP_CMED" name="txtDescSectorREP_CMED" size="20" readonly />
                                </div>
                            </td>
                        </tr>
                        <tr class="filaPeriodoREP_CMED">
                            <td><strong class="rangoPeriodosREP_CMED">PERIODO INICIAL&nbsp;&nbsp;</strong><div class="divPD1">(*)MES</div></td>
                            <td>
                                <div id="cmb_mesREP">
                                    <input id="txt_id_mesREP_CMED" type="text" name="txt_id_mesREP_CMED" class="w15 textUpper filaPeriodoREP_CMED" />
                                    <input id="txt_desc_mesREP_CMED" type="text" name="txt_desc_mesREP_CMED" class="w60 textUpper filaPeriodoREP_CMED" readonly />
                                </div>
                            </td>
                            <td><div class="divPD1">(*)A&Ntilde;O</div></td>
                            <td>
                                <div id="cmb_anioREP">
                                    <input id="txt_id_anioREP_CMED" type="text" name="txt_id_anioREP_CMED" class="w15 textUpper filaPeriodoREP_CMED" />
                                    <input id="txt_desc_anioREP_CMED" type="text" name="txt_desc_anioREP_CMED" class="w60 textUpper filaPeriodoREP_CMED" readonly />
                                </div>                                  
                            </td>
                        </tr>

                        <tr class="filaPeriodoFinalREP_CMED">
                            <td><strong class="rangoPeriodosREP_CMED">PERIODO FINAL&nbsp;&nbsp;</strong><div class="divPDFinal1">(*)MES</div></td>
                            <td>
                                <div id="cmb_mesFinalREP">
                                    <input id="txt_id_mesFinalREP_CMED" type="text" name="txt_id_mesFinalREP_CMED" class="w15 textUpper filaPeriodoFinalREP_CMED" />
                                    <input id="txt_desc_mesFinalREP_CMED" type="text" name="txt_desc_mesFinalREP_CMED" class="w60 textUpper filaPeriodoFinalREP_CMED" readonly />
                                </div>
                            </td>
                            <td><div class="divPDFinal1">(*)A&Ntilde;O</div></td>
                            <td>
                                <div id="cmb_anioFinalREP">
                                    <input id="txt_id_anioFinalREP_CMED" type="text" name="txt_id_anioFinalREP_CMED" class="w15 textUpper filaPeriodoFinalREP_CMED" />
                                    <input id="txt_desc_anioFinalREP_CMED" type="text" name="txt_desc_anioFinalREP_CMED" class="w60 textUpper filaPeriodoFinalREP_CMED" readonly />
                                </div>                                  

                            </td>

                        </tr>
                        <!--<tr><td><br/></td></tr>-->
                        <tr>
                            <td colspan="4">
                                <div id="div_Rep_Cmed_fecha"  class="w90 tdCent">
                                    <table class="w90" align="center">
                                        <tr>
                                            <td class="w30">
                                                <div class="inLineBlock  tdCent">(*) DESDE&nbsp;&nbsp;</div>  <input type="Text" id="txt_fechaInicioRep_Cmed" size="23" class="tdCent" name="txt_fechaInicioRep_Cmed" />
                                            </td>
                                            <td class="w30">
                                                <div class="inLineBlock  tdCent">(*) HASTA&nbsp;&nbsp;</div>  <input type="Text" id="txt_fechaFinRep_Cmed" size="23"   class="tdCent" name="txt_fechaFinRep_Cmed" /><br>                    
                                            </td> 
                                        </tr>
                                    </table>
                                </div>
                            </td>
                        </tr>

                        <tr>
                            <td colspan="4" align="center" >
                                <div class="divPD_Check" >
                                    <input type="checkbox" checked="checked" id="chckAsignado" name="chckAsignado" value="1"/><label for="chckAsignado">ASIGNADO A UN SUMINISTRO</label>
                                </div>                                
                            </td>
                        </tr>
                        <tr>
                            <td colspan="4">
                                <div id="div_Rep_Cmed_Suministro"  class="w90 tdCent">SUMINISTRO  : <input type="Text" id="txt_numInscripcionRep_Cmed"  name="txt_numInscripcionRep_Cmed" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" value="" size="40"  placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/></div>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="4" class="tdCent">
                                <div class="divPD_CheckExcel">
                                    <input type="checkbox" id="chkExcel" name="chkExcel" value="0" /><label for="chkExcel">Exportar en excel</label>
                                </div>
                            </td>
                        </tr>
                        <!--<tr><td><br></td></tr>-->
                        <tr>
                            <td colspan="4" align="right"><button type="button" id="btnGenerarREP"  name="btnGenerarREP"  onclick="return generarReporte();" >GENERAR REPORTE</button></td>
                        </tr>
                    </table>
                </div>
            </div>
        </form>
    </div>
</div>
<script type="text/javascript">
    var arrayParameters_Med;
    $(document).ready(function () {
        //$("#txt_fechaInicioRep_Cmed").datepicker({ firstDay: 1 });
        //$("#txt_fechaFinRep_Cmed").datepicker({ firstDay: 1 });
        registrarFechasDependientes("txt_fechaInicioRep_Cmed", "txt_fechaFinRep_Cmed", null, function (selectedDate, input) {
            if (input.id == "txt_fechaInicioRep_Cmed") {
                var depart = $.datepicker.parseDate('dd/mm/yy', selectedDate);
                depart.setDate(depart.getDate() + parseInt('61'));
                $("#txt_fechaFinRep_Cmed").datepicker("option", "maxDate", depart);
            }
        }, null, true);
        $("#div_Rep_Cmed_fecha").hide("slow");
        cargaDataAutoComp(${listaMes}, "#txt_id_mesREP_CMED", "#txt_desc_mesREP_CMED", "#txt_id_anioREP_CMED", null, null, "20002");
        cargaDataAutoComp(${listaAnio}, "#txt_id_anioREP_CMED", "#txt_desc_anioREP_CMED", "#btnGenerarREP", null, null, "20001");
        cargaDataAutoComp(${listaMes}, "#txt_id_mesFinalREP_CMED", "#txt_desc_mesFinalREP_CMED", "#txt_id_anioFinalREP_CMED", null, null, "20002");
        cargaDataAutoComp(${listaAnio}, "#txt_id_anioFinalREP_CMED", "#txt_desc_anioFinalREP_CMED", "#btnGenerarREP", null, null, "20001");
        buscaEscogeSuministro({
            input: '#txt_numInscripcionRep_Cmed',
            btn: '#btnGenerarREP'
        });
        var mydataReportesControlMedidores = [
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED01')">
        {id:"1", invdate:"Resumen de medidores por provincia y localidades", name:"<input  type=radio id=b1REP name=bREP value='1' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED02')">
        {id:"2", invdate:"Medidores Instalados", name:"<input  type=radio id=b2REP name=bREP value='2' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED03')">
        {id:"3", invdate:"Medidores en Planes de Mantenimiento", name:"<input   type=radio id=b3REP name=bREP value='3' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED04')">
        {id:"4", invdate:"Medidores por Diámetro-Resumen por Distrito", name:"<input type=radio id=b4REP name=bREP value='4' onclick='habilitar_CMED()'/>"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED05')">
        {id:"5", invdate:"Conexiones activas cortadas", name:"<input type=radio id=b5REP name=bREP value='5'  onclick='habilitar_CMED()'/>"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED06')">
        {id:"6", invdate:"Pruebas de Contrastaci&Oacute;n", name:"<input type=radio id=b6REP name=bREP value='6' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED07')">
        {id:"7", invdate:"Medidores Descartados", name:"<input type=radio id=b7REP name=bREP value='7' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED08')">
        {id:"8", invdate:"Medidores Por Años de Antigüedad", name:"<input type=radio id=b8REP name=bREP value='8' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED09')">
        {id:"9", invdate:"Planes de Mantenimientos", name:"<input type=radio id=b9REP name=bREP value='9' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED10')">
//        {id:"10", invdate:"Pruebas de Contrastaci&Oacute;n del Mes", name:"<input type=radio id=b10REP name=bREP value='10' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED11')">
        {id:"11", invdate:"Pruebas de Contrastaci&Oacute;n Por Reclamo(para SUNASS)", name:"<input type=radio id=b11REP name=bREP value='11' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED12')">
        {id:"12", invdate:"Estad&iacute;stica Mensual de Contrastaci&Oacute;n de Medidores ", name:"<input type=radio id=b12REP name=bREP value='12' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED13')">
        {id:"13", invdate:"Pruebas de Contrastaci&Oacute;n Total-Asignaci&Oacute;n Actual(Nuevo)", name:"<input type=radio id=b13REP name=bREP value='13' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED14')">
        {id:"14", invdate:"Medidores Usados Sin Asignar", name:"<input type=radio id=b14REP name=bREP value='14' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED15')">
        {id:"15", invdate:"Reporte de Medidores Con Cambio de Kit", name:"<input type=radio id=b15REP name=bREP value='15' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED16')">
        {id:"16", invdate:"Medidores Descartados por Fecha", name:"<input type=radio id=b16REP name=bREP value='16' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED17')">
        {id:"17", invdate:"Reporte de Medidores Con Cambio de Kit por Fecha", name:"<input type=radio id=b17REP name=bREP value='17' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED18')">
        {id:"18", invdate:"Reporte de Medidores enviados al laboratorio por Fecha", name:"<input type=radio id=b18REP name=bREP value='18' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED19')">
        {id:"19", invdate:"Reporte Hist\xD3rico de Medidores por Suministro", name:"<input type=radio id=b19REP name=bREP value='19' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED20')">
        {id:"20", invdate:"Listado de Medidores Robados por Periodo", name:"<input type=radio id=b20REP name=bREP value='20' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED21')">
        {id:"21", invdate:"Detalle de Medidores no Asignados por Diámetro", name:"<input type=radio id=b21REP name=bREP value='21' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED22')">
        {id:"22", invdate:"MEDIDORES MANIPULADOS SEGÚN PRUEBA DE AFERICIÓN", name:"<input type=radio id=b22REP name=bREP value='22' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED23')">
        {id:"23", invdate:"SITUACI\xD3N DE MEDIDORES EN \xDALTIMO PERIODO FACTURADO", name:"<input type=radio id=b23REP name=bREP value='23' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED24')">
        {id:"24", invdate:"ESTADO SITUACIONAL DE MEDIDORES EN PROCESO DE CONTRASTACI\xD3N", name:"<input type=radio id=b24REP name=bREP value='24' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED25')">
        {id:"25", invdate:"PRUEBAS DE CONTRASTACI\xD3N POR MANTENIMIENTO(PARA SUNASS)", name:"<input type=radio id=b25REP name=bREP value='25' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED26')">
        {id:"26", invdate:"PARQUE DE MEDIDORES (EXCEL) [COMPRIMIDO] ", name:"<input type=radio id=b26REP name=bREP value='26' onclick='habilitar_CMED()' />"},
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED27')">
        {id:"27", invdate:"REGISTRO DE VERIFICACI\xD3N DE MEDIDORES ", name:"<input type=radio id=b27REP name=bREP value='27' onclick='habilitar_CMED()' />"}
    </security:authorize>    
        ];
                jQuery("#list48rep").jqGrid({
            data: mydataReportesControlMedidores,
            datatype: "local",
            height: 'auto',
            width: 'auto',
            rowNum: 26,
            rowList: [30],
            colNames: ['No', 'Tipo de Reporte', 'Reporte'],
            colModel: [
                {name: 'id', index: 'id', width: 25, sorttype: "int", align: 'center'},
                {name: 'invdate', index: 'invdate', width: 400, align: 'left', classes: 'textUpper'},
                {name: 'name', index: 'name', width: 100, align: 'center', editable: true}
            ],
            pager: "#plist48rep",
            viewrecords: true,
            sortname: 'id',
            groupingView: {
                groupField: ['name']
            },
            onSelectRow: function (rowid, status, e) {
                //            var idInput = $.trim($("#listDuplicados_Mac").getCell(rowid,'duplicado')).split('"')[1];
                var idRadio = $("#list48rep input[value='" + rowid + "']").attr("id");
                if (status) {
                    mdch("#" + idRadio, true);
                    seleccionarReporteREP_Cmed(rowid);
                }
            }
        });
        $.addBtnImprimir("#list48rep");
        ocultarComponentesCmedMedidores();
        //cada vez que da click sobre el check asignado
        $("#chckAsignado").click(function () {
            $("#chckAsignado").val($("#chckAsignado").is(":checked") ? "1" : "0");
        });
        $("#chkExcel").click(function () {
            $("#chkExcel").val($("#chkExcel").is(":checked") ? "1" : "0");
        });
        //cada vez que escoges una opcion para el reporte
        $("input[name=bREP]").click(function () {
            $("#list48rep").setSelection($(this).val());
        });

        $("#btnGenerarREP").button();
        estilizaBoton("#btnGenerarREP", BTN.GENERAR);
        $("#btnGenerarREP").button("option", "disabled", true);
    });

    function seleccionarReporteREP_Cmed(sel) {
        //                var sel=$('input[name=bREP]:checked').attr('value');
        //                $("#list48rep").setSelection(sel,true);
        $("#btnGenerarREP").button("option", "disabled", false);
        $("#tbParametrosREP_MED").find("input[type=text]").val("");
        var componentes = {};
        $("#msjReporte").html("");
        ocultarComponentesCmedMedidores();
        switch (sel) {
            case '1':
                $(".filaPeriodoREP_CMED").fadeIn('slow');
                $(".divPD1").fadeIn('slow');
                $("#cmb_provREP").fadeIn('slow');
                $("#cmb_distREP").fadeIn('slow');
                $(".divPD").fadeIn('slow');
                $(".divCicloPD").fadeIn('slow');
                completaValores_rep_med([0, 1, 3, 2]);
                arrayParameters_Med = arrayComponentesRepMed;
                componentes = {
                    idCompCiclo: "#txtIdCicloREP",
                    descCompCiclo: "#txtDescCicloREP",
                    idCompSigCiclo: "#txt_id_mesREP_CMED"
                };
                autoSeleccionaProvinciaDistrito_CMedReportes(${listaProvincias},${usuarioProvincia},${usuarioDistrito}, "#txtIdCicloREP", componentes);
                saltoSiguiente("#txt_id_mesREP_CMED", "#txt_id_anioREP_CMED");
                saltoSiguiente("#txt_id_anioREP_CMED", "#btnGenerarREP");
                break;
            case '4':
                completaValores_rep_med([0, 1]);
                arrayParameters_Med = arrayComponentesRepMed;
                $(".divPD").fadeIn('slow');
                $("#cmb_provREP").fadeIn('slow');
                $("#cmb_distREP").fadeIn('slow');
                //Para la observacion que pide todos, solo se paso el valor booTOdos=true
                autoSeleccionaProvinciaDistrito_CMedReportes(${listaProvincias},${usuarioProvincia},${usuarioDistrito}, "#btnGenerarREP", componentes, true);
                break;
            case '21':
            case '5':
                completaValores_rep_med([]);
                arrayParameters_Med = arrayComponentesRepMed;
                $("#btnGenerarREP").focus();
                break;
            case '8':
                $(".divPD_Check").fadeIn("slow");
                completaValores_rep_med([7]);
                arrayParameters_Med = arrayComponentesRepMed;
                $("#btnGenerarREP").focus();    //completaValores([1,2,3]);
                break;
            case '2':
                //$(".filaPeriodoREP_CMED").fadeIn('slow');
                //$(".divPD1").fadeIn('slow');
                $("#cmb_provREP").fadeIn('slow');
                $("#cmb_distREP").fadeIn('slow');
                $(".divPD").fadeIn('slow');
                $("#div_Rep_Cmed_fecha").fadeIn('slow');
                $("#chkExcel").attr('checked', false);
                $(".divPD_CheckExcel").fadeIn("slow");
                saltoSiguiente("#txt_fechaInicioRep_Cmed", "#txt_fechaFinRep_Cmed");
                saltoSiguiente("#txt_fechaFinRep_Cmed", "#btnGenerarREP");
                autoSeleccionaProvinciaDistrito_CMedReportes(${listaProvincias},${usuarioProvincia},${usuarioDistrito}, "#txt_fechaInicioRep_Cmed", componentes,true);
                //saltoSiguiente("#txt_id_mesREP_CMED", "#txt_id_anioREP_CMED");
                //saltoSiguiente("#txt_id_anioREP_CMED", "#btnGenerarREP");
                completaValores_rep_med([0, 1, 4, 5]);
                arrayParameters_Med = arrayComponentesRepMed;
                break; 
            case '6':
            case '7':
            case '11':
            case '12':
            case '13':
            case '14':
            case '25':
                $(".filaPeriodoREP_CMED").fadeIn('slow');
                $(".filaPeriodoFinalREP_CMED").fadeIn("slow");
                $(".rangoPeriodosREP_CMED").fadeIn("slow");
                $(".divPD1").fadeIn('slow');
                $("#txt_id_mesREP_CMED").focus();
                var array = [2, 6];
                if (sel == '11' || sel == '12' || sel == '25') {
                    $("#chkExcel").attr('checked', false);
                    $(".divPD_CheckExcel").fadeIn("slow");
                    array.push(9);
                } else
                    $(".divPD_CheckExcel").hide("slow");
                saltoSiguiente("#txt_id_mesREP_CMED", "#txt_id_anioREP_CMED");
                saltoSiguiente("#txt_id_anioREP_CMED", "#txt_id_mesFinalREP_CMED");
                saltoSiguiente("#txt_id_mesFinalREP_CMED", "#txt_id_anioFinalREP_CMED");
                saltoSiguiente("#txt_id_anioFinalREP_CMED", "#btnGenerarREP");
                completaValores_rep_med(array);
                arrayParameters_Med = arrayComponentesRepMed;
            break;
            case '3':
                $(".divPD1").fadeIn('slow');
                $(".filaPeriodoREP_CMED").fadeIn('slow');
                $("#txt_id_mesREP_CMED").focus();
                completaValores_rep_med([2]);
                arrayParameters_Med = arrayComponentesRepMed;
                break;
            case '9':
                $(".filaPeriodoREP_CMED").fadeIn('slow');
                $(".divPD1").fadeIn('slow');
                saltoSiguiente("#txt_id_mesREP_CMED", "#txt_id_anioREP_CMED");
                saltoSiguiente("#txt_id_anioREP_CMED", "#btnGenerarREP");
                $("#txt_id_mesREP_CMED").focus();
                completaValores_rep_med([2]);
                arrayParameters_Med = arrayComponentesRepMed;
                break;
            case '20':
                $(".filaPeriodoREP_CMED").fadeIn('slow');
                $(".divPD1").fadeIn('slow');
                saltoSiguiente("#txt_id_mesREP_CMED", "#txt_id_anioREP_CMED");
                saltoSiguiente("#txt_id_anioREP_CMED", "#btnGenerarREP");
                $("#txt_id_mesREP_CMED").focus();
                completaValores_rep_med([2]);
                arrayParameters_Med = arrayComponentesRepMed;
                agregaComponentesNoObligatoriosMed([0]);
                break;
            case '18':
            case '16':
                $("#div_Rep_Cmed_fecha").fadeIn("slow");
                $("#txt_fechaInicioRep_Cmed").focus();
                saltoSiguiente("#txt_fechaInicioRep_Cmed", "#txt_fechaFinRep_Cmed");
                saltoSiguiente("#txt_fechaFinRep_Cmed", "#btnGenerarREP");
                completaValores_rep_med([4, 5]);
                arrayParameters_Med = arrayComponentesRepMed;
                break;
            case '27':  
                $("#chkExcel").attr('checked', false);
                $(".divPD_CheckExcel").fadeIn("slow");
                $("#div_Rep_Cmed_fecha").fadeIn("slow");
                $("#txt_fechaInicioRep_Cmed").focus();
                saltoSiguiente("#txt_fechaInicioRep_Cmed", "#txt_fechaFinRep_Cmed");
                saltoSiguiente("#txt_fechaFinRep_Cmed", "#btnGenerarREP");
                completaValores_rep_med([4, 5]);
                arrayParameters_Med = arrayComponentesRepMed;
                break;
            case '15':
                $(".divPD").fadeIn('slow');
                $("#cmb_provREP").fadeIn('slow');
                $("#cmb_distREP").fadeIn('slow');
                $(".divPD1").fadeIn('slow');
                $(".filaPeriodoREP_CMED").fadeIn('slow');
                $(".filaPeriodoFinalREP_CMED").fadeIn("slow");
                $(".rangoPeriodosREP_CMED").fadeIn("slow");
                saltoSiguiente("#txt_id_mesREP_CMED", "#txt_id_anioREP_CMED");
                saltoSiguiente("#txt_id_anioREP_CMED", "#txt_id_mesFinalREP_CMED");
                saltoSiguiente("#txt_id_mesFinalREP_CMED", "#txt_id_anioFinalREP_CMED");
                saltoSiguiente("#txt_id_anioFinalREP_CMED", "#btnGenerarREP");
                adco("#txtIdProvinciaREP", true);
                adco("#txtIdDistritoREP", true);
                completaValores_rep_med([0, 1, 2, 6]);
                arrayParameters_Med = arrayComponentesRepMed;

                $("#txtIdProvinciaREP").focus();
                cargaDataAutoComp((${listaProvincias}).concat({
                    "id": "10",
                    "descripcion": "LAB. MEDIDORES"
                }), "#txtIdProvinciaREP", "#txtDescProvinciaREP", "#txtIdDistritoREP",
                        function (id) {
                            if (id === '10') {
                                $("#txtIdDistritoREP").attr("disabled", true);
                                $("#txtIdDistritoREP").val('-1');
                                $("#txtDescDistritoREP").val('TODO LAB. MEDIDORES');
                                $("#txt_id_mesREP_CMED").focus();
                            } else {
                                $("#txtIdDistritoREP").attr("disabled", false);
                                obtenerDistritos(id, 0, "#txtIdDistritoREP", "#txtDescDistritoREP", "#txt_id_mesREP_CMED");
                            }
                        });
                break;
            case '17':
                $(".divPD").fadeIn('slow');
                $("#cmb_provREP").fadeIn('slow');
                $("#cmb_distREP").fadeIn('slow');
                $(".divPD1").fadeIn('slow');
                $("#div_Rep_Cmed_fecha").fadeIn('slow');
                adco("#txtIdProvinciaREP", true);
                adco("#txtIdDistritoREP", true);
                completaValores_rep_med([0, 1, 4, 5]);
                arrayParameters_Med = arrayComponentesRepMed;
                saltoSiguiente("#txt_fechaInicioRep_Cmed", "#txt_fechaFinRep_Cmed");
                saltoSiguiente("#txt_fechaFinRep_Cmed", "#btnGenerarREP");

                $("#txtIdProvinciaREP").focus();
                cargaDataAutoComp((${listaProvincias}).concat({
                    "id": "10",
                    "descripcion": "LAB. MEDIDORES"
                }), "#txtIdProvinciaREP", "#txtDescProvinciaREP", "#txtIdDistritoREP",
                        function (id) {
                            if (id === '10') {
                                $("#txtIdDistritoREP").attr("disabled", true);
                                $("#txtIdDistritoREP").val('-1');
                                $("#txtDescDistritoREP").val('TODO LAB. MEDIDORES');
                                $("#txt_fechaInicioRep_Cmed").focus();
                            } else {
                                $("#txtIdDistritoREP").attr("disabled", false);
                                obtenerDistritos(id, 0, "#txtIdDistritoREP", "#txtDescDistritoREP", "#txt_fechaInicioRep_Cmed");
                            }
                        });
                break;
            case '19':
                $("#div_Rep_Cmed_Suministro").fadeIn('slow');
                $("#txt_numInscripcionRep_Cmed").focus();
                saltoSiguiente("#txt_numInscripcionRep_Cmed", "#btnGenerarREP");
                completaValores_rep_med([8]);
                arrayParameters_Med = arrayComponentesRepMed;
                break;
            case '22':
            case '24':
                completaValores_rep_med([0, 1, 4, 5, 9]);
                arrayParameters_Med = arrayComponentesRepMed;
                $(".divPD").fadeIn('slow');
                $("#div_Rep_Cmed_fecha").fadeIn('slow');
                $("#cmb_provREP").fadeIn('slow');
                $("#cmb_distREP").fadeIn('slow');
                autoSeleccionaProvinciaDistrito_CMedReportes(${listaProvincias},${usuarioProvincia},${usuarioDistrito}, "#txt_fechaInicioRep_Cmed", componentes, true);
                $("#chkExcel").attr('checked', false);
                $(".divPD_CheckExcel").fadeIn("slow");
                saltoSiguiente("#txt_fechaInicioRep_Cmed", "#txt_fechaFinRep_Cmed");
                saltoSiguiente("#txt_fechaFinRep_Cmed", "#btnGenerarREP");
                if (sel == '24') {
                    $("#div_Rep_CMed_OpcionesTipoBusqueda").show('slow');
                    cargar_div_tipoBusqueda_CMed('1');
                }
                break;
            case '23':
                $("#cmb_provREP").fadeIn('slow');
                $("#cmb_distREP").fadeIn('slow');
                $(".divPD").fadeIn('slow');
                $(".divSectorREP_CMED").fadeIn('slow');
                $("#chkExcel").attr('checked', false);
                $(".divPD_CheckExcel").fadeIn("slow");
                completaValores_rep_med([0, 1, 10]);
                arrayParameters_Med = arrayComponentesRepMed;
                agregaComponentesNoObligatoriosMed([1, 2]);
                componentes = {
                    idCompSector: "#txtIdSectorREP_CMED",
                    descCompSector: "#txtDescSectorREP_CMED",
                    idCompSigSector: "#btnGenerarREP"
                };
                var listProvSinTodas = ((${listaProvincias}[0].id === 0) ? ((${listaProvincias}.slice()).splice(1, ${listaProvincias}.length)) : (${listaProvincias}));
                autoSeleccionaProvinciaDistrito_CMedReportes(listProvSinTodas,${usuarioProvincia},${usuarioDistrito}, "#txtIdSectorREP_CMED", componentes, true);
                break;
            case '26':
                $("#cmb_provREP").fadeIn('slow');
                $("#cmb_distREP").fadeIn('slow');
                $(".divPD").fadeIn('slow');
                completaValores_rep_med([0, 1]);
                arrayParameters_Med = arrayComponentesRepMed;
                autoSeleccionaProvinciaDistrito_CMedReportes(${listaProvincias},${usuarioProvincia},${usuarioDistrito}, "#btnGenerarREP", componentes, true);
                break;
        }
    }

    function ocultarComponentesCmedMedidores() {
        $(".divPD_Check").hide("slow");
        $(".divPD_CheckExcel").hide("slow");
        $("#div_Rep_Cmed_fecha").hide("slow");
        $(".filaPeriodoREP_CMED").hide('slow');
        $(".filaPeriodoFinalREP_CMED").hide("slow");
        $(".rangoPeriodosREP_CMED").hide("slow");
        $(".divPD1").hide('slow');
        $("#cmb_provREP").hide('slow');
        $("#cmb_distREP").hide('slow');
        $(".divPD").hide('slow');
        $(".divCicloPD").hide('slow');
        $(".divSectorREP_CMED").hide('slow');
        $("#div_Rep_Cmed_Suministro").hide('slow');
        $("#div_Rep_CMed_OpcionesTipoBusqueda").hide('slow');
    }

    function generarReporte() {
        $("#btnGenerarREP").blur();
        $("#txtIdDistritoREP").focus();
        $("#msjReporte").text("");
        var mensaje = evaluarCamposVacios(arrayComponentesRepMed, null, false);

        if ($.trim(mensaje).length !== 0)
        {
            $("#msjReporte").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            if (RangoPeriodosNoValido_CmedReportes()) {
                $("#msjReporte").html("<span class='lbFracaso'>PERIODO INICIAL NO DEBE SER MAYOR A PERIODO FINAL</span>");
                return;
            }
            var numRep = $('input[name=bREP]:checked').attr('value');
            var formato="pdf";
            switch(numRep){
                case '2':
                case '11':
                case '12':
                case '22':
                case '23':
                case '24':
                case '25':
                case '27':    
                    if($("#chkExcel").is(":checked")){
                        formato = "xls";
                    }
                    break;
                case '26':
                     formato = "xls";
                    break;
            }
                
            var dataReport = {
                filename: "reporte",
                format: formato,
                nro_rep: $('input[name=bREP]:checked').attr('value'),
                parametros: serializeParametrosRequest(arrayParameters_Med)
            };
            console.log("dataReport: " + dataReport.parametros);
            //                            $.download('GenerarReporte.htm','filename=reporte&format=pdf&' + enio,"btnGenerarREP","msjReporte", "Generando reporte", "Reporte generado");
            $.download('generarReporteMedidores.htm', $.param(dataReport), "btnGenerarREP", "msjReporte", "Generando reporte", "Reporte generado");
        }
    }

    function habilitar_CMED()
    {
        $("#msjReporte").text("");
        $("#btnGenerarREP").button("option", "disabled", false);
    }
    function autoSeleccionaProvinciaDistrito_CMedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente, componentes, booTodos) {
        var dataAutoSeleccionaProvinciaDistrito = {
            listaProvincias: listaProvincias,
            usuarioProvincia: usuarioProvincia,
            usuarioDistrito: usuarioDistrito,
            idCompProvincia: "#txtIdProvinciaREP",
            descCompProvincia: "#txtDescProvinciaREP",
            idCompDistrito: "#txtIdDistritoREP",
            descCompDistrito: "#txtDescDistritoREP",
            idCompSiguiente: idCompSiguiente,
            booTodos: booTodos,
            componentes: componentes,
            funcionDistrito: funcionAutoCompDistrito_CmedReportes
        };
        autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    }

    var arrayComponentesRepMed;
    function RangoPeriodosNoValido_CmedReportes() {
        var flag = false;
        for (var i in arrayComponentesRepMed) {
            var miObjeto = arrayComponentesRepMed[i];
            if (miObjeto.id === "#txt_id_mesFinalREP_CMED") {
                var anioInicial = $("#txt_id_anioREP_CMED").val();
                var anioFinal = $("#txt_id_anioFinalREP_CMED").val();
                var mesInicial = $("#txt_id_mesREP_CMED").val();
                var mesFinal = $("#txt_id_mesFinalREP_CMED").val();
                var rangoInicial = anioInicial * 12 + mesInicial;
                var rangoFinal = anioFinal * 12 + mesInicial;
                if (rangoInicial > rangoFinal) {
                    flag = true;
                    break;
                }
            }
        }
        return flag;
    }
    function completaValores_rep_med(arrComponentes) {
        arrayComponentesRepMed = [];
        for (var i in arrComponentes) {
            switch (arrComponentes[i]) {
                case 0:
                    arrayComponentesRepMed = arrayComponentesRepMed.concat([{
                            "id": "#txtIdProvinciaREP",
                            "descripcion": "PROVINCIA",
                            "tipoDato": TIPO_DATO.INTEGER,
                            "key": "REGION"
                        }]);
                    break;
                case 1:
                    arrayComponentesRepMed = arrayComponentesRepMed.concat([{
                            "id": "#txtIdDistritoREP",
                            "descripcion": "DISTRITO",
                            "tipoDato": TIPO_DATO.INTEGER,
                            "key": "ZONA"
                        }]);
                    break;
                case 2:
                    arrayComponentesRepMed = arrayComponentesRepMed.concat([{
                            "id": "#txt_id_mesREP_CMED",
                            "descripcion": "MES",
                            "tipoDato": TIPO_DATO.INTEGER,
                            "key": "MES"
                        }, {
                            "id": "#txt_id_anioREP_CMED",
                            "descripcion": "A&Ntilde;O",
                            "tipoDato": TIPO_DATO.INTEGER,
                            "key": "ANIO"
                        }]);
                    break;
                case 3:
                    arrayComponentesRepMed = arrayComponentesRepMed.concat([{
                            "id": "#txtIdCicloREP",
                            "descripcion": "CICLO",
                            "tipoDato": TIPO_DATO.INTEGER,
                            "key": "CICLO"
                        }]);
                    break;
                case 4:
                    arrayComponentesRepMed = arrayComponentesRepMed.concat([{
                            "id": "#txt_fechaInicioRep_Cmed",
                            "descripcion": "FECHA_INICIAL",
                            "tipoDato": TIPO_DATO.DATE,
                            "key": "fecha_inicial"
                        }]);
                    break;
                case 5:
                    arrayComponentesRepMed = arrayComponentesRepMed.concat([{
                            "id": "#txt_fechaFinRep_Cmed",
                            "descripcion": "FECHA_FINAL",
                            "tipoDato": TIPO_DATO.DATE,
                            "key": "fecha_final"
                        }]);
                    break;
                case 6:
                    arrayComponentesRepMed = arrayComponentesRepMed.concat([{
                            "id": "#txt_id_mesFinalREP_CMED",
                            "descripcion": "MES_FINAL",
                            "tipoDato": TIPO_DATO.INTEGER,
                            "key": "MES_FINAL"
                        }, {
                            "id": "#txt_id_anioFinalREP_CMED",
                            "descripcion": "A&Ntilde;O_FINAL",
                            "tipoDato": TIPO_DATO.INTEGER,
                            "key": "ANIO_FINAL"
                        }]);
                    break;
                case 7:
                    arrayComponentesRepMed = arrayComponentesRepMed.concat([{
                            "id": "#chckAsignado",
                            "descripcion": "sumasignado",
                            "tipoDato": TIPO_DATO.INTEGER,
                            "key": "sumasignado"
                        }]);
                    break;
                case 8:
                    arrayComponentesRepMed = arrayComponentesRepMed.concat([{
                            "id": "#txt_numInscripcionRep_Cmed",
                            "descripcion": "N\xDAMERO_SUMINISTRO",
                            "tipoDato": TIPO_DATO.LONG,
                            "key": "num_inscripcion"
                        }]);
                    break;
                case 9:
                    arrayComponentesRepMed = arrayComponentesRepMed.concat([{
                            "id": "#chkExcel",
                            "descripcion": "EXPORTAR_A_EXCEL",
                            "tipoDato": TIPO_DATO.INTEGER,
                            "key": "exportar_excel"
                        }]);
                    break;
                case 10:
                    arrayComponentesRepMed = arrayComponentesRepMed.concat([{
                            id: "#txtIdSectorREP_CMED",
                            descripcion: "SECTOR_COMERCIAL",
                            tipoDato: TIPO_DATO.INTEGER,
                            key: "id_sector"
                        }]);
                    break;
                case 11:
                    arrayComponentesRepMed = arrayComponentesRepMed.concat([{
                            id: "#txtTipoBusqueda_Rep_CMed",
                            descripcion: "TIPO_BUSQUEDA",
                            tipoDato: TIPO_DATO.INTEGER,
                            key: "id_tipo_busqueda"
                        }]);
                    break;
            }
        }
    }

    function agregaComponentesNoObligatoriosMed(arrComponentes) {
        for (var i in arrComponentes) {
            switch (arrComponentes[i]) {
                case 0:
                    arrayParameters_Med = arrayParameters_Med.concat([{
                            "id": "#txt_desc_mesREP_CMED",
                            "tipoDato": TIPO_DATO.STRING,
                            "key": "DESC_MES"
                        }]);
                    break;
                case 1:
                    arrayParameters_Med = arrayParameters_Med.concat([{
                            id: "#txtDescProvinciaREP",
                            tipoDato: TIPO_DATO.STRING,
                            key: "desc_provincia"
                        }, {
                            id: "#txtDescDistritoREP",
                            tipoDato: TIPO_DATO.STRING,
                            key: "desc_distrito"
                        }]);
                    break;
                case 2:
                    arrayParameters_Med = arrayParameters_Med.concat([{
                            id: "#txtDescSectorREP_CMED",
                            tipoDato: TIPO_DATO.STRING,
                            key: "desc_sector"
                        }]);
                    break;
            }
        }
    }

    function cargar_div_tipoBusqueda_CMed(sel) {
        $("#cmb_provREP").hide();
        $("#cmb_distREP").hide();
        $(".divPD").hide();
        $(".divCicloPD").hide();
        $(".divSectorREP_CMED").hide();
        $("#div_Rep_Cmed_Suministro").hide();
        $("#div_Rep_Cmed_fecha").hide();
        switch (sel) {
            case '1':
                $(".divPD").show();
                $("#div_Rep_Cmed_fecha").show();
                $("#cmb_provREP").show();
                $("#cmb_distREP").show();
                setTimeout(function () {
                    $("#txtIdProvinciaREP").focus();
                }, 150);
                mdch("#rbtRadioLugarFechaPrueba_Rep_CMed", true);
                completaValores_rep_med([0, 1, 4, 5, 9, 11]);
                saltoSiguiente("#txtIdProvinciaREP", "#txtIdDistritoREP");
                saltoSiguiente("#txtIdDistritoREP", "#txt_fechaInicioRep_Cmed");
                saltoSiguiente("#txt_fechaInicioRep_Cmed", "#txt_fechaFinRep_Cmed");
                saltoSiguiente("#txt_fechaFinRep_Cmed", "#btnGenerarREP");
                break;
            case '2':
                $("#div_Rep_Cmed_Suministro").show();
                setTimeout(function () {
                    $("#txt_numInscripcionRep_Cmed").focus();
                }, 150);
                mdch("#rbtRadioSuministroPrueba_Rep_CMed", true);
                completaValores_rep_med([8, 11]);
                saltoSiguiente("#txt_numInscripcionRep_Cmed", "#btnGenerarREP");
                break;
        }
        arrayParameters_Med = arrayComponentesRepMed;
        $("#txtTipoBusqueda_Rep_CMed").val(sel);
    }

</script>
