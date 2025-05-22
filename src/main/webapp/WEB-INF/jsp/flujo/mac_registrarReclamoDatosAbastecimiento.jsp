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
                        <input type="text" id="txtIdFrecuenciaServicio_RRDA" name="txtIdFrecuenciaServicio_RRDA" size="4" class="clInfoDatosAbatecimientoRRDA_Mac tdCent">
                        <input type="text" id="txtDesFrecuenciaServicio_RRDA" name="txtDesFrecuenciaServicio_RRDA" size="25" readonly class="clInfoDatosAbatecimientoRRDA_Mac">
                    </td>
                </tr>
                <tr>
                    <td class="etiqueta tdIzq" >CONTINUIDAD DEL SERVICIO</td>
                    <td colspan="4" class="tdIzq">
                        <input type="text" id="txtIdContinuidadServicio_RRDA" name="txtIdContinuidadServicio_RRDA" size="4" class="clInfoDatosAbatecimientoRRDA_Mac tdCent">
                        <input type="text" id="txtDesContinuidadServicio_RRDA" name="txtDesContinuidadServicio_RRDA" size="25" readonly class="clInfoDatosAbatecimientoRRDA_Mac">
                    </td>
                </tr>
        </tbody>
    </table>
</div>
