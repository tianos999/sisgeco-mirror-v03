<%-- 
    Document   : cmed_gestionMedidoresDetalle.jsp
    Created on : 19/09/2017, 02:24:44 PM
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div id="divGestionMedidoresDetalleGMD_CMed">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">${title}</p>
            <div>
                <table class="w90">
                    <thead>
                        <tr>
                            <th class="w10"></th>
                            <th class="w15"></th>
                            <th class="w10"></th>
                            <th class="w15"></th>
                            <th class="w10"></th>
                            <th class="w15"></th>
                            <th class="w10"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><label for="txtProvinciaGMD_CMed">Provincia</label></td>
                            <td><input type="text" id="txtProvinciaGMD_CMed" name="txtProvinciaGMD_CMed" class="txtLabel" value="${descProvincia}" disabled/></td>
                            <td><label for="txtDistritoGMD_CMed">Distrito</label></td>
                            <td><input type="text" id="txtDistritoGMD_CMed" name="txtDistritoGMD_CMed" class="txtLabel" value="${descDistrito}" disabled/></td>
                            <td><label for="txtSectorGMD_CMed">Sector</label></td>
                            <td><input type="text" id="txtSectorGMD_CMed" name="txtSectorGMD_CMed" class="txtLabel" value="${descSector}" disabled/></td>                            
                            <td><label for="txtDescCategoriaGMD_CMed">Categor&iacute;a</label></td>
                            <td><input type="text" id="txtDescCategoriaGMD_CMed" name="txtDescCategoriaGMD_CMed" class="txtLabel" value="${descCategoria}" disabled/></td>                            
                        </tr>
                </table>
            </div>
            <br/>
            <hr/>
            <div id="mensajeGMD_CMed" class="mensaje"> 
                <span class="lbinfo">CARGANDO INFORMACI&Oacute;N. ESPERE POR FAVOR ...</span>
            </div>
            <hr/>
            <br/>
            <div >
                <table id="tbGestionMedidoresDetalleGMD_CMed"></table>
                <div id="pTbGestionMedidoresDetalleGMD_CMed"></div>
            </div>
            <br/>
            <div>
                <button type="button" id="btnAtrasGMD_CMed" name="btnAtrasGMD_CMed">ATR&Aacute;S</button>
            </div>
        </div>
    </div>    
</div>
<input type="hidden" id="idFlujoGMD_CMed" name="idFlujoGMD_CMed" value="${flowExecutionUrl}">
<input type="hidden" id="txtHIdProvinciaBusqGMD_CMed" name="txtHIdProvinciaBusqGMD_CMed" value="${idProvinciaBusq}"/>
<input type="hidden" id="txtHIdDistritoBusqGMD_CMed" name="txtHIdDistritoBusqGMD_CMed" value="${idDistritoBusq}"/>
<input type="hidden" id="txtHIdSectorBusqGMD_CMed" name="txtHIdSectorBusqGMD_CMed" value="${idSectorBusq}"/>
<input type="hidden" id="txtHIdProvinciaGMD_CMed" name="txtHIdProvinciaGMD_CMed" value="${idProvincia}"/>
<input type="hidden" id="txtHIdDistritoGMD_CMed" name="txtHIdDistritoGMD_CMed" value="${idDistrito}"/>
<input type="hidden" id="txtHIdCicloGMD_CMed" name="txtHIdCicloGMD_CMed" value="${idCiclo}"/>
<input type="hidden" id="txtHIdAreaGMD_CMed" name="txtHIdAreaGMD_CMed" value="${idArea}"/>
<input type="hidden" id="txtHIdAccionGMD_CMed" name="txtHIdAccionGMD_CMed" value="${idAccion}"/>
<input type="hidden" id="txtHFechaGMD_CMed" name="txtHFechaGMD_CMed" value="${fecha}"/>
<script type="text/javascript">    
//    var idFiltroSeguimiento = '${idFiltroSeguimiento}';
    var datosGMD_CMed = {
        detalles: ${listaDetalles}
    };
    $(document).ready(function () {        
        inicializar_detalle_gestion_medidores();        
    });
</script>