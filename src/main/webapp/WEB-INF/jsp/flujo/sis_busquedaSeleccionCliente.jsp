<%-- 
    Document   : sis_busquedaSeleccionDocumento
    Created on : 03/08/2013, 04:38:43 AM
    Author     : pjatoche
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="ui-corner-all">
    <div class="w100">      
        <table class="w100">
            <thead>
                <tr>
                    <th></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td class="tdIzq">                        
                        <input type="radio" name="miRadiotipoBSD_Cat" value="1" id="rbtNombreBSD_Cat" checked/> 
                        <label for="rbtNombreBSD_Cat" id="lblNombreBSD_Cat">POR NOMBRE</label>
                        <input type="radio" name="miRadiotipoBSD_Cat" value="2" id="rbtDireccionBSD_Cat"/> 
                        <label for="rbtDireccionBSD_Cat"  id="lblDireccionBSD_Cat">POR DIRECCI&Oacute;N</label>             
                    </td>
                    <!--td class="tdDer">
                        <input type="checkbox" id="chkAnuladoBSD_Sis"/><label for="chkAnuladoBSD_Sis">ANULADOS</label>        
                    </td-->
                </tr>
            </tbody>
        </table>
    </div>
    <hr/>
    <div id="mensajeBSD_Cat" class="mensaje">
        <span class="lbinfo">INGRESE NOMBRE</span>
    </div>
    <hr/>
    <div class="tdCent w100" align="center">
        <center>
            <table width="95%" align="center" cellspacing="5" >
                <tr>
                    <td>
                        <div id="div_1_BSD_Cat" class="tdCent">
                            NOMBRE DE CLIENTE &nbsp;
                            <input type="text" id="txt_NombreClienteBSD_Cat" size="50" title="Ingrese Nombre del Cliente" class="textUpper tdCent"/>
                        </div>
                    </td>
                    <td>
                        <div id="div_2_BSD_Cat" class="tdCent">
                            DIRECCI&Oacute;N &nbsp;
                            <input type="text" id="txt_DireccionBSD_Cat" size="40" title="Ingrese Direcci&oacute;n" class="textUpper tdCent" />
                        </div>       
                    </td>
                </tr>
            </table>
            <div align="center">
                <button type="button" id="btnBuscarBSD_Cat">BUSCAR</button>
            </div>
        </center>
    </div>
    <br/>
    <div>
        <table id='listClientes_Sis'></table>
        <div id='plistClientes_Sis'></div>
    </div>   

    <input type="hidden" id="txtHIdInputSelBSCl_Sis"/>
    <input type="hidden" id="txtHIdInputTipDocSelBSCl_Sis"/>
    <input type="hidden" id="txtHIdInputDescTipDocSelBSCl_Sis"/>
    <input type="hidden" id="txtHIdBtnBSCl_Sis"/>
    <input type="hidden" id="txtHIdSigBSCl_Sis"/>
    <input type="hidden" id="txtHIdUltimoCheckBSCl_Sis"/> <!-- almacena el valor de la ultima opcion checkada -->
</div>

<script type="text/javascript">    
    $(document).ready(function(){
           iniciar_cat_busquedaSeleccionCliente();
    }); 
</script>