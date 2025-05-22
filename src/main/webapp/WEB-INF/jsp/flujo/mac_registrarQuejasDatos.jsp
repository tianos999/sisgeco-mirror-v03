<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<table class="w100" cellspacing="5">
    <thead>
        <tr><th class="w15"></th><th class="w10"></th><th class="w10"></th><th class="w15"><th class="w10"></th><th class="w10"><th class="w20"></th><th class="w10"></th></th></tr>               
    </thead>
    <tbody>  

        <tr>
            <td>
                <label id="txt_numPR_Mac">Nº de problema</label>  </td>
            <td>      
                <input type="Text" id="txtIdCorrProblemaReclamoRQ_Mac" size="10"  class="tdCent clQuejaRQ_Mac" name="txtIdCorrProblemaReclamoRQ_Mac" />  
            </td>
            <td>
                <label>Estado</label>  </td>
            <td>      
                <input type="Text" id="txt_estadoProblemaReclamoRQ_Mac" size="10"  class="tdCent clQuejaRQ_Mac" name="txt_estadoProblemaReclamoRQ_Mac" />  
            </td>
            <td>
                <label>Suministro </label>  </td>
            <td>      
                <input type="Text" id="txt_suministroRQ_Mac" size="10"  class="tdCent clQuejaRQ_Mac" name="txt_suministroRQ_Mac" />  
            </td>
            <td>
                <label id="txt_fecha_Mac">Fecha de problema</label>  </td>
            <td>      
                <input type="Text" id="txt_fechaRQ_Mac" size="15"  class="tdCent clQuejaRQ_Mac" name="txt_fechaRQ_Mac" />  
            </td>
        </tr>
        <tr>
            <td class="tdTop tdIzq"><label id="etiquetaTipologia">Tipologia</label></td>    
            <td class="tdTop tdIzq" colspan="8">
                <textArea type="text" style="width: 99%" id="txtTipologiaDescRQ_Mac" name="txtTipologiaDescRQ_Mac" rows="1" class="textUpper clQuejaRQ_Mac"/>
            </td>
        </tr> 
        <tr>
            <td class="tdTop tdIzq"><label id="etiquetaFundamento">Fundamento</label> </td>            
            <td class="tdTop tdIzq" colspan="8">
                <textArea id="txtFundamentoProblemaReclamoRQ_Mac" style="width: 99%" class="textUpper clDatosRQ_Mac clQuejaRQ_Mac" rows="3" onkeypress="return permiteOnkeyPress(event, 'num_car_guion')"></textarea>    
            </td>
        </tr>   
        <tr>
            <td class="tdTop tdIzq"><label >Fundamento queja</label> </td>            
            <td class="tdTop tdIzq" colspan="8">
                <textArea id="txtFundamentoQuejaRQ_Mac" style="width: 99%" class="textUpper txtFundamentoQuejaRQ_Mac" rows="3" onkeypress="return permiteOnkeyPress(event, 'num_car_guion')"></textarea>    
            </td>
        </tr>
        <input type="Text" id="txtIdCorrTipoReclamoProblemaRQ_Mac"  name="txtIdCorrTipoReclamoProblemaRQ_Mac" hidden="true"/>  
        <input type="Text" id="txtIdCorrQuejaRQ_Mac"  name="txtIdCorrQuejaRQ_Mac" hidden="true"/>   
        <input type="Text" id="txtIdEstadoProblemaReclamoRQ_Mac" name="txtIdEstadoProblemaReclamoRQ_Mac" hidden="true" />        

    </tbody>
</table>

