<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="w100">    
    <table class="w100" colspan="5">
        <thead>
            <tr><th width="10%"></th><th width="35%"></th><th width="10%"></th><th width="10%"></th><th width="15%"></th><th width="20%"></th></tr>
        </thead>
        <tbody>            
            <tr>
                <td class="tdIzq">(*)PROVINCIA</td>
                <td><input type="text" id="txtIdProvinciaPredISSF_Mac" name="txtIdProvinciaPredISSF_Mac" class="w15 textUpper tdCent clDirPredISSF_Mac clDirPDISSF_Mac" value="<c:out value="${idProvincia}"></c:out>" disabled />
                    <input type="text" id="txtDescProvinciaPredISSF_Mac" name="txtDescProvinciaPredISSF_Mac" class="w75 textUpper" readonly value="<c:out value="${provincia}"></c:out>" /></td>
                    <td class="tdIzq">MANZANA</td>
                    <td class="tdIzq">
                        <input type="text" list ="datalistManzanasMuniISSF_Mac" id="txtMznPredISSF_Mac" name="txtMznPredISSF_Mac"  maxlength="6" class="w80 textUpper clPDDepPredISSF_Mac clDirPredISSF_Mac " onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                    </td>          
                    <td colspan="2" class="tdIzq"><input type="checkbox" id="chkMismaProvDistPredISSF_Mac" name="chkMismaProvDistPredISSF_Mac" disabled><label for="chkMismaProvDistPredISSF_Mac">MISMA DE SOLICITANTE</label></td>
                </tr>
                <tr>
                    <td class="tdIzq">(*)DISTRITO</td>
                    <td><input type="text" id="txtIdDistritoPredISSF_Mac" name="txtIdDistritoPredISSF_Mac"  class="w15 textUpper tdCent clDirPredISSF_Mac clDirPDISSF_Mac" value="<c:out value="${idDistrito}"></c:out>" disabled />
                    <input type="text" id="txtDescDistritoPredISSF_Mac" name="txtDescDistritoPredISSF_Mac" class="w75 textUpper clDirPredISSF_Mac" readonly value="<c:out value="${distrito}"></c:out>" /></td>
                    <td class="tdIzq">LOTE</td>
                    <td  class="tdIzq"><input type="text" id="txtLotePredISSF_Mac" name="txtLotePredISSF_Mac" maxlength="10" class="w80 textUpper clPDDepPredISSF_Mac clDirPredISSF_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" /></td> 

                </tr>
                <tr>
                    <td class="tdIzq">(*)ZONA</td>
                    <td><input type="text" id="txtNumZonaPredISSF_Mac" name="txtNumZonaPredISSF_Mac" class="w15 textUpper clPDDepPredISSF_Mac tdCent clDirPredISSF_Mac" />
                        <input type="text" id="txtTipoZonaPredISSF_Mac" name="txtTipoZonaPredISSF_Mac" class="w15 textUpper clPDDepPredISSF_Mac" readonly />
                        <input type="text" id="txtDescZonaPredISSF_Mac" name="txtDescZonaPredISSF_Mac" class="w55 textUpper clPDDepPredISSF_Mac" readonly />
                        <input type="hidden" id="txtIdZonaPredISSF_Mac" name="txtIdZonaPredISSF_Mac" class="textUpper clPDDepPredISSF_Mac" />
                    </td>
                    <td class="tdIzq">N&Uacute;MERO</td>
                    <td class="tdIzq"><input type="text" id="txtNumeroPredISSF_Mac" name="txtNumeroPredISSF_Mac" maxlength="6" class="w80 clPDDepPredISSF_Mac clDirPredISSF_Mac textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
                </tr>
                <tr>
                    <td class="tdIzq">(*)V&Iacute;A</td>
                    <td><input type="text" id="txtNumViaPredISSF_Mac" name="txtNumViaPredISSF_Mac" class="w15 textUpper clPDDepPredISSF_Mac tdCent clDirPredISSF_Mac" />
                        <input type="text" id="txtTipoViaPredISSF_Mac" name="txtTipoViaPredISSF_Mac" class="w15 clPDDepPredISSF_Mac" readonly  />
                        <input type="text" id="txtDescViaPredISSF_Mac" name="txtDescViaPredISSF_Mac" class="w55 clPDDepPredISSF_Mac" readonly />
                        <input type="hidden" id="txtIdViaPredISSF_Mac" name="txtIdViaPredISSF_Mac" class="clPDDepPredISSF_Mac" />
                    </td>
                    <td class="tdIzq"> REFERENCIA</td>
                    <td class="tdIzq" colspan="3"><input id="txtRefDirPredISSF_Mac" size="60" name="txtRefDirPredISSF_Mac" class="textUpper clPDDepPredISSF_Mac "/></td>
                </tr>  
                <tr>
                    <td class="tdIzq">DIRECCI&Oacute;N</td>
                    <td colspan="4" class="tdIzq"><input type="text" id="txtDirPredISSF_Mac" name="txtDirPredISSF_Mac" class="w100 textUpper clPDDepPredISSF_Mac " readonly></td>
                    <td class="tdDer"><button type="button" id="btnAceptarDirPredISSF_Mac" name="btnAceptarDirPredISSF_Mac" class="w95">ACEPTAR DIRECCI&Oacute;N</button></td>
                </tr>  
            </tbody>
        </table>
<!--        <p></p>
        <hr/>  
        <p></p>-->
    </div>                
<!-- SIMPLIFICANDO FORMULARIO
<div class="w100">                 
        <table class="w100" colspan="5">
            <thead>
                <tr><th width="20%"></th><th width="33%"></th><th width="8%"></th><th width="10%"></th><th width="10%"></th><th width="20%"></th></tr>
            </thead>
            <tbody>                             
                <tr>
                    <td class="tdIzq">
                        (*)TIPO DE SERVICIO
                    </td>   
                    <td>
                        <input type="text" id="txtIdServicioSolPredISSF_Mac" name="txtIdServicioSolPredISSF_Mac" size="3" maxlength="3" class="tdCent conexionPredio" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>
                        <input type="text" id="txtDescServicioSolPredISSF_Mac" name="txtDescServicioSolPredISSF_Mac" size="21" readonly class="conexionPredio"/>
                    </td>
                    <td class="tdIzq" colspan="2">
                        CONEXIÓN ESPECIAL
                    </td>
                    <td colspan="3">-->
                        CONEXIÓN ESPECIAL
                        <input type="text" id="txtIdConexionEspecialPredISSF_Mac" name="txtIdConexionEspecialPredISSF_Mac" size="3" maxlength="3" class="tdCent conexionPredio" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>
                        <input type="text" id="txtDesConexionEspecialPredISSF_Mac" name="txtDesConexionEspecialPredISSF_Mac" size="22" readonly class="conexionPredio"/>                     
                    <!--</td>
                </tr> 
                <tr>    
                    <td class="tdIzq">   
                        (*)VIGENCIA DE CONEXI&Oacute;N
                    </td>
                    <td>
                        <input type="radio" id="rdoVigenciaConexionPermanenteISSCT_Mac" class="conexionPredio" name="rdoVigenciaConexionISSCT_Mac" />
                        <label for="rdoVigenciaConexionSiISSCT_Mac" class="tdIzq" >PERMANENTE</label>&emsp;
                        <input type="radio" id="rdoVigenciaConexionTemporalISSCT_Mac" class="conexionPredio" name="rdoVigenciaConexionISSCT_Mac" />
                        <label for="rdoVigenciaConexionNoISSCT_Mac" class="tdIzq" >TEMPORAL</label>&emsp;
                    </td>
                    <td class="tdIzq" colspan="2">   
                        <label id="txtMeses">N° MESES</label>
                    </td>   
                    <td>
                        <input type="text" id="txtmesesPredISSF_Mac" name="txtmesesPredISSF_Mac" size="3" maxlength="2" class="conexionPredio" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>
                    </td>           
                </tr>
                <tr>                
                    <td class="tdIzq">                    
                        (*)ESTADO PREDIO
                    </td> 
                    <td>
                        <input type="text" id="txtIdSituacionPredISSF_Mac" name="txtIdSituacionPredISSF_Mac" size="3" maxlength="3" class="tdCent conexionPredio" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>    
                        <input type="text" id="txtDescSituacionPredISSF_Mac" name="txtDescSituacionPredISSF_Mac" size="21" readonly class="conexionPredio"/>

                    </td> 
                    <td class="tdIzq" colspan="2">
                        <label class="tdMid conexionPredio" id="txtEspeficificar">ESPECIFICAR</label>
                    </td>
                    <td colspan="2">
                        <input type="text" id="txtOtherDescripcionPredISSF_Mac" name="txtOtherDescripcionPredISSF_Mac" class="conexionPredio" size="34" maxlength="29" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>
                    </td>

                </tr>
                <tr id="trMedidorFuente">
                    <td class="tdIzq">
                        <label>
                            (*)N° MEDIDOR INSTALADO
                        </label>
                    </td>
                    <td>
                        <input type="text" id="numMedidorInstaladoISSF_Mac" name="numMedidorInstaladoISSF_Mac"  class="conexionPredio" size="32"/>
                    </td>
                </tr>
                <tr>
                    <td class='tdIzq'>
                        <label>
                            UNIDAD DE USO
                        </label>                   
                    </td>
                    <td>    
                        <input type="text" id="txtIdCategoriaISSF_Mac" name="txtCategoriaISSF_Mac" size="3" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>
                        <input type="text" id="txtDescCategoriaISSF_Mac" name="txtDescCategoriaISSF_Mac" size="21" readonly class="conexionPredio"/>
                    </td>
                    <td class='tdIzq'colspan="2">
                        <label>
                            CANTIDAD UNID.USO
                        </label>

                    </td>
                    <td>
                        <input type="text" id="txtCantidadISSF_Mac" name="txtCantidadISSF_Mac" size="3" class="conexionPredio"/>

                    </td>
                    <td class="tdDer">
                        <button type="button" id="btnAsignarTipoUsoPred" name="btnAsignarTipoUsoPred" >AGREGAR UNIDAD DE USO</button>
                    </td>

                </tr>
            </tbody>
        </table>
        <div>
            <p> </p>
        </div>     
        <table id='tablaTipoUsoPred'> 
        </table>-->

    <%--
           <tr>                
               <td colspan="6">                    
                   CARACTERI&Iacute;STICAS
                   <hr/>
                   <br/>
                   (*)TIPO DE USO&nbsp;&nbsp;&nbsp;
                   <input type="text" id="txtIdCategoriaISSF_Mac" name="txtCategoriaISSF_Mac" size="5" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>
                   <input type="text" id="txtDescCategoriaISSF_Mac" name="txtDescCategoriaISSF_Mac" size="20" readonly class="rstUniUsoISSF_Mac"/>
                   &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                   (*)TIPO DE EDIFICACI&Oacute;N&nbsp;&nbsp;
                   <input type="text" id="txtIdEdificacionISSF_Mac" name="txtIdEdificacionISSF_Mac" size="5" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>
                   <input type="text" id="txtDescEdificacionISSF_Mac" name="txtDescEdificacionISSF_Mac" size="25" readonly class="rstUniUsoISSF_Mac"/>
                   <p/>
                   <label class="tdMid">TIPO DE PREDIO:</label> 
                   <input class="tdMid" type="radio" id="rdoPredioInformalISSF_Mac" name="rdoPredioISSF_Mac" />
                   <label for="rdoPredioInformalISSF_Mac" class="tdMid tdIzq" >(*)INFORMAL</label>&emsp;
                   <input class="tdMid" type="radio" id="rdoPredioFormalISSF_Mac" name="rdoPredioISSF_Mac" />
                   <label for="rdoPredioFormalISSF_Mac" class="tdMid tdIzq" >(*)FORMAL</label>
                   &emsp;&emsp;
                   <label class="tdMid" id="lblPredioFormalISSF_Mac">¿INSCRITO EN REGISTROS P&Uacute;BLICOS?</label>
                   &emsp;
                   <input class="tdMid" type="radio" id="rdoPredioFormalSiRPISSF_Mac" name="rdoPredioFISSF_Mac" />                    
                   <label class="tdMid tdIzq" id="lblPredioFormalSiRPISSF_Mac" for="rdoPredioFormalSiRPISSF_Mac">S&Iacute;</label>
                   &emsp;
                   <input class="tdMid" type="radio" id="rdoPredioFormalNoRPISSF_Mac" name="rdoPredioFISSF_Mac" />
                   <label class="tdMid tdIzq" id="lblPredioFormalNoRPISSF_Mac" for="rdoPredioFormalNoRPISSF_Mac">NO</label>
               </td>
           </tr>
         
           <tr>
               <td colspan="6">
                   <input class="tdMid" type="checkbox" id="rdoGranConsumoISSF_Mac" name="rdoGranConsumoISSF_Mac" />
                   <label class="tdMid tdIzq" for="rdoGranConsumoISSF_Mac" >POSEE UNIDAD DE USO DE GRAN CONSUMO</label>&emsp;
                   <input type="checkbox" id="rdoPropiedadHorizontalISSF_Mac" name="rdoPropiedadHorizontalISSF_Mac" />
                   <label class="tdMid tdIzq" for="rdoPropiedadHorizontalISSF_Mac" >PROPIEDAD HORIZONTAL</label>&emsp;
               </td>
           </tr>  --%>
<!--</div>-->