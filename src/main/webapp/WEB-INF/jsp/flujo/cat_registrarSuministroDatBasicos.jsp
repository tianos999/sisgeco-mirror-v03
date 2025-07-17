<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:if test="${datosSuministro.tipoSuministro eq 3 or datosSuministro.tipoSuministro eq 4}">
    <p></p>
    <table width="100%" align="center"  cellspacing="5">
        <caption style="width: 100%;"> <div align="left"> <B>DATOS DEL SUMINISTRO MULTIFAMILIAR PRINCIPAL</B></div><hr></caption>
        <thead>
            <tr><th width="5%"></th><th width="20%"></th><th width="10%"></th><th width="30%"></th><th width="10%"></th><th width="10%"></th><th width="5%"></th><th width="10%"></th></tr>
        </thead>
        <tbody>
            <tr>
                <td></td>
                <td>SUMINISTRO</td>
                <td colspan="2"><input type="text"  id="txtNumInscPadreDatSumRUF_Cat"  value="<c:out value="${datosSuministro.numInscripcionPadre}"></c:out>" name="txtNumInscPadreDatSumRUF_Cat" disabled style="width: 96%; " /></td>
                <td colspan="4"></td>
            </tr>
            <tr>
                <td></td>
                <td>NUM. PREDIO</td>
                <td colspan="2"><input type="text"  id="txtPredioPadreDatSumRUF_Cat" name="txtPredioPadreDatSumRUF_Cat"  value="<c:out value="${datosSuministro.numPredioPadre}"></c:out>" readonly style="width: 96%; " /></td>
                <td colspan="4"></td>
            </tr>
            <tr>
                <td></td>
                <td>COD. CATASTRAL</td>
                <td colspan="6"> 
                    PROV<input type="text" id="txtProvPadreDatSumRUF_Cat" name="txtProvPadreDatSumRUF_Cat" value="<c:out value="${datosSuministro.to_predio.idProvi}"></c:out>" size ="3" maxlength="2" disabled class="tdCent"/>
                    DISTR<input type="text" id="txtDistPadreDatSumRUF_Cat" name="txtDistPadreDatSumRUF_Cat" value="<c:out value="${datosSuministro.to_predio.idDistri}"></c:out>" size ="3" maxlength="2" disabled class="tdCent"/>
                    SECTOR<input type="text" id="txtSectorPadreDatSumRUF_Cat" name="txtSectorPadreDatSumRUF_Cat" value="<c:out value="${datosSuministro.to_predio.sectorComercial}"></c:out>" size ="3" maxlength="4" disabled class="tdCent"/>
                    MZN<input type="text" id="txtManzanaPadreDatSumRUF_Cat" name="txtManzanaPadreDatSumRUF_Cat" value="<c:out value="${datosSuministro.to_predio.idManzana}"></c:out>" size ="5" maxlength="4" disabled class="tdCent"/>
                    LOTE<input type="text" id="txtLotePadreDatSumRUF_Cat" name="txtLotePadreDatSumRUF_Cat" value="<c:out value="${datosSuministro.to_predio.idLote}"></c:out>" size ="5" maxlength="5" disabled class="tdCent"/>
                    SUBLOTE<input type="text" id="txtSubLotePadreDatSumRUF_Cat" name="txtSubLotePadreDatSumRUF_Cat" value="<c:out value="${datosSuministro.subLotePadre}"></c:out>" size ="5" maxlength="2" disabled class="tdCent"/>                                                
                </td>
                <td></td>
            </tr>
            <tr>
                <td></td>
                <td>DIRECCI&Oacute;N</td>
                <td colspan="5"><input type="text" id="txtDirPredioPadreDatSumRUFCat" name="txtDirPredioPadreDatSumRUFCat" value="<c:out value="${datosSuministro.direccionPadre}"></c:out>" disabled style="width: 100%" /></td>
                <td ></td>                                            
            </tr>
            <tr>
                <td></td>
                <td>TITULAR SUM. PRINCIPAL</td>
                <td colspan="5"><input type="text" id="txtTitularSuministroPadreRS_Cat" name="txtTitularSuministroPadreRS_Cat"  value="<c:out value="${datosSuministro.nombreCompletoTitularPadre}"></c:out>" disabled style="width: 100%" /></td>
                <td ></td>                                            
            </tr>
        </tbody>
    </table>
</c:if>
<p></p>
<table  width="100%" align="center" cellspacing="5">
    <caption style="width: 100%;"> <div align="left" id="lblTituloDatInmRS_Cat"> <B>DATOS DEL SUMINISTRO</B></div><hr></caption>
    <thead>
        <tr>
            <th width="5%"></th><th width="20%"></th><th width="10%"></th><th width="30%"></th><th width="10%"></th><th width="10%"></th><th width="5%"></th><th width="10%"></th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td></td>
            <td>NUM CONTRATO</td>
            <td  colspan="2"><input type="text" id="txtNumContratoRS_Cat" name="txtNumContratoRS_Cat" class="w80" maxlength="9" value="${datosSuministro.numContrato}" disabled /></td>
            <td colspan="4"></td>
        </tr>
        <tr>
            <td></td>
            <td>DIRECCI&Oacute;N SUMINISTRO</td>
            <td colspan="5"><input type="text" id="txtDirSuministroRS_Cat" name="txtDirSuministroRS_Cat" disabled style="width: 100%" value="<c:out value="${datosSuministro.to_predioDireccion.direccionCompleta}"></c:out>" /></td>
            <td align="center"> 
                <button type="button" id="btnDetallePredioDirRS_Cat" name="btnDetallePredioDirRS_Cat" title="Ver Detalle Direccion" style="vertical-align: middle"  ><img alt=""  src="resources/imagenes/icon_details.png" /></button>
            </td>
        </tr>
        <tr>
            <td></td>
            <td>DIREC. REPARTO</td>
            <td align="left" colspan="6">
                <input type="radio" id="radIgualDirPredioRUF_Cat" name="radDirRepartoRS_Cat" checked  <c:if test="${datosSuministro.tipoSuministro eq '3'}">disabled</c:if> /> <label for="radIgualDirPredioRUF_Cat">IGUAL A DIR. SUMINISTRO</label>
                <input type="radio" id="radIgualDirTitularRUF_Cat" name="radDirRepartoRS_Cat" <c:if test="${datosSuministro.tipoSuministro eq '3'}">disabled</c:if>  /> <label for="radIgualDirTitularRUF_Cat">IGUAL A DIR. TITULAR SUMINISTRO</label>
            </td>
        </tr>
        <tr>
            <td></td>
            <td></td>
            <td colspan="5"><input type="text" id="txtDirRepartoRS_Cat" name="txtDirRepartoRS_Cat" maxlength="35" style="width: 100% " readonly value="<c:out value="${datosSuministro.to_predioDireccion.direccionCompleta}"></c:out>"/> </td>
            <td ></td>
        </tr>
        <tr>
            <td></td>
            <td>TIPO SERVICIO</td>
            <td> <input type="text" id="txtIdTipoServicioRS_Cat" name="txtIdTipoServicioRS_Cat"   class="textUpper w90 tdCent" disabled value="<c:out value="${datosSuministro.tipoServicio}"></c:out>"/></td>
            <td > <input type="text" id="txtDescTipoServicioRS_Cat" name="txtDescTipoServicioRS_Cat" maxlength="30" disabled  class="textUpper w75" value="<c:out value="${datosSuministro.descTipoServicio}"></c:out>"/></td>
            <td colspan="4"></td>
        </tr>
        <tr id="rowCicloRS_cat">
            <td></td>
            <td>(*)CICLO</td>
            <td> <input type="text" id="txtIdCicloRS_cat" name="txtIdCicloRS_cat"   class="textUpper w90 tdCent" /></td>
            <td > <input type="text" id="txtDescripcionCicloRS_cat" name="txtDescripcionCicloRS_cat" maxlength="30" disabled  class="textUpper w75" /></td>
            <td colspan="4"></td>
        </tr>
    </tbody>
</table>              
<p></p>
<table width="100%" align="center" cellspacing="5">
    <caption style="width: 100%;"> <div align="left" id="lblTituloDatInmRS_Cat"> <B>DATOS DEL PREDIO</B></div><hr></caption>
    <thead>
        <tr>
            <th width="5%"></th><th width="20%"></th><th width="10%"></th><th width="30%"></th><th width="10%"></th><th width="10%"></th><th width="5%"></th><th width="10%"></th>
        </tr>
    </thead>
    <tr>
        <td></td>
        <td>COD.CATASTRAL</td>
        <td colspan="6" align="left">
            PROV<input type="text" id="txtProvinciaPredioRS_Cat" name="txtProvinciaPredioRS_Cat" size="4" disabled class="tdCent" value="<c:out value="${datosSuministro.to_predio.idProvi}"></c:out>"/>
            DISTR<input type="text" id="txtDistritoPredioRS_Cat" name="txtDistritoPredioRS_Cat" size="4"  disabled class="tdCent" value="<c:out value="${datosSuministro.to_predio.idDistri}"></c:out>"/>
            SECTOR<input type="text" id="txtSectorPredioRS_Cat" name="txtSectorPredioRS_Cat" size="4" maxlength="3" disabled class="tdCent" value="<c:out value="${datosSuministro.to_predio.sectorComercial}"></c:out>"/>
            MZN<input type="text" id="txtManzanaPredioRS_Cat" name="txtManzanaPredioRS_Cat" size="5" maxlength="5" disabled class="tdCent" value="<c:out value="${datosSuministro.to_predio.idManzana}"></c:out>"/>
            LOTE<input type="text" id="txtLotePredioRS_Cat" name="txtLotePredioRS_Cat" size="5" maxlength=5 class="tdCent" disabled value="<c:out value="${datosSuministro.to_predio.idLote}"></c:out>"/>
            SUBLOTE<input type="text" id="txtSubLotePredioRS_Cat" name="txtSubLotePredioRS_Cat" size="5" maxlength="5" disabled class="tdCent" value="<c:out value="${datosSuministro.to_predio.idSubLote}"></c:out>"/>
        </td>
        <td ></td>
    </tr>
    <tbody>
        <tr>
            <td></td>
            <td>NUM. PREDIO</td>
            <td colspan="2"><input type="text"  id="txtNumPredioRS_Cat" name="txtNumPredioRS_Cat" readonly class="w80" value="<c:out value="${datosSuministro.to_predio.idPredio}"></c:out>"/></td>
            <td colspan="4"> </td>   
        </tr>
        <tr>
            <td></td>
            <td>TITULAR PREDIO</td>
            <td colspan="5"><input type="text" id="txtNombreTitularPredioRS_Cat" name="txtNombreTitularPredioRS_Cat" readonly style="width: 100%" value="<c:out value="${datosSuministro.to_predio.nombreCompletoTitular}"></c:out>"/></td>
            <td align="center"></td>
        </tr>
        <tr>
            <td></td>
            <td>N&deg; SUMINISTRO EL&Eacute;CTRICO</td>
            <td colspan="2"><input type="text"  id="txtNumSuministroElectricoRS_Cat" name="txtNumSuministroElectricoRS_Cat" readonly class="w80" value="<c:out value="${datosSuministro.to_predio.numSuministroElectrico}"></c:out>"/></td>
            <td colspan="4"> </td>   
        </tr>
    </tbody>
</table>

<div id="dialog-DetalleDireccionRS_Cat" title="DETALLE PREDIO">
   <table align="center" width="100%"  cellspacing="5">
        <thead>
            <tr><th width="10%"></th><th width="35%"></th><th width="10%"></th><th width="10%"></th><th width="12%"></th><th width="23%"></th></tr>
        </thead>
        <tbody>
            <tr><td colspan="6"><strong><div id="tituloDivDetalleDireccionRS_Cat">DATOS DE LA DIRECCI&Oacute;N DEL PREDIO</div></strong><hr /></td></tr>
            <tr><td><br /></td></tr>
            <tr>
           <td >PROVINCIA</td>
                <td > <input type="text" id="txtIdProvinciaDetalleRS_Cat" name="txtIdProvinciaDetalleRS_Cat"  style="width: 20%" class="tdCent" disabled value="<c:out value="${datosSuministro.to_predioDireccion.idProvincia}"></c:out>"/>
                    <input type="text" id="txtDescProvinciaDetalleRS_Cat" name="txtDescProvinciaDetalleRS_Cat" maxlength="30" disabled  style="width: 70%;" value="<c:out value="${datosSuministro.to_predioDireccion.descProvincia}"></c:out>"/>
                </td>
                   <td>MANZANA</td>
                <td ><input type="text" id="txtManzanaDetalleRS_Cat" name="txtManzanaDetalleRS_Cat" maxlength="15" style="width: 80%;" disabled value="<c:out value="${datosSuministro.to_predioDireccion.manzana}"></c:out>" /> </td>
                <td>DEPARTAMENTO</td>
                <td><input type="text" id="txtDepartamentoDetalleRS_Cat" name="txtDepartamentoDetalleRS_Cat" class="w30" disabled value="<c:out value="${datosSuministro.to_predioDireccion.departamento}"></c:out>"/></td>     
            </tr>
             <tr>
                <td >DISTRITO</td>
                <td > <input type="text" id="txtIdDistritoDetalleRS_Cat" name="txtIdDistritoDetalleRS_Cat"  style="width: 20%" class="tdCent" disabled value="<c:out value="${datosSuministro.to_predioDireccion.idDistrito}"></c:out>"/>
                    <input type="text" id="txtDescDistritoDetalleRS_Cat" name="txtDescDistritoDetalleRS_Cat" maxlength="30" disabled  style="width: 70%;" value="<c:out value="${datosSuministro.to_predioDireccion.descDistrito}"></c:out>" />
                </td>
                <td>LOTE</td>
                <td>
                    <input type="text" id="txtLoteDetalleRS_Cat" name="txtLoteDetalleRS_Cat" maxlength="30" style="width: 80%;" disabled value="<c:out value="${datosSuministro.to_predioDireccion.lote}"></c:out>" />
                </td>
                <td>REFERENCIA</td>
                <td rowspan="2">
                    <textarea id="txtReferenciaDetalleRS_Cat" name="txtReferenciaDetalleRS_Cat" maxlength="30" rows="2" style="width: 90%;" disabled  value="<c:out value="${datosSuministro.to_predioDireccion.referencia}"></c:out>"/>
                </td>
            </tr>
            <tr>
                <td>ZONA</td>
                <td> <input type="text" id="txtIdZonaDetalleRS_Cat" name="txtIdZonaDetalleRS_Cat"  style="width: 20%" class="tdCent" disabled value="<c:out value="${datosSuministro.to_predioDireccion.numZona}"></c:out>"/>
                    <input type="text" id="txtTipoZonaDetalleRS_Cat" name="txtTipoZonaDetalleRS_Cat"  style="width: 15%"  disabled  value="<c:out value="${datosSuministro.to_predioDireccion.tipoZona}"></c:out>"/>
                    <input type="text" id="txtDescZonaDetalleRS_Cat" name="txtDescZonaDetalleRS_Cat" maxlength="30" disabled  style="width: 50%;" value="<c:out value="${datosSuministro.to_predioDireccion.descZona}"></c:out>"/>
                </td>
                <td>N&Uacute;MERO </td>
                <td>
                    <input type="text" id="txtNroMunicipalDetalleRS_Cat" name="txtNroMunicipalDetalleRS_Cat" maxlength="6"  class="w80" disabled value="<c:out value="${datosSuministro.to_predioDireccion.numero}"></c:out>" />
                </td>     
            </tr>
            <tr>
                <td>V&Iacute;A</td>
                <td> <input type="text" id="txtIdViaDetalleRS_Cat" name="txtIdViaDetalleRS_Cat"  style="width: 20%" class="tdCent" disabled value="<c:out value="${datosSuministro.to_predioDireccion.numVia}"></c:out>"/>
                    <input type="text" id="txtTipoViaDetalleRS_Cat" name="txtTipoViaDetalleRS_Cat"  style="width: 15%"  disabled value="<c:out value="${datosSuministro.to_predioDireccion.tipoVia}"></c:out>" />
                    <input type="text" id="txtDescViaDetalleRS_Cat" name="txtDescViaDetalleRS_Cat" maxlength="30" disabled  style="width: 50%;" value="<c:out value="${datosSuministro.to_predioDireccion.descVia}"></c:out>"/>
                </td>
                <td>PISO </td>
                <td>
                    <input type="text" id="txtPisoDetalleRS_Cat" name="txtPisoDetalleRS_Cat"  class="w80"  disabled  value="<c:out value="${datosSuministro.to_predioDireccion.piso}"></c:out>" />
                </td>    
            </tr>            
        </tbody>
    </table>
</div>