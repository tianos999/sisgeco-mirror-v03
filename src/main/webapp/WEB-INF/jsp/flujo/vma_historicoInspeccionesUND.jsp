<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">HISTORICO INSPECCIONES UND</p>
        <hr />
        <div>
            <table class="w100" cellspacing="3">
                <tr><td align="center">N&ordm; SUMINISTRO
                        <input id="txtNumInscripcionHI_VMA" type="text" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="11" size="20" />
                        <button type="button" id="btnBuscarHI_UND_Vma" >BUSCAR</button>
                    </td>
                </tr>
                <tr><td><hr></td></tr>
                <tr><td align="center"><div id="mensajeHI_UND_Vma"><span class="lbinfo">INGRESE EL N&Uacute;MERO DE SUMINISTRO A CONSULTAR</span></div></td></tr>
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
                    <td colspan=4"><input type="text" id="lblSuministroHI_VMA" class="w100 txtLabel txtHR" name="lblSuministroHI_VMA" ></td>
                    <td></td>
                    <td>Categoria:</td>
                    <td colspan=4"><input type="text" id="lblCategoriaHI_VMA" class="w100 txtLabel txtHR" name="lblCategoriaHI_VMA" ></td>
                </tr>
                <tr>
                    <td>Titular:</td>
                    <td colspan=4"><input type="text" id="lblTitularHI_VMA" class="w100 txtLabel txtHR" name="lblTitularHI_VMA" ></td>
                    <td></td>
                    <td>Direccion:</td>
                    <td colspan="2"><input type="text" id="lblDireccionHI_VMA" class="w100 txtLabel txtHR" name="lblDireccionHI_VMA" ></td>
                </tr>
                <tr><td><br></td></tr>

            </table>
        </div>
        <input type="text" id="txtIdCorrUsuarioPotencialUndHI_VMA" class="w100 txtLabel txtHR" name="txtIdCorrUsuarioPotencialUndHI_VMA" hidden="true">
        <div>
            <table id="tblHistoricoInspeccionesHI_VMA"></table>
            <div id="ptblHistoricoInspeccionesHI_VMA"></div>
        </div>
        <br>  
        <br/>
        <div>
            <br>
            <button type="button" id="btnNuevoHI_VMA" name="btnNuevoHI_VMA">NUEVO</button>           
        </div>
    </div>

    <input type="hidden" id="txtHFlujoHI_VMA" name="txtHFlujoHI_VMA" value="<c:out value="${flowExecutionUrl}"></c:out>"/>
</div>

<div id="dialog-ConfirmaConfirmarResultadoHI_VMA">
</div>

<script type="text/javascript">

    $(document).ready(function () {
        inicializar_vma_historico_inspecciones();
    });
</script>
