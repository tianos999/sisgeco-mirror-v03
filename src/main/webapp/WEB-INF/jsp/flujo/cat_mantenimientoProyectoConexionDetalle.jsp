<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="cat_mantProyectoConexionDetalle" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">MANTENIMIENTO DE PROYECTO DE CONEXI&Oacute;N</p>
            <hr /><div id="divMensajeMPCD_Cat" class="mensaje "><span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span></div><hr />
            <table width="60%" cellspacing="5">
                <br/><caption style="width: 75%;"> <div align="left"> <b>DATOS DE PROYECTO DE CONEXI&Oacute;N</b></div><hr/></caption>
                <thead>
                    <tr><th class="w35"></th>
                        <th class="w65"></th></tr>
                </thead>
                <tbody>
                    <tr><td colspan="2"></td></tr>
                    <tr>
                        <td>(*)ID PROYECTO</td>
                        <td>
                            <input type="text" size="20" id="txtIdProyectoConexionMPCD_Cat" name="txtIdProyectoConexionMPCD_Cat" class="tdCent" disabled readonly/>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdTop">(*)NOMBRE PROYECTO</td>
                        <td>
                            <textarea type="text" id="txtNombreProyectoConexionMPCD_Cat" name="txtNombreProyectoConexionMPCD_Cat" rows="4" cols="53" maxlength="1024" class="textUpper"></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td>(*)PROVINCIA</td>
                        <td>
                            <input type="text" size="10" id="txtIdProvinciaMPCD_Cat" name="txtIdProvinciaMPCD_Cat" class="tdCent w15"/>
                            <input type="text" size="35" id="txtDescProvinciaMPCD_Cat" name="txtDescProvinciaMPCD_Cat" readonly class="w55"/>
                        </td>
                    </tr>               
                    <tr>
                        <td>(*)DISTRITO</td>
                        <td>
                            <input type="text" size="1" id="txtIdDistritoMPCD_Cat" name="txtIdDistritoMPCD_Cat" class="tdCent w15"/>
                            <input type="text" size="20" id="txtDescDistritoMPCD_Cat" name="txtDescDistritoMPCD_Cat" readonly class="w55"/>
                        </td>
                    </tr>                                                 
                    <tr>
                        <td>(*)FECHA INICIO</td>
                        <td>
                            <input type="text" size="25" id="txtFechaInicioMPCD_Cat" name="txtFechaInicioMPCD_Cat" class="tdCent" readonly/>
                        </td>
                    </tr>
                    <tr>
                        <td>(*)FECHA FIN</td>
                        <td>
                            <input type="text" size="25" id="txtFechaFinMPCD_Cat" name="txtFechaFinMPCD_Cat" class="tdCent" readonly/>
                        </td>
                    </tr>
                     <tr>
                        <td>(*)SERVICIO</td>
                        <td>
                            <input type="text" size="1" id="txtIdServicioMPCD_Cat" name="txtIdServicioMPCD_Cat" class="tdCent w15"/>
                            <input type="text" size="20" id="txtDescServicioMPCD_Cat" name="txtDescServicioMPCD_Cat" readonly class="w55"/>
                        </td>
                    </tr>
                    <tr>
                        <td>(*)ORIGEN DE LA CONEXI&Oacute;N</td>
                        <td>
                            <input type="text" size="1" id="txtIdOrigenConexionMPCD_Cat" name="txtIdOrigenConexionMPCD_Cat" class="tdCent w15"/>
                            <input type="text" size="20" id="txtDescOrigenConexionMPCD_Cat" name="txtDescOrigenConexionMPCD_Cat" readonly class="w55"/>
                        </td>
                    </tr>
                    <tr>
                        <td>(*)COSTO CONEX. AGUA</td>
                        <td>
                            <input type="text" size="15" id="txtCostoConexAguaMPCD_Cat" name="txtCostoConexAguaMPCD_Cat" class="tdDer" placeholder="000.00" disabled/>
                        </td>
                    </tr>
                    <tr>
                        <td>(*)COSTO CONEX. DESAG&Uuml;E</td>
                        <td>
                            <input type="text" size="15" id="txtCostoConexDesagueMPCD_Cat" name="txtCostoConexDesagueMPCD_Cat" class="tdDer" placeholder="000.00" disabled/>
                        </td>
                    </tr>
                    <tr><td colspan="2"></td></tr>
                    <tr>
                        <td colspan="2"><span class="lbinfo">(*) CAMPOS OBLIGATORIOS</span></td>
                    </tr>
                    <tr><td colspan="2"></td></tr>
                    <tr>

                        <td colspan="2" align="center">
                            <button type="button"  id="btnGuardarMPCD_Cat" name="btnGuardarMPCD_Cat" title="GUARDAR" >GUARDAR</button>
                            <button type="button"  id="btnDarBajaMPCD_Cat" name="btnDarBajaMPCD_Cat" title="DAR DE BAJA">DAR DE BAJA</button>
                            <button type="button"  id="btnRegresarMPCD_Cat" name="btnRegresarMPCD_Cat"  title="REGRESAR" >REGRESAR</button>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br/>
            <br/>
        </div>
    </div>
</div>
<div id="dialogNuevoMPCD_Cat"></div>
<div id="dialogDarBajaMPCD_Cat"></div>
<input type="hidden" name="idFlujoMPCD_Cat" id="idFlujoMPCD_Cat" value="${flowExecutionUrl}" />
<input type="hidden" name="txtHIdCorrProyectoConexionesMPCD_Cat" id="txtHIdCorrProyectoConexionesMPCD_Cat" value="-1" />

<script type="text/javascript">
    var datosMPCD_Cat = {
        idProvinciaSend: '${idProvinciaSend}',
        idDistritoSend: '${idDistritoSend}',
        listaProvincias: ${listaProvincias},
        listaOrigenConexionFisica: ${listaOrigenConexionFisica},
        listaTipoServicio: ${listaTipoServicio},
        toProyectoConexiones: ${toProyectoConexiones},
        usuarioProvincia: ${usuarioProvincia},
        usuarioDistrito: ${usuarioDistrito},
        usuarioZonal: '${usuarioZonal}'
    };
    inicializarMantenimientoProyectoConexionDetalle();
    $(document).ready(function() {        
        afterReadyMantenimientoProyectoConexionDetalle();
    });

</script>




