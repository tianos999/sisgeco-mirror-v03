<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_mantenimientoClienteCat">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Lista de clientes</p>
            <br />

            <div class="tdCent h30px">
                <input type="radio" id="rdoDocMC_Cat" name="rdoClienteMC_Cat" checked/>  
                <label for="rdoDocMC_Cat">DOCUMENTO&nbsp;&nbsp;</label>
                <input type="radio" id="rdoNombreMC_Cat" name="rdoClienteMC_Cat" />                
                <label for="rdoNombreMC_Cat">NOMBRES/APELLIDOS&nbsp;&nbsp;</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                <input type="text" id="txtIdTipoDocMC_Cat" name="txtIdTipoDocMC_Cat" size="5" class="tdCent" />
                <input type="text" id="txtDescTipoDocMC_Cat" name="txtDescTipoDocMC_Cat" size="18" disabled="" />
                <input type="text" id="txtClienteMC_Cat" name="txtClienteMC_Cat" size="25" maxlength="20" class="textUpper tdCent" placeholder="N&deg; DOCUMENTO"/>
                <button type="button" id="btnBuscarMC_Cat" name="btnBuscarMC_Cat">Buscar</button>
            </div>
            <hr><div id="mensajeMC_Cat" class="mensaje "><span class="lbinfo">INGRESE LOS DATOS PARA BUSCAR CLIENTE</span></div><hr>
            <br/>
            <div id="divTablaMC_Cat" align="center" ></div>
            <br/>
            <div class="w95" align="right">
                <button type="button"  id="btnNuevoMC_Cat" name="btnNuevoMC_Cat">Nuevo cliente</button>
                <input type="hidden" name="idFlujoMC_Cat" id="idFlujoMC_Cat" value="${flowExecutionUrl}"/> 
            </div>            
        </div>
    </div>
</div>

<script type="text/javascript">
    inicializar_cat_mantenimientoCliente(${listaTipoDocumentoCliente});
    $(document).ready(function() {
        after_ready_cat_mantenimientoCliente();
    });    
</script>