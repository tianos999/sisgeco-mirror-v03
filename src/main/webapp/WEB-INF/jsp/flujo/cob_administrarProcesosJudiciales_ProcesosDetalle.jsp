<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="tdCent">
    <table class="tdCent">
        <thead class="w95 tdCent">
            <tr>
                <th class="w20"></th>
                <th class="w20"></th>
                <th class="w20"></th>
                <th class="w20"></th>
                <th class="w20"></th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td colspan="5" class="tdIzq"><strong>N° DE PROCESO :
                        <label  id="txt_nro_proceso2APJ_Cob" name="txt_nro_proceso2APJ_Cob" class="txtLabel w60"></label>
                    </strong>
            </tr>
            <tr>
                <td colspan="5">
                    <div align="center">
                        <table id="listaSeguimientoProcesosAPJ_Cob"></table>
                        <div id="plistaSeguimientoProcesosAPJ_Cob"></div>
                    </div>
                </td>
            </tr>
            <tr>

                <td>(*) ESTADO :</td>
                <td colspan="2"> <input type="text" id="txtIdEstadoProcesoJudicialAPJ_Cob" name="txtIdEstadoProcesoJudicialAPJ_Cob"  class="w15 tdCent textUpper clDocCliReprISSCT tdCent"  >
                    <input type="text" id="txtDescEstadoProcesoJudicialAPJ_Cob" name="txtDescEstadoProcesoJudicialAPJ_Cob"  class="w60 textUpper clDocCliReprISSCT" readonly >
                </td>
                <td colspan="2"></td>
            </tr>
            <tr>
                <td>(*) COMENTARIO :</td>
                <td colspan="2"><textarea  id="txtComentarioSeguimientoAPJ_Cob" name="txtComentarioSeguimientoAPJ_Cob" maxlength="500" class="w100 textUpper clDatCliReprISSCT" onkeypress="return permiteOnkeyPress(event, 'num_car')" />
                </td>
                <td colspan="2" class=""><button id="btnGuardarNuevoEstadoAPJ_Cob" name="btnGuardarNuevoEstadoAPJ_Cob" >GUARDAR ESTADO</button></td>
            </tr>


        <input type="hidden" id="hdn_num_proceso_judicialAPJ_Cob" name="hdn_num_proceso_judicialAPJ_Cob" />
</div>
</td>
</tr>
</tbody>
</table>

</div>