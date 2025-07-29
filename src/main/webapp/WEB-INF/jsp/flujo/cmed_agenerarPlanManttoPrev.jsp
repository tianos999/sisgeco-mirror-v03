<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="divGPMP">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all"> GENERAR PLAN DE MANTENIMIENTO PREVENTIVO</p>
            <hr/>
            <div id="resultadoGPMP" class="mensaje"><span class="lbinfo">Seleccione los par&aacute;metros </span></div>
            <hr/>
            <br/>
            <br/>
            <form id="frmGPMP" >
                <div align="left" class="w95"> <b>PAR&Aacute;METROS</b><hr></div><br>
                <table border="0" width="90%" align="center">
                    <thead>
                        <tr>
                            <th width="13%"></th><th width="32%"></th><th width="2%"></th><th width="20%"></th> <th width="33%"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td> <label for="txtIdProvinciaGPMP">PROVINCIA </label></td>
                            <td >
                                <input type="text" id="txtIdProvinciaGPMP" name="txtIdProvinciaGPMP" size="5" class="tdCent textUpper" maxlength="3"  />
                                <input type="text" id="txtDescProvinciaGPMP" name="txtDescProvinciaGPMP" size="22"  readonly />
                            </td>
                            <td></td>
                            <td colspan="2" rowspan="5" class="tdTop" >
                                <div id="tablaProvinciaDistritoGPMP" class="w100">                                            
                                </div> 
                            </td>
<!--                            <td><label for="txtIdSectorComercialGPMP">SECTOR COMER.</label></td>
                            <td>
                                <input type="text" id="txtIdSectorComercialGPMP" name="txtIdSectorComercialGPMP" size="5" class="tdCent textUpper" maxlength="3"  />
                                <input type="text" id="txtDescSectorComercialGPMP" name="txtDescSectorComercialGPMP" size="23"  readonly>
                            </td>-->
                        </tr>
                        <tr>
                            <td><label for="txtIdDistritoGPMP">DISTRITO</label></td>
                            <td>
                                <input type="text" id="txtIdDistritoGPMP" name="txtIdDistritoGPMP" size="5" class="tdCent textUpper" maxlength="3"  />
                                <input type="text" id="txtDescDistritoGPMP" name="txtDescDistritoGPMP" size="22"  readonly/>
                            </td>
                            <td ></td>
<!--                            <td><label for="txtIdZonaGPMP">ZONA(URBANIZACI&Oacute;N)</label></td>
                            <td>
                                <input type="text" id="txtIdZonaGPMP" name="txtIdZonaGPMP" size="5" class="tdCent textUpper" maxlength="3"  />
                                <input type="text" id="txtTipoZonaGPMP" name="txtTipoZonaGPMP" size="5" class="tdCent" readonly>
                                <input type="text" id="txtDescZonaGPMP" name="txtDescZonaGPMP" size="16"  readonly>
                            </td>-->
                        </tr>
                        <tr>
                            <td colspan="2" class="tdCent"><button type="button" id="btnAddDistritoGPMP" name="btnAddDistritoGPMP"  >AGREGAR</button></td>
                            <td></td>
                        </tr>
                        <tr>
                            <td><label for="txtIdCategoriaGPMP">CATEGOR&Iacute;A</label></td>
                            <td>
                                <input type="text" id="txtIdCategoriaGPMP" name="txtIdCategoriaGPMP" size="5" class="tdCent textUpper" maxlength="3"  />
                                <input type="text" id="txtDescCategoriaGPMP" name="txtDescCategoriaGPMP" size="23"  readonly>
                            </td>
                            <td></td>
<!--                            <td><label for="txtIdViaGPMP">V&Iacute;A(CALLE)</label></td>
                            <td>
                                <input type="text" id="txtIdViaGPMP" name="txtIdViaGPMP" size="5" class="tdCent textUpper" maxlength="10"  />
                                <input type="text" id="txtTipoViaGPMP" name="txtTipoViaGPMP" size="5" class="tdCent" readonly>
                                <input type="text" id="txtDescViaGPMP" name="txtDescViaGPMP" size="16"  readonly>
                            </td>-->
                        </tr>         
                        <tr><td colspan="3" class="h60px"></td></tr>
<!--                        <tr>
                            <td><label for="txtIdGrupoGPMP">GRUPO</label></td>
                            <td>
                                <input type="text" id="txtIdGrupoGPMP" name="txtIdGrupoGPMP" size="5" class="tdCent textUpper" maxlength="10"  />
                                <input type="text" id="txtDescGrupoGPMP" name="txtDescGrupoGPMP" size="23"  readonly>
                            </td>
                        </tr>-->
                    </tbody>
                </table>
                <br />
                <div align="left" class="w95"> <b>CRITERIOS PLAN DE MANTENIMIENTO CORRECTIVO  (MEDIDOR) </b><hr></div><br>
                <table border="0" width="90%" align="center">
                    <thead>
                        <tr>
                            <th width="35%"></th>
                            <th width="10%"></th>
                            <th width="2%"></th>
                            <th width="20%"></th>
                            <th width="32%"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><label for="cmbFechaContrtMayMesGPMP"> Fecha de Contrastaci&oacute;n mayor a (meses)</label></td>
                            <td><select id="cmbFechaContrtMayMesGPMP" name="cmbFechaContrtMayMesGPMP" >
                                    <option value="-1">Todos</option>
                                    <option value="1">1</option> <option value="2">2</option> <option value="3">3</option> <option value="4">4</option> <option value="5">5</option>
                                    <option value="6">6</option> <option value="7">7</option> <option value="8">8</option> <option value="9">9</option> <option value="10">10</option>
                                    <option value="11">11</option> <option value="12">12</option> <option value="13">13</option> <option value="14">14</option> <option value="15">15</option>
                                </select>
                            </td>
                            <td></td>
                            <td><label for="txtIdMarcaGPMP">Seg&uacute;n la marca</label></td>
                            <td>
                                <input type="text" id="txtIdMarcaGPMP" name="txtIdMarcaGPMP" size="5" class="tdCent textUpper" maxlength="3"  />
                                <input type="text" id="txtDescMarcaGPMP" name="txtDescMarcaGPMP" size="20"  readonly>
                            </td>
                        </tr>
                        <tr>
                            <td><label for="cmbFechaContrtMayAnioGPMP">Fecha de Instalaci&oacute;n mayor a (años)</label></td>
                            <td><select id="cmbFechaContrtMayAnioGPMP" name="cmbFechaContrtMayAnioGPMP" >
                                    <option value="-1">Todos</option>
                                    <option value="1">1</option> <option value="2">2</option> <option value="3">3</option> <option value="4">4</option> <option value="5">5</option>
                                    <option value="6">6</option> <option value="7">7</option> <option value="8">8</option> <option value="9">9</option> <option value="10">10</option>
                                    <option value="11">11</option> <option value="12">12</option> <option value="13">13</option> <option value="14">14</option> <option value="15">15</option>
                                </select>
                            </td>
                            <td></td>
                            <td> <label for="txtIdDiametroGPMP">Según el Di&aacute;metro </label></td>
                            <td>
                                <input type="text" id="txtIdDiametroGPMP" name="txtIdDiametroGPMP" size="5" class="tdCent textUpper" maxlength="3"  />
                                <input type="text" id="txtDescDiametroGPMP" name="txtDescDiametroGPMP" size="20"  readonly>
                            </td>
                        </tr>
                        <tr>
                            <td><label for="txtVolPromGPMP">Volumen Promedio >=</label></td>
                            <td><input type="text" name="txtVolPromGPMP" id="txtVolPromGPMP" size="8" maxlength="8" value="0"/> </td>
                            <td></td>
                            <td><label for="txtVolPromGPMP">N° M&aacute;ximo de medidores</label>
                            </td>
                            <td><input type="text" name="txtmaxNumGPMP" id="txtmaxNumGPMP" size="4" maxlength="4" /></td>
                        </tr>
                    </tbody>
                </table>
                <br />

                <div align="left" class="w95"> <b>RESULTADOS</b>  <hr></div><br>
                <table border="0" width="90%" align="center">
                    <tbody>
                        <tr>
                            <td >NUM. DE MEDIDORES: &nbsp; <input type="text" id="txtNumMedGPMP" name="txtNumMedGPMP" readonly size="5" maxlength="5" />
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div id="cargandoAHMGPMP" style="display:none; color: blue;">Procesando...</div>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div id="load_gifGPMP" ></div>
                            </td>
                        </tr>
                        <tr>
                            <td>

                            </td>
                        </tr>
                    </tbody>
                </table>
                <br>
                <div align="center">
                    <button type="button" id="btnResetGPMP" name="btnResetGPMP"  title="Reestablecer Valores " >NUEVO</button>
                    <button type="button" id="btnPrevioGPMP" name="btnPrevioGPMP"  title="Generar Previo " >Previo</button>
                    <button type="button" id="btnGrabarGPMP" name="btnGrabarGPMP"  title="Generar Plan de Mant. Preventivo">Generar</button>
                    <button type="button" id="btnRegresarGPMP" name="btnRegresarGPMP"  title="Regresar a la Pantalla Anterior" >Regresar</button>
                </div>
                <br />
            </form>
        </div>
    </div>
</div>
<div  id="dialog-GnrPManto_GPMP" title="Generar plan de mantenimiento preventivo">
</div>
<script type="text/javascript">

    saltoSiguiente("#cmbFechaContrtMayMesGPMP", "#cmbFechaContrtMayAnioGPMP");
    saltoSiguiente("#cmbFechaContrtMayAnioGPMP", "#txtVolPromGPMP");
    saltoSiguiente("#txtVolPromGPMP", "#txtIdMarcaGPMP");
    saltoSiguiente("#txtIdGrupoGPMP", "#txtIdSectorComercialGPMP");

    $(document).ready(function (){
        $("#btnResetGPMP").button();
        $("#btnPrevioGPMP").button(); 
        $("#btnGrabarGPMP").button(); 
        $("#btnRegresarGPMP").button();
        $("#btnAddDistritoGPMP").button();
        estilizaBoton("#btnResetGPMP", BTN.NUEVO);
        estilizaBoton("#btnPrevioGPMP",BTN.GENERAR);
        estilizaBoton("#btnGrabarGPMP", BTN.GUARDAR);
        estilizaBoton("#btnRegresarGPMP", BTN.ATRAS_REGRESAR);
        estilizaBoton("#btnAddDistritoGPMP", BTN.AGREGAR);
        crearTablaProvinciaDistritoGPMP();
        $("#btnResetGPMP").button("option","disabled",true);
        $("#btnGrabarGPMP").button("option","disabled",true);
         var dataAutoSeleccionaProvinciaDistrito = {
            listaProvincias : ${listaProvincias},
            usuarioProvincia:${usuarioProvincia},
            usuarioDistrito: ${usuarioDistrito},
            idCompProvincia : "#txtIdProvinciaGPMP",
            descCompProvincia : "#txtDescProvinciaGPMP",
            idCompDistrito : "#txtIdDistritoGPMP",
            descCompDistrito : "#txtDescDistritoGPMP",
            idCompSiguiente : "#btnAddDistritoGPMP",
            clickIguales : true
        }
        autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
        obtenerCategorias("#txtIdCategoriaGPMP","#txtDescCategoriaGPMP", "#cmbFechaContrtMayMesGPMP",null, true);
        /*cargaDataAutoComp(${listaProvincias}, "#txtIdProvinciaGPMP", "#txtDescProvinciaGPMP", "#txtIdDistritoGPMP",function(idProvincia){
            obtenerCategorias("#txtIdCategoriaGPMP","#txtDescCategoriaGPMP", "#cmbFechaContrtMayMesGPMP",null, true);
            obtenerDistritos(idProvincia, ${usuarioDistrito}, "#txtIdDistritoGPMP", "#txtDescDistritoGPMP", "#btnAddDistritoGPMP",function(idDistrito){
//                obtenerGrupos(idProvincia, idDistrito, "#txtIdGrupoGPMP", "#txtDescGrupoGPMP", "#txtIdSectorComercialGPMP",null,true);
//                obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorComercialGPMP", "#txtDescSectorComercialGPMP", "#txtIdZonaGPMP",null,true);
//                obtenerZonas(idProvincia, idDistrito, "#txtIdZonaGPMP", "#txtTipoZonaGPMP", "#txtDescZonaGPMP", "#txtIdViaGPMP", true);
//                obtenerVias(idProvincia, idDistrito, "#txtIdViaGPMP","#txtTipoViaGPMP", "#txtDescViaGPMP", "#cmbFechaContrtMayMesGPMP", true);
            },true);
            $("#txtIdDistritoGPMP").focus();
        });*/
        $("#txtIdProvinciaGPMP").focus();
        cargaDataAutoComp(agregaItemTodos(${listaMarca}),"#txtIdMarcaGPMP","#txtDescMarcaGPMP","#txtIdDiametroGPMP", null, null, null, function(){
            obtenerMarcasMedidor("#txtIdMarcaGPMP","#txtDescMarcaGPMP","#txtIdDiametroGPMP", true);
        });
        cargaDataAutoComp(agregaItemTodos(${listaDiametro}),"#txtIdDiametroGPMP","#txtDescDiametroGPMP","#txtmaxNumGPMP",null, null, "101");
        saltoSiguiente("#txtmaxNumGPMP","#btnPrevioGPMP",'num');
        
        crearDialogMensajeConfirmacion("#dialog-GnrPManto_GPMP", null, function(){
            $("#dialog-GnrPManto_GPMP").dialog('close');
            var data=new Object();
//            data.id_provincia=$("#txtIdProvinciaGPMP").val();
//            data.id_distrito=$("#txtIdDistritoGPMP").val();
            data.array_provincias=JSON.stringify($("#listProvinciaDistritoGPMP").getCol("idProvincia",true));
            data.array_distritos=JSON.stringify($("#listProvinciaDistritoGPMP").getCol("idDistrito",true));
            data.sector=/*$("#txtIdSectorComercialGPMP").val()*/0;
            data.zona=/*$("#txtIdZonaGPMP").val()*/0;
            data.via=/*$("#txtIdViaGPMP").val()*/0;
            data.grupo=/*$("#txtIdGrupoGPMP").val()*/-1;
            data.categoria=$("#txtIdCategoriaGPMP").val();
            data.marca=$("#txtIdMarcaGPMP").val();
            data.diametro=$("#txtIdDiametroGPMP").val();
            data.anio=$("#cmbFechaContrtMayAnioGPMP").val();
            data.mes=$("#cmbFechaContrtMayMesGPMP").val();
            data.promedio=$("#txtVolPromGPMP").val();
            data.cantidad=/*$("#txtmaxNumGPMP").val()*/$("#txtNumMedGPMP").val();
            ajaxGeneral("generarPlanMantenimientoPreventivoActual.htm", data, 
            function(){
                $("#load_gifGPMP").html(ajaxloadingProceso);
                $("#cargandoGPMP").css("display", "inline");
                $("#resultadoGPMP").html("");
            }, function(datar){
                ejecutarSuccessDefault(datar, function(msg,data){
                    $("#cargandoGPMP").css("display", "none");
                    $("#load_gifGPMP").html("");
                    $("#txtNumMedGPMP").val(data);
                    $("#resultadoGPMP").html(msg);
                    $("#btnGrabarGPMP").button("option","disabled",true);
                }, function(msg){
                    $("#cargandoGPMP").css("display", "none");
                    $("#load_gifGPMP").html("");
                    $("#txtNumMedGPMP").val(data);
                    $("#resultadoGPMP").html(msg);
                    $("#btnGrabarGPMP").button("option","disabled",true);
                        
                },function(msg){
                    $("#cargandoGPMP").css("display", "none");
                    $("#load_gifGPMP").html("");
                    $("#resultadoGPMP").html(msg);
                    $("#btnGrabarGPMP").button("option","disabled",true);
                });
                    
            }, function(a,b,c){
                $("#cargandoGPMP").css("display", "none");
                $("#load_gifGPMP").html("");
                $("#resultadoGPMP").html("Error de ingreso de data");
                $("#txtNumMedGPMP").val("");
                $("#btnGrabarGPMP").button("option","disabled",false);
            }, function(){
            });
        }, null, "Esta Seguro de Generar el Plan de Mantenimiento Preventivo", null, null);
    });

    $("#btnPrevioGPMP").click(function(){   
        var listProvDist= [];
        listProvDist = eval($("#listProvinciaDistritoGPMP").getGridParam('data'));
        if(listProvDist.length===0)            
        {
            $("#txtIdProvinciaGPMP").focus();
            setMensaje("#resultadoGPMP","NO SE HAN AGREGADO PROVINCIAS - DISTRITOS", 3 );
            return;
        }
        var compPlanManttoPrev = [
//            {id:"#txtIdProvinciaGPMP",descripcion:"PROVINCIA"},
//            {id:"#txtIdDistritoGPMP",descripcion:"DISTRITO"},
//            {id:"#txtIdSectorComercialGPMP",descripcion:"SECTOR_COMERCIAL"},
//            {id:"#txtIdZonaGPMP",descripcion:"ZONA"},
//            {id:"#txtIdViaGPMP",descripcion:"V&Iacute;A"},
//            {id:"#txtIdGrupoGPMP",descripcion:"GRUPO"},
            {id:"#txtIdCategoriaGPMP",descripcion:"CATEGOR&Iacute;A"},
            {id:"#txtIdMarcaGPMP",descripcion:"MARCA"},
            {id:"#txtIdDiametroGPMP",descripcion:"DI&Aacute;METRO"},
            {id:"#cmbFechaContrtMayAnioGPMP",descripcion:"AÑO"},
            {id:"#cmbFechaContrtMayMesGPMP",descripcion:"MES"},
            {id:"#txtVolPromGPMP",descripcion:"VOLUMEN"},
            {id:"#txtmaxNumGPMP",descripcion:"NUM_MAX_MEDIDORES"}];
        var mensaje = evaluarCamposVacios(compPlanManttoPrev);
        if($.trim(mensaje).length!=0) { $("#resultadoGPMP").html("<span class='lbFracaso'>CAMPOS FALTANTES : "+mensaje+"</span>"); return; }
       
        
        
        var vp=parseInt($("#txtVolPromGPMP").val());
        var cor=isNaN(vp) ? 0 : vp;
        $("#txtVolPromGPMP").val(cor);
        var data=new Object();
        data.array_provincias=JSON.stringify($("#listProvinciaDistritoGPMP").getCol("idProvincia",true));
        data.array_distritos=JSON.stringify($("#listProvinciaDistritoGPMP").getCol("idDistrito",true));
        data.sector=/*$("#txtIdSectorComercialGPMP").val()*/0;
        data.zona=/*$("#txtIdZonaGPMP").val()*/0;
        data.via=/*$("#txtIdViaGPMP").val()*/0;
        data.grupo=/*$("#txtIdGrupoGPMP").val()*/-1;
        data.categoria=$("#txtIdCategoriaGPMP").val();
        data.marca=$("#txtIdMarcaGPMP").val();
        data.diametro=$("#txtIdDiametroGPMP").val();
        data.anio=$("#cmbFechaContrtMayAnioGPMP").val();
        data.mes=$("#cmbFechaContrtMayMesGPMP").val();
        data.promedio=$("#txtVolPromGPMP").val();
        data.cantidad=$("#txtmaxNumGPMP").val();
        ajaxGeneral("obtenerNumMedidoresPlanMattoPreventivo.htm", data,
        function(){
            $("#load_gifGPMP").html(ajaxloadingProceso);
            $("#cargandoGPMP").css("display", "inline");
            $("#resultadoGPMP").html("");
        }, function(datar){
            ejecutarSuccessDefault(datar, function(msg,data){
                $("#cargandoGPMP").css("display", "none");
                $("#load_gifGPMP").html("");
                $("#txtNumMedGPMP").val(data);
                //$("div.divGPMP:select").attr('disabled', 'disabled');
                bloquearCombos_Prev(true);
                $("#btnPrevioGPMP").button("option","disabled",true);
                $("#btnResetGPMP").button("option","disabled",false);
                $("#btnGrabarGPMP").button("option","disabled",false);
                $("#btnGrabarGPMP").button("option","disabled",false);
                $("#btnResetGPMP").button("option","disabled",false);
                $("#btnAddDistritoGPMP").button("option","disabled",true);
                adco("#listProvinciaDistritoGPMP .btnatend",false);
                $("#resultadoGPMP").html(msg);
            }, function(msg){
                $("#resultadoGPMP").html(msg);
            }, function(){
            });
                    
        }, function(a,b,c){
            $("#cargando").css("display", "none");
            $("#load_gif").html("");
            $("#resultado").html("Error de ingreso de data");
            $("#resultado").css("display","inline");
            $("#txtNumMed").val("");
        }, function(){
            $("#cargandoGPMP").css("display", "none");
            $("#load_gifGPMP").html("");
            //$("#txtNumMedGPMP").val(datar);
        });
        
    });
    function bloquearCombos_Prev(boo){

        $("#txtIdProvinciaGPMP").attr('disabled', boo);
        $("#txtIdDistritoGPMP").attr('disabled', boo);
//        $("#txtIdSectorComercialGPMP").attr('disabled', boo);
//        $("#txtIdZonaGPMP").attr('disabled', boo);
//        $("#txtIdViaGPMP").attr('disabled', boo);
        $("#txtIdCategoriaGPMP").attr('disabled', boo);
//        $("#txtIdGrupoGPMP").attr('disabled', boo);
        $("#cmbFechaContrtMayMesGPMP").attr('disabled', boo);
        $("#txtIdMarcaGPMP").attr('disabled', boo);
        $("#cmbFechaContrtMayAnioGPMP").attr('disabled',boo);
        $("#txtIdDiametroGPMP").attr('disabled',boo);
        $("#txtVolPromGPMP").attr('disabled',boo);
    }
    $("#btnResetGPMP").click(function(){
        bloquearCombos_Prev(false);
        $("#resultadoGPMP").html("<span class='lbinfo'>Seleccione los par&aacute;metros </span>");
        $("#btnResetGPMP").button("option","disabled",true);
        $("#btnGrabarGPMP").button("option","disabled",true);
        $("#btnPrevioGPMP").button("option","disabled",false);
        $("#btnAddDistritoGPMP").button("option","disabled",false);        
        adco("#listProvinciaDistritoGPMP .btnatend",true);
    });
    $("#btnGrabarGPMP").click(function(){
        $("#dialog-GnrPManto_GPMP").dialog("open");        
    });
    $("#btnRegresarGPMP").click(function(){
        cargaDinamicoComercial("${flowExecutionUrl}","regresarplanesMantenimiento", "#div_Plan_Mant");
    });
    $("#btnAddDistritoGPMP").click(function(){        
        var compAddProvDist = [
            {id:"#txtIdProvinciaGPMP",descripcion:"PROVINCIA"},
            {id:"#txtIdDistritoGPMP",descripcion:"DISTRITO"}];
        var mensaje = evaluarCamposVacios(compAddProvDist);
        if($.trim(mensaje).length!=0) { $("#resultadoGPMP").html("<span class='lbFracaso'>CAMPOS FALTANTES : "+mensaje+"</span>"); return; }              
        addDistritoGPMP($('#txtIdProvinciaGPMP').val(),$("#txtDescProvinciaGPMP").val(),$("#txtIdDistritoGPMP").val(),$("#txtDescDistritoGPMP").val());
        $("#txtIdProvinciaGPMP").focus();
        $("#txtIdProvinciaGPMP").val("");
        $("#txtDescProvinciaGPMP").val("");
        $("#txtIdDistritoGPMP").val("");
        $("#txtDescDistritoGPMP").val("")
    });
    function crearTablaProvinciaDistritoGPMP(){
        $("#tablaProvinciaDistritoGPMP").html("<table id='listProvinciaDistritoGPMP' class='w100'></table><div id='plistProvinciaDistritoGPMP' class='w100'></div>");
        jQuery("#listProvinciaDistritoGPMP").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        caption: "PROVINCIAS - DISTRITOS AGREGADOS",
        width:375,                
        rowNum: 3,
        rowList: [3,5],
        rownumbers: true,
        colNames:['id','idProvincia','Provincia','idDistrito','Distrito', '<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel:[
        {
            name:'id',
            index:'id',
            key:true,
            hidden: true
        },
        {
            name:'idProvincia',
            index:'idProvincia',
            hidden: true
        },
        {
            name:'provincia',
            index:'provincia',
            width:15,
            align:'left'
        },
        {
            name:'idDistrito',
            index:'idDistrito',
            hidden: true
        },
        {
            name:'distrito',
            index:'distrito',
            width:15,
            align:'left'
        },

        {
            name:'btnEliminar',
            index:'btnEliminar', 
            width:3,
            align:'center'
        }
        ],
        pager: "#plistProvinciaDistritoGPMP",
        viewrecords: true,
        hidegrid: false,
        sortname: 'id'            
    });     
    $.addBtnImprimir("#listProvinciaDistritoGPMP");
}
function addDistritoGPMP(idProvincia,descProvincia,idDistrito,descDistrito){
    var tbProvinciaDistrito = getItemFromJQGRID("#listProvinciaDistritoGPMP", idProvincia+""+idDistrito);
    if(tbProvinciaDistrito !==null){
        $("#resultadoGPMP").html("<span class='lbFracaso'>NO SE ADMITE DUPLICIDAD DE DISTRITOS</span>");
        return;
    }
//    comprobar si ya esta agregado todos
    tbProvinciaDistrito=getItemFromJQGRID("#listProvinciaDistritoGPMP", idProvincia+"-1");
    if(tbProvinciaDistrito!=null){
        $("#resultadoGPMP").html("<span class='lbFracaso'>NO SE PUEDE AGREGAR EL DISTRITO DEBIDO A QUE TODOS EST\xc1 AGREGADO</span>");
        return;
    }
//    para el caso de todos los distritos
    if(idDistrito==-1){
        $("#resultadoGPMP").html("<span class='lbinfo2'>EN CASO EXISTA ALG\xdaN DISTRITO AGREGADO DE LA PROVINCIA SE ELIMINAR\xc1 PARA AGREGAR TODOS</span>");
        var arrayDistritos=obtenerDistDeProvTablaPD_GPMP(descProvincia);
        for(var i in arrayDistritos){
            eliminarRegistroTablaPD_GPMP(arrayDistritos[i].id, "listProvinciaDistritoGPMP");
        }
    }
     tbProvinciaDistrito ={};
            tbProvinciaDistrito.id= idProvincia+""+idDistrito;
            tbProvinciaDistrito.idProvincia=idProvincia;
            tbProvinciaDistrito.provincia=descProvincia;
            tbProvinciaDistrito.idDistrito=idDistrito;
            tbProvinciaDistrito.distrito= descDistrito;
            tbProvinciaDistrito.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btn_tbm_'"+tbProvinciaDistrito.id+" class='btnTr' onclick='eliminarRegistroTablaPD_GPMP(\u0022"+tbProvinciaDistrito.id+"\u0022,\u0022listProvinciaDistritoGPMP\u0022)' ><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
    $("#listProvinciaDistritoGPMP").addRowData( tbProvinciaDistrito.id,tbProvinciaDistrito,"last");   
    $("#listProvinciaDistritoGPMP").trigger('reloadGrid');            
}
function eliminarRegistroTablaPD_GPMP(id, listTabla){
    jQuery("#"+listTabla).delRowData(id); 
    $("#"+listTabla).trigger('reloadGrid');
}
function obtenerDistDeProvTablaPD_GPMP(provincia){
    var rpta=[];
    var arrayDistritos=$("#listProvinciaDistritoGPMP").getCol("provincia",true);
    for(var i in  arrayDistritos){
        if(arrayDistritos[i].value==provincia){
            rpta.push(arrayDistritos[i]);
        }
    }
    return rpta;
}
</script>