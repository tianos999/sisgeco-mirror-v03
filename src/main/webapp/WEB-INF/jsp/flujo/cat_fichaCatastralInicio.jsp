<%-- 
    Document   : cat_fichaCastatralInicio
    Created on : 14/11/2017, 12:47:21 PM
    Author     : root
--%>

<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divFichaCatastralInicioFCI_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">FICHA CATASTRAL POR SUMINISTRO</p>
            <div class="tdCent h30px">
                <label for="txtNumInscripcionBusqFCI_Cat">SUMINISTRO</label>
                <input id="txtNumInscripcionBusqFCI_Cat" name="txtNumInscripcionBusqFCI_Cat" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btnBuscarFCI_Cat" name="btnBuscarFCI_Cat" title="BUSQUE SUMINISTRO ">BUSCAR</button>
            </div>
            <hr><div id="mensajeFCI_Cat" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr><br/>
            <table class="w90 tdCent" >
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th><th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody> 
                    <tr>
                        <td class="tdIzq">Suministro</td>
                        <td><input type="text" class="txtLabel rstAdminFCI_Cat" id="txtNumInscripcionFCI_Cat" name="txtNumInscripcionFCI_Cat" disabled/></td>
                        <td class="tdIzq">Cod. catastral</td>
                        <td><input type="text" class="txtLabel rstAdminFCI_Cat" id="txtCodCatFCI_Cat" name="txtCodCatFCI_Cat" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">Cliente</td>
                        <td colspan="3"><input type="text" class="txtLabel rstAdminFCI_Cat" id="txtNombreFCI_Cat" name="txtNombreFCI_Cat" disabled/></td>
                    </tr>
                    <tr>                       
                        <td class="tdIzq">Direcci&oacute;n del predio</td>
                        <td colspan="3"><input type="text" class="txtLabel rstAdminFCI_Cat" id="txtDirFCI_Cat" name="txtDirFCI_Cat" disabled /></td>
                    </tr>
                </tbody>
            </table><br/>
            <div>
                <table id="tblFichasCatastralesFCI_Cat"></table>
                <div id="pTblFichasCatastralesFCI_Cat"></div>
            </div>
            <security:authorize access="hasAuthority('PERFIL_CAT_ANU_FIC_CAT')">
                <input type="hidden" id="hddAnularFicha_FCI_Cat" value="true" />
                <input type="hidden" id="hddIdCorrAnularFicha_FCI_Cat" />
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT_REG_FIC_CAT')">
                <br>
                <div align="left" class="w45 inLineBlock">
                    <button type="button" id="btnNuevoSinSuministroFCI_Cat" name="btnNuevoSinSuministroFCI_Cat" title="REGISTRAR NUEVA FICHA CATASTRAL SIN SUMINISTRO">AGREGAR FICHA SIN SUMINISTRO</button>
                </div>
                <div align="right" class="w45 inLineBlock">
                    <button type="button" id="btnNuevoFCI_Cat" name="btnNuevoFCI_Cat" title="REGISTRAR NUEVA FICHA CATASTRAL">AGREGAR FICHA A SUMINISTRO</button>
                </div>
            </security:authorize>
        </div>
        <div>
            <input type="hidden"  id="txtHIdFlujoFCI_Cat" name="txtHIdFlujoFCI_Cat" value="${flowExecutionUrl}"  />
            <input type="hidden"  id="txtHIdPronvinciaFCI_Cat" name="txtHIdPronvinciaFCI_Cat" />
            <input type="hidden"  id="txtHIdDistritoFCI_Cat" name="txtHIdDistritoFCI_Cat"/>
            <input type="hidden"  id="txtHNumInscripcionFCI_Cat" name="txtHNumInscripcionFCI_Cat" value="${numInscripcion}"  />
        </div>
    </div>
</div>
<div id="dialog-ConfirmaAnularFichaFCI_Cat" ></div>
<script type="text/javascript">    
    $(document).ready(function(){
        inicializarFichaCatastralInicio();
    });    
</script>