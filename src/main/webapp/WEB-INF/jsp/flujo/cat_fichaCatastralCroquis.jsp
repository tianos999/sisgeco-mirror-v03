<div style="width: 670px;margin-left: auto;margin-right: auto;">
    <div id="mensaje_div_croquis_FCC">
        <b>Dise&ntilde;ador de Croquis</b>
    </div>
    <div id="div_croquis_FCC" name="div_croquis_FCC" class="div_croquis">
        <table id="tbCroquis_FCC" name="tbCroquis_FCC" class="tbCroquis">
            <tbody>
                <tr>
                    <td style="border: 1px solid black;width: 70px;height: 40px;"></td>
                    <td style="border-top: 1px solid black;width: 90px;"></td>
                    <td style="border: 1px solid black;"></td>
                    <td style="border-top: 1px solid black;width: 90px;"></td>
                    <td style="border: 1px solid black;width: 70px;"></td>
                </tr>
                <tr>
                    <td style="border: 1px solid black;border-right: 0;border-top: 0;border-bottom: 0;height: 60px;"></td>
                    <td style="border: 0px solid black;"></td>
                    <td style=""></td>
                    <td style="border: 0px solid black;"></td>
                    <td style="border: 1px solid black;border-left: 0;border-top: 0;border-bottom: 0"></td>
                </tr>
                <tr>
                    <td style="border: 1px solid black;"></td>
                    <td style="border: 0px solid black;"></td>
                    <td style="border: 1px solid black;height: 200px;width: 390px">
                        <table>
                            <tr>
                                <td id="tdcentralFCC"></td>
                            </tr>
                        </table>
                    </td>
                    <td style="border: 0px solid black;"></td>
                    <td style="border: 1px solid black;"></td>
                </tr>
                <tr>
                    <td style="border: 1px solid black;border-right: 0;border-top: 0;border-bottom: 0;height: 60px;"></td>
                    <td style="border: 0px solid black;"></td>
                    <td style="border: 0px solid black;"></td>
                    <td style="border: 0px solid black;"></td>
                    <td style="border: 1px solid black;border-left: 0;border-top: 0;border-bottom: 0"></td>
                </tr>
                <tr>
                    <td style="border: 1px solid black;"></td>
                    <td style="border-bottom: 1px solid black;"></td>
                    <td style="border: 1px solid black;"></td>
                    <td style="border-bottom: 1px solid black;"></td>
                    <td style="border: 1px solid black;height: 40px;"></td>
                </tr>
            </tbody>
        </table>
    </div>
    <div>
        <p>
            <button id="btn_tb_predioFCC" class="btn_tb btn_tb_predio" onclick="fn_crear('predio','div_croquis_FCC','mensaje_div_croquis_FCC','croquismdFCC');" title="Predio" ></button>
            <button id="btn_tb_prediorefFCC" class="btn_tb btn_tb_predioref" onclick="fn_crear('predioref','div_croquis_FCC','mensaje_div_croquis_FCC','croquismdFCC');" title="Referencia"></button>
            <!--<button id="btn_tb_taguaFCC" class="btn_tb btn_tb_tagua" onclick="fn_crear('tagua','div_croquis_FCC','mensaje_div_croquis_FCC','croquismdFCC');" title="Agua" ></button>-->
            <!--<button id="btn_tb_tdesaFCC" class="btn_tb btn_tb_tdesa" onclick="fn_crear('tdesa','div_croquis_FCC','mensaje_div_croquis_FCC','croquismdFCC');" title="Desag&uuml;e" ></button>-->
            <button id="btn_tb_textoFCC" class="btn_tb btn_tb_texto" onclick="fn_crear('texto','div_croquis_FCC','mensaje_div_croquis_FCC','croquismdFCC');" title="Anotaci&oacute;n"></button>
            <!--<button id="btn_tb_distanciaFCC" class="btn_tb btn_tb_distancia" onclick="fn_crear('distancia','div_croquis_FCC','mensaje_div_croquis_FCC','croquismdFCC');" title="Distancia"></button>-->
        </p>
    </div>
    <div style="position:absolute;top: -1000px;" id="croquismdFCC">
        <ul>
            <li id="eliminar"><img src="resources/imagenes/croquis/delete16x16.png" alt="Eliminar" />Eliminar</li>
        </ul>
    </div>
    <!--<button id="btn_confirmar_croquisFCC" class="" hidden="">limpiar</button>-->
    <!--<div>
        <button onclick="fn_ver_png(true);">Ver Imagen PNG 1</button>
        <button onclick="fn_ver_png(false);">Ver Imagen PNG 2</button>
    </div>    -->
    
    <!--<div id="div_salidaFCC" style="position: absolute;left: 720px;top: 0px;"></div>-->
    <div id="div_salida_to_bd_base64_FCC" style="display: none;"></div>
</div>
