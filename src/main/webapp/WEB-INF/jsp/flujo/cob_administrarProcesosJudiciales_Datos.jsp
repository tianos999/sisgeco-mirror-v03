<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="tdCent">
    <table class="w90 tdCent">
        <thead class="w95">
            <tr>
            <tr><th class="w10"></th>
                <th class="w25"></th>
                <th class="w15"></th>
                <th class="w25"></th>

            </tr>               
            </tr> 
        </thead>
        <tbody>
            <!--  <tr>
                  <td class="tdIzq">(*)TIPO DOC.</td> 
                  <td class="tdIzq">
                      <input type="text" id="txtIdTipoDocReprAPJ_Cob" readonly name="txtIdTipoDocReprAPJ_Cob"  class="w25 tdCent textUpper clDocCliReprISSCT tdCent" tabindex="1" >
                      <input type="text" id="txtDescTipoDocReprAPJ_Cob" name="txtDescTipoDocReprAPJ_Cob"  class="w65 textUpper clDocCliReprISSCT" readonly tabindex="2">
                  </td>
                  <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                  <td ><input type="text" id="txtDocReprAPJ_Cob" name="txtDocReprAPJ_Cob" readonly class="w100 tdCent clDocCliReprISSCT" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
  
              </tr>   
              <tr class="trPersonaReprAPJ_Cob">
                  <td class="tdIzq">(*)NOMBRES</td>
                  <td class="tdIzq" colspan="3"><input type="text" id="txtNombresReprAPJ_Cob" name="txtNombresReprAPJ_Cob" maxlength="50" readonly class="w100 textUpper clDatCliReprISSCT" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="5"></td>                
  
              </tr>
            -->
            <tr class="trPersonaReprAPJ_Cob">                
        <input type="hidden" id="txtIdTipoDocReprAPJ_Cob" readonly name="txtIdTipoDocReprAPJ_Cob"  />
        <input type="hidden" id="txtIdClienteAPJ_Cob" readonly name="txtIdClienteAPJ_Cob" />
        <input type="hidden" id="txtNumInscripcion2APJ_Cob" readonly name="txtNumInscripcion2APJ_Cob"  />
        <td class="tdIzq">(*)COMENTARIO</td>
        <td colspan="3" class="tdIzq"><textarea  id="txtComentarioAPJ_Cob" name="txtComentarioAPJ_Cob" maxlength="1000" class="w100 textUpper clDatCliReprISSCT"  /></td>
        </tr>    

        </tbody>
    </table>
    <table class="w100">
        <thead>
            <tr> 
                <th class="w50"></th>
                <th class="w50"></th>

            </tr>
        </thead>
        <tbody> 
            <tr>
                <td colspan="2">
                    <div align="center">
                        <table id="listaRecibosAPJ_Cob" align="left"></table>
                        <div id="plistaRecibosAPJ_Cob" align="left"></div>
                    </div>
                </td>
            </tr>
            <tr>
                <td class="" colspan="2"> 
                    <table>

                        <tr>
                            <td><br></td><td></td>
                        </tr> 
                        <tr>
                            <td class="tdIzq">N° RECIBOS SELECCIONADOS :</td><td class="tdDer"><input  type="text" id="txt_cantidad_pendientesAPJ_Cob" name="txt_cantidad_pendientesAPJ_Cob" disabled class="txtLabel tdDer" maxlength="10" size="10" /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq"><strong>MONTO TOTAL SELECCIONADO :</strong></td><td class="tdDer"><input type="text" id="txt_monto_pendientes2APJ_Cob" name="txt_monto_pendientes2APJ_Cob" disabled class="txtLabel tdDer" maxlength="10" size="10" /></td>
                        </tr>

                    </table>


                </td>
            </tr>
        </tbody>
    </table>
    <br>
    <!--<div align="center">
        <table  class="w60" align="left">
            <thead>
                <tr>
                    <th class="w50"></th>
                    <th class="w50"></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td class="lbinfo">
                        <strong>
                            TOTAL&nbsp;:&nbsp;&nbsp;&nbsp;S/
                        </strong>
                        <input type="text" id="txtTotalAPJ_Cob" value="" class="tdDer" size="12" readonly>
                    </td>
                    <td class="lbinfo">
                        <strong>
                            SALDO PENDIENTE&nbsp;:&nbsp;&nbsp;&nbsp;S/
                        </strong>
                        <input type="text"  id="txtSaldoPendienteAPJ_Cob" value="" class="tdDer" size="12" readonly>
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
    -->
    <br/>
    <br/>
    <table class="w100 tdCent"><tr>
            <td>
                <br/>
                <button id="btnGuardarProcesoAPJ_Cob" >GUARDAR PROCESO</button>
                <button id="btnCerrarAPJ_Cob" >CERRAR</button>

            </td></tr>
    </table>
</div>