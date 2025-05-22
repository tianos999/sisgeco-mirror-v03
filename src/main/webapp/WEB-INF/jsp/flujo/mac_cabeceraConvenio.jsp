<%-- 
    Document   : mac_cabeceraConvenio
    Created on : 08/06/2013, 05:22:40 PM
    Author     : pjatoche
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<table class="w95">
    <thead>
        <tr>
            <th class="w15"></th>
            <th class="w15"></th>
            <th class="w15"></th>
            <th class="w15"></th>
            <th class="w15"></th>
            <th class="w25"></th> 
        </tr>
    </thead>
    <tbody> 
        <tr>
            <td class="tdIzq">N&uacute;mero de convenio</td>
            <td >
                <label class="txtLabel" id="lblNumConvenio${param.sufijo}"></label>
            </td>
            <td class="tdIzq">Estado del convenio</td>
            <td>
                <label class="txtLabel" id="lblEstadoConvenio${param.sufijo}"></label>
            </td>
            <td class="tdIzq">Tipo de convenio</td>
            <td>
                <label class="txtLabel" id="lblTipoConvenio${param.sufijo}"></label>
            </td>
        </tr> 
        <tr>
            <td class="tdIzq">Fecha de convenio</td>
            <td>
                <label class="txtLabel" id="lblFechaConvenio${param.sufijo}"></label>
            </td>
            <td class="tdIzq">N&uacute;mero de cuotas</td>
            <td>
                <label class="txtLabel" id="lblNumCuotas${param.sufijo}"></label>
            </td>            
            <td class="tdIzq">Tipo suministro</td>
            <td >
                <label class="txtLabel" id="lblTipoSuministro${param.sufijo}"></label>
            </td> 
        </tr>
        <tr>
            <td class="tdIzq">Suministro</td>
            <td>
                <label class="txtLabel" id="lblNumInscripcion${param.sufijo}"></label>
            </td>
            <td class="tdIzq">C&oacute;digo catastral</td>
            <td >
                <label class="txtLabel" id="lblCodCatastral${param.sufijo}"></label>
            </td>
            <td class="tdIzq">Tipo servicio</td>
            <td >
                <label class="txtLabel" id="lblTipoServicio${param.sufijo}"></label>
                <!--                                &nbsp;&nbsp;-&nbsp;&nbsp;-->
                <!--                                <label class="txtLabel" id="lblEstadoSuministro${param.sufijo}"></label>-->
            </td> 
        </tr>                        
        <tr>
            <td class="tdIzq">Nombre del cliente</td>
            <td colspan="3">
                <label class="txtLabel" id="lblNombre${param.sufijo}"></label>                                
            </td>
            <td class="tdIzq">Categor&iacute;a</td>
            <td rowspan="2" class="tdTop">
                <label class="txtLabel" id="lblCategoria${param.sufijo}"></label>                                
            </td>
        </tr>
        <tr>
            <td class="tdIzq">Direcci&oacute;n del predio</td>
            <td colspan="3">
                <label class="txtLabel" id="lblDireccion${param.sufijo}"></label>                                
            </td>
            <td></td>
        </tr>
    <tr>
        <td colspan="2"><input type="hidden" id="txtTipoConvenio${param.sufijo}" name="txtTipoConvenio${param.sufijo}"/></td>
    </tr>
    </tbody>
</table>
<script type="text/javascript">
    function llenarCabeceraConvenio(data, sufijo){
        $("#txtTipoConvenio"+sufijo).val(data.tipoConvenio.id);
        $("#lblNumConvenio"+sufijo).html(data.numConvenio);
        if(data.estadoConvenio.id ==="3"){
            $("#lblEstadoConvenio"+sufijo).html("<span class='lbFracaso'>"+data.estadoConvenio.descripcion+"</span>");
        }else{
            $("#lblEstadoConvenio"+sufijo).html("<span class='lbinfo'>"+data.estadoConvenio.descripcion+"</span>");
        }
        
        $("#lblNumCuotas"+sufijo).html(data.numeroCuotas);
        $("#lblTipoConvenio"+sufijo).html(data.tipoConvenio.descripcion);
        $("#lblFechaConvenio"+sufijo).html(data.fechaFinanciamiento);
        $("#lblFFinanciamiento"+sufijo).html(data.descFuenteFinanciamiento);
        $("#lblTipoSuministro"+sufijo).html(data.tipoSuministro);
        $("#lblNumInscripcion"+sufijo).html(data.numInscripcion);
        $("#lblCodCatastral"+sufijo).html(data.cod_catastral);
        $("#lblTipoServicio"+sufijo).html(data.tipoServicio);
        $("#lblNombre"+sufijo).html(data.numeroDocumento+" - "+data.nombreCliente);
        $("#lblDireccion"+sufijo).html(data.direccionPredio);
        $("#lblCategoria"+sufijo).html(getDescripcionCategoriasFromListTO(data.listCategorias));
    }
</script>