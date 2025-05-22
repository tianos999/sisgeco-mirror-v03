<%-- 
    Document   : cat_asignarFactibilidadAPredio
    Created on : 2012, 04:12:12 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">ASIGNAR FACTIBILIDAD A PREDIO</p>        
        <hr/>        
        <div id="mensajeAFP_Cat" class="mensaje">
            <span class="lbinfo">COMPLETAR LOS DATOS PARA BUSCAR PREDIO</span>
        </div>
        <hr/>      
        <br/>
        <div class="w80" >
            <div class="tdIzq">
                <strong>
                    Datos de asignaci&oacute;n
                </strong>
                <hr/>
            </div>            
            <table class="w100" align="center" cellspacing="5">                
                           
                <tbody>
                    <tr>
                        <td colspan="6" align="left">C&Oacute;DIGO CATASTRAL</td>
                    </tr>
                    <tr>
                        <td align="center">(*)PROVINCIA</td>
                        <td align="center">(*)DISTRITO</td>
                        <td align="center">(*)SECTOR</td>
                        <td align="center">(*)MANZANA</td>
                        <td align="center">(*)LOTE</td>
                        <td align="center">(*)SUBLOTE</td>
                    </tr>
                    <tr>
                        <td align="center"><input type="text" id="txtIdProvinciaAFP_Cat" name="txtIdProvinciaAFP_Cat" size="4" maxlength="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/><input type="text" id="txtDescProvinciaAFP_Cat" class="w70" name="txtDescProvinciaAFP_Cat" disabled/></td>
                        <td align="center"><input type="text" id="txtIdDistritoAFP_Cat" name="txtIdDistritoAFP_Cat" size="4" maxlength="2"  class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/><input type="text" id="txtDescDistritoAFP_Cat" class="w70" name="txtDescDistritoAFP_Cat" disabled/></td>
                        <td align="center"><input type="text" id="txtNumSectorAFP_Cat" name="txtNumSectorAFP_Cat" size="4" maxlength="3"class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/><input type="text" id="txtDescSectorAFP_Cat" class="w70" name="txtDescSectorAFP_Cat" disabled/></td>
                        <td align="center"><input type="text" id="txtManzanaAFP_Cat" name="txtManzanaAFP_Cat" size="5" maxlength="5" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/><input type="text" id="txtDescManzanaAFP_Cat" class="w70" name="txtDescManzanaAFP_Cat" disabled/></td>
                        <td align="center"><input type="text" id="txtLoteAFP_Cat" name="txtLoteAFP_Cat" size="5" maxlength=5 class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                        <td align="center"><input type="text" id="txtSubLoteAFP_Cat" name="txtSubLoteAFP_Cat" size="5" maxlength="5" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>                      
                    </tr>
                    <tr>
                        <td colspan="6">N&Uacute;MERO FACTIBILIDAD
                            <input type="text" id="txtNumFacAFP_Cat"  maxlength="8" name="txtNumFacAFP_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                            <button id="btnBuscarAFP_Cat">Buscar</button>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
        <br/>    
        <div class="w80" id="divDatosAFP_Cat">
            <div class="tdIzq">
                <strong>
                    Datos de predio
                </strong>
                <hr/>
            </div>            
            <table class="w100" align="center" cellspacing="5">                
                <thead>
                    <tr>
                        <th width="20%"></th><th width="75%"></th>
                    </tr>
                </thead>                
                <tbody>
                    <tr>
                        <td>NUM. PREDIO</td>
                        <td ><input type="text"  id="txtNumPredio2AFP_Cat" name="txtNumPredio2AFP_Cat" disabled class="w20 txtLabel"/></td>

                    </tr>
                    <tr>
                        <td>DIRECCI&Oacute;N PREDIO</td> 
                        <td> 
                            <input type="text" id="txtDireccionPredioAFP_Cat" name="txtDireccionPredioAFP_Cat" disabled class="w90 txtLabel"/>
                        </td>
                    </tr>                    
                </tbody>
            </table>
            <br/>
            <div class="tdIzq">
                <strong>
                    Datos factibilidad
                </strong>
                <hr/>
            </div>            
            <table class="w100" align="center" cellspacing="5">                
                <thead>
                    <tr>
                        <th width="25%"></th><th width="75%"></th>
                    </tr>
                </thead>                
                <tbody>                   
                    <tr>
                        <td>NUM. FACTIBILIDAD</td>
                        <td><input type="text"  id="txtNumFac2AFP_Cat" name="txtNumFac2AFP_Cat" disabled class="w20 txtLabel"/></td>                        
                    </tr>
                    <tr>
                        <td>NOMBRE SOLICITANTE</td> 
                        <td> 
                            <input type="text" id="txtNombreSolAFP_Cat" name="txtNombreSolAFP_Cat" disabled class="w90 txtLabel"/>
                        </td>                        
                    </tr>
                    <tr>
                        <td>DIRECCI&Oacute;N SOLICITUD</td> 
                        <td> 
                            <input type="text" id="txtDireccionSolAFP_Cat" name="txtDireccionSolAFP_Cat" disabled class="w90 txtLabel"/>
                        </td>                        
                    </tr>
                    <tr>
                        <td>SERVICIO(S) FACTIBLE(S)</td> 
                        <td> 
                            <input type="text" id="txtServFacAFP_Cat" name="txtServFacAFP_Cat" disabled class="w25 txtLabel"/>
                        </td>                        
                    </tr>
                </tbody>
            </table>
        </div>        
        <br/>
        <div>
            <button id="btnAsignarAFP_Cat">ASIGNAR</button>
        </div>
    </div>
    <div id="dialog-AsignarAFP_Cat"></div>
    <input type="hidden" id="txtHNumPredioAFP_Cat" name="txtHNumPredioAFP_Cat">
    <input type="hidden" id="txtHNumFactibilidadAFP_Cat" name="txtHNumFactibilidadAFP_Cat">
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicia_asignarFactibilidadAPredioCat(${listaProvincias},${usuarioProvincia},'${usuarioDistrito}');
    }); 
</script>