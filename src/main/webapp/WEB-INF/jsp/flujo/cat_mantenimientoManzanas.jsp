<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="adminManzanas">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE MANZANA</p>                                
            <table width="90%" align="center">
                <tr>
                    <th>Provincia</th><th>Distrito</th><th>Sector</th><th></th>
                </tr>
                <tr><td>
                        <input type="text"  id="txtIdProvinciaAdminManzanas" name="txtIdProvinciaAdminManzanas"  maxlength="3" size="5" class="tdCent" />
                        <input type="text"  id="txtDescProvinciaAdminManzanas" name="txtDescProvinciaAdminManzanas"  readonly  class="w60"/>                 
                    </td>
                    <td>
                        <input type="text"  id="txtIdDistritoAdminManzanas" name="txtIdDistritoAdminManzanas"  maxlength="3"  size="5" class="tdCent"/>
                        <input type="text"  id="txtDescDistritoAdminManzanas" name="txtDescDistritoAdminManzanas"  readonly   class="w60"/>                 
                    </td>
                    <td align="center">
                        <input type="text"  id="txtIdSectorAdminManzanas" name="txtIdProvinciaAdminManzanas"  maxlength="3"  size="5" class="tdCent" />
                        <input type="text"  id="txtDescSectorAdminManzanas" name="txtDescProvinciaAdminManzanas"  readonly  class="w60"/>    
                    </td>
                    <td>   <button type="button" id="btnMostrarAdminManzanas" name="btnMostrarAdminManzanas" >BUSCAR</button>
                        <input type="hidden" name="id_flujo_AdminManzanas" id="id_flujo_AdminManzanas" value="${flowExecutionUrl}" />
                    </td>
                </tr>
            </table>
            <hr /><div id="mensaAdminManzanas" class="mensaje "><span class="lbinfo">INGRESE PROVINCIA, DISTRITO, SECTOR COMERCIAL</span></div><hr />
            <br />
            <form id="formAdminManzanas" method="post" action="#">
                <div id="mensaTablaManzanas">                    
                </div>
                <div  id="tabla_AdminManzanas_Cat" align="center">

                </div>
                <br/>
                <div align="center">
                    <button type="button" id="btnNuevaAdminManzanas" name="btnNuevaAdminManzanas" >NUEVA MANZANA</button>                   
                </div>
                <br/>
            </form>
            <input type="hidden" id="txtCantidadAdminManzanas" name="txtCantidadAdminManzanas" class="dsAdminManza_Cat"/>
            <input type="hidden" id="txtIdProvinciaAdminManzanas_Cat" name="txtIdProvinciaAdminManzanas_Cat" class="dsAdminManza_Cat"/>
            <input type="hidden" id="txtDescProvinciaAdminManzanas_Cat" name="txtDescProvinciaAdminManzanas_Cat" class="dsAdminManza_Cat"/>
            <input type="hidden" id="txtIdDistritoAdminManzanas_Cat" name="txtIdDistritoAdminManzanas_Cat" class="dsAdminManza_Cat"/>
            <input type="hidden" id="txtDescDistritoAdminManzanas_Cat" name="txtDescDistritoAdminManzanas_Cat" class="dsAdminManza_Cat"/>
            <input type="hidden" id="txtIdSectorAdminManzanas_Cat" name="txtIdSectorAdminManzanas_Cat" class="dsAdminManza_Cat"/>
            <input type="hidden" id="txtDescSectorAdminManzanas_Cat" name="txtDescSectorAdminManzanas_Cat" class="dsAdminManza_Cat"/>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_mantenimientoManzanas(${listaProvinciasForMzn},${usuarioProvincia},
    '${usuarioDistrito}','${usuarioZonal}');
    
    $(document).ready(function(){
        after_ready_cat_mantenimientoManzanas('${idPreProvincia}','${idPreDistrito}','${idPreSector}',
        '${descPreProvincia}','${descPreDistrito}','${desPreSector}');        
    });
</script>