<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">HISTORICO RESULTADOS</p>
        <hr />
        <div>
            <table class="w100" cellspacing="3">
                <tr><td align="center">INGRESE N&ordm; UND
                        <input id="txtIdCorrUNDHR_VMA" type="text" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="11" size="20" />
                        <button type="button" id="btnBuscarHR_UND_Vma" >BUSCAR</button>
                    </td>
                </tr>
                <tr><td><hr></td></tr>
                <tr><td align="center"><div id="mensajeHRUND_Vma"><span class="lbinfo">INGRESE EL N&Uacute;MERO DE UND A CONSULTAR</span></div></td></tr>
                <tr><td><hr></td></tr>
            </table>
        </div>
        <div>
            <table style="width: 80%">
                <thead>
                <th style="width: 10%"></th>
                <th style="width: 10%"></th>
                <th style="width: 3%"></th>
                <th style="width: 5%"></th>
                <th style="width: 10%"></th>
                <th style="width: 3%"></th>
                <th style="width: 10%"></th>
                <th style="width: 30%"></th>
                </thead>
                <tr>
                    <td colspan="8">
                        <b>DATOS DEL SUMINISTRO</b>
                        <hr>
                        <p></p>
                    </td>
                </tr>
                <tr>
                    <td>Suministro :</td>
                    <td colspan=4"><input type="text" id="lblSuministroHR_VMA" class="w100 txtLabel txtHR" name="lblSuministroHR_VMA" ></td>
                    <td></td>
                    <td>Categoria:</td>
                    <td colspan=4"><input type="text" id="lblCategoriaHR_VMA" class="w100 txtLabel txtHR" name="lblCategoriaHR_VMA" ></td>
                </tr>
                <tr>
                    <td>Titular:</td>
                    <td colspan=4"><input type="text" id="lblTitularHR_VMA" class="w100 txtLabel txtHR" name="lblTitularHR_VMA" ></td>
                    <td></td>
                    <td>Direccion:</td>
                    <td colspan="2"><input type="text" id="lblDireccionHR_VMA" class="w100 txtLabel txtHR" name="lblDireccionHR_VMA" ></td>
                </tr>
                <tr>
                    <td>CIIU:</td>
                    <td colspan=7"><input type="text" id="lblCiiuHR_VMA" class="w100 txtLabel txtHR" name="lblCiiuHR_VMA" ></td>
                </tr>
            </table>
        </div>
        <input type="text" id="txtIdCorrUsuarioPotencialUndHR_VMA" class="w100 txtLabel txtHR" name="txtIdCorrUsuarioPotencialUndHR_VMA" hidden="true">
        <div>
            <table id="tblHistoricoResultadosHR_VMA"></table>
            <div id="ptblHistoricoResultadosHR_VMA"></div>
        </div>
        <br>  
        <br/>
        <div>
            <br>
            <button type="button" id="btnRegistrarHistorialUndHR_VMA" name="btnRegistrarHistorialUndHR_VMA" disabled="true">GUARDAR</button>
            <button type="button" id="btnNuevoHR_VMA" name="btnNuevoHR_VMA">NUEVO</button>           
        </div>
    </div>

    <input type="hidden" id="txtHFlujoHR_VMA" name="txtHFlujoHR_VMA" value="<c:out value="${flowExecutionUrl}"></c:out>"/>
</div>

<div id="dialog-ConfirmaConfirmarResultadoHR_VMA">
</div>

<script type="text/javascript">

    $(document).ready(function () {
        inicializar_vma_registro_resultado();
    });
</script>
