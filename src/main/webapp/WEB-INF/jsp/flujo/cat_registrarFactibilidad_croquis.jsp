<div style="width: 670px;margin-left: auto;margin-right: auto;">
    <div id="mensaje_div_croquis">
        <b>Dise&ntilde;ador de Croquis</b>
    </div>
    <div id="div_croquis" class="div_croquis">
        <table id="tbCroquis" class="tbCroquis">
            <tbody>
                <tr>
                    <td style="border: 1px solid blue;width: 70px;height: 40px;"></td>
                    <td style="border-top: 1px solid blue;width: 90px;"></td>
                    <td style="border: 1px solid blue;"></td>
                    <td style="border-top: 1px solid blue;width: 90px;"></td>
                    <td style="border: 1px solid blue;width: 70px;"></td>
                </tr>
                <tr>
                    <td style="border: 1px solid blue;border-right: 0;border-top: 0;border-bottom: 0;height: 60px;"></td>
                    <td style="border: 0px solid blue;"></td>
                    <td style=""></td>
                    <td style="border: 0px solid blue;"></td>
                    <td style="border: 1px solid blue;border-left: 0;border-top: 0;border-bottom: 0"></td>
                </tr>
                <tr>
                    <td style="border: 1px solid blue;"></td>
                    <td style="border: 0px solid blue;"></td>
                    <td style="border: 1px solid blue;height: 200px;width: 390px">
                        <table>
                            <tr>
                                <td id="tdcentral"></td>
                            </tr>
                        </table>
                    </td>
                    <td style="border: 0px solid blue;"></td>
                    <td style="border: 1px solid blue;"></td>
                </tr>
                <tr>
                    <td style="border: 1px solid blue;border-right: 0;border-top: 0;border-bottom: 0;height: 60px;"></td>
                    <td style="border: 0px solid blue;"></td>
                    <td style="border: 0px solid blue;"></td>
                    <td style="border: 0px solid blue;"></td>
                    <td style="border: 1px solid blue;border-left: 0;border-top: 0;border-bottom: 0"></td>
                </tr>
                <tr>
                    <td style="border: 1px solid blue;"></td>
                    <td style="border-bottom: 1px solid blue;"></td>
                    <td style="border: 1px solid blue;"></td>
                    <td style="border-bottom: 1px solid blue;"></td>
                    <td style="border: 1px solid blue;height: 40px;"></td>
                </tr>
            </tbody>
        </table>
    </div>
    <div>
        <p>
            <button id="btn_tb_predio" class="btn_tb btn_tb_predio" onclick="fn_crear('predio','div_croquis','mensaje_div_croquis','croquismd');" title="Predio" ></button>
            <button id="btn_tb_predioref" class="btn_tb btn_tb_predioref" onclick="fn_crear('predioref','div_croquis','mensaje_div_croquis','croquismd');" title="Referencia"></button>
            <button id="btn_tb_tagua" class="btn_tb btn_tb_desactivado btn_tb_tagua" onclick="fn_crear('tagua','div_croquis','mensaje_div_croquis','croquismd');" title="Agua" disabled=""></button>
            <button id="btn_tb_tdesa" class="btn_tb btn_tb_desactivado btn_tb_tdesa" onclick="fn_crear('tdesa','div_croquis','mensaje_div_croquis','croquismd');" title="Desag&uuml;e" disabled=""></button>
            <button id="btn_tb_texto" class="btn_tb btn_tb_texto" onclick="fn_crear('texto','div_croquis','mensaje_div_croquis','croquismd');" title="Anotaci&oacute;n"></button>
            <button id="btn_tb_distancia" class="btn_tb btn_tb_distancia" onclick="fn_crear('distancia','div_croquis','mensaje_div_croquis','croquismd');" title="Distancia"></button>
        </p>
    </div>
    <div style="position:absolute;top: -1000px;" id="croquismd">
        <ul>
            <li id="eliminar"><img src="resources/imagenes/croquis/delete16x16.png" alt="Eliminar" />Eliminar</li>
        </ul>
    </div>
    <button id="btn_confirmar_croquis" class="" hidden="">limpiar</button>
    <!--<div>
        <button onclick="fn_ver_png(true);">Ver Imagen PNG 1</button>
        <button onclick="fn_ver_png(false);">Ver Imagen PNG 2</button>
    </div>    -->
    
    <div id="div_salida" style="position: absolute;left: 720px;top: 0px;"></div>
    <div id="div_salida_to_bd_base64" style="display: none;"></div>
</div>
