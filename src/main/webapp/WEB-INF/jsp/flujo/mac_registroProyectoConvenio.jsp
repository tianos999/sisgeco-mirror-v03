<%-- 
    Document   : mac_registroProyectoConvenio
    Created on : 2012, 12:46:31 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRPC_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE PROYECTO PARA CONVENIO</p>        
            <hr/>        
            <div id="mensajeRPC_Mac" class="mensaje">
                <span class="lbinfo">MENSAJE</span>
            </div>
            <hr/>        
            <br/>
            <div  class="w95">
                <table class="w100">
                    <thead>
                        <tr>
                            <th class="w55"></th>
                            <th class="w45"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdTop">
                                <table id="listRPC_Mac"></table>
                                <div id="plistRPC_Mac"></div>

                            </td>
                            <td class="tdTop">                                
                                <table class="w100 centro">
                                    <thead>
                                        <tr>
                                            <th class="w35"></th>
                                            <th class="w65"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td>(*)Convenio Proyecto:</td>
                                            <td>
                                                <label  id="" class="txtLabel">---</label>  
                                            </td>
                                        </tr>                                                                               
                                        <tr>
                                            <td>(*)N&uacute;m. Proyecto:</td>
                                            <td>
                                                <input id="txtNumProyectoRPC_Mac" size="10" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');" >
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>(*)Concepto:</td>
                                            <td>
                                                <input id="txtIdConceptoRPC_Mac" size="4" >
                                                <input id="txtDescConceptoRPC_Mac" size="20" readonly>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>(*)Descripci&oacute;n:</td>
                                            <td>
                                                <textarea id="txtDescripcionRPC_Mac" class="textUpper" cols="25" rows="3" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');"></textarea>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td colspan="2" class="tdCent">
                                                <br/>
                                                <div class="tdIzq w95 lbinfo">
                                                    (*)COMPLETAR DATOS OBLIGATORIOS
                                                </div>
                                                <br/>
                                                <button id="btnGuardarRPC_Mac">GUARDAR</button>
                                                <button id="btnCancelarRPC_Mac">CERRAR</button>
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <!--            <button id="btnRecargarRPC_Mac" >RECARGAR</button>-->
            <input type="hidden" id="idFlujoRPC_Mac" value="${flowExecutionUrl}">
        </div>
    </div>
</div>
<div id="dialog-registrarRPC_Mac">
</div>
<div id="dialog-cerrarRPC_Mac">
</div>
<script type="text/javascript">
    $(document).ready(function(){        
        var listas = {
            listaConceptos:${listaConceptos}
        }
        $("#btnRecargarRPC_Mac").click(function(){
            cargaDinamicoComercial($("#idFlujoRPC_Mac").val(),"recargar","#divPadreRPC_Mac"); 
        });          
        inicializar_mac_registroProyectoConvenio(listas);
    });
</script>