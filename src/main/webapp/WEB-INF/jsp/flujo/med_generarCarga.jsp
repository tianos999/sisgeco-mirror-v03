<%-- 
    Document   : med_generarCarga
    Created on : 13/06/2011, 10:28:11 AM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR CARGA DE TRABAJO [${distrito} - ${provincia}] </p>            
            <table border="0" width="95%" cellspacing="5"  align="center">

                <thead>
                    <tr>
                        <th width="33.3%"></th>                        
                        <th width="66.6%"></th>
                        <th width="33.3%"></th>
                    </tr>
                </thead>
                <tbody>                
                    <tr>
                        <td align="center" colspan="3">
                            <div style="height: auto">
                                <div id="mensaje_TablaSuministro_GC_Med" style="width:100%; height: 20px;"> </div>
                                <div id="tabla_SuministrosGC_Med"></div>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td align="center" colspan="3">
                            <div style="height: 10px"></div>
                        </td>
                    </tr>
                    <tr>
                        <td>
                            <input type="button" value="ATRAS" id="btnAtrasGC_Med"/>
                        </td>    
                        <td colspan="2" align="right">
                            <input type="button" value="AGREGAR GRUPOS" id="btnGruposGC_Med"/>
                            <input type="button" value="GENERAR ACCI&Oacute;N" id="btnEnviarGC_Med"/>
                            <input type="hidden" name="id_flujo_generarCarga" id="id_flujo_generarCarga" value="${flowExecutionUrl}" />
                        </td>
                    </tr> 
                </tbody>
            </table>
        </div>
    </div>
</div>
<div id="dialog-gruposGC_Med" title="GRUPOS PERTENECIENTES A ${distrito} - ${provincia}">
    <table width="90%" align="center">
        <thead>
            <tr>
                <th width="50%"></th>
                <th width="50%"></th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td></td>
                <td></td>
            </tr>
            <tr>
                <td align="center" colspan="2">
                    <div style="height: auto">
                        <div id="mensaje_TablaGrupo_GC_Med" style="width:90%; height: 20px; "> </div>
                        <div id="tabla_GruposGC_Med"></div>
                    </div>
                </td>
            </tr>
        </tbody>
    </table>
</div>
<script>
    inicializar_med_generarCarga('${idProvincia}','${idDistrito}');
    $(document).ready(function() {
        after_ready_med_generarCarga('${listaGruposGenCarg}','${idProvincia}','${idDistrito}');
    });
    
</script>