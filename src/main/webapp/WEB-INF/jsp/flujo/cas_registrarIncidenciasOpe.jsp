<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPadreRegistrarOcurrencia_CAS">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISRO DE INCIDENCIAS OPERACIONALES</p>
            <hr><div class="mensaje"id="mensajeRIO_CAS"><span  class="lbinfo">INGRESE DATOS</span></div><hr>            
            <div align="center" class="w90"> 
                <table border="0" width="100%" cellspacing="5"  align="center">                 
                    <thead>
                        <tr>
                            <th width="7%"></th><th width="5%"></th><th width="5%"></th><th width="25%"></th><th width="5%"></th><th width="7%"></th><th width="5%"></th><th width="25%"></th><th width="7%"></th>
                        </tr>
                    </thead>
                    <tbody>                       
                        <tr >
                            <td></td>
                            <td><label for="txtIdProvinciaRIO_CAS">PROVINCIA</label></td>                        
                            <td><input type="text" id="txtIdProvinciaRIO_CAS" name="txtIdProvinciaRIO_CAS" maxlength="4"  class="textUpper w100 tdCent" tabindex="1"/></td>    
                            <td><input type="text" id="txtDescProvinciaRIO_CAS" name="txtDescProvinciaRIO_CAS"  maxlength="8" readonly class="textUpper w100 " /></td> 
                            <td></td>
                            <td><label for="txtIdDistritoRIO_CAS">DISTRITO</label></td>
                            <td><input type="text" id="txtIdDistritoRIO_CAS" name="txtIdDistritoRIO_CAS"  maxlength="4"  class="textUpper w100 tdCent" tabindex="2" /></td>    
                            <td><input type="text" id="txtDescDistritoRIO_CAS" name="txtDescDistritoRIO_CAS" maxlength="10" readonly=""  class="textUpper w100" /></td>
                            <td></td>
                        </tr>   
                        <tr >
                            <td></td>
                            <td><label for="txtIdSectorRIO_CAS">SECTOR OPERACIONAL</label></td>
                            <td><input type="text" id="txtIdSectorRIO_CAS" name="txtIdSectorRIO_CAS"  maxlength="4"  class="textUpper w100 tdCent" tabindex="2" /></td>    
                            <td><input type="text" id="txtDescSectorRIO_CAS" name="txtDescSectorRIO_CAS" maxlength="10" readonly=""  class="textUpper w100" /></td>
                            <td></td>

                            <td class="tdIzq">MANZANA</td>
                            <td class="tdIzq" colspan="2">
                                <input type="text" list ="datalistManzanasRIO_CAS" id="txtMznRIO_CAS" name="txtMznRIO_CAS"   class="w100 textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                            </td>
                            <td></td>
                        </tr> 
                        <tr colspan="5">
                            <td></td>
                            <td><label for="txtIdInfraestructuraRIO_CAS">INFRAESTRUCTURA</label></td>
                            <td><input type="text" id="txtIdInfraestructuraRIO_CAS" name="txtIdInfraestructuraRIO_CAS"  maxlength="4"  class="textUpper w100 tdCent" tabindex="2"  /></td>    
                            <td colspan="5"><input type="text" id="txtDescInfraestructuraRIO_CAS" name="txtDescInfraestructuraRIO_CAS" maxlength="10" readonly=""  class="textUpper w100" /></td>                           
                        </tr>
                        <tr>
                            <td></td>
                            <td class="tdIzq">ZONA</td>
                            <td><input type="text" id="txtNumZonaRIO_CAS" name="txtNumZonaRIO_CAS" class="w100 textUpper clPDDepRIO_CAS tdCent clDirRIO_CAS" />
                            </td>
                            <td colspan="5">
                                <input type="text" id="txtTipoZonaRIO_CAS" name="txtTipoZonaRIO_CAS" class="w10  textUpper clPDDepRIO_CAS" readonly />
                                <input type="text" id="txtDescZonaRIO_CAS" name="txtDescZonaRIO_CAS" class="w85 textUpper clPDDepRIO_CAS" readonly />
                                <input type="hidden" id="txtIdZonaRIO_CAS" name="txtIdZonaRIO_CAS" class="textUpper clPDDepRIO_CAS" />
                            </td>
                            <td></td>
                        </tr>

                        <tr>
                            <td></td>
                            <td>FECHA INCIDENCIA</td>
                            <td colspan="2"><input type="text" id="txtFechaIncidenciaRIO_CAS" class="w100 tdCent" name="txtFechaIncidenciaRIO_CAS" readonly="" ></td>
                        </tr>
                        <tr>

                            <td></td>
                            <td>HORA INICIO</td>
                            <td colspan="2"><input type="text" id="txtHoraInicioRIO_CAS" name="txtHoraInicioRIO_CAS" class="w100 tdCent"></td>
                            <td></td>
                            <td>HORA FIN</td>                    
                            <td colspan="2"><input type="text" id="txtHoraFinRIO_CAS" name="txtHoraFinRIO_CAS" class="w100 tdCent"></td>

                        </tr> 
                        <tr>
                            <td></td>
                            <td>OBSERVACIÓN</td>
                            <td colspan="7">
                                <textarea class="textUpper w91" id="txtObservacionRIO_CAS" name="txtObservacionRIO_CAS" cols="80" maxlength="1024"></textarea>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>

            <br/><br/>            
            <div>
                <button type="button" id="btnGuardarInsidenciaRIO_CAS" name="btnGuardarInsidenciaRIO_CAS" >REGISTRAR INCIDENCIA</button>
                <button type="button" id="btnImprimirRIO_CAS" name="btnImprimirRIO_CAS">IMPRIMIR</button>
                <button type="button" id="btnNuevoRIO_CAS" name="btnNuevoRIO_CAS">NUEVO</button>
                 <input type="hidden" name="txtHidIdIncidenciaOperacionalRIO_CAS" id="txtHidIdIncidenciaOperacionalRIO_CAS"/>
            </div>

        </div>
    </div>
</div>
<datalist id="datalistManzanasRIO_CAS" >

</datalist>
<div id="dialog-ConfirmaCancelarRegOcu" title="MENSAJE DE CONFIRMACI&Oacute;N">
</div>
<div id="dialog-ConfirmaGuardarRIO_CAS" title="MENSAJE DE CONFIRMACI&Oacute;N">
</div>

<script type="text/javascript">
    function getListaManzanasMunicipalesRIO_CAS() {
        return ${listaManzanaMunicipal};
    }
    inicializar_cas_registrarIncidenciaOperacional(${listaProvincias},${usuarioProvincia},${usuarioDistrito});
</script>