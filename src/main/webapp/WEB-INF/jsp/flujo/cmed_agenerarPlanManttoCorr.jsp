<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">GENERAR PLAN DE MANTENIMIENTO CORRECTIVO</p>
        <hr/><div id="resultadoGPMC" class="mensaje" ><span class="lbinfo">Seleccione los par&aacute;metros de b&uacute;squeda</span></div>
        <hr>
        <br>
        <br>
        <div align="left" class="w95"><b>PAR&Aacute;METROS</b><hr/></div><br>
        <table border="0" width="90%" align="center">
            <thead>
                <tr>
                    <th width="13%"></th><th width="33%"></th><th width="1%"></th><th width="20%"></th><th width="33%"></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td> <label for="cmbProvinciaGPMC">PROVINCIA </label></td>
                    <td>
                        <input type="text" id="txtIdProvinciaGPMC" name="txtIdProvinciaGPMC" size="5" class="tdCent" maxlength="3"  />
                        <input type="text" id="txtDescProvinciaGPMC" name="txtDescProvinciaGPMC" size="25"  readonly>
                    </td>
                    <td></td>
                    <td colspan="2" rowspan="5" class="tdTop" >
                        <div id="tablaProvinciaDistritoGPMC" class="w100">                                            
                        </div> 
                    </td>
                    <!--<td><label for="cmbSectComercialGPMC">SECTOR COMER.</label></td>
                    <td>
                        <input type="text" id="txtIdSectorComercialGPMC" name="txtIdSectorComercialGPMC" size="5" class="tdCent" maxlength="3"  />
                        <input type="text" id="txtDescSectorComercialGPMC" name="txtDescSectorComercialGPMC" size="25"  readonly />
                    </td>-->
                </tr>
                <tr>
                    <td><label for="cmbDistritoGPMC">DISTRITO</label></td>
                    <td>
                        <input type="text" id="txtIdDistritoGPMC" name="txtIdDistritoGPMC" size="5" class="tdCent" maxlength="3"  />
                        <input type="text" id="txtDescDistritoGPMC" name="txtDescDistritoGPMC" size="25"  readonly />
                    </td>
                    <td></td>
                    <!--<td><label for="cmbZonaGPMC">ZONA(URBANIZACI&Oacute;N)</label></td>
                    <td>
                        <input type="text" id="txtIdZonaGPMC" name="txtIdZonaGPMC" size="5" class="tdCent" maxlength="3"  />
                        <input type="text" id="txtTipoZonaGPMC" name="txtTipoZonaGPMC" size="5" class="tdCent" readonly>
                        <input type="text" id="txtDescZonaGPMC" name="txtDescZonaGPMC" size="18"  readonly>
                    </td>-->
                </tr>
                <tr>
                    <td colspan="2" class="tdCent"><button type="button" id="btnAddDistritoGPMC" name="btnAddDistritoGPMC"  >AGREGAR</button></td>
                    <td></td>
                </tr>
                <tr>
                    <td><label for="cmbCategoriaGPMC">CATEGOR&Iacute;A</label></td>
                    <td>
                        <input type="text" id="txtIdCategoriaGPMC" name="txtIdCategoriaGPMC" size="5" class="tdCent" maxlength="3"  />
                        <input type="text" id="txtDescCategoriaGPMC" name="txtDescCategoriaGPMC" size="25"  readonly>
                    </td>
                    <td></td>
                    <!--<td><label for="cmbViaGPMC">V&Iacute;A(CALLE)</label></td>
                    <td>
                        <input type="text" id="txtIdViaGPMC" name="txtIdViaGPMC" size="5" class="tdCent" maxlength="3"  />
                        <input type="text" id="txtTipoViaGPMC" name="txtTipoViGPMC" size="5" class="tdCent" readonly>
                        <input type="text" id="txtDescViaGPMC" name="txtDescViaGPMC" size="18"  readonly>
                    </td>-->
                </tr>
                <tr><td colspan="3" class="h60px"></td></tr>
                <!--<tr>
                    <td><label for="cmbGrupoGPMC">GRUPO</label></td>
                    <td>
                        <input type="text" id="txtIdGrupoGPMC" name="txtIdGrupoGPMC" size="5" class="tdCent" maxlength="3"  />
                        <input type="text" id="txtDescGrupoGPMC" name="txtDescGrupoGPMC" size="25"  readonly>
                    </td>
                </tr>-->
            </tbody>
        </table>  
        <br />
        <div align="left" class="w95"><b>CRITERIOS PLAN DE MANTENIMIENTO</b><hr></div><br>
        <table border="0" align="center"  width="90%">
            <thead>
                <tr>
                    <th width="30%"></th><th width="25%"></th><th width="5%"></th><th width="5%"></th><th width="35%"></th>
                </tr>
            </thead>
            <tbody>
                <tr>
<!--                    <td><label for="cmbMedProbSubGPMC">MEDIDORES CON PROBABILIDAD DE SUBREGISTRO(%)</label></td>-->
                    <td><label for="cmbFechaContrtMayAnioGPMC">FECHA DE INSTALACI&oacute;N MAYOR A (AÑOS)</label></td>
                    <td>
                        <!--<input type="text" id="txtIdTipoAnalisisGPMC" name="txtIdTipoAnalisisGPMC" size="5" class="tdCent" maxlength="3"  />
                        <input type="text" id="txtDescTipoAnalisisGPMC" name="txtDescTipoAnalisisGPMC" size="15"  readonly />-->
                        <select id="cmbFechaContrtMayAnioGPMC" name="cmbFechaContrtMayAnioGPMC" >
                            <option value="-1">Todos</option>
                            <option value="3">3</option> <option value="4">4</option> <option value="5">5</option>
                            <option value="6">6</option> <option value="7">7</option> <option value="8">8</option> <option value="9">9</option> <option value="10">10</option>
                            <option value="11">11</option> <option value="12">12</option> <option value="13">13</option> <option value="14">14</option> <option value="15">15</option>
                        </select>
                    </td>
                    <td></td>
                    <td> <input type="checkbox" id="chkMedRecCliGPMC" name="chkMedRecCliGPMC"  /> </td>
                    <td><label for="chkMedRecCliGPMC" >MEDIDORES CON RECLAMO DE CLIENTES</label></td>
                </tr>                    
            </tbody>
        </table>
        <br />
        <div align="left" class="w95"><b>RESULTADOS</b><hr></div><br>
        <table border="0" align="center" width="90%">
            <tbody>
                <tr>
                    <td>NUM. DE MEDIDORES &nbsp;
                        <input type="text" name="txtNumMedGPMC" id="txtNumMedGPMC" readonly size="5" maxlength="5" />
                    </td>
                </tr>
                <tr>
                    <td>
                        <div id="cargandoAHMGPMC" style="display:none; color: blue;">Procesando...</div>
                    </td>
                </tr>
                <tr>
                    <td>
                        <div id="load_gifGPMC" ></div>
                    </td>
                </tr>
                <tr><td> </td> </tr>
            </tbody>
        </table>
        <br />
        <div align="center">
            <button type="button" id="btnResetGPMC" name="btnResetGPMC" title="Reestablecer valores"   >NUEVO</button>
            <button type="button" id="btnPrevioGPMC" name="btnPrevioGPMC" title="Generar previo"  >Previo</button>
            <button type="button" id="btnGrabarGPMC" name="btnGrabarGPMC"  title="Grabar plan de mantenimiento" >GUARDAR</button>
            <button type="button" id="btnRegresarGPMC" name="btnRegresarGPMC" title="Regresar a la pantalla anterior" >regresar</button>
        </div>
        <br />
    </div>
</div>
<div  id="dialog-GnrPManto_GPMC" title="Generar plan de mantenimiento correctivo">
</div>
<script type="text/javascript">
    $("#cmbMedProbSubGPMC").keypress(function(event){if(event.which==13){$("#chkMedRecCliGPMC").focus();return false;}});
    $("#chkMedRecCliGPMC").keypress(function(event){if(event.which==13){$("#btnPrevioGPMC").focus();return false;}});
    $("#btnPrevioGPMC").keypress(function(event){if(event.which==13){$("#btnPrevioGPMC").click();return false;}});
    
    $(document).ready(function (){
        $("#btnResetGPMC").button(); 
        $("#btnPrevioGPMC").button(); 
        $("#btnGrabarGPMC").button();  
        $("#btnRegresarGPMC").button();
        $("#btnAddDistritoGPMC").button();
        estilizaBoton("#btnResetGPMC", BTN.NUEVO);
        estilizaBoton("#btnPrevioGPMC", BTN.GENERAR);
        estilizaBoton("#btnGrabarGPMC", BTN.GUARDAR);
        estilizaBoton("#btnRegresarGPMC", BTN.ATRAS_REGRESAR);
        estilizaBoton("#btnAddDistritoGPMC", BTN.AGREGAR);
        crearTablaProvinciaDistritoGPMC();
        $("#btnResetGPMC").button("option","disabled",true);
        $("#btnGrabarGPMC").button("option","disabled",true);
        var dataAutoSeleccionaProvDist = {
            listaProvincias : ${listaProvincias},
            usuarioProvincia:${usuarioProvincia},
            usuarioDistrito: ${usuarioDistrito},
            idCompProvincia : "#txtIdProvinciaGPMC",
            descCompProvincia : "#txtDescProvinciaGPMC",
            idCompDistrito : "#txtIdDistritoGPMC",
            descCompDistrito : "#txtDescDistritoGPMC",
            idCompSiguiente : "#btnAddDistritoGPMC",
            clickIguales : true
        }
        autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvDist);
        /*cargaDataAutoComp(${listaProvincias}, "#txtIdProvinciaGPMC", "#txtDescProvinciaGPMC", "#txtIdDistritoGPMC",function(idProvincia){
            obtenerDistritos(idProvincia, ${usuarioDistrito}, "#txtIdDistritoGPMC", "#txtDescDistritoGPMC", "#txtIdCategoriaGPMC",function(idDistrito){
                obtenerGrupos(idProvincia, idDistrito, "#txtIdGrupoGPMC", "#txtDescGrupoGPMC", "#txtIdSectorComercialGPMC",null,true);
                obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorComercialGPMC", "#txtDescSectorComercialGPMC", "#txtIdZonaGPMC",null,true);
                obtenerZonas(idProvincia, idDistrito, "#txtIdZonaGPMC", "#txtTipoZonaGPMC", "#txtDescZonaGPMC", "#txtIdViaGPMC");
                obtenerVias(idProvincia, idDistrito, "#txtIdViaGPMC","#txtTipoViaGPMC", "#txtDescViaGPMC", "#txtIdTipoAnalisisGPMC");
            },true);            
        });*/
        obtenerCategorias("#txtIdCategoriaGPMC","#txtDescCategoriaGPMC", "#cmbFechaContrtMayAnioGPMC",null, true);        
        saltoSiguiente("#cmbFechaContrtMayAnioGPMC", "#chkMedRecCliGPMC");
        saltoSiguiente("#chkMedRecCliGPMC", "#btnPrevioGPMC");
//        cargaDataAutoComp(${listaTipoAnalisis}, "#txtIdTipoAnalisisGPMC", "#txtDescTipoAnalisisGPMC", "#chkMedRecCliGPMC",null, null, "2001");
        crearDialogMensajeConfirmacion("#dialog-GnrPManto_GPMC", null, function(){
            $("#dialog-GnrPManto_GPMC").dialog('close');
            var data =new Object();        
            /*data.id_provincia=$("#txtIdProvinciaGPMC").val();
            data.id_distrito=$("#txtIdDistritoGPMC").val();*/
            data.array_provincias=JSON.stringify($("#listProvinciaDistritoGPMC").getCol("idProvincia",true));
            data.array_distritos=JSON.stringify($("#listProvinciaDistritoGPMC").getCol("idDistrito",true));
            /*data.sector=$("#txtIdSectorComercialGPMC").val();
            data.zona=$("#txtIdZonaGPMC").val();
            data.via=$("#txtIdViaGPMC").val();
            data.grupo=$("#txtIdGrupoGPMC").val();*/
            data.categoria=$("#txtIdCategoriaGPMC").val();
//            data.probabilidad=$("#cmbMedProbSubGPMC").val();
            data.anio=$("#cmbFechaContrtMayAnioGPMC").val();
            data.flag_reclamo=$("#chkMedRecCliGPMC").is(':checked');
            data.cantidad=$("#txtNumMedGPMC").val();

            ajaxGeneral("generarPlanMantenimientoCorrectivoActual.htm", data, 
            function(){
                $("#load_gifGPMC").html(ajaxloadingProceso);
                $("#cargandoGPMC").css("display", "inline");
                $("#resultadoGPMC").html("");
            }, function(datar){
                ejecutarSuccessDefault(datar,function(msg,data){
                    $("#cargandoGPMC").css("display", "none");
                    $("#load_gifGPMC").html("");
                    $("#txtNumMedGPMC").val(data);
                    $("#resultadoGPMC").html(msg);
                    $("#btnGrabarGPMC").button("disable");
                },function(msg){
                    $("#cargandoGPMC").css("display", "none");
                    $("#load_gifGPMC").html("");
                    $("#txtNumMedGPMC").val(data);
                    $("#resultadoGPMC").html(msg);
                    $("#btnGrabarGPMC").button("disable");
                },function(){
                      $("#cargandoGPMP").css("display", "none");
                      $("#load_gifGPMP").html("");
                      $("#resultadoGPMP").html(msg);
                      $("#btnGrabarGPMC").button("disable");
                });
            }, function(){
                $("#cargandoGPMC").css("display", "none");
                $("#load_gifGPMC").html("");
                $("#resultadoGPMC").html("Error de ingreso de data");
                $("#txtNumMedGPMC").val("");
            }, function(){
                /*$("#cargandoGPMC").css("display", "none");
                $("#load_gifGPMC").html("");
                $("#resultadoGPMC").html("Error de ingreso de data");
                $("#txtNumMedGPMC").val("");
                $("#btnGrabarGPMC").button("enable");*/
            });
        }, null, "\xbfEsta Seguro de Generar el Plan de Mantenimiento Correctivo\x3f", null, null);
    });

    function bloquearCombos_Corr(boo){
        $("#txtIdProvinciaGPMC").attr('disabled', boo);
        $("#txtIdDistritoGPMC").attr('disabled', boo);
//        $("#txtIdSectorComercialGPMC").attr('disabled', boo);
//        $("#txtIdZonaGPMC").attr('disabled', boo);
//        $("#txtIdViaGPMC").attr('disabled', boo);
        $("#txtIdCategoriaGPMC").attr('disabled', boo);
//        $("#txtIdGrupoGPMC").attr('disabled', boo);
        $("#chkMedRecCliGPMC").attr('disabled', boo);
        $("#cmbMedProbSubGPMC").attr('disabled', boo);
    }
    $("#btnPrevioGPMC").click(function(){
        var listProvDist= [];
        listProvDist = eval($("#listProvinciaDistritoGPMC").getGridParam('data'));
        if(listProvDist.length===0)            
        {
            $("#txtIdProvinciaGPMC").focus();
            setMensaje("#resultadoGPMC","NO SE HAN AGREGADO PROVINCIAS - DISTRITOS", 3 );
            return;
        }
        var compPlanManttoPrev = [
            /*{id:"#txtIdProvinciaGPMC",descripcion:"PROVINCIA"},
            {id:"#txtIdDistritoGPMC",descripcion:"DISTRITO"},
            {id:"#txtIdSectorComercialGPMC",descripcion:"SECTOR_COMERCIAL"},
            {id:"#txtIdZonaGPMC",descripcion:"ZONA"},
            {id:"#txtIdViaGPMC",descripcion:"V&Iacute;A"},
            {id:"#txtIdGrupoGPMC",descripcion:"GRUPO"},*/
            {id:"#txtIdCategoriaGPMC",descripcion:"CATEGOR&Iacute;A"},
//            {id:"#txtIdTipoAnalisisGPMC",descripcion:"PROBABILIDAD"}
        ];
        var mensaje = evaluarCamposVacios(compPlanManttoPrev);
        if($.trim(mensaje).length!=0) { $("#resultadoGPMC").html("<span class='lbFracaso'>CAMPOS FALTANTES : "+mensaje+"</span>"); return; }        
        var data=new Object();
        data.array_provincias=JSON.stringify($("#listProvinciaDistritoGPMC").getCol("idProvincia",true));
        data.array_distritos=JSON.stringify($("#listProvinciaDistritoGPMC").getCol("idDistrito",true));
        /*data.id_provincia=$("#txtIdProvinciaGPMC").val();
        data.id_distrito=$("#txtIdDistritoGPMC").val();
        data.sector=$("#txtIdSectorComercialGPMC").val();
        data.zona=$("#txtIdZonaGPMC").val();
        data.via=$("#txtIdViaGPMC").val();
        data.grupo=$("#txtIdGrupoGPMC").val();*/
        data.categoria=$("#txtIdCategoriaGPMC").val();
//        data.probabilidad=$("#cmbMedProbSubGPMC").val();
        data.anio=$("#cmbFechaContrtMayAnioGPMC").val();
        data.flag_reclamo=$("#chkMedRecCliGPMC").is(':checked');
        
        ajaxGeneral("obtenerNumMedidorPlanMantenimientoCorrectivoActual.htm", data,
        function(){
          $("#load_gifGPMC").html(ajaxloadingProceso);
            $("#cargandoGPMC").css("display", "inline");
            $("#resultadoGPMC").html("");            
        }, function(datar){
            $("#load_gifGPMC").html("");
            
            var obj=JSON.parse(datar);
            $("#txtNumMedGPMC").val(obj.data);
            
            ejecutarSuccessDefault(datar, 
            function(msg,data){                        
                bloquearCombos_Corr(true);
                $("#btnPrevioGPMC").button("option","disabled",true);
                $("#btnResetGPMC").button("option","disabled",false);
                $("#btnGrabarGPMC").button("option","disabled",false);
                $("#btnResetGPMC").button("option","disabled",false);
                $("#btnGrabarGPMC").button("option","disabled",false);
                $("#btnAddDistritoGPMC").button("option","disabled",true);
                adco("#listProvinciaDistritoGPMC .btnatend",false);
                $("#resultadoGPMC").html(msg);                        
            }, function(msg){
                $("#resultadoGPMC").html(msg);
            },function(msg){
                $("#resultadoGPMC").html(msg);
            });
                
            
        }, function(a,b,c){
            $("#resultadoGPMC").html(b);
            $("#cargandoGPMC").css("display", "none");
            $("#load_gifGPMC").html("");
            $("#resultadoGPMC").html("Error de ingreso de data");
                
            $("#txtNumMedGPMC").val("");
        }, function(){});
       
    });

    $("#btnResetGPMC").click(function(){
        $("#resultadoGPMC").html("");
        $(":input").attr('disabled', false);
        $("#btnResetGPMC").button("option","disabled",true);//css("display", "none");
        $("#btnGrabarGPMC").button("option","disabled",true);//css("display","none");
        $("#btnPrevioGPMC").button("option","disabled",false); //css("display","inline");
        $("#resultadoGPMC").html("<span class='lbinfo'>Seleccione los Parametros de Busqueda</span>");
        $("#btnAddDistritoGPMC").button("option","disabled",false);        
        adco("#listProvinciaDistritoGPMPC.btnatend",true);
        bloquearCombos_Corr(false);
    });

    $("#btnGrabarGPMC").click(function(){
        $("#dialog-GnrPManto_GPMC").dialog("open");                
    });

    $("#btnRegresarGPMC").click(function(){
        cargaDinamicoComercial("${flowExecutionUrl}","regresarplanesMantenimiento", "#div_Plan_Mant");
    });
    $("#btnAddDistritoGPMC").click(function(){        
        var compAddProvDist = [
            {id:"#txtIdProvinciaGPMC",descripcion:"PROVINCIA"},
            {id:"#txtIdDistritoGPMC",descripcion:"DISTRITO"}];
        var mensaje = evaluarCamposVacios(compAddProvDist);
        if($.trim(mensaje).length!=0) { $("#resultadoGPMC").html("<span class='lbFracaso'>CAMPOS FALTANTES : "+mensaje+"</span>"); return; }              
        addDistritoGPMC($('#txtIdProvinciaGPMC').val(),$("#txtDescProvinciaGPMC").val(),$("#txtIdDistritoGPMC").val(),$("#txtDescDistritoGPMC").val());
        $("#txtIdProvinciaGPMC").focus();
        $("#txtIdProvinciaGPMC").val("");
        $("#txtDescProvinciaGPMC").val("");
        $("#txtIdDistritoGPMC").val("");
        $("#txtDescDistritoGPMC").val("")
    });
    
    function crearTablaProvinciaDistritoGPMC(){
        $("#tablaProvinciaDistritoGPMC").html("<table id='listProvinciaDistritoGPMC' class='w100'></table><div id='plistProvinciaDistritoGPMC' class='w100'></div>");
        jQuery("#listProvinciaDistritoGPMC").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        caption: "PROVINCIAS - DISTRITOS AGREGADOS",
        width:375,                
        rowNum: 3,
        rowList: [3,5],
        rownumbers:true,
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
        pager: "#plistProvinciaDistritoGPMC",
        viewrecords: true,
        hidegrid: false,
        sortname: 'id'            
    });     
    $.addBtnImprimir("#listProvinciaDistritoGPMC");
}
function addDistritoGPMC(idProvincia,descProvincia,idDistrito,descDistrito){
    var tbProvinciaDistrito = getItemFromJQGRID("#listProvinciaDistritoGPMC", idProvincia+""+idDistrito);
    if(tbProvinciaDistrito !==null){
        $("#resultadoGPMC").html("<span class='lbFracaso'>NO SE ADMITE DUPLICIDAD DE DISTRITOS</span>");
        return;
    }
//    comprobar si ya esta agregado todos
    tbProvinciaDistrito=getItemFromJQGRID("#listProvinciaDistritoGPMC", idProvincia+"-1");
    if(tbProvinciaDistrito!=null){
        $("#resultadoGPMC").html("<span class='lbFracaso'>NO SE PUEDE AGREGAR EL DISTRITO DEBIDO A QUE TODOS EST\xc1 AGREGADO</span>");
        return;
    }
//    para el caso de todos los distritos
    if(idDistrito==-1){
        $("#resultadoGPMC").html("<span class='lbinfo2'>EN CASO EXISTA ALG\xdaN DISTRITO AGREGADO DE LA PROVINCIA SE ELIMINAR\xc1 PARA AGREGAR TODOS</span>");
        var arrayDistritos=obtenerDistDeProvTablaPD_GPMC(descProvincia);
        for(var i in arrayDistritos){
            eliminarRegistroTablaPD_GPMC(arrayDistritos[i].id, "listProvinciaDistritoGPMC");
        }
    }
     tbProvinciaDistrito ={};
            tbProvinciaDistrito.id= idProvincia+""+idDistrito;
            tbProvinciaDistrito.idProvincia=idProvincia;
            tbProvinciaDistrito.provincia=descProvincia;
            tbProvinciaDistrito.idDistrito=idDistrito;
            tbProvinciaDistrito.distrito= descDistrito;
            tbProvinciaDistrito.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btn_tbm_'"+tbProvinciaDistrito.id+" class='btnTr' onclick='eliminarRegistroTablaPD_GPMC(\u0022"+tbProvinciaDistrito.id+"\u0022,\u0022listProvinciaDistritoGPMC\u0022)' ><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
    $("#listProvinciaDistritoGPMC").addRowData( tbProvinciaDistrito.id,tbProvinciaDistrito,"last");   
    $("#listProvinciaDistritoGPMC").trigger('reloadGrid');            
}
function eliminarRegistroTablaPD_GPMC(id, listTabla){
    jQuery("#"+listTabla).delRowData(id); 
    $("#"+listTabla).trigger('reloadGrid');
}
function obtenerDistDeProvTablaPD_GPMC(provincia){
    var rpta=[];
    var arrayDistritos=$("#listProvinciaDistritoGPMC").getCol("provincia",true);
    for(var i in  arrayDistritos){
        if(arrayDistritos[i].value==provincia){
            rpta.push(arrayDistritos[i]);
        }
    }
    return rpta;
}
</script>
