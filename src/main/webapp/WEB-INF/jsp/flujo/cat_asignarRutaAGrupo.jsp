    <%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="divCatAsignarRutaAGrupo">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalRS_Cat">ASIGNAR RUTA DE LECTURA A GRUPO</p>
            <hr>
            <div  id="mensajeARG_Cat" class="lbinfo mensaje"> COMPLETAR DATOS OBLIGATORIOS </div>
            <hr>
            <br/>
            <div class="tdCent w100">
                <table align="center">
                    <thead>
                        <tr><th class="w85"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdTop">
                                <table cellspacing="4" align="center" class="tdCent w75" >
                                    <thead>
                                        <tr>
                                            <th class="w20"></th>
                                            <th class="w5"></th>
                                            <th class="w25"></th>
                                            <th class="w20"></th>
                                            <th class="w5"></th>
                                            <th class="w25"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td class="tdCent">PROVINCIA</td>
                                            <td>
                                                <input type="text" id="txtIdProvinciaARG_Cat" name="txtIdProvinciaARG_Cat" class="textUpper w100 tdCent">
                                            </td>
                                            <td>
                                                <input type="text" id="txtDescProvinciaARG_Cat" name="txtDescProvinciaARG_Cat" class="textUpper w100" readonly>
                                            </td>
                                            <td class="tdCent">RUTA</td>
                                            <td>
                                                <input type="text" id="txtIdRutaARG_Cat" name="txtIdRutaARG_Cat" class="textUpper w100 tdCent" maxlength="8">
                                            </td>
                                            <td>
                                                <input type="text" id="txtDescRutaLecturaARG_Cat" name="txtDescRutaLecturaARG_Cat" class="textUpper w100 tdCent" readonly>
                                            </td>
                                            <input type="hidden" id="txtIdCorrRutaARG_Cat" name="txtIdCorrRutaARG_Cat">
                                        </tr>
                                        <tr>
                                            <td class="tdCent">DISTRITO</td>
                                            <td>
                                                <input type="text" id="txtIdDistritoARG_Cat" name="txtIdDistritoARG_Cat" class="textUpper w100 tdCent" >
                                            </td>
                                            <td>
                                                <input type="text" id="txtDescDistritoARG_Cat" name="txtDescDistritoARG_Cat" class="textUpper w100" readonly>
                                            </td>
                                            <td class="tdCent">GRUPO</td>
                                            <td>
                                                <input type="text" id="txtIdGrupoARG_Cat" name="txtIdGrupoARG_Cat" class="textUpper w100 tdCent" >
                                            </td>
                                            <td>
                                                <input type="text" id="txtDescGrupoARG_Cat" name="txtDescGrupoARG_Cat" class="textUpper w100" readonly>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdDer" colspan="6">
                                                <button type="button" id="btnBuscarARG_Cat" name="btnBuscarARG_Cat">BUSCAR</button>
                                            </td>                                                     
                                        </tr>
                                    </tbody>
                                </table> 
                            </td>
                        </tr>
                        <tr>
                            <td class="tdCent">                                
                                <div id="tablaARG_Cat" class="w95" align="center"></div>
                                <br/>
                                <button type="button" id="btnAsignarARG_Cat" name="btnAsignarARG_Cat">ASIGNAR</button>
                            </td>
                        </tr>
                    </tbody>
                </table>                               
            </div>
            <br/>
            <div  id="mensajeARG_Cat" class="lbFracaso mensaje"></div>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaAsignaARG_Cat"></div>
<script type="text/javascript">    
    $(document).ready(function(){
        inicializar_cat_asignarRutaAGrupo(${listaProvincias},${usuarioProvincia},'${usuarioDistrito}','${listaGrupos}');
        
    }); 
</script>