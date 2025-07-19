
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix = "fmt" uri = "http://java.sun.com/jsp/jstl/fmt" %>

<!--CON LA VERSION 4.6.0 SI SE CERGA AUTOMATICAMENTE LOSJGRID--> 
<script src="resources/js/jqgrid/jquery.jqGrid.min4.6.0.js?1.0.9" type="text/javascript"></script>
<!--<script src="resources/js/jqgrid/jquery.jqGrid.min4.4.3.js?1.0.9" type="text/javascript"></script>-->
<script src="https://cdn.sheetjs.com/xlsx-0.20.0/package/dist/xlsx.full.min.js"></script>


<div id="divMPOPM_OTA">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LISTA DE METAS</p> 
            <table width="100%" align="center" hidden="">
                <tr>
                    <th>(*)PROVINCIA</th><th>(*)DISTRITO</th><th>(*)PROYECTO</th>
                </tr>
                <tr>
                    <td>
                        <input type="text" id="txtIdProvinciaMPOPM_OTA" maxlength="3" size="5" class="tdCent" />
                        <input type="text" id="txtDescProvinciaMPOPM_OTA" readonly class="w70"/>
                    </td>
                    <td>
                        <input type="text" id="txtIdDistritoMPOPM_OTA" maxlength="3" size="5" class="tdCent"/>
                        <input type="text" id="txtDescDistritoMPOPM_OTA" readonly class="w70"/>
                    </td>
<!--                    <td>                                
                        <input type="text" id="txtIdProyectoOtassMPOPM_OTA" maxlength="3" size="5" class="tdCent" />
                        <input type="text" id="txtDesProyectoOtassMPOPM_OTA" readonly class="w70"/>
                    </td>-->
                </tr>                        
            </table>
            <table width="60%">                                                 
                <tr> 
                    <td class="tdCent"> 
                        (*)PROYECTO
                        <input type="text" id="txtIdProyectoOtassMPOPM_OTA" maxlength="3" size="5" class="tdCent" />
                        <input type="text" id="txtDesProyectoOtassMPOPM_OTA" readonly class="w70"/>
                        <br><br>
                        <button type="button" id="btnBuscarMPOPM_OTA" class="clsBtnMPOPM_OTA">BUSCAR</button> 
                    </td> 
                </tr>                        
            </table>
            <br/>
            <hr />            
            <div id="mensajeMPOPM_OTA" class="mensaje "><span class='lbinfo2'> SE OBTUVIERON <c:out default="0" value="${proyectosOtassPersonalMetas.size()}"></c:out> METAS(S)</span>
            </div>                
            <hr />
            <br>
            <table id="tbProyectoOtassPersonalMetasTotalMPOPM_OTA">
                <%-- PARA QUE YA NO CARGUE AL INICIAR LA PAGINA
                <thead>
                    <tr>
                        <th>id</th>
                        <th>metaFisicaProgramada</th>
                        <th>metaFisicaEjecutada</th>
                        <th>metaFinancieraProgramada</th>
                        <th>metaFinancieraEjecutada</th>
                    </tr>
                </thead>
                <tbody>
                    <tr> 
                        <td>${proyectosOtassPersonalMetasTotal.id}</td>
                        <td>${proyectosOtassPersonalMetasTotal.metaFisicaProgramada}</td>
                        <td>${proyectosOtassPersonalMetasTotal.metaFisicaEjecutada}</td>
                        <td>${proyectosOtassPersonalMetasTotal.metaFinancieraProgramada}</td>
                        <td>${proyectosOtassPersonalMetasTotal.metaFinancieraEjecutada}</td>
                        //<td><fmt:formatNumber type = "number" maxFractionDigits = "2" value = "${proyectosOtassPersonalMetasTotal.metaFinancieraEjecutada}" /></td>
                    </tr>
                </tbody>
                --%>
            </table>                        
            <br>
            <div id="tabs_MPOPM_OTA" class="h380px w100" >
                <ul>
                    <li><a id="liMetasPeronalMPOPM_OTA" href="#tabMetasPeronalMPOPM_OTA">PERSONAL</a></li>                        
                    <li><a id="liMetasBienesServicioMPOPM_OTA" href="#tabMetasBienesServicioMPOPM_OTA">BIENES Y SERVICIOS</a></li>
                    <li><a id="liSaldoMPOPM_OTA" href="#tabSaldoMPOPM_OTA">SALDO</a></li>
                    <li><a id="liEstadisticoMPOPM_OTA" href="#tabEstadisticosMPOPM_OTA">ESTADISTICOS</a></li>
                </ul>
                <div id="tabMetasPeronalMPOPM_OTA">                                                        
                    <table id="tbProyectoOtassPersonalMetasMPOPM_OTA">
                    <!--EL LLENADO DE LA TABLA SERA AUTOMATICO POR URL-->
                    <%-- PARA QUE YA NO CARGUE AL INICIAR LA PAGINA
                    <thead>
                            <tr>                  
                                <th>idMeta</th>
                                <th>idMetaAux</th>
                                <th>idPersona</th>
                                <th>nombreCompleto</th>
                                <th>desTipoPersonalT</th>
                                <th>nombreProyectoOtass</th>
                                <th>desProvincia</th>
                                <th>desDistrito</th>
                                <th>idSuperior</th>
                                <th>totalMetaFisica</th>
                                <th>totalMetaFinanciera</th>
                                <th>flagHabilitado</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${proyectosOtassPersonalMetas}" var="meta">
                                <tr>
                                    <td>${meta.idMeta}</td>
                                    <td>
                                        <input type='button' class='btnTr' id='btnMPOPM_OTA_${meta.idMeta}' onclick='cargarDetalleMPOPM_OTA(${meta.idMeta})' value='${meta.idMeta}'>                            
                                    </td>
                                    <td>${meta.idPersona}</td>
                                    <td>${meta.nombreCompleto}</td>                            
                                    <td>${meta.tbProyectoOtassPersonal.desTipoPersonalT}</td>                            
                                    <td>${meta.tbProyectoOtassPersonal.nombreProyectoOtass}</td>                            
                                    <td>${meta.tbProyectoOtassPersonal.desProvincia}</td>                            
                                    <td>${meta.tbProyectoOtassPersonal.desDistrito}</td>                            
                                    <td>${meta.tbProyectoOtassPersonal.idSuperior}</td>
                                    <td>${meta.totalMetaFisica}</td>
                                    <td>${meta.totalMetaFinanciera}</td>
                                    <td>${meta.tbProyectoOtassPersonal.flagHabilitado}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                        --%>
                    </table>
                    <div id="pTbProyectoOtassPersonalMetaMPOPM_OTA"></div>          
                    <br>                               
                </div>
                <div id="tabMetasBienesServicioMPOPM_OTA">
                    <table id="tbProyectoOtassBienesServicioMetasMPOPM_OTA"></table>
                    <div id="pTbProyectoOtassBienesServicioMetasMPOPM_OTA"></div> 
                </div>
                <div id="tabSaldoMPOPM_OTA">
                    <table id="tbProyectoOtassSaldoMPOPM_OTA"></table>
                    <div id="pTbProyectoOtassSaldoMPOPM_OTA"></div> 
                </div>
                <div id="tabEstadisticosMPOPM_OTA">
                    <table id="tbEstadoSituacionalFinanciero1MPOPM_OTA"></table>
                    <div id="pTbEstadoSituacionalFinanciero1MPOPM_OTA"></div>          
                    <br>                               
                    <table id="tbEstadoSituacionalFinanciero2MPOPM_OTA"></table>
                    <div id="pTbEstadoSituacionalFinanciero2MPOPM_OTA"></div>          
                    <br>                               
                    <table id="tbEstadoSituacionalFinanciero3MPOPM_OTA"></table>
                    <div id="pTbEstadoSituacionalFinanciero3MPOPM_OTA"></div>          
                    <br>                               
                </div>
            </div>
            <!--=============== DETALLE =====================-->
            <div hidden id="divTbProyectoOtassPersonalMetaDetalleMPOPM_OTA"><table id="tbProyectoOtassPersonalMetaDetalleMPOPM_OTA"></table><div id="pTbProyectoOtassPersonalMetaDetalleMPOPM_OTA"></div><br></div>            
            
            <div hidden=""><button type="button" id="btnNuevaMetaMPOPM_OTA">NUEVA META</button></div>
            
            <div id="divMPOPMD_OTA" hidden class="clsDivDet">
                <p class="titulo1 ui-widget-header ui-corner-all">DETALLE DE META</p>
                <hr/><div class="mensaje" id="mensajeDetalleMPOPM_OTA"><span class="lbinfo"></span></div><hr />
                <br>
                <table class="w50" border="0" cellspacing="6">
                    <thead>
                        <tr>
                            <th class="w40"></th>
                            <th class="w15"></th>
                            <th class="w70"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>(*)ID PERSONA</td>
                            <td colspan="2">                                
                                <input type="text" id="txtDniMPOPM_OTA" size="10" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clsTxtMPOPM_OTA">
                                <button type="button" id="buscarPersonaMPOPM_OTA" value="BUSCAR" class="clsBtnMPOPM_OTA">BUSCAR</button>                                
                            </td>
                        </tr>
                        <tr>
                            <td>(*)NOMBRES</td>
                            <td colspan="2">
                                <label id="txtNombresMPOPM_OTA" class="txtLabel clsTxtMPOPM_OTA"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br/>
                <div>
                    <button type="button" id="btnGuardarMPOPM_OTA" class="clsBtnMPOPM_OTA clsTxtMPOPM_OTA">GUARDAR</button>
                    <button type="button" id="btnEliminarMPOPM_OTA" class="clsBtnMPOPM_OTA">ELIMINAR</button>
                    <button type="button" id="btnCerrarMPOPM_OTA" class="clsBtnMPOPM_OTA">CERRAR</button>
                </div>
            </div>            
        </div>
    </div>
    <div id="dialog-registrarPersonaMPOPM_OTA"></div>
<script type="text/javascript">
    var listasMPOPM_OTA = {                
        usuarioProvincia: ${usuarioProvincia},
        usuarioDistrito: ${usuarioDistrito},
        usuarioZonal: '${usuarioZonal}',
        listaProvincias: ${listaProvincias},
        listaProyectoOtass: ${listaProyectoOtass}
    };
    inicializar_ota_mantenimientoProyectoOtassPersonalMetas(null, null, null);
</script>


