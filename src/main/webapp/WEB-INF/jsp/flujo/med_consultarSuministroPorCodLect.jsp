<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="consultarSumiPorCodMedatral">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR SUMINISTRO POR C&Oacute;DIGO DE LECTURA</p>                        
            <input  type="radio" id="radConsulProvDistCSCL_Med" checked name="radOpcionCSCL_Med"><label for="radConsulProvDistCSCL_Med">CONSULTAR POR PROVINCIA Y DISTRITO</label>
            <input  type="radio" id="radConsulPeriodoCSCL_Med" name="radOpcionCSCL_Med"><label for="radConsulPeriodoCSCL_Med">CONSULTAR POR PERIODO</label>
            <p></p>
            <hr><div id="msjConsultarSumPorCodLect" class="mensaje" ><span class="lbinfo"></span></div><hr>
            <br>
            <div class="w95" align="left" ><strong><div id="tituloCSCL_Med"></div></strong><hr></div>
            <p></p>
            <div id="divConsulta1CSCL_Med">
                <table class="w90" align="center" cellspacing="4" id="divConsulta1CSCL_Med">
                     <tr>
                        <td class="w90">
                            <div id="divPeriodoLecturaCSCL_Med" class="inLine" align="center">
                                <strong>PERIODO</strong>
                                (*)MES 
                                <input id="txt_id_mesPeriodoCSCL_Med" name="txt_id_mesPeriodoCSCL_Med"  size="5"  class="textUpper tdCent" >
                                <input id="txt_desc_mesPeriodoCSCL_Med" name="txt_desc_mesPeriodoCSCL_Med" class="w20 textUpper " readonly>  
                                (*)AÑO
                                <input id="txt_id_anioPeriodoCSCL_Med" name="txt_id_anioPeriodoCSCL_Med"  size="5"  class="textUpper tdCent" >
                                <input id="txt_desc_anioPeriodoCSCL_Med" name="txt_desc_anioPeriodoCSCL_Med" class="w20 textUpper " readonly>    
                            </div>
                        </td> 
                    </tr>
                    <tr>
                        <td class="w90">
                            PROVINCIA 
                            <input type="text" id="txtIdProvinciaCSCL_Med" size="5" class="tdCent rstConsultarOp1CSCL_Med" name="txtIdProvinciaCSCL_Med" />
                            <input type="text" id="txtDescProvinciaCSCL_Med" size="10" class="tdCent rstConsultarOp1CSCL_Med" name="txtDescProvinciaCSCL_Med" readonly/>
                            DISTRITO
                            <input type="text" id="txtIdDistritoCSCL_Med" size="5" class="tdCent rstConsultarOp1CSCL_Med" name="txtDistritoCSCL_Med" />
                            <input type="text" id="txtDescDistritoCSCL_Med" size="10" class="tdCent rstConsultarOp1CSCL_Med" name="txtDescDistritoCSCL_Med" readonly/>
                            CICLO 
                            <input type="text" id="txtIdCicloCSCL_Med" size="5" class="tdCent rstConsultarOp1CSCL_Med" name="txtIdCicloCSCL_Med" />
                            <input type="text" id="txtDescCicloCSCL_Med" size="10" class="tdCent rstConsultarOp1CSCL_Med" name="txtDescCicloCSCL_Med" readonly/>
                        </td>
                    </tr>
                </table>
            </div>
            <p></p>
            <div id="divConsulta2CSCL_Med">
                <table class="w50" align="center" cellspacing="5" >
                    <tr>
                        <td ><input type="checkbox" id="chkRangoCSCL_Med" name="chkRangoCSCL_Med">
                            <label for="chkRangoCSCL_Med">RANGO</label></td>
                        <td class="ocul"><strong>INICIO</strong></td>
                        <td >AÑO <input type="text" id="txtAnioIniCSCL_Med" size="8" maxlength="4"class="tdCent rstConsultarOp2CSCL_Med" name="txtAnioIniCSCL_Med" /></td>
                        <td >MES<input type="text" id="txtMesIniCSCL_Med" size="8" maxlength="4"class="tdCent rstConsultarOp2CSCL_Med" name="txtMesIniCSCL_Med" /></td>
                    </tr>
                    <tr class="ocul"><td></td>
                        <td ><strong>FIN</strong</td>
                        <td >AÑO <input type="text" id="txtAnioFinCSCL_Med"maxlength="4" size="8" class="tdCent rstConsultarOp3CSCL_Med" name="txtAnioFinCSCL_Med" /></td>
                        <td >MES<input type="text" id="txtMesFinCSCL_Med"maxlength="4" size="8" class="tdCent rstConsultarOp3CSCL_Med" name="txtMesFinCSCL_Med" /></td>
                    </tr>
                    <tr><td><p></p></td></tr>
                </table>  
            </div>
            <input type="hidden" id="hddOpConsultaCSCL_Med" name="hddOpConsultaCSCL_Med">
            <div align="center"> <button type="button" id="btnBuscarCSCL_Med" name="btnBuscarCSCL_Med" title="BUSCAR " >Buscar Suministros</button></div>
            <p></p>
            <div id="divTablaSuministroCSCL_Med"></div>
        </div>
    </div>
    <script type="text/javascript">
        inicializar_med_consultarSuministroPorCodLect();
        $(document).ready(function(){
            after_ready_med_consultarSuministroPorCodLect(${listaAnio},${listaMes},${listaProvincias},
            ${usuarioProvincia},'${usuarioDistrito}','${usuarioZonal}');            
        });
    </script>