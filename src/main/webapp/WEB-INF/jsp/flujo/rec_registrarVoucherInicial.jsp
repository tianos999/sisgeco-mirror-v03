<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divRegVouchersIniRVI_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR VOUCHERS</p>
            <hr/>
            <div id="mensajeRVI_Rec" class="mensaje">
                <span class="lbinfo">INDIQUE EL D&Iacute;A DE RECAUDACI&Oacute;N AL QUE REGISTRAR&Aacute; LOS VOUCHERS</span>
            </div>
            <hr/>
            <br/>
            <div class="tdCent">
                <label for="txtFecRecaudacionRVI_Rec">Fecha Recaudaci&oacute;n</label>
                <input type="text" id="txtFecRecaudacionRVI_Rec" name="txtFecRecaudacionRVI_Rec" size="15" class="tdCent" placeholder="dd/mm/yyyy" value="${fecRecaudacion}"/>
                <button type="button" id="btnBuscarRVI_Rec" name="btnBuscarRVI_Rec">BUSCAR</button>
            </div>
            <br/>
            <div >
                <table id="tbListDepositosRVI_Rec"></table>
                <div id="pTbListDepositosRVI_Rec"></div>
            </div>
        </div>
    </div>    
</div>
<input type="hidden" id="idFlujoRVI_Rec" name="idFlujoRVI_Rec" value="${flowExecutionUrl}">
<script>
    var isUsuarioSupervisor = '${isUsuarioEsSupervisor}';
    var fechaActual = '${fechaActual.getFecha()}';
    $(document).ready(function () {
        inicializar_rec_registrarVoucherInicial();        
    });
</script>