<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="toPredio" value="${datosFicha.toPredio}" />
<table width="100%" align="center" cellspacing="5">
    <caption style="width: 100%;"> <div align="left" id="lblTituloIdentRFCI_Cat"> <b>IDENTIFICACI&Oacute;N</b></div><hr></caption>
    <thead>
        <tr>
            <th width="1%"></th><th width="22%"></th><th width="20%"></th><th width="10%"></th><th width="15%"></th><th width="10%"></th><th width="10%"></th><th width="10%"></th>
        </tr>
    </thead>
    <tr>
        <td></td>
        <td>N&deg; Ficha</td>
        <td colspan="6" align="left">
            <input type="text" id="txtNumeroFichaRFCI_Cat" name="txtNumeroFichaRFCI_Cat" class="tdCent bold" onkeydown="return permiteOnkeyDown(event, 'num')" />
        </td>
        <td></td>
    </tr>
    <tr id="tdAntiguoCodigoCat_RFCI_Cat">
        <td></td>
        <td>ANTIGUO C&Oacute;D. CATASTRAL</td>
        <td colspan="6" align="left">
            PROV<input type="text" id="txtProvinciaPredioRFCI_Cat" name="txtProvinciaPredioRFCI_Cat" size="3" disabled class="tdCent bold codCadIdenRFI_Cat" value="<c:out value="${toPredio.idProvincia}"></c:out>"/><input id="txtDescProvRFI_Cat" name="txtDescProvRFI_Cat" type="hidden" />
            DISTR<input type="text" id="txtDistritoPredioRFCI_Cat" name="txtDistritoPredioRFCI_Cat" size="3"  disabled class="tdCent codCadIdenRFI_Cat" value="<c:out value="${toPredio.idDistrito}"></c:out>"/><input id="txtDescDistRFI_Cat" name="txtDescDistRFI_Cat" type="hidden" />
            SECTOR<input type="text" id="txtSectorPredioRFCI_Cat" name="txtSectorPredioRFCI_Cat" size="3" maxlength="3" disabled class="tdCent codCadIdenRFI_Cat" value="<c:out value="${toPredio.idSector}"></c:out>"/><input id="txtDescSectRFI_Cat" name="txtDescSectRFI_Cat" type="hidden" />
            MZN<input type="text" id="txtManzanaPredioRFCI_Cat" name="txtManzanaPredioRFCI_Cat" size="4" maxlength="5" disabled class="tdCent codCadIdenRFI_Cat" value="<c:out value="${toPredio.idManzana}"></c:out>"/><input id="txtDescMzaRFI_Cat" name="txtDescMzaRFI_Cat" type="hidden" />
            LOTE<input type="text" id="txtLotePredioRFCI_Cat" name="txtLotePredioRFCI_Cat" size="4" maxlength=5 class="tdCent codCadIdenRFI_Cat" disabled value="<c:out value="${toPredio.lote}"></c:out>"/>
            SUBLOTE<input type="text" id="txtSubLotePredioRFCI_Cat" name="txtSubLotePredioRFCI_Cat" size="4" maxlength="5" disabled class="tdCent codCadIdenRFI_Cat" value="<c:out value="${toPredio.sublote}"></c:out>"/>
        </td>
        <td ></td>
    </tr>
    <tr>
        <td></td>
        <td>NUEVO C&Oacute;D. CATASTRAL</td>
        <td colspan="6" align="left">
            PROV<input type="text" id="txtNuevoProvinciaPredioRFCI_Cat" name="txtNuevoProvinciaPredioRFCI_Cat" size="3" class="tdCent bold codCadIdenRFI_Cat" value="<c:out value="${toPredio.idProvincia}"></c:out>"/><input id="txtNuevoDescProvRFI_Cat" name="txtNuevoDescProvRFI_Cat" type="hidden" />
            DISTR<input type="text" id="txtNuevoDistritoPredioRFCI_Cat" name="txtNuevoDistritoPredioRFCI_Cat" size="3" class="tdCent codCadIdenRFI_Cat" value="<c:out value="${toPredio.idDistrito}"></c:out>"/><input id="txtNuevoDescDistRFI_Cat" name="txtNuevoDescDistRFI_Cat" type="hidden" />
            SECTOR<input type="text" id="txtNuevoSectorPredioRFCI_Cat" name="txtNuevoSectorPredioRFCI_Cat" size="3" maxlength="3" class="tdCent codCadIdenRFI_Cat" value="<c:out value="${toPredio.idSector}"></c:out>"/><input id="txtNuevoDescSectRFI_Cat" name="txtNuevoDescSectRFI_Cat" type="hidden" />
            MZN<input type="text" id="txtNuevoManzanaPredioRFCI_Cat" name="txtNuevoManzanaPredioRFCI_Cat" size="4" maxlength="5" class="tdCent codCadIdenRFI_Cat" value="<c:out value=""></c:out>"/><input id="txtNuevoDescMzaRFI_Cat" name="txtNuevoDescMzaRFI_Cat" type="hidden" />
            LOTE<input type="text" id="txtNuevoLotePredioRFCI_Cat" name="txtNuevoLotePredioRFCI_Cat" size="4" maxlength=5 class="tdCent codCadIdenRFI_Cat"  value="<c:out value=""></c:out>"/>
            SUBLOTE<input type="text" id="txtNuevoSubLotePredioRFCI_Cat" name="txtNuevoSubLotePredioRFCI_Cat" size="4" maxlength="5" class="tdCent codCadIdenRFI_Cat" value="<c:out value=""></c:out>"/>
        </td>
        <td ></td>
    </tr>
    <tbody>
        <tr>
            <td></td>
            <td>SUMINISTRO</td>
            <td><input type="text" readonly class="w80 tdCent" value="<c:out value="${numInscripcion}"></c:out>"/></td>
        <td colspan="3" id="tdObservacionRFCI_Cat">
            OBSERVACI&Oacute;N <input type="text" id="txtIdTipoObservacionRFCI_Cat" name="txtIdTipoObservacionRFCI_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w8 tdCent textUpper" />
            <input type="text" id="txtDescTipoObservacionRFCI_Cat" name="txtDescTipoObservacionRFCI_Cat" readonly class="w45"/>
        </td>    
        <td colspan="2"><input type="text" id="txtNumInscripcionNuevoRFCI_Cat" name="txtNumInscripcionNuevoRFCI_Cat" placeholder="SUMINISTRO NUEVO" onkeydown="return permiteOnkeyDown(event, 'num')" class="w80 tdCent textUpper"/></td>    
    </tr>
    <tr>
        <td></td>
        <td>PROV-DIST</td>
        <td colspan="2"><input type="text" id="txtProvDistRFCI_Cat" readonly class="w80 tdCent" value="<c:out value="${toPredio.descProvincia} - ${toPredio.descDistrito}"></c:out>"/></td>
        <td colspan="5"></td>    
<!--            <td><input type="text" id="txtIdLocalidadRFCI_Cat" name="txtIdLocalidadRFCI_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w50 tdCent textUpper blockRP_Cat" value="${toSuministro.idTipoSuministroT}"/></td>
        <td colspan="2"><input type="text" id="txtDescLocalidadRFCI_Cat" name="txtDescLocalidadRFCI_Cat" readonly class="w100"/></td> -->
    </tr>
    </tbody>
</table>
