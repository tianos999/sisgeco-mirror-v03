<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div id="divDetalleSegCargaTrabajoSCT_Cas">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">${title}</p>
            <div>
                <table class="w90">
                    <thead>
                        <tr>
                            <th class="w10"></th>
                            <th class="w25"></th>
                            <th class="w10"></th>
                            <th class="w30"></th>
                            <th class="w10"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><label for="txtProvinciaDSCT_Cas">Provincia</label></td>
                            <td><input type="text" id="txtProvinciaDSCT_Cas" name="txtProvinciaDSCT_Cas" class="txtLabel" value="${descProvincia}" disabled/></td>
                            <td><label for="txtDistritoDSCT_Cas">Distrito</label></td>
                            <td><input type="text" id="txtDistritoDSCT_Cas" name="txtDistritoDSCT_Cas" class="txtLabel" value="${descDistrito}" disabled/></td>
                            <td><label for="txtCicloDSTC_Cas">Ciclo</label></td>
                            <td><input type="text" id="txtCicloDSTC_Cas" name="txtCicloDSTC_Cas" class="txtLabel" value="${idCiclo}" disabled/></td>                            
                        </tr>
                        <tr>
                            <td><label for="txtAreaDSTC_Cas">&Aacute;rea</label></td>
                            <td><input type="text" id="txtAreaDSTC_Cas" name="txtAreaDSTC_Cas" class="txtLabel" value="${descArea}" disabled/></td>
                            <td><label for="txtAccionDSTC_Cas">Acci&oacute;n</label></td>
                            <td><input type="text" id="txtAccionDSTC_Cas" name="txtAccionDSTC_Cas" class="txtLabel" value="<c:if test="${fn:length(idAccion) > 0}">${idAccion}-${descAccion}</c:if> <c:if test="${fn:length(idAccion) == 0}">---</c:if>" disabled/></td>
                            <td><label for="txtFechaDSCT_Cas">Fecha</label></td>
                            <td><input type="text" id="txtFechaDSCT_Cas" name="txtFechaDSCT_Cas" class="txtLabel" value="${fecha}" disabled/></td>                            
                        </tr>
                </table>
            </div>
            <br/>
            <hr/>
            <div id="mensajeDSCT_Cas" class="mensaje"> 
                <span class="lbinfo2">SE ENCONTRARON ${numAcciones} ACCION(ES). REVISE LA INFORMACI&Oacute;N</span>
            </div>
            <hr/>
            <br/>
            <div >
                <table id="tbDetalleSegCargaTrabajoDSCT_Cas"></table>
                <div id="pTbDetalleSegCargaTrabajoDSCT_Cas"></div>
            </div>
            <br/>
            <div>
                <button type="button" id="btnAtrasDSCT_Cas" name="btnAtrasDSCT_Cas">ATR&Aacute;S</button>
            </div>
        </div>
    </div>    
</div>
<input type="hidden" id="idFlujoDSCT_Cas" name="idFlujoDSCT_Cas" value="${flowExecutionUrl}">
<input type="hidden" id="txtHIdProvinciaBusqDSCT_Cas" name="txtHIdProvinciaBusqDSCT_Cas" value="${idProvinciaBusq}"/>
<input type="hidden" id="txtHIdDistritoBusqDSCT_Cas" name="txtHIdDistritoBusqDSCT_Cas" value="${idDistritoBusq}"/>
<input type="hidden" id="txtHIdProvinciaDSCT_Cas" name="txtHIdProvinciaDSCT_Cas" value="${idProvincia}"/>
<input type="hidden" id="txtHIdDistritoDSCT_Cas" name="txtHIdDistritoDSCT_Cas" value="${idDistrito}"/>
<input type="hidden" id="txtHIdCicloDSCT_Cas" name="txtHIdCicloDSCT_Cas" value="${idCiclo}"/>
<input type="hidden" id="txtHIdAreaDSCT_Cas" name="txtHIdAreaDSCT_Cas" value="${idArea}"/>
<input type="hidden" id="txtHIdAccionDSCT_Cas" name="txtHIdAccionDSCT_Cas" value="${idAccion}"/>
<input type="hidden" id="txtHFechaDSCT_Cas" name="txtHFechaDSCT_Cas" value="${fecha}"/>
<script type="text/javascript">    
    var idFiltroSeguimiento = '${idFiltroSeguimiento}';
    var listaDetalles = ${listaDetalles};
    $(document).ready(function () {        
        inicializar_cas_detallesSeguimientoCargaTrabajo();        
    });
</script>