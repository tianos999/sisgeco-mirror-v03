<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">GENERAR LISTA (VERIFICAR) LECTURAS AT&Iacute;PICAS DESPU&Eacute;S DE LEVANTAMIENTO DE CR&Iacute;TICAS</p>
        <hr />
        <div id="mensajeDCA_Med" class="mensaje">
            <span class="lbinfo">Proceso de Verificaci&oacute;n de lecturas at&iacute;picas despu&eacute;s de levantamiento de cri&iacute;ticas</span>
        </div>
        <hr>
        <br>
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
                            <input type="text" id="txtMesDCA_Med" name="txtMesDCA_Med" maxlength="2" size="2" class="tdCent"/>
                            A&Ntilde;O
                            <input type="text" id="txtAnioDCA_Med" name="txtAnioDCA_Med" maxlength="4" size="3" class="tdCent"/>
                        </td>
                        <td>
                            <input type="text" name="txtIdProvinciaDCA_Med" id="txtIdProvinciaDCA_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                            <input type="text" name="txtDescProvinciaDCA_Med" id="txtDescProvinciaDCA_Med" maxlength="15" size="10" class="textUpper" readonly />
                        </td>
                        <td>
                            <input type="text" name="txtIdDistritoDCA_Med" id="txtIdDistritoDCA_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                            <input type="text" name="txtDescDistritoDCA_Med" id="txtDescDistritoDCA_Med" maxlength="15" size="10" class="textUpper" readonly/>
                        </td>
                        <td>
                            <input type="text" name="txtIdCicloDCA_Med" id="txtIdCicloDCA_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                            <input type="text" name="txtDescCicloDCA_Med" id="txtDescCicloDCA_Med"  class="tdCent" size="10"  readonly />                                        
                        </td>
                        <td>
                            <input type="text" name="txtIdSectorDCA_Med" id="txtIdSectorDCA_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="4" />
                            <input type="text" name="txtDescSectorDCA_Med" id="txtDescSectorDCA_Med" maxlength="15" size="10" class="textUpper" readonly/>
                        </td>

                        <td>
                            <button type="button" name="btn_BuscarDCA_Med" id="btn_BuscarDCA_Med" align="right"  tabindex="5">VERIFICAR</button>  
                        </td>
                    </tr>
                </tbody>
            </table>    
        </div>
        <br>  
        <br/>
        <div>
            <button type="button" id="btnGenerarListaAtipicosDCA_Med" name="btnGenerarListaAtipicosDCA_Med">GENERAR LISTA LECTURAS AT&Iacute;PICAS</button>
            <button type="button" id="btnDescargarListaAtipicos_PDFDCA_Med" name="btnDescargarListaAtipicos_PDFDCA_Med">VER DETALLE PDF</button>
            <button type="button" id="btnDescargarListaAtipicos_XLSDCA_Med" name="btnDescargarListaAtipicos_XLSDCA_Med">VER DETALLE EXCEL</button>            
        </div>
    </div>
    <input type="hidden" id="txtHFlujoDCA_Med" name="txtHFlujoDCA_Med" value="<c:out value="${flowExecutionUrl}"></c:out>"/>
        <input type="hidden" id="txtHPeriodoDCA_Med" name="txtHPeriodoDCA_Med"/>
    </div>

    <div id="dialog-ConfirmaGenerarListaAtipicasDCA_Med">
    </div>

    <script type="text/javascript">
        $(document).ready(function () {

            if (eval("${isAbiertoPeriodoActual}")) {
                var objPeriodo = {
                    periodo: {
                        mes: ${periodoActual.tbPeriodoPK.idPeriodoMes},
                        anio: ${periodoActual.tbPeriodoPK.idPeriodoAnio}
                    },
                    listaMes: JSON.parse('${listaMes}'),
                    listaAnio: JSON.parse('${listaAnio}')
                };
            } else {
                var objPeriodo = {
                    periodo: {
                        mes: 1,
                        anio: 1900
                    },
                    listaMes: JSON.parse('${listaMes}'),
                    listaAnio: JSON.parse('${listaAnio}')
                };
            }
            inicializar_med_DeterminarConsumoAtipico(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito}, objPeriodo, eval("${isAbiertoPeriodoActual}"));
        });
</script>
