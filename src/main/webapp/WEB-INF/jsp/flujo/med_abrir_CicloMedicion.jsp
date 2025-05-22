<div class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRAR CICLOS DE MEDICI&Oacute;N</p>
        <div align="center" >
            <table  width="100%">
                <tr>
                    <td colspan="4" align="center"><hr /><div id="mensaje_ACM_Med" class="mensaje"  style="height: auto"><p class="lbinfo">ABRIR CICLOS DE MEDICI&Oacute;N</p></div><hr></td>
                </tr>
                <tr>
                    <td colspan="4" align="center">&nbsp;</td>
                </tr>
                <tr> <td colspan="2"><div align="left"><b>OPCIONES DE B&Uacute;SQUEDA</b></div>
                    </td>
                    <td colspan="2">
                        <div align="right" width="90%" >
                            <strong>PERIODO :</strong> 
                            <input type="text" id="mes_per_ACM_Med" name="mes_per_ACM_Med" value="${mes_per}" maxlength="3" size="3"  class="txtLabel " style="font-size: 11px;font-weight: bold;width: 16px;" disabled  />-<input type="text" id="anio_per_ACM_Med" name="anio_per_ACM_Med" value="${anio_per}" maxlength="4" size="4" class="txtLabel w20" style="font-size: 11px;font-weight: bold;" disabled />
                        </div>

                    </td>
                </tr>
                <tr> <td colspan="4"><div align="left"><b><hr></b></div>

                </tr> 
                <tr>
                    <td colspan="4"> 
                        <table width="90%" align="center">
                            <tr >

                                <td colspan="4" align="left" >
                                </td>


                            </tr>
                            <tr>
                                <td>PROVINCIA :</td>
                                <td>DISTRITO :</td>


                            </tr>

                            <tr>
                                <td>
                                    <input type="text" name="txt_id_Provincia_ACM_Med" id="txt_id_Provincia_ACM_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                                    <input type="text" name="txt_desc_Provincia_ACM_Med" id="txt_desc_Provincia_ACM_Med" maxlength="15" size="15" class="textUpper"  />
                                </td>

                                <td>
                                    <input type="text" name="txt_id_Distrito_ACM_Med" id="txt_id_Distrito_ACM_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                                    <input type="text" name="txt_desc_Distrito_ACM_Med" id="txt_desc_Distrito_ACM_Med" maxlength="15" size="15" class="textUpper" />
                                </td>
                                <td>
                                    <input type="button" name="btn_buscar_ACM_Med" id="btn_buscar_ACM_Med" value="BUSCAR CICLOS" />
                                </td>

                            </tr>

                        </table></td>
                </tr>

            </table>
            <br>           

            <div id="div_tabla_rutas_ACM_Med"  >
            </div>
            <div  >
                <table  width="87%">
                    <tr>
                        <td align="right"><input type="button" name="btn_chekear_todos_ACM_Med"  id="btn_chekear_todos_ACM_Med" value="Seleccionar Todos" />
                        </td>
                    </tr>
                </table>
            </div>

            <div width="100%">
                <table width="100%">
                    <tr>
                        <td ><br><div align="left"><b>CR&Iacute;TICAS POR:</b></div><hr><br></td>
                    </tr>
                    <tr>
                        <td >
                            <table  width="95%" align="center">

                                <tr>
                                    <td width="33%"><input type="checkbox" id="chk_atipicas_ACM_Med" name="chk_atipicas_ACM_Med" checked disabled />AT&Iacute;PICAS</td>
                                    <td><input type="checkbox" id="chk_arriba_abajo_ACM_Med" name="chk_arriba_abajo_ACM_Med"  /> ARRIBA Y DEBAJO DEL PROMEDIO    PORC:<input type="text" name="txt_id_Porc_ArrAbaj_ACM_Med" id="txt_id_Porc_ArrAbaj_ACM_Med" size="3" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car')" />%</td>
                                </tr>

                                <tr>
                                    <td valign="top"><input type="checkbox" id="chk_observaciones_ACM_Med"  name="chk_observaciones_ACM_Med"  />POR COD. OBSERVACION</td>
                                    <td  heigth="100">
                                        <div >
                                            <div id="div_tabla_Observaciones_ACM_Med"  >

                                            </div>

                                        </div> 
                                    </td>
                                </tr>


                                <tr>
                                    <td colspan="4" align="center"  >
                                        
                                    </td>
                                </tr>
                            </table>
                        </td>
                    </tr>


                </table>
            </div>

        </div>
    </div>
</div>
<div id="dialog-AbrirCicloMedicion_ACM_Med">
</div>


<script type="text/javascript">
    inicializar_med_abrir_CicloMedicion();
    $(document).ready(function(){
        after_ready_med_abrir_CicloMedicion(${listaProvincias_ACM},'${usuarioDistrito}');
    });
    
</script>


