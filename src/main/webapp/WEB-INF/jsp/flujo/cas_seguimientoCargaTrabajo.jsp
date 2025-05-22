<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divSegumientoCargaTrabajoSCT_Cas">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SEGUIMIENTO CARGA DE TRABAJO</p>
            <div>
                <table class="w100">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdProvinciaSCT_Cas">(*) Provincia</label></td>
                            <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdDistritoSCT_Cas">(*) Distrito</label></td>
                            <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdAreaSCT_Cas">(*) &Aacute;rea</label></td>
                            <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdAreaSCT_Cas">Acci&oacute;n</label></td>
                            <td>&ensp;&ensp;&ensp;&ensp;<label for="txtFechaSCT_Cas">(*) Fecha</label></td>
                            <td></td>
                        </tr>
                        <tr>
                            <td class="tdCent">
                                <input type="text" id="txtIdProvinciaSCT_Cas" name="txtIdProvinciaSCT_Cas" size="2" class="tdCent"/>
                                <input type="text" id="txtDescProvinciaSCT_Cas" name="txtDescProvinciaSCT_Cas" size="10" readonly disabled/>
                            </td>
                            <td class="tdCent">
                                <input type="text" id="txtIdDistritoSCT_Cas" name="txtIdDistritoSCT_Cas" size="2" class="tdCent"/>
                                <input type="text" id="txtDescDistritoSCT_Cas" name="txtDescDistritoSCT_Cas" size="10" readonly disabled/>
                            </td>
                            <td class="tdCent">
                                <input type="text" id="txtIdAreaSCT_Cas" name="txtIdAreaSCT_Cas" size="2" class="tdCent"/>
                                <input type="text" id="txtDescAreaSCT_Cas" name="txtDescAreaSCT_Cas" size="10" readonly disabled/>
                            </td>
                            <td class="tdCent">
                                <input type="text" id="txtIdAcionSCT_Cas" name="txtIdAcionSCT_Cas" size="2" class="tdCent"/>
                                <input type="text" id="txtDescAccionSCT_Cas" name="txtDescAccionSCT_Cas" size="17" readonly disabled/>
                            </td>
                            <td class="tdCent"><input type="text" id="txtFechaSCT_Cas" name="txtFechaSCT_Cas" class="tdCent" size="10" maxlength="10" placeholder="dd/mm/yyyy"/></td>
                            <td><button type="button" id="btnBuscarSCT_Cas" name="btnBuscarSCT_Cas">BUSCAR</button></td>
                        </tr>
                </table>
            </div>
            <hr/>
            <div id="mensajeSCT_Cas" class="mensaje">
                <span class="lbinfo">INDIQUE LOS PAR&Aacute;METROS DE B&Uacute;SQUEDA PARA DAR SEGUIMIENTO</span>
            </div>
            <hr/>
            <br/>
            <div >
                <table id="tbSeguimientoCargaTrabajoSCT_Cas">
                </table>
                <div id="pTbSeguimientoCargaTrabajoSCT_Cas"></div>
            </div>
        </div>
    </div>    
</div>
<input type="hidden" id="idFlujoSCT_Cas" name="idFlujoSCT_Cas" value="${flowExecutionUrl}">
<input type="hidden" id="txtHIdProvinciaBusqSCT_Cas" name="txtHIdProvinciaBusqSCT_Cas" value="${idProvinciaBusq}"/>
<input type="hidden" id="txtHIdDistritoBusqSCT_Cas" name="txtHIdDistritoBusqSCT_Cas" value="${idDistritoBusq}"/>
<input type="hidden" id="txtHIdAreaSCT_Cas" name="txtHIdAreaSCT_Cas" value="${idArea}"/>
<input type="hidden" id="txtHDescAreaSCT_Cas" name="txtHDescAreaSCT_Cas"/>
<input type="hidden" id="txtHIdAccionSCT_Cas" name="txtHIdAccionSCT_Cas" value="${idAccion}"/>
<input type="hidden" id="txtHDescAccionSCT_Cas" name="txtHDescAccionSCT_Cas"/>
<input type="hidden" id="txtHFechaSCT_Cas" name="txtHFechaSCT_Cas" value="${fecha}"/>
<script type="text/javascript">
    var listasTO = {
        listaProvincias: ${listaProvinciasUsuario},
        listaAreas: ${listaSistemasCAS},
        listaAcciones: JSON.parse('${listaAccionesOcurrenciasCAS}')
    };
    var usuarioProvincia = '${usuarioProvincia}';
    var usuarioDistrito = '${usuarioDistrito}';
    var fechaActual = '${fechaActual.getFecha()}';
    $(document).ready(function () {
        inicializar_cas_seguimientoCargaTrabajo();        
    });
</script>