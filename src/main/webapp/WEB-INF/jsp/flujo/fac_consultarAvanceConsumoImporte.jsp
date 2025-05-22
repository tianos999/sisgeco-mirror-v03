<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div id="divPadreCACI_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR AVANCE CONSUMOS IMPORTE</p>
            <hr>                
            <div id="mensajeCACI_Fac" class="mensaje ">
                <span class="<c:if test="${avanceCiclo.exito}"> lbinfo2 </c:if> <c:if test="${not avanceCiclo.exito}"> lbFracaso</c:if>">
                    ${avanceCiclo.mensaje}
                </span>
            </div>
            <hr>            
            <br/>
            <div class="tdIzq">
                <strong>OPCIONES DE CONSULTA</strong>                   
            </div>
            <hr/>
            <br/>
            <div>
                <table class="w100 tdCent">
                    <thead>
                        <tr>
                            <th class="tdCent">(*)PERIODO :</th>
                            <th class="tdCent">(*)PROVINCIA :</th>
                            <th class="tdCent">(*)DISTRITO :</th>                                    
                            <th class="tdCent">(*)CICLO :</th>
                            <th class="tdCent"></th>
                        </tr>
                    </thead><tbody>                                                          
                        <tr>
                            <td>
                                MES
                                <input type="text" id="txtMesCACI_Fac" name="txtMesCACI_Fac" maxlength="3" size="3" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioCACI_Fac" name="txtAnioCACI_Fac" maxlength="4" size="4"/>
                            </td>
                            <td>
                                <input type="text" name="txtIdProvinciaCACI_Fac" id="txtIdProvinciaCACI_Fac" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                                <input type="text" name="txtDescProvinciaCACI_Fac" id="txtDescProvinciaCACI_Fac" maxlength="15" size="12" class="textUpper" readonly />

                            </td>
                            <td>
                                <input type="text" name="txtIdDistritoCACI_Fac" id="txtIdDistritoCACI_Fac" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                                <input type="text" name="txtDescDistritoCACI_Fac" id="txtDescDistritoCACI_Fac" maxlength="15" size="12" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" name="txtIdCicloCACI_Fac" id="txtIdCicloCACI_Fac" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                                <input type="text" name="txtDescCicloCACI_Fac" id="txtDescCicloCACI_Fac"  class="tdCent" size="12"  readonly />                                        
                            </td>
                            <td>
                                <button type="button" name="btnBuscarCACI_Fac" id="btnBuscarCACI_Fac" align="right"  tabindex="5">CONSULTAR</button>  
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <br/>
            <div class="center">
                <table id="listAvanceCACI_Fac">
                    <thead>
                        <tr>                        
                            <th>provincia</th>
                            <th>distrito</th>
                            <th>ciclo</th>
                            <th>fecha</th>
                            <th>avance</th>                        
                            <th>total</th>
                            <th>porcentaje</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${avanceCiclo.avanceCicloConsumoImportes}" var="ac">
                            <tr>
                                <td>${ac.provincia}</td>
                                <td>${ac.distrito}</td>
                                <td>${ac.tbAvanceCicloConsumoImportePK.idCiclo}</td>
                                <td>${ac.horaInicio}</td>
                                <td>${ac.avance}</td>                            
                                <td>${ac.total}</td>
                                <td>${ac.porcentajeAvance}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>            
                <div id="plistAvanceCACI_Fac"></div>
            </div>
            <br>
            <c:if test="${avanceCiclo.exito}">
                <div align="center"><button type="button" id="btnActualizarConsultaCACI_Fac" name="btnActualizarConsultaCACI_Fac">ACTUALIZAR CONSULTA</button></div>
            </c:if>
        </div>
        <input type="hidden" name="idFlujoCACI_Fac" id="idFlujoCACI_Fac" value="${flowExecutionUrl}" /> 
        <input type="hidden" name="txtHPeriodoCACI_FAc" id="txtHPeriodoCACI_FAc"/> 
    </div>
</div>

<script type="text/javascript">    
    $(document).ready(function(){
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        };  
        inicializar_fac_consultarAvanceConsumoImporte(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito}, objPeriodo);
    });
</script>
