<%-- 
    Document   : med_consultarSeguimientoCriticasSector
    Created on : 9/06/2014, 12:09:33 PM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">Consultar Cr&Iacute;ticas de Lecturas</p>
        <hr />
        <div id="mensajeCSCS_Med" class="mensaje">
            <span class="lbinfo">Consultar Cr&Iacute;ticas de Lecturas</span>
        </div>
        <hr>
        <br>
        <div class="tdIzq">
            <strong>
                OPCIONES DE CONSULTA
            </strong>
        </div>
        <hr>
        <div>
            <table width="100%" align="center">
                <thead>
                    <tr>
                        <th>(*)PERIODO</th>
                        <th>(*)PROVINCIA</th>
                        <th>(*)DISTRITO</th>
                        <th>(*)CICLO</th>
                        <th>(*)SECTOR</th>
                        <th></th>
                    </tr>
                </thead>
                <tbody>                                                          
                    <tr>
                        <td>
                            MES
                            <input type="text" id="txtMesCSCS_Med" name="txtMesCSCS_Med" maxlength="2" size="2" class="tdCent"/>
                            A&Ntilde;O
                            <input type="text" id="txtAnioCSCS_Med" name="txtAnioCSCS_Med" maxlength="4" size="4" class="tdCent"/>
                        </td>
                        <td>
                            <input type="text" name="txtIdProvinciaCSCS_Med" id="txtIdProvinciaCSCS_Med" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                            <input type="text" name="txtDescProvinciaCSCS_Med" id="txtDescProvinciaCSCS_Med" maxlength="15" size="10" class="textUpper" readonly />
                        </td>
                        <td>
                            <input type="text" name="txtIdDistritoCSCS_Med" id="txtIdDistritoCSCS_Med" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                            <input type="text" name="txtDescDistritoCSCS_Med" id="txtDescDistritoCSCS_Med" maxlength="15" size="10" class="textUpper" readonly/>
                        </td>
                        <td>
                            <input type="text" name="txtIdCicloCSCS_Med" id="txtIdCicloCSCS_Med" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                            <input type="text" name="txtDescCicloCSCS_Med" id="txtDescCicloCSCS_Med"  class="tdCent" size="10"  readonly />                                        
                        </td>
                        <td>
                            <input type="text" name="txtIdSectorCSCS_Med" id="txtIdSectorCSCS_Med" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="4" />
                            <input type="text" name="txtDescSectorCSCS_Med" id="txtDescSectorCSCS_Med" maxlength="15" size="10" class="textUpper" readonly/>
                        </td>

                        <td>
                            <button type="button" name="btn_BuscarCSCS_Med" id="btn_BuscarCSCS_Med" align="right"  tabindex="5">BUSCAR RUTAS</button>  
                        </td>
                    </tr>
                </tbody>
            </table>    
        </div>
        <br>           
        <table class="w100">
            <thead>
            <th class="w80"></th>
            <th class="w20"></th>
            </thead>
            <tbody> 
                <tr>
                    <td colspan="2">
                        <div id="div_tabla_rutasCSCS_Med" class="w100" align="center" >
                        </div>
                    </td>
                </tr>                
            </tbody>
        </table>
        <br/>
        <br/>
        <br/>
        <div>
            <button type="button" id="btn_GenerarReporte_PDFCSCS_Med" name="btn_GenerarReporte_PDFCSCS_Med"  >GENERAR REPORTE</button>
        </div>
    </div>
    <input type="hidden" id="txtHFlujoCSCS_Med" name="txtHFlujoCSCS_Med" value="<c:out value="${flowExecutionUrl}"></c:out>"/>
    <input type="hidden" id="txtHPeriodoCSCS_Med" name="txtHPeriodoCSCS_Med"/>
</div>

<div id="dialog-ConfirmaGenerarCriticasCSCS_Med">
</div>

<script type="text/javascript">     
    $(document).ready(function(){  
       
        if(eval("${isAbiertoPeriodoActual}")){
            var objPeriodo = {
                periodo:{ 
                    mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                    anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
                },
                listaMes : JSON.parse('${listaMes}'),
                listaAnio: JSON.parse('${listaAnio}')
            };
        }else {
            var objPeriodo = {
                periodo:{ 
                    mes : 1,
                    anio : 1900
                },
                listaMes : JSON.parse('${listaMes}'),
                listaAnio: JSON.parse('${listaAnio}')
            };
        }
        inicializar_med_consultarSeguimientoCriticasSector(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito}, objPeriodo,eval("${isAbiertoPeriodoActual}"));        
    });
</script>
