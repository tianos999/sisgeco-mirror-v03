<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:import url="sis_ingresoSolicitudServicioUnicoCompRecupero.jsp"></c:import>
<div class="tdCent w100">
    <table class="w100">
        <thead>
            <tr>
                <th class="w100"></th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">
                    <label for="">GENERAR COLATERAL</label>
                    <input type="radio" id="rdoGenCola${sufijo}" name="rdoTipoFact${sufijo}" class="tdCent textUpper"/>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    <label for="">CARGAR EN NUEVA FACTURACI&Oacute;N</label>
                    <input type="radio" id="rdoCargNvaFact${sufijo}" name="rdoTipoFact${sufijo}" class="tdCent textUpper"/>
                </td>
            </tr>  
        </tbody>
    </table>
    <script type="text/javascript">
        $(document).ready(function() {
            
        });
    </script>
</div>              