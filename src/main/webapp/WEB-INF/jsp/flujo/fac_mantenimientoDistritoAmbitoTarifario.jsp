<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="divMDAT_FAC">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">&Aacute;MBITO TARIFARIO CON ${usuarioDescProvincia} - ${usuarioZonal}</p>            
            <hr /><div class="mensaje" id="mensajeMDAT_Fac"><span class="lbinfo">SELECCIONE &Aacute;MBITO TARIFARIO PARA AGREGAR</span></div><hr />
            <div class="w80 center">
                <table>
                    <thead>
                        <tr><th class="w20"></th><th class="w30"></th><th class="w20"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>PROVINCIA</td>
                            <td>                              
                                <input type="text" class="tdCent" size="5" name="idProvinciaTodaMDAT_Fac" id="idProvinciaTodaMDAT_Fac" value="" />
                                <input type="text" readonly name="descProvinciaTodaMDAT_Fac" id="descProvinciaTodaMDAT_Fac" value="" />
                            </td>
                        </tr>
                        <tr>
                            <td>DISTRITO</td>
                            <td>
                                <input type="text" class="tdCent" size="5" name="idDistritoTodaMDAT_Fac" id="idDistritoTodaMDAT_Fac" value=""/>
                                <input type="text" readonly name="descDistritoTodaMDAT_Fac" id="descDistritoTodaMDAT_Fac" value=""/>                                
                            </td>
                            <td>
                                <button type="button" id="btnBuscarMDAT_Fac" name="btnGuardarMDAT_Fac" >BUSCAR</button>
                            </td>
                        </tr>                       
                        <tr>
                            <td>DESCRIPCION</td>
                            <td colspan="2"><input type="text" readonly name="descAmbitoTarifarioMDAT_Fac" id="descAmbitoTarifarioMDAT_Fac" class="w80" value=""/> </td>
                        </tr>
                        <tr><td></td></tr>                            
                        <tr>
                            <td colspan="3"><hr /></td>
                        </tr>
                        <tr><td></td></tr>
                        <tr>
                            <td>AMBITO TARIFARIO (*)</td>
                            <td colspan="2">
                                <input type="text" class="tdCent" size="5" name="idNuevoAmbitoTarifarioMDAT_Fac" readonly id="idNuevoAmbitoTarifarioMDAT_Fac" value=""/>
                                <input type="text" readonly name="descNuevoAmbitoTarifarioMDAT_Fac" id="descNuevoAmbitoTarifarioMDAT_Fac" class="w70" value=""/> 
                            </td>
                        </tr>
                        <tr>
                            <td></td>                                
                        </tr>
                        <tr>
                            <td colspan="4" class="tdCent">                                
                                <button type="button" class="tdCent" id="btnGuardarMDAT_Fac" name="btnGuardarMDAT_Fac" >GUARDAR</button>
                                <button type="button" class="tdCent" id="btnCancelarMDAT_Fac" name="btnCancelarMDAT_Fac" >CERRAR</button>                                
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>
<input type="hidden" name="idFlujoAT_Fac" id="idFlujoAT_Fac" value="${flowExecutionUrl}" />
<input type="hidden" name="idTodaEmpresaDAT_Fac" id="idTodaEmpresaDAT_Fac" value="${usuarioProvincia}" />
<input type="hidden" name="idProvinciaMDAT_Fac" id="idProvinciaMDAT_Fac" value="${usuarioProvincia}" />
<input type="hidden" name="idDistritoMDAT_Fac" id="idDistritoMDAT_Fac" value="${usuarioDistrito}"/>
<input type="hidden"  name="idAmbitoTarifarioMDAT_Fac" id="idAmbitoTarifarioMDAT_Fac" value=""/>
<div id="dialog-ConfirmaGuardarMADT_Fac">
</div>
<div id="dialog-ConfirmaModificarMADT_Fac">
</div>
<script type="text/javascript">
    inicializar_fac_mantenimientoDistritoAmbitoTarifario();    
    $(document).ready(function(){
        after_ready_fac_mantenimientoDistritoAmbitoTarifario(${listaProvinciasGenCarg},${usuarioProvincia},${usuarioDistrito},'${usuarioZonal}');        
    });
</script>