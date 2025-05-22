<%-- 
    Document   : sis_busquedaSeleccionGestionCobranz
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
                    <th></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td class="tdIzq">                        
                        <input type="radio" name="miRadiotipoBSGC_Sis" value="1" id="rbtProvinciaDistritoBSGC_Sis" checked/> 
                        <label for="rbtProvinciaDistritoBSGC_Sis" id="rbtProvinciaDistritoBSGC_Sis">POR PROVINCIA - DISTRITO</label>                        
                        <input type="radio" name="miRadiotipoBSGC_Sis" value="2" id="rbtFechasBSGC_Sis"/> 
                        <label for="rbtFechasBSGC_Sis" id="lblFechasBSGC_Sis">POR FECHAS</label>
                        <input type="radio" name="miRadiotipoBSGC_Sis" value="3" id="rbtArchivoBSGC_Sis"/> 
                        <label for="rbtArchivoBSGC_Sis" id="lblArchivoBSGC_Sis">POR ARCHIVOS</label>
                    </td>
<!--                    <td class="tdIzq">                        
                        <input type="radio" name="miRadiotipoBSGC_Sis" value="1" id="rbtFechasBSGC_Sis" checked/> 
                        <label for="rbtFechasBSGC_Sis" id="lblFechasBSGC_Sis">POR FECHAS</label>                        
                    </td>-->
<!--                    <td class="tdDer">
                        <input type="checkbox" style="visibility: hidden" id="chkAnuladoBSGC_Sis"/><label for="chkAnuladoBSGC_Sis" style="visibility: hidden">ANULADOS</label>        
                    </td>-->
                </tr>
            </tbody>
        </table>
    </div>
    <hr/>
    <div id="mensajeBSGC_Sis" class="mensaje">
        <span class="lbinfo">SELECCIONE PROVINCIA Y DISTRITO</span>
    </div>
    <hr/>
    <div class="tdCent w100">
        <table width="95%" align="center" cellspacing="5" >
            <tr>
                <td>
                    <div id="div_1_BSGC_Sis">
                        Provincia
                        <input type="text" id="txtIdProvinciaBSGC_Sis" name="txtIdProvinciaBSGC_Sis" size="5" class="tdCent"/>                                        
                        <input type="text" id="txtDesProvinciaBSGC_Sis" name="txtDesProvinciaBSGC_Sis" size="15" readonly />
                        Distrito
                        <input type="text" id="txtIdDistritoBSGC_Sis" name="txtIdDistritoBSGC_Sis" size="5" class="tdCent"/>                        
                        <input type="text" id="txtDesDistritoBSGC_Sis" name="txtDesDistritoBSGC_Sis" size="15"  readonly/>
                    </div>
                </td>            
                <td>
                    <div id="div_2_BSGC_Sis">
                        DESDE : <input type="text" id="txtFechaInicioBSGC_Sis" size="23" class="tdCent" readonly />
                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        HASTA :  <input type="text" id="txtFechaFinBSGC_Sis" size="23" class="tdCent" readonly/><br>
                    </div>  
                </td>
                <td>
                    <div id="div_3_BSGC_Sis">
                        NOMBRE ARCHIVO : <input type="text" id="txtNombreArchivoBSGC_Sis" name = "txtNombreArchivoBSGC_Sis" size="23" class="tdCent textUpper" />                        
                    </div>  
                </td>
            </tr>
        </table>
        <div align="center">
            <button id="btnBuscarBSGC_Sis" name="btnBuscarBSGC_Sis">BUSCAR</button>
        </div>
    </div>   
    <br/>
    <div>
        <table id='listBSGC_Sis'></table>
        <div id='plistBSGC_Sis'></div>
    </div>   
    <input type="hidden" id="txtHIdInputSelBSGC_Sis"/>
    <input type="hidden" id="txtHIdBtnBSGC_Sis"/>
    <input type="hidden" id="txtHIdSigBSGC_Sis"/>
    <input type="hidden" id="txtHIdUltimoCheckBSGC_Sis"/> <!-- almacena el valor de la ultima opcion checkada -->
</div>

<script type="text/javascript">
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    $(document).ready(function(){
        inicializar_sis_busquedaSeleccionGestionCobranza('${fechaActual.getFecha()}');        
    }); 
</script>