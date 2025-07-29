<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="/tlds/funciones" prefix="fun"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="ambitoTarifarioCategoria" class="comercial.entity.TbAmbitoTarifarioCategoria" scope="request" ></jsp:useBean>
<c:set var="esNuevo" value="${ambitoTarifarioCategoria.idAmbitoTarifarioCategoria == null}"></c:set>

<div id="divMATR_FAC">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${esNuevo}"><p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR CATEGOR&Iacute;A &Aacute;MBITO TARIFARIO - RANGO</p></c:if>
            <c:if test="${not esNuevo}"><p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZAR CATEGOR&Iacute;A &Aacute;MBITO TARIFARIO - RANGO</p></c:if>            
            <hr /><div class="mensaje" id="mensajeMATR_Fac"><span class="lbinfo">
                    INGRESE LOS DATOS OBLIGATORIOS Y GUARDE EL AMBITO TARIFARIO - CATEGOR&Iacute;A
                </span></div><hr />            
            <br>
            <div>
                <table class="w100">
                    <thead>
                        <tr>
                            <th class="w40"></th>
                            <th class="w60"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">
                                <strong>&Aacute;MBITO - CATEGOR&Iacute;A</strong>
                                <hr>
                            </td>
                            <td class="tdIzq">
                                <strong>VOL&Uacute;MENES ASIGNADOS</strong>
                                <hr>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdTop">
                                <table class="w100">
                                    <thead>
                                        <tr>
                                            <th class="w40"></th>
                                            <th class="w60"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td>Id</td>
                                            <td>
                                                <input type="text"  id="txtIdAmbTarCatMATR_Fac"  name="txtIdAmbTarCatMATR_Fac" readonly class="w20 tdCent" value="${ambitoTarifarioCategoria.idAmbitoTarifarioCategoria}" />
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>&Aacute;MBITO TARIFARIO</td>
                                            <td>
                                                <input type="text"  id="txtIdAmbTarMATR_Fac"  name="txtIdAmbTarMATR_Fac" readonly class="w20 tdCent" value="<c:out value="${ambitoTarifarioCategoria.tbAmbitoTarifario.idAmbitoTarifario}" default="${idAmbitoTarifario}"></c:out>"/>
                                                <input type="text" id="txtDescAmbTarMATR_Fac" name="txtDescAmbTarMATR_Fac" readonly class="w50 textUpper" value="<c:out value="${ambitoTarifarioCategoria.tbAmbitoTarifario.descripcion}" default="${descAmbitoTarifario}" />" >
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>(*)CATEGOR&Iacute;A</td>
                                            <td>
                                                <input type="text"  id="txtIdCategoriaMATR_Fac"  name="txtIdCategoriaMATR_Fac" class="w20 tdCent" <c:if test="${not esNuevo}">value="${ambitoTarifarioCategoria.tbCategoria.idCorrCategoria}" readonly</c:if>/>
                                                <input type="text" id="txtDescCategoriaMATR_Fac" name="txtDescCategoriaMATR_Fac" readonly class="w50 textUpper" <c:if test="${not esNuevo}">value="${ambitoTarifarioCategoria.tbCategoria.descripcionCategoria}" readonly</c:if>/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>(*)VOLUMEN M&Iacute;NIMO</td>
                                            <td>
                                                <input type="text"  id="txtVolMinMATR_Fac"  name="txtVolMinMATR_Fac" class="w20 tdCent" onkeypress="return permiteOnkeyDown(event, 'num');" value="${ambitoTarifarioCategoria.tbAmbitoTarifarioCategoriaVolumenMinimo.volumenMinimo}" maxlength="6"/>
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                            <td class="tdTop">
                                <table cellspacing="2" class="w100">                        
                                    <thead>
                                        <tr><th class="w45"></th><th class="w55"></tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td  class="tdTop">
                                                ID. <input type="text" id="txtIdVolAsigMATR_Fac" name="txtIdVolAsigMATR_Fac" class=" w20" readonly>
                                                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                                VOL. <input type="text" id="txtVolAsigMATR_Fac" name="txtVolAsigMATR_Fac" class=" w20"  maxlength="5" onkeydown="return permiteOnkeyDown(event, 'num')">
                                                <br/>
                                                <br/>                                                
                                                <button type="button" id="btnNuevoVolAsigMATR_Fac" name="btnNuevoVolAsigMATR_Fac" class="w40">NUEVO</button>
                                                <button type="button" id="btnGuardarVolAsigMATR_Fac" name="btnGuardarVolAsigMATR_Fac" class="w40">AGREGAR</button>
                                            </td>
                                            <td rowspan="2"  class="tdTop">
                                                <table id="listVolAsigMATR_Fac">
                                                    <thead>
                                                        <tr>
                                                            <th>id</th>                                                            
                                                            <th>id</th>
                                                            <th>idBtn</th>
                                                            <th>volumen</th>
                                                            <th>pmo</th>
                                                            <th>espmo</th>
                                                            <th>vsort</th>
                                                            <th>del</th>
                                                        </tr>
                                                    </thead>
                                                    <tbody>
                                                        <c:forEach items="${ambitoTarifarioCategoria.tbAmbitoTarifarioCategoriaVolumenesAsignadosCollection}" var="volasig" >                                                            
                                                            <c:if test="${volasig.habilitado}">
                                                            <c:set value="${fun:parse(volasig.volumenAsignado,6)}" var="order"></c:set>                                                            
                                                            <tr>
                                                                <td>${volasig.idCorrCategoriaVolumenAsignado}</td>
                                                                <td>${volasig.idCorrCategoriaVolumenAsignado}</td>
                                                                <td><input type='button' id='btn_Edit_MATR_Fac_${volasig.idCorrCategoriaVolumenAsignado}' class='btnTr' onclick='editarVolAsigMATR_Fac(${volasig.idCorrCategoriaVolumenAsignado})' value='${volasig.idCorrCategoriaVolumenAsignado}'/></td>                                                                
                                                                <td>${volasig.volumenAsignado}</td>
                                                                <td><input type='radio' id='rdo_Edit_MATR_Fac_${volasig.idCorrCategoriaVolumenAsignado}' name='rdo_Edit_MATR_Fac' onclick="clickRdoMATR_Fac(${volasig.idCorrCategoriaVolumenAsignado});" <c:if test="${volasig.pmo}">checked</c:if>></td>
                                                                <td>${volasig.pmo}</td>
                                                                <td>${order}</td>
                                                                <td><button onclick='eliminarVolAsigMATR_Fac(${volasig.idCorrCategoriaVolumenAsignado},${volasig.volumenAsignado})' id='btnDelVolAsigMATR_Fac_${volasig.idCorrCategoriaVolumenAsignado}' class='ui-button' type='button'><img src='resources/imagenes/delete_icon.png'/></button></td>
                                                            </tr>
                                                            </c:if>
                                                        </c:forEach>
                                                    </tbody>
                                                </table>
                                                <div id="plistVolAsigMATR_Fac"></div><br/>
                                                <div >&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<button type="button" class="clBtnMATR_Fac" id="btnRefrescarListaVAMATR_Fac" name="btnRefrescarListaVAMATR_Fac" >DESHACER CAMBIOS</button></div>   
                                            </td>
                                        </tr>                                                                            
                                    </tbody>
                                </table>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>            
            <div class="tdIzq">
                <strong>TARIFAS</strong>    
            </div>
            <hr>
            <div class="w100" id="divTarifasMATR_Fac">
                <table border="0" >
                    <thead>
                        <tr><th class="w35"></th><th class="w60"></th></tr>
                    </thead>
                    <tbody>                    
                        <tr>                            
                            <td class="tdTop">                                
                                <div>
                                    <table cellspacing="5" >
                                        <thead>
                                            <tr><th class="w40"></th><th class="w50"></th></tr>
                                        </thead>
                                        <tbody>
                                            <tr>
                                                <td>ID </td>
                                                <td>
                                                    <input type="text"  id="txtIdRangoServicioMATR_Fac"  name="txtIdRangoServicioMATR_Fac" readonly class=" w25 tdCent"/>
                                                    <input type="hidden"  id="txtHIdRangoServicioMATR_Fac"  name="txtHIdRangoServicioMATR_Fac"/>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td>(*)SERVICIO</td>
                                                <td>
                                                    <input type="text"  id="txtIdServicioMATR_Fac"  name="txtIdServicioMATR_Fac" class="w25 tdCent textUpper "/> 
                                                    <input type="text" id="txtDescServicioMATR_Fac" name="txtDescServicioMATR_Fac" readonly class="w60 textUpper "/>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td>(*)RANGO M&Iacute;NIMO</td>
                                                <td>
                                                    <input type="text" id="txtRangoMinMATR_Fac" name="txtRangoMinMATR_Fac" maxlength="9" class="w45 tdCent " onkeydown="return permiteOnkeyDown(event, 'num')">
                                                </td>
                                            </tr>
                                            <tr>
                                                <td>(*)RANGO M&Aacute;XIMO</td>
                                                <td>
                                                    <input type="text" id="txtRangoMaxMATR_Fac" name="txtRangoMaxMATR_Fac" maxlength="9" class="w45 tdCent " onkeydown="return permiteOnkeyDown(event, 'num')">
                                                    <label for="chkRangoTarifaMATR_Fac">
                                                        <input type="checkbox" id="chkRangoTarifaMATR_Fac" name="chkRangoTarifaMATR_Fac" class="" />M&aacute;x.
                                                    </label>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td>(*)TARIFA</td>
                                                <td>
                                                    <input type="text" id="txtRangoTarifaMATR_Fac" name="txtRangoTarifaMATR_Fac" maxlength="9" class="w45 tdCent ">
                                                </td>
                                            </tr>                                       
                                        </tbody>
                                    </table>
                                    <br>
                                    <div class="tdCent">
                                        <button type="button" align="center" id="btnNuevoRangoMATR_Fac" name="btnNuevoRangoMATR_Fac"  >NUEVO</button>
                                        <button type="button" align="center" id="btnAgregarRangoMATR_Fac" name="btnAgregarRangoMATR_Fac"  class="w35">AGREGAR</button> 
                                    </div>
                                </div>
                            </td>
                            <td class="tdTop">
                                <br>
                                <table id="listRangosMATR_Fac">
                                    <thead>
                                        <tr>
                                            <th>idBtn</th>
                                            <th>id</th>
                                            <th>sort</th>
                                            <th>idServ</th>
                                            <th>serv</th>
                                            <th>rmin</th>
                                            <th>rmax</th>
                                            <th>tarifa</th>
                                            <th>del</th>                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="tarifa"  items="${ambitoTarifarioCategoria.tbAmbitoTarifarioTarifaCollection}">
                                            <c:set value="${fun:parse(tarifa.tarifa,6)}" var="tar"></c:set>
                                            <c:set value="${fun:getTipoServicio(tarifa.idTipoServicioT)}" var="tipoServicio"></c:set>
                                            <c:set value="${tipoServicio.val}-${tar}" var="order"></c:set>                                            
                                            <tr>
                                                <td><input type='button' id='btn_Edit_MCTR_FAC_${tarifa.idCorrAmbitoTarifarioTarifa}' class='btnTr' onclick='editarTarifaMATR_Fac(${tarifa.idCorrAmbitoTarifarioTarifa})' value='${tarifa.idCorrAmbitoTarifarioTarifa}'/></td>
                                                <td>${tarifa.idCorrAmbitoTarifarioTarifa}</td>
                                                <td>${order}</td>
                                                <td>${tipoServicio.val}</td>
                                                <td>${tipoServicio.descripcion}</td>
                                                <td>${tarifa.rangoMin}</td>
                                                <td>${tarifa.rangoMax}</td>
                                                <%--<td><fmt:formatNumber value="${tarifa.tarifa}"  minFractionDigits="2" maxFractionDigits="2"/></td>--%><!--Separador coma-->
                                                <td>${tarifa.tarifa}</td><!--Separador punto-->
                                                <td><button onclick='delTarifaMATR_Fac(${tarifa.idCorrAmbitoTarifarioTarifa})' id='btnDelTarifaMATR_Fac_${tarifa.idCorrAmbitoTarifarioTarifa}' class='ui-button' type='button'><img src='resources/imagenes/delete_icon.png'/></button></td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                                <div id="plistRangosMATR_Fac"></div><br/>
                                <div class="tdDer"><button type="button" id="btnRefrescarListaTMATR_Fac" name="btnRefrescarListaTMATR_Fac" class="clBtnMATR_Fac">DESHACER CAMBIOS</button>&nbsp;&nbsp;</div>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br> 
            <br><br>
            <div class="tdIzq w95">
                <span class="lbinfo">LOS CAMPOS CON (*) SON OBLIGATORIOS</span>    
            </div>
            <br>

            <div>
                <button type="button" id="btnGuardarMATR_Fac" name="btnGuardarMATR_Fac" >GUARDAR</button>                
<!--                <button type="button" id="btnEliminarMATR_Fac" name="btnEliminarMATR_Fac" >DESHABILITAR</button>                                -->
                <button type="button" id="btnCancelarMATR_Fac" name="btnCancelarMATR_Fac" >REGRESAR</button>
            </div>
            <input type="hidden" name="idFlujoMATR_Fac" id="idFlujoMATR_Fac" value="${flowExecutionUrl}" />     
        </div>
        <div id="dialog-ConfirmaGuardarMATR_Fac"></div><div id="dialog-ConfirmaEliminarMATR_Fac"></div><div id="dialog-ConfirmaRegresarCategoriaAAmbito"></div>        
        <input id="txtHIdAmbitoTarifarioCategoriaMATR_Fac" type="hidden" value="${ambitoTarifarioCategoria.idAmbitoTarifarioCategoria}" >
        <input id="txtHIdAmbitoTarifarioMATR_Fac" type="hidden" value="<c:out value="${ambitoTarifarioCategoria.tbAmbitoTarifario.idAmbitoTarifario}" default="${idAmbitoTarifario}"></c:out>" >
        <input id="txtHIdVolAsigMATR_Fac" type="hidden" >

    </div>
</div>
<script type="text/javascript">    
    $(document).ready(function(){        
        var listaCategorias = '${listaCategorias}';        
        inicializar_fac_mantenimientoAmbitoTarifarioRango(${listaTipoServicio},listaCategorias);
    });
</script>