<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %> 
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %> 
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="div_Det_Tabla_AdDiamEjec">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloCabeceraMT_Cmed"> Ejecutores de la conexi&oacute;n seg&uacute;n la conexi&oacute;n </p>
            <table width="100%" align="center">
                <tr><td><p></p></td></tr>
                <tr><td align="center"><div id="mensajeADE" class="lbinfo2"></div></td></tr>
                <tr>
                    <td align="center">
                        <table width="100%" id="listAdDiamEjec" ></table>
                        <div style="width:100%;" id="plistAdDiamEjec" align="center"></div>
                    </td>
                </tr>
            </table><br/>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_administrarDiametroEjecucion();
</script>
