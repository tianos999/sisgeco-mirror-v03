<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divMantMetasZonalesMMZ_Ger">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE METAS ZONALES</p>
            <div class="w80">
                <b>(*) Periodo</b>&ensp;&ensp;
                <label for="txtMesMMZ_Ger">Mes</label>
                <input type="text" id="txtMesMMZ_Ger" name="txtMesMMZ_Ger" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')"/>&ensp;&ensp;
                <label for="txtAnioMMZ_Ger">A&ntilde;o</label>
                <input type="text" id="txtAnioMMZ_Ger" name="txtAnioMMZ_Ger" size="4" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')"/>&ensp;&ensp;
                <button type="button" id="btnBuscarMMZ_Ger" name="btnBuscarMMZ_Ger">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeMMZ_Ger" class="mensaje">
                <span class="lbinfo">INDIQUE EL PERIODO PARA CONSULTAR LAS METAS DE CADA ZONAL</span>
            </div>            
            <hr/>
            <br/>
            <div >
                <table id="tbMetasZonalesMMZ_Ger"></table>
                <div id="pTbMetasZonalesMMZ_Ger"></div>
            </div>
            <br/>
            <div class="tdCent">
                <button type="button" id="btnNuevoMMZ_Ger" name="btnNuevoMMZ_Ger">NUEVO</button>
                <button type="button" id="btnEditarMMZ_Ger" name="btnEditarMMZ_Ger">EDITAR</button>
                <button type="button" id="btnGuardarMMZ_Ger" name="btnGuardarMMZ_Ger">GUARDAR</button>
                <button type="button" id="btnCancelarMMZ_Ger" name="btnCancelarMMZ_Ger">CANCELAR</button>
            </div>
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaGuardarMMZ_Ger" ></div> 
<input type="hidden" id="txtHPeriodoMMZ_Ger" name="txtHPeriodoMMZ_Ger"/>
<input type="hidden" name="txtHIdFlujoMMZ_Ger" id="txtHIdFlujoMMZ_Ger" value="${flowExecutionUrl}" />
<input type="hidden" name="txtHAccionMMZ_Ger" id="txtHAccionMMZ_Ger"/>
<script type="text/javascript">
    var listasTO = {
        listaZonales: ${listaZonales}
    };
    var objPeriodo = {
        periodo:{ 
            mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
            anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
        },
        listaMes : JSON.parse('${listaMes}'),
        listaAnio: JSON.parse('${listaAnio}')
    }; 
    $(document).ready(function () {
        inicializar_ger_mantenimientoMetasZonales();        
    });
</script>