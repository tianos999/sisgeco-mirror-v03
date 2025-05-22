<%-- 
    Document   : rec_mantenimientoRecaudadores
    Created on : 2012, 12:29:19 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<div id="divPadreCR_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTA CIERRE DE CAJAS</p>        
            <hr/>        
            <div id="mensajeMR_Rec" class="mensaje">
                <span class="lbinfo">MENSAJE</span>                                
            </div>
            <hr/>                    
            <br/>
            <table>
                <tr>
                    <td>FECHA</td>
                    <td><input type="text" id="fecha_CR_Rec" name="fecha_CR_Rec" class="tdCent" placeholder="dd/mm/yyyy"/></td>
                    <td><button id="btnBuscarCR_Rec" name="btnBuscarCR_Rec">Buscar</button></td>
                </tr>
            </table>
            <br/>
            <br/>
            <div >
                <table id="lista_cierres_CR_Rec" class="w100">
                    
                </table>
                <div id="plista_cierres_CR_Rec"></div>
                <br/>
                <table  class="w80">
                    <tr><td><div class="tdDer" >
                                <label><STRONG>S/</STRONG></label><input class="txtLabel w10"  id="monto_total_CR_Rec"  size="7" name="monto_total_CR_Rec" disabled/>
                </div></td></tr>
                 </table>   
                <br/>
                 <table id="lista_cierres_pendientes_CR_Rec" class="w100">
                    
                </table>
                <div id="plista_cierres_pendientes_CR_Rec"></div>
                <br/>
                <table  class="w80">
                    <tr><td><div class="tdDer" >
                                <label><STRONG>S/</STRONG></label><input class="txtLabel w10"  id="monto_total2_CR_Rec"  size="7" name="monto_total2_CR_Rec" disabled/>
                </div></td></tr>
                 </table>   
                <br/>
                <div>
                   <!-- <button id="btnRecargarCR_Rec" name="btnRecargarCR_Rec">Actualizar</button>&nbsp;&nbsp;&nbsp;-->
                    <button id="btn_imprimir_CR_Rec" name="btn_imprimir_CR_Rec">IMPRIMIR</button>
                </div>                                
            </div>
            <input type="hidden" id="id_oficina_CR_Rec" name="id_oficina_CR_Rec" value="${id_oficina}">
            <input type="hidden" id="id_fecha_h_CR_Rec" name="id_fecha_h_CR_Rec" value="${id_oficina}">
            <input type="hidden" id="dni_usuario_CR_Rec" name="dni_usuario_CR_Rec" value="${usuarioLogueadoDNI}">
            <input type="hidden" id="idFlujoCR_Rec" value="${flowExecutionUrl}">
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_rec_cierres_Realizados("${usuarioLogueadoDNI}");            
    });
</script>