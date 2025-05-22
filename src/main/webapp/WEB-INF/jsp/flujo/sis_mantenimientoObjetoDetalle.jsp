<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Det_Tabla">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMOD_SIS">Mantenimiento de Detalle de Tabla Tipo</p>
            <hr />
            <div id="mensajeMOD_Sis" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr/>
            <br/>
            <div>
                <table  cellspacing="5">
                        <tr>
                        <td>(*)ID</td>
                        <td><input type="text" id="txtIdMOD_Sis" name="txtIdMOD_Sis" maxlength="5" onkeydown="return permiteOnkeyDown(event, 'num')"   maxlength="100" <c:if test="${idObjetoTipo ne null}">disabled</c:if> value="<c:out value="${idObjetoTipo}"></c:out>"/></td>
                        </tr>
                        <tr>
                            <td>(*)VALOR </td>
                                <td><textarea name="txtDescObj" id="txtDescMOD_Sis" rows="3" class="textUpper" maxlength="100"><c:out value="${objetoTipo.descripcion}"></c:out></textarea>
                            </td>
                        </tr>                       
                        <tr>
                            <td>ABREVIATURA</td>
                            <td><input type="text" id="txtAbrevMOD_Sis" name="txtAbrevMOD_Sis" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num_car')" value="${objetoTipo.abreviatura}"</td>
                        </tr>
                    </table>
                </div>
                <br/>
                <div>
                    <button  id="btnGuardarMOD_Sis" name="btnGuardarMOD_Sis" type="button">GUARDAR</button>
                    <button  id="btnEliminarMOD_Sis" name="btnEliminarMOD_Sis" type="button">ELIMINAR</button>
                    <button  id="btnCancelarMOD_Sis" name="btnCancelarMOD_Sis" type="button">REGRESAR</button>
                </div>
            </div>
            <input  id="idFlujoMOD_Sis" name="idFlujoMOD_Sis" type="hidden" value="${flowExecutionUrl}" />
    </div>
</div>
<div id="dialog-eliminarMOD_Sis">
</div>
<div id="dialog-guardarMOD_Sis">
</div>
<script type="text/javascript">      
    $(document).ready(function(){
        var nuevo = <c:if test="${idObjetoTipo eq null}">true;</c:if><c:if test="${idObjetoTipo ne null}">false;</c:if>    
        inicia_sis_mantenimientoObjetoDetalle(nuevo, ${idTabla});
    }); 
</script>