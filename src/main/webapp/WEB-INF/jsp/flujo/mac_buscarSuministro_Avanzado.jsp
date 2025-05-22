<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="mac_buscarSuministro_Avanzado">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalRS_Cat">B&Uacute;SQUEDA AVANZADA DE SUMINISTROS</p>

            <div class="tdCent w100">
                <table align="center">
                    <thead>

                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdTop">
                                <table cellspacing="4" align="center" class="tdCent w75" >
                                    <thead>
                                        <tr>
                                            <th class="w10"></th>
                                            <th class="w10"></th>
                                            <th class="w30"></th>
                                            <th class="w10"></th>
                                            <th class="w10"></th>
                                            <th class="w30"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td class="tdIzq" colspan="2" >APELLIDO-NOMBRE</td>
                                            <td colspan="4" class="tdIzq" >
                                                <input type="text" id="txtNombreBSA_Mac" name="txtNombreBSA_Mac" class="textUpper w100" />
                                            </td>


                                        </tr>
                                        <tr>
                                            <td class="tdCent" colspan="2">DIRECCI&Oacute;N</td>
                                            <td colspan="4">
                                                <input type="text" id="txtDireccionBSA_Mac" name="txtDireccionBSA_Mac" class="textUpper w100" >
                                                <input type="hidden" id="txtDescZonaBSA_Mac" name="txtDescZonaBSA_Mac" class="textUpper w100" >
                                                <input type="hidden" id="txtDescViaBSA_Mac" name="txtDescViaBSA_Mac" class="textUpper w100" >
                                            </td>

                                        </tr>                                    
                                        <tr>
                                            <td class="tdDer" colspan="6">
                                                <button type="button" id="btnBuscarBSA_Mac" name="btnBuscarBSA_Mac">BUSCAR</button>
                                            </td>                                                     
                                        </tr>

                                    </tbody>
                                </table> 
                            </td>
                        </tr>
                        <tr><td align="center" ><hr>
                                <div  id="mensajeBSA_Mac" class=" mensaje"><span class="lbinfo"> COMPLETAR DATOS PARA LA B&Uacute;SQUEDA </span></div><hr></td></tr>
                        <tr>
                            <td>
                                <br/>
                                <div id="div_tabla_suministros_BSA_Mac">
                                    <table id="tabla_suministros_BSA_Mac"></table><div id="ptabla_suministros_BSA_Mac"></div>
                                </div>
                            </td>
                        </tr>
                    </tbody>
                </table>                               
            </div>
            <br/>

        </div>
    </div>
</div>
<div id="dialog-ConfirmaAsignaBSA_Mac"></div>
<script type="text/javascript">
   inicializar_mac_buscarSuministro_Avanzado();
    $(document).ready(function(){
        after_ready_mac_buscarSuministro_Avanzado();
    });
</script>