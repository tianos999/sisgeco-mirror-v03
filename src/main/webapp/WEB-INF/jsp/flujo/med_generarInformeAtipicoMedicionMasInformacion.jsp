<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="tdCent">
    <table>
        <thead class="w95">
            <tr>
                <th class="w25"></th>
                <th class="w12"></th>
                <th class="w12"></th>
                <th class="w12"></th>
                <th class="w12"></th>
                <th class="w12"></th>
                <th class="w12"></th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td><strong>CATEGOR&Iacute;A:</strong></td>
                <td>DOM&Eacute;ST. 1</td>
                <td>DOM&Eacute;ST. 2</td>
                <td>COMERCIAL</td>
                <td>INDUSTRIAL</td>
                <td>ESTATAL</td>
                <td>SOCIAL</td>
            </tr>    
            <tr>
                <td><strong>UNIDADES DE USO:</strong></td>
                <td><input type="text" id="txtUnidadesDomestica1GIAMMI_Med" readonly class="w80 tdCent" /></td>
                <td><input type="text" id="txtUnidadesDomestica2GIAMMI_Med" readonly class="w80 tdCent" /></td>
                <td><input type="text" id="txtUnidadesComercialesGIAMMI_Med" readonly class="w80 tdCent" /></td>
                <td><input type="text" id="txtUnidadesIndustrialGIAMMI_Med" readonly class="w80 tdCent" /></td>
                <td><input type="text" id="txtUnidadesEstatalGIAMMI_Med" readonly class="w80 tdCent" /></td>
                <td><input type="text" id="txtUnidadesSocialGIAMMI_Med" readonly class="w80 tdCent" /></td>
            </tr>    
        </tbody>
    </table>
    <br />
    <br />
    <table>
        <thead class="w95">
            <tr>
                <th class="w60"></th>
                <th class="w40"></th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td><strong>MODALIDAD DE FACTURACI&Oacute;N:</strong></td>
                <td><input type="text" id="txtModalidadFacturacionGIAMMI_Med" readonly class="w80 tdCent" /></td>
                <td><input type="hidden" id="hddIdModalidadFacturacionGIAMMI_Med" /></td>
            </tr>    
            <tr>
                <td><strong>VOLUMEN FACTURADO:</strong></td>
                <td><input type="text" id="txtVolumenFacturadoGIAMMI_Med" readonly class="w80 tdCent" /></td>
            </tr>    
        </tbody>
    </table>
    <br />
    <br />
    <table>
        <thead class="w95">
            <tr>
                <th class="w15"></th>
                <th class="w25"></th>
                <th class="w15"></th>
                <th class="w15"></th>
                <th class="w15"></th>
                <th class="w15"></th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td></td>
                <td><strong>FECHA</strong></td>
                <td><strong>LECTURA</strong></td>
                <td><strong>DIF. DE LECTURAS (m3)</strong></td>
                <td><strong>PROMEDIO GUARDADO (m3)</strong></td>
                <td><strong>CONSUMO ASIGNADO (m3)</strong></td>
            </tr>    
            <tr>
                <td><strong>LECTURA ANTERIOR:</strong></td>
                <td><input type="text" id="txtFechaLecturaAnteriorGIAMMI_Med" readonly class="tdCent w80"/></td>
                <td><input type="text" id="txtLecturaAnteriorGIAMMI_Med" readonly class="w80 tdCent"/></td>
                <td rowspan="2"><input id="txtDiferenciaLecturasGIAMMI_Med" type="text" readonly class="w80 tdCent"/></td>
                <td rowspan="2"><input id="txtPromedioValidoGIAMMI_Med" type="text" readonly class="w80 tdCent"/></td>
                <td rowspan="2"><input id="txtConsumoAsignadoGIAMMI_Med" type="text" readonly class="w80 tdCent"/></td>
            </tr>    

            <tr>
                <td><strong>LECTURA ACTUAL:</strong></td>
                <td><input type="text" id="txtFechaLecturaActualGIAMMI_Med" readonly class="w80 tdCent"/></td>
                <td><input type="text" id="txtLecturaActualGIAMMI_Med" readonly class="w80 tdCent"/></td>
            </tr>    

        </tbody>
    </table>
    <br />
    <br />
    <table class="center">
        <thead class="w95">
            <tr>
                <th class="w100"></th>
            </tr>
        </thead>
        <tbody>
            <tr align="left">
                <td><strong>MESES TOMADOS EN CUENTA PARA EL PROMEDIO:</strong></td>
            </tr>    
            <tr>
                <td><textarea id="txtMesesDePromedioGIAMMI_Med" cols="100" rows="1" readonly ></textarea></td>
            </tr>    
        </tbody>
    </table>


</div>
