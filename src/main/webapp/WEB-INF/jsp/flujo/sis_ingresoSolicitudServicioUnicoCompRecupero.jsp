<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div class="tdCent w100">
    <table class="w100">
        <thead>
            <tr>
                <th class="w25"></th>  
                <th class="w75"></th>  
            </tr>
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">
                    (*)MOTIVO DE RECUPERO
                </td>
                <td class="tdIzq">
                    <input id="txtIdMotivoRecupero${sufijo}"  maxlength="6" size="6" class="tdCent textUpper"/>
                    <input id="txtDescMotivoRecupero${sufijo}" maxlength="6" size="25" readonly="" disabled=""/>                      
                </td>
            </tr> 
            <tr>
                <td class="tdIzq">
                    (*)CATEGOR&Iacute;A
                </td>
                <td class="tdIzq">
                    <input id="txtIdCategoriaRecu${sufijo}"  maxlength="6" size="6" class="tdCent textUpper"/>
                    <input id="txtDescCategoria${sufijo}" maxlength="6" size="25" readonly="" disabled=""/>                            
                </td>
            </tr>
            <tr>
                <td class="tdIzq">
                    (*)VOLUMEN
                </td>
                <td class="tdIzq">
                    <input id="txtVolCatRecu${sufijo}" maxlength="10" size="10" class="tdDer"/>                         
                </td>
            </tr>           
            <tr>
                <td class="tdIzq">
                    (*)IMPORTE
                </td>
                <td class="tdIzq">
                    <input id="txtImporteCatRecu${sufijo}" maxlength="10" size="10" class="tdDer"/>                         
                </td>
            </tr>           
            <tr>
                <td class="tdIzq">
                    (*)CANTIDAD MESES
                </td>
                <td class="tdIzq">
                    <input id="txtCantMesesCatRecu${sufijo}" maxlength="10" size="10" class="tdDer"/>                         
                </td>
            </tr>           
        </tbody>
    </table>
    <script type="text/javascript">
        $(document).ready(function() {
            cargaDataAutoComp(${listaCategorias}, "#txtIdCategoriaRecu${sufijo}", "#txtDescCategoria${sufijo}", "#txtVolCatRecu${sufijo}",
                    null, 1, null, null);
            cargaDataAutoComp(${listaMotivoRecupero}, "#txtIdMotivoRecupero${sufijo}", "#txtDescMotivoRecupero${sufijo}", "#txtIdCategoriaRecu${sufijo}",
                    null, 1, '7003', null);
            saltoSiguiente("#txtVolCatRecu${sufijo}", "#txtImporteCatRecu${sufijo}", 'num', 2);
            saltoSiguiente("#txtImporteCatRecu${sufijo}", "#txtCantMesesCatRecu${sufijo}", 'num', 2);
            saltoSiguiente("#txtCantMesesCatRecu${sufijo}", "#btnAceptar${sufijo}", 'num', 2);
        });
    </script>
</div>              