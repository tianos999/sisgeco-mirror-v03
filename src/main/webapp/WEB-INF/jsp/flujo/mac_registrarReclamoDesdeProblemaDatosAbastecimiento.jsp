<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="tdCent">
    <table>
        <thead class="w95">
            <tr>
                <th class="w40"></th>
                <th class="w30"></th>
                <th class="w15"></th>
                <th class="w15"></th>
                <th class="w15"></th>
            </tr>
        </thead>
        <tbody>
                <tr>
                    <td class="etiqueta tdIzq" >FRECUENCIA DEL SERVICIO</td>
                    <td colspan="4" class="tdIzq">
                        <input type="text" id="txtIdFrecuenciaServicio_RRDPDA" name="txtIdFrecuenciaServicio_RRDPDA" size="4" class="clInfoDatosAbatecimientoRRDPDA_Mac tdCent">
                        <input type="text" id="txtDesFrecuenciaServicio_RRDPDA" name="txtDesFrecuenciaServicio_RRDPDA" size="25" readonly class="clInfoDatosAbatecimientoRRDPDA_Mac">
                    </td>
                </tr>
                <tr>
                    <td class="etiqueta tdIzq" >CONTINUIDAD DEL SERVICIO</td>
                    <td colspan="4" class="tdIzq">
                        <input type="text" id="txtIdContinuidadServicio_RRDPDA" name="txtIdContinuidadServicio_RRDPDA" size="4" class="clInfoDatosAbatecimientoRRDPDA_Mac tdCent">
                        <input type="text" id="txtDesContinuidadServicio_RRDPDA" name="txtDesContinuidadServicio_RRDPDA" size="25" readonly class="clInfoDatosAbatecimientoRRDPDA_Mac">
                    </td>
                </tr>
        </tbody>
    </table>
</div>
