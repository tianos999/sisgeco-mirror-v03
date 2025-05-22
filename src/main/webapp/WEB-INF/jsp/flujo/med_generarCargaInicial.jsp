<%-- 
    Document   : med_generarCargaInicial
    Created on : 13/06/2011, 10:37:37 AM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="generarCargaInicialPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR CARGA DE TRABAJO</p>
            <table border="0" width="35%" cellspacing="5"  align="center">
                <caption > <div align="left">
                        <br><B> PARA:</B> </div><hr></caption>                      
                <thead>
                    <tr>
                        <th width="7%"></th>
                        <th width="20%"></th>
                        <th width="15%"></th>
                        <th width="50%"></th>                        
                        <th width="7%"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr> <td colspan="5"> <label id="msjErrorGenCarg_Med" class="lbFracaso"></label></td> </tr>    

                    <tr> <td colspan="5"> &nbsp;</td> </tr>    
                    <tr ><td></td>
                        <td>
                            <label for="txtIdProvinciaGenCarg_Med">PROVINCIA</label>   
                        </td>                        
                        <td >                            
                            <input type="text" id="txtIdProvinciaGenCarg_Med" name="txtIdProvinciaGenCarg_Med" style="width: 100%" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                        </td>    
                        <td>    
                            <input type="text" id="txtDescProvinciaGenCarg_Med" name="txtDescProvinciaGenCarg_Med" style="width: 100%" maxlength="8" readonly="" class="textUpper " />
                        </td> 
                        <td></td>
                    </tr> 
                    <tr >
                        <td></td>
                        <td>
                            <label for="txtIdDistritoGenCarg_Med">DISTRITO</label>
                        </td>
                        <td >                            
                            <input type="text" id="txtIdDistritoGenCarg_Med" name="txtIdDistritoGenCarg_Med" style="width: 100%" maxlength="4"  class="textUpper tdCent" tabindex="2"/>
                        </td>    
                        <td>        
                            <input type="text" id="txtDescDistritoGenCarg_Med" name="txtDescDistritoGenCarg_Med"style="width: 100%" maxlength="10" readonly=""  class="textUpper"/>
                        </td>
                        <td></td>
                    </tr>    
                    <tr> <td colspan="5"> &nbsp;</td> </tr>    
                    <tr>
                        <td colspan="5" align="center"> <input type="button" id="btnSiguienteGenCarg_Med" name="btnSiguienteGenCarg_Med" value="SIGUIENTE" tabindex="3"/></td>
                <input type="hidden" name="id_flujo_generarCargaInicial" id="id_flujo_generarCargaInicial" value="${flowExecutionUrl}" />
                </tr>          
                </tbody>
            </table>
        </div>
    </div>
</div>
<script>    
    inicializar_med_generarCargaInicial(${listaProvinciasGenCarg},${usuarioProvincia},
    ${usuarioDistrito},'${usuarioZonal}');
</script>