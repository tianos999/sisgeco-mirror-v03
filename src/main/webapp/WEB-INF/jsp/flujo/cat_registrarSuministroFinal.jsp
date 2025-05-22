<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REPORTE DEL REGISTRO DE SUMINISTRO</p>
            <div class="w50 tdIzq" >
                <strong style="font-size: 12px;">DATOS DEL SUMINISTRO REGISTRADO</strong><hr>
                <form id="frmimpFicCatRS" >
                    <p></p>
                    <div>
                        <label id="msjRegistrarSumiFinal" style="font-size: 12px;"></label>
                        <br/>
                        <label style="font-size: 12px;">
                            SUMINISTRO : ${numInscripcion}                                    
                        </label>
                        <br/>
                        <label style="font-size: 12px;">                            
                            SOLICITUD DE SERVICIO &nbsp;&nbsp;: ${solicitudServcio}
                        </label>
                    </div>                    
                    <input type="hidden" id="txt_Imprime_Fic_CatRS" name="txt_Imprime_Fic_CatRS" value="${numInscripcion}" />
                </form>
            </div>            
            <br/>
            <br/>
            <div class="tdCent">
                <button  type="button" id="btnNuevo_guardoSuministro" name="btnNuevo_guardoSuministro">REGISTRAR NUEVO SUMINISTRO</button>&nbsp;&nbsp;&nbsp;
                <button  type="button" id="btnImprimir_guardoSuministro" name="btnImprimir_guardoSuministro" >IMPRIMIR FICHA CATASTRAL</button>
            </div>   
            <input type="hidden" id="idFlujoRSF_Cat" value="${flowExecutionUrl}">
            <br/>
            <br/>      
        </div>
    </div>
</div>  
<script type="text/javascript">
    inicializar_cat_registrarSuministroFinal();    
    $(document).ready(function() { });       
</script>