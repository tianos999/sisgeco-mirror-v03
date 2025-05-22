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
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirPredISSCT_Mac" name="txtDirPredISSCT_Mac" class="w100 textUpper" readonly></td>
                <td></td>
            </tr>            
            <tr>                
                <td colspan="6">
                    <br/>
                    CARACTER&Iacute;STICAS
                    <hr/>
                    <input type="radio" id="rdoPredioInformalISSCT_Mac" name="rdoPredioISSCT_Mac" />
                    <label for="rdoPredioInformalISSCT_Mac" class="tdIzq" >(*)PREDIO INFORMAL</label>&emsp;
                    <input type="radio" id="rdoPredioFormalISSCT_Mac" name="rdoPredioISSCT_Mac" />
                    <label for="rdoPredioFormalISSCT_Mac" class="tdIzq" >(*)PREDIO FORMAL</label>
                    &emsp;&emsp;
                    <label id="lblPredioFormalISSCT_Mac">¿SE ENCUENTRA INSCRITO EN REGISTROS P&Uacute;BLICOS?</label>
                    &emsp;
                    <input type="radio" id="rdoPredioFormalSiRPISSCT_Mac" name="rdoPredioFISSCT_Mac" />                    
                    <label id="lblPredioFormalSiRPISSCT_Mac" for="rdoPredioFormalSiRPISSCT_Mac" class="tdIzq" >S&Iacute;</label>
                    &emsp;
                    <input type="radio" id="rdoPredioFormalNoRPISSCT_Mac" name="rdoPredioFISSCT_Mac" />
                    <label id="lblPredioFormalNoRPISSCT_Mac" for="rdoPredioFormalNoRPISSCT_Mac" class="tdIzq" >NO</label>
                </td>
                <td colspan="6">
                    <input type="hidden" id="txtHNumZonaSSCT_Mac" name="txtHNumZonaSSCT_Mac"/>
                    <input type="hidden" id="txtHNumViaSSCT_Mac" name="txtHNumViaSSCT_Mac"/>
                    <input type="hidden" id="txtHManzanaSSCT_Mac" name="txtHManzanaSSCT_Mac"/>
                    <input type="hidden" id="txtHLoteSSCT_Mac" name="txtHLoteSSCT_Mac"/>
                    <input type="hidden" id="txtHNumeroSSCT_Mac" name="txtHNumeroSSCT_Mac"/>
                    <input type="hidden" id="txtHReferenciaSSCT_Mac" name="txtHReferenciaSSCT_Mac"/>
                </td>
            </tr>
        </tbody>
    </table>
</div>