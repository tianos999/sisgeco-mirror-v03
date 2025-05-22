<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="tdCent">
    <table>
        <caption style="width: 100%;"><div align="left" id="lblTituloGIAMMF_Med"> <b>IDENTIFICACI&Oacute;N DEL CONSUMO</b></div><hr></caption>
        <thead class="w95">
            <tr>
                <th class="w30"></th>
                <th class="w25"></th>
                <th class="w25"></th>
                <th class="w20"></th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td class="etiqueta tdIzq">MES/A&Ntilde;O FACTURADO</td>
                <td align="left">
                    <input type="text" id="txtMesFacturadoGIAMMF_Med" name="txtMesFacturadoGIAMMF_Med" readonly class="w90" />
                    <input type="hidden" id="hddIdMesFacturadoGIAMMF_Med" name="hddIdMesFacturadoGIAMMF_Med" />
                    <input type="hidden" id="hddIdAnioFacturadoGIAMMF_Med" name="hddIdAnioFacturadoGIAMMF_Med" />
                </td>

            </tr>
            <tr>
                <td class="etiqueta tdIzq">SUMINISTRO</td>
                <td align="left">
                    <input type="text" id="txtSuministroGIAMMF_Med" name="txtSuministroGIAMMF_Med" readonly class="w90"/>
                </td>
            </tr>
            <tr>
                <td class="etiqueta tdIzq">NOMBRE USUARIO</td>
                <td align="left" colspan="3">
                    <input type="text" id="txtNombreUsuarioGIAMMF_Med" name="txtNombreUsuarioGIAMMF_Med" readonly class="w95"/>   
                </td>
            </tr>
            <tr>
                <td class="etiqueta tdIzq">DNI/CE</td>
                <td align="left">
                    <input type="hidden" id="hddIdTipoDocumentoGIAMMF_Med" name="hddIdTipoDocumentoGIAMMF_Med" />
                    <input type="text" id="txtDniCeGIAMMF_Med" name="txtDniCeGIAMMF_Med" readonly class="w90" />
                </td>
            </tr>
            <tr>
                <td class="etiqueta tdIzq">DIRECCI&Oacute;N</td>
                <td align="left" colspan="3">
                    <input type="text" id="txtDireccionGIAMMF_Med" name="txtDireccionGIAMMF_Med" readonly class="w95" />
                </td>
            </tr>

        </tbody>
    </table>
</div>
