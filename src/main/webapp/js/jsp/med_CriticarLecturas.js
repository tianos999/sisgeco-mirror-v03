var reiniciaBusquedaMCL_Med;
var generalListaProvincias  ;
var generalUsuarioProvincia;
var generalUsuarioDistrito ;


function inicializar_med_CriticarLecturas(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,isPeriodoAbierto){
    reiniciaBusquedaMCL_Med= false;
    crearComponentesCL_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,isPeriodoAbierto);
    asignarEventosCL_Med();
    iniciarCL_Med();
}

function crearComponentesCL_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,isPeriodoAbierto){
    generalListaProvincias = listaProvinciasGenCarg;
    generalUsuarioProvincia = usuarioProvincia; 
    generalUsuarioDistrito =  usuarioDistrito;
    
    $("#btn_BuscarCL_Med").button();
    $("#btn_chekear_todosCL_Med").button();
    $("#btn_GenerarCritica_PDFCL_Med").button();
    $("#btn_GenerarCritica_XLSCL_Med").button();
    $("#btn_GenerarCriticaCL_Med").button();
    $("#btn_seleccionar_rangoCL_Med").button();
    estilizaBoton("#btn_BuscarCL_Med",BTN.BUSCAR);
    estilizaBoton("#btn_GenerarCritica_PDFCL_Med",BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btn_GenerarCritica_XLSCL_Med",BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btn_GenerarCriticaCL_Med",BTN.GENERAR);  
    saltoSiguiente("#txtIdDistritoCL_Med", "#txtIdCicloCL_Med");
    saltoSiguiente("#txtIdCicloCL_Med", "#txtIdSectorCL_Med");
    saltoSiguiente("#txtIdSectorCL_Med", "#btn_BuscarCL_Med");
    var idSiguientePeriodo = usuarioProvincia==0?"#txtIdProvinciaCL_Med":usuarioDistrito==0?"#txtIdDistritoCL_Med":"#txtIdCicloCL_Med";
    if(isPeriodoAbierto){
        crearPeriodo( "#txtMesCL_Med",  "#txtHPeriodoCL_Med",  "#txtAnioCL_Med",  "#txtHPeriodoCL_Med", objPeriodo, idSiguientePeriodo);
          
        
    }else{
        $("#btn_BuscarCL_Med").button('option','disabled',true);
        setMensaje("#mensajeCL_Med", "NO SE HA ENCONTRADO UN PERIODO ABIERTO",3);
    }
    carga_Prov_Dist_Sec_BuscaCL_Med();  
    llenarTablaRutasCL_Med({});
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarCriticasCL_Med",null,function(){
        criticar_LecturasCL_Med();
    }, null, "SE GENERARA LAS CRITICAS PARA LAS RUTAS SELECCIONADAS.");
}

function iniciarCL_Med(){
    adcoui("#btn_GenerarCriticaCL_Med",false);
    adcoui("#btn_GenerarCritica_PDFCL_Med",false);
    adcoui("#btn_GenerarCritica_XLSCL_Med",false);
    adcoui("#btn_seleccionar_rangoCL_Med",false);
    adcoui("#btn_chekear_todosCL_Med",false);
    $("#div_tabla_ObservacionesCL_Med").hide();
    $("#txtMesCL_Med").focus();
}

function asignarEventosCL_Med(){
    saltoSiguiente("#txt_num_ruta_inicioCL_Med", "#txt_num_ruta_finCL_Med");
    saltoSiguiente("#txt_num_ruta_finCL_Med", "#btn_seleccionar_rangoCL_Med");
    saltoSiguiente("#txtDiferenciaConsumo_CL_Med", "#btn_GenerarCriticaCL_Med", "");
    
    $("#btn_BuscarCL_Med").click(function(){
        if(!reiniciaBusquedaMCL_Med){
            var compRutaCrit_MTSD = [
            {
                id:"#txtMesCL_Med",
                descripcion:"MES"
            },
            {
                id:"#txtAnioCL_Med",
                descripcion:"A&Ntilde;O"
            },{
                id:"#txtIdProvinciaCL_Med" , 
                descripcion : "ID_PROVINCIA"
            },

            {
                id:"#txtIdDistritoCL_Med" , 
                descripcion : "ID_DISTRITO"
            },

            {
                id:"#txtIdSectorCL_Med" , 
                descripcion : "ID_SECTOR"
            },

            {
                id:"#txtIdCicloCL_Med" , 
                descripcion : "ID_CICLO"
            }
            ];
            var mensaje = evaluarCamposVacios(compRutaCrit_MTSD);
            if($.trim(mensaje).length!=0){
                $("#mensajeCL_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
            }
            else{
                buscarRutasAvanzeMedicionCL_Med();
                $("#btn_BuscarCL_Med").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>NUEVA BUSQUEDA</span>");
            }
        }
        else {
            bloquearParametrosCriticaCL_Med(false);
            $("#btn_GenerarCriticaCL_Med").button('option','disabled',true);
            $("#btn_GenerarCritica_PDFCL_Med").button('option','disabled',true);
            $("#btn_GenerarCritica_XLSCL_Med").button('option','disabled',true);
            $("#btn_seleccionar_rangoCL_Med").button('option','disabled',true);
            $("#btn_chekear_todosCL_Med").button('option','disabled',true);
            $("#chk_ImpedimentosCL_Med").attr('checked',false);
            llenarTablaRutasCL_Med({});
            $("#txtIdProvinciaCL_Med").focus();
            $("#mensajeCL_Med").html("");
            reiniciaBusquedaMCL_Med=false;
            $("#btn_BuscarCL_Med").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>BUSCAR RUTAS</span>");
        }
        $("#btn_chekear_todosCL_Med").html("<span class='ui-button-text'>SELECCIONAR TODOS</span>");
    });
        
    $("#btn_GenerarCritica_PDFCL_Med").click(function(){
        $("#mensajeCL_Med").text("");
        $.download('GenerarReporte_CriticaLecturas.htm','filename=reporte&format=pdf&idProvincia='+$("#txtIdProvinciaCL_Med").val()+'&idDistrito='+$("#txtIdDistritoCL_Med").val()+'&idSector='+$("#txtIdSectorCL_Med").val()+'&anio='+$("#txtAnioCL_Med").val()+'&mes='+$("#txtMesCL_Med").val()+'&idCiclo='+$("#txtIdCicloCL_Med").val()+'&tipo_archivo=pdf','btn_GenerarCritica_PDFCL_Med','mensajeCL_Med');
    });
    $("#btn_GenerarCritica_XLSCL_Med").click(function(){
        $.download('GenerarReporte_CriticaLecturas.htm','filename=reporte&format=xls&idProvincia='+$("#txtIdProvinciaCL_Med").val()+'&idDistrito='+$("#txtIdDistritoCL_Med").val()+'&idSector='+$("#txtIdSectorCL_Med").val()+'&anio='+$("#txtAnioCL_Med").val()+'&mes='+$("#txtMesCL_Med").val()+'&idCiclo='+$("#txtIdCicloCL_Med").val()+'&tipo_archivo=xls','btn_GenerarCritica_XLSCL_Med','mensajeCL_Med');
    });
    $("#btn_GenerarCriticaCL_Med").click(function(){
        verificarCamposCL_Med();
    });
//    $("#chk_ImpedimentosCL_Med").click(function(){
//        if($("#chk_ImpedimentosCL_Med").is(":checked")){
//            $("#div_tabla_ObservacionesCL_Med").fadeIn('slow');
//        }
//        else{
//            $("#div_tabla_ObservacionesCL_Med").hide('slow');
//        }
//    });
    
    $("#btn_chekear_todosCL_Med").click(function(){
        if($("#btn_chekear_todosCL_Med").text()=="SELECCIONAR TODOS"){
            checkearTodasRutasCL_Med(true);
            $("#btn_chekear_todosCL_Med").html("<span class='ui-button-text'>DESMARCAR TODOS</span>");
        }
        else{
            $("#btn_chekear_todosCL_Med").html("<span class='ui-button-text'>SELECCIONAR TODOS</span>");
            checkearTodasRutasCL_Med(false);
        }
    });
    
    $("#btn_seleccionar_rangoCL_Med").click(function(){
        var id_ruta_inicial=parseInt($("#txt_num_ruta_inicioCL_Med").val());
        var id_ruta_final=parseInt($("#txt_num_ruta_finCL_Med").val());
        var boo1 = false;
        var boo2 = false;
        var aux_num_ruta_Inicial;
        var aux_num_ruta_Final;
        if(id_ruta_inicial <= id_ruta_final){
        
            var dataTab = eval($("#id_tabla_rutasCL_Med").getGridParam('data'));
            for(var i in dataTab){
                var aux_id_ruta = parseInt(dataTab[i].id_ruta); //dataTab[i].num_ruta_lectura);
                if(aux_id_ruta == id_ruta_inicial){
                    boo1=true;
                    aux_num_ruta_Inicial = parseInt(dataTab[i].num_ruta_lectura);
                }
                if(aux_id_ruta == id_ruta_final){
                    boo2=true;
                    aux_num_ruta_Final = parseInt(dataTab[i].num_ruta_lectura);
                }
            }
            if(boo1&&boo2){
                for(var i in dataTab){
                    var aux_num_ruta=parseInt(dataTab[i].num_ruta_lectura);
                    if(aux_num_ruta>=aux_num_ruta_Inicial && aux_num_ruta<=aux_num_ruta_Final){
                        dataTab[i].chk_numRuta="SI";
                    }
                }
                $("#id_tabla_rutasCL_Med").clearGridData();
                $("#id_tabla_rutasCL_Med").jqGrid('setGridParam',{
                    data:dataTab
                });
                $("#id_tabla_rutasCL_Med").trigger('reloadGrid');
    
            }
            if(!boo1){
                $("#mensajeCL_Med").html("<span class='lbFracaso'>LA RUTA DE INICIO INGRESADA NO EXISTE </span>");
            }
            if(!boo2){
                $("#mensajeCL_Med").html("<span class='lbFracaso'>lA RUTA DE FIN INGRESADA NO EXISTE </span>");
            }
        }else{
            $("#mensajeCL_Med").html("<span class='lbFracaso'>LA RUTA DE FIN DEBE SER MAYOR O IGUAL A LA RUTA DE INICIO</span>");
            $("#txt_num_ruta_inicioCL_Med").focus();
        }
    });
}
    

function verificarCamposCL_Med(){
    var dataTablaRutasCL_Med = new Array();
    dataTablaRutasCL_Med= eval($("#id_tabla_rutasCL_Med").getGridParam('data'));
    var tamanio_datar=dataTablaRutasCL_Med.length;
    var ind=0;
    var i_aux=0;
    for(var i in dataTablaRutasCL_Med){
        if(dataTablaRutasCL_Med[i_aux].chk_numRuta=="SI"){
            ind++;
        }
        i_aux++; 
    }
    if(ind==0){
        $("#mensajeCL_Med").html("<span class='lbFracaso'>NO HA SELECCIONADO UNA RUTA PARA CRITICAR</span>");
        gotoHead();
    }
    else{
        if(hayCheckMarcadosArribaDebajoPromedio_CL_Med()){
            var compCrit_MTSD = [
            {
                id:"#txtDiferenciaConsumo_CL_Med",
                descripcion:"DIFERENCIA_DE_CONSUMO"
            }
            ];
            var mensaje = evaluarCamposVacios(compCrit_MTSD);
            if($.trim(mensaje).length!=0){
                $("#mensajeCL_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
            }
            else{
                $("#dialog-ConfirmaGenerarCriticasCL_Med").dialog("open");
            }
        }else{
            $("#dialog-ConfirmaGenerarCriticasCL_Med").dialog("open");
        }
    }
}
function buscarRutasAvanzeMedicionCL_Med(){
    var data={
        mes:$("#txtMesCL_Med").val(),
        anio:$("#txtAnioCL_Med").val(),
        idProvincia:$("#txtIdProvinciaCL_Med").val(),
        idDistrito:$("#txtIdDistritoCL_Med").val(),
        idCiclo:$("#txtIdCicloCL_Med").val(),
        idSector:$("#txtIdSectorCL_Med").val()
    };
    ajaxGeneral("buscar_Rutas_paraCriticar.htm", data, function(){
        $("#btn_BuscarCL_Med").button('option','disabled',true);
        $("#chk_ImpedimentosCL_Med").attr('checked',false);
        setMensaje("#mensajeCL_Med","BUSCANDO...",1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,datar){
            var data=JSON.parse(datar);
            llenarTablaRutasCL_Med(data.data);
            reiniciaBusquedaMCL_Med=true;
            bloquearParametrosCriticaCL_Med(true);
            $("#txtIdPorc_ArrAbaj_D1CL_Med").focus();
            $("#txtIdPorc_ArrAbaj_D1CL_Med").val(data.porc_D);
            $("#txtIdPorc_ArrAbaj_D2CL_Med").val(data.porc_D2);
            $("#txtIdPorc_ArrAbaj_CCL_Med").val(data.porc_C);
            $("#txtIdPorc_ArrAbaj_ICL_Med").val(data.porc_I);
            $("#txtIdPorc_ArrAbaj_ECL_Med").val(data.porc_E);
            $("#txtIdPorc_ArrAbaj_SCL_Med").val(data.porc_S);
            if(data.flag_ciclo_cerrado){
                $("#mensajeCL_Med").html("<table><tr><td align='center'>"+msg+"</td></tr><tr><td align='center'><span class='lbFracaso'>EL CICLO YA SE ENCUENTRA CERRADO</span></td></tr></table>");
                $("#btn_GenerarCriticaCL_Med").button('option','disabled',true);
                $("#btn_GenerarCritica_PDFCL_Med").button('option','disabled',true);
                $("#btn_GenerarCritica_XLSCL_Med").button('option','disabled',true);
                $("#btn_seleccionar_rangoCL_Med").button('option','disabled',true);
                $("#btn_chekear_todosCL_Med").button('option','disabled',true);
            }else{
                
                $("#mensajeCL_Med").html(msg);
                
                $("#txt_num_ruta_inicioCL_Med").focus();
//                $("#btn_GenerarCriticaCL_Med").button('option','disabled',false);
                $("#btn_seleccionar_rangoCL_Med").button('option','disabled',false);
                $("#btn_chekear_todosCL_Med").button('option','disabled',false);
            }
        },
        function(msg){
            $("#mensajeCL_Med").html(msg);
        },
        function(msg){
            $("#mensajeCL_Med").html(msg);
        });

    }, null, function(){
        $("#btn_BuscarCL_Med").button('option','disabled',false);
    }, false);
}
function criticar_LecturasCL_Med(){
    //$("#btn_GenerarCritica_PDFCL_Med").button('option','disabled',false);
    //$("#btn_GenerarCritica_XLSCL_Med").button('option','disabled',false);
    var data =new Object();
    data.anio=$("#txtAnioCL_Med").val();
    data.mes=$("#txtMesCL_Med").val();
    data.idProvincia=$("#txtIdProvinciaCL_Med").val();
    data.idDistrito=$("#txtIdDistritoCL_Med").val();
    data.idSector=$("#txtIdSectorCL_Med").val();
    data.idCiclo=$("#txtIdCicloCL_Med").val();
    data.flag_porc_D1=$("#chk_arriba_abajo_D1CL_Med").is(":checked");
    data.flag_porc_D2=$("#chk_arriba_abajo_D2CL_Med").is(":checked");
    data.flag_porc_C=$("#chk_arriba_abajo_CCL_Med").is(":checked");
    data.flag_porc_I=$("#chk_arriba_abajo_ICL_Med").is(":checked");
    data.flag_porc_E=$("#chk_arriba_abajo_ECL_Med").is(":checked");
    data.flag_porc_S=$("#chk_arriba_abajo_SCL_Med").is(":checked");
    
    data.flag_consumo_cero=$("#chk_igual_cero_CL_Med").is(":checked");
    data.flag_consumo_negativo=$("#chk_menor_cero_CL_Med").is(":checked");

    data.porc_D1=$("#txtIdPorc_ArrAbaj_D1CL_Med").val();
    data.porc_D2=$("#txtIdPorc_ArrAbaj_D2CL_Med").val();
    data.porc_C=$("#txtIdPorc_ArrAbaj_CCL_Med").val();
    data.porc_I=$("#txtIdPorc_ArrAbaj_ICL_Med").val();
    data.porc_E=$("#txtIdPorc_ArrAbaj_ECL_Med").val();
    data.porc_S=$("#txtIdPorc_ArrAbaj_SCL_Med").val();

    data.flag_impedimentos=$("#chk_ImpedimentosCL_Med").is(":checked");
    data.diferenciaConsumo = $("#txtDiferenciaConsumo_CL_Med").val();
    var dataTablaRutasCL_Med = new Array();
    dataTablaRutasCL_Med= eval($("#id_tabla_rutasCL_Med").getGridParam('data'));

    var array_rutas=new Array();
    var x=0;
    for(var i in dataTablaRutasCL_Med){
        if(dataTablaRutasCL_Med[i].chk_numRuta=="SI"){
            var obj={
                num_ruta:dataTablaRutasCL_Med[i].num_ruta_lectura
            };
            array_rutas[x++]=obj;
        }
    }
    x=0;
    var array_observ=new Array();
//    if($("#chk_ImpedimentosCL_Med").is(":checked")){
//        var dataTablaObservCL_Med = new Array();
//        dataTablaObservCL_Med= eval($("#id_tabla_ObservacionesCL_Med").getGridParam('data'));
//        var tamanio_datar=dataTablaObservCL_Med.length;
//        for(var i in dataTablaObservCL_Med){
//            if(dataTablaObservCL_Med[i].chk_Obser=="SI"){
//                var obj={
//                    num_observ:dataTablaObservCL_Med[i].codTipoObservacion
//                };
//                array_observ[x++]=obj;
//            }
//        }
//    }
    data.observaciones=JSON.stringify(array_observ);
    data.rutas=JSON.stringify(array_rutas);
    ajaxGeneral("generarCriticas.htm",data,function(){
        $("#mensajeCL_Med").html("<span class='lbinfo'>GENERANDO CRITICAS. ESPERE POR FAVOR...</span>");
        $("#btn_BuscarCL_Med").button("option","disabled",true);
        $("#btn_GenerarCriticaCL_Med").button("option","disabled",true);
        $("#btn_GenerarCritica_PDFCL_Med").button("option","disabled",true);
        $("#btn_GenerarCritica_XLSCL_Med").button("option","disabled",true);
        $("#btn_seleccionar_rangoCL_Med").button('option','disabled',true);
        $("#btn_chekear_todosCL_Med").button('option','disabled',true);
    },function(datar){
        ejecutarSuccessDefault(datar,function(msg,data){
            
            $("#mensajeCL_Med").html("<span class='lbFracaso'>"+msg+"</span>");
            $("#btn_BuscarCL_Med").button("option","disabled",false);
            $("#btn_GenerarCriticaCL_Med").button("option","disabled",false);
            //$("#btn_GenerarCritica_PDFCL_Med").button("option","disabled",false);
            //$("#btn_GenerarCritica_XLSCL_Med").button("option","disabled",false);
            $("#btn_seleccionar_rangoCL_Med").button('option','disabled',false);
            $("#btn_chekear_todosCL_Med").button('option','disabled',false);
        },function(msg){
            $("#mensajeCL_Med").html(msg);
            $("#btn_BuscarCL_Med").button("option","disabled",false);
            $("#btn_GenerarCriticaCL_Med").button("option","disabled",false);
            $("#btn_GenerarCritica_PDFCL_Med").button("option","disabled",false);
            $("#btn_GenerarCritica_XLSCL_Med").button("option","disabled",false);
            gotoHead();
        },function(msg){
            $("#mensajeCL_Med").html(msg);
        //gotoHead()
        });
    },function(){},function(){});
}

function cargarTablaObservacion(){
    ajaxGeneral("buscarObservacionesImpedimento.htm",null,function(){},function(datar){
        ejecutarSuccessDefault(datar,function(msg,data){
            var datat=JSON.parse(data);
            llenarTablaObservacionesCL_Med(datat);
        },function(msg){
            $("#mensajeCL_Med").html(msg);
        },function(msg){
            $("#mensajeCL_Med").html(msg);
        });

    }, function(){},function(){},false);
}

function hayCheckMarcadosArribaDebajoPromedio_CL_Med(){
    var contadorCategoriasMarcadas = 0;
    var hayCheckMarcados = true;
    if($("#chk_arriba_abajo_D1CL_Med").is(":checked")){
        contadorCategoriasMarcadas++;
    }
   if($("#chk_arriba_abajo_D2CL_Med").is(":checked")){
       contadorCategoriasMarcadas++;
   }
   if($("#chk_arriba_abajo_CCL_Med").is(":checked")){
       contadorCategoriasMarcadas++;
   }
   if($("#chk_arriba_abajo_ICL_Med").is(":checked")){
       contadorCategoriasMarcadas++;
   }
   if($("#chk_arriba_abajo_ECL_Med").is(":checked")){
       contadorCategoriasMarcadas++;
   }
   if($("#chk_arriba_abajo_SCL_Med").is(":checked")){
       contadorCategoriasMarcadas++;
   }
   if(contadorCategoriasMarcadas == 0){
       hayCheckMarcados = false;
   }
   return hayCheckMarcados;
}
function bloquearParametrosCriticaCL_Med(boo){
    $("#txtIdProvinciaCL_Med").attr("disabled",boo);
    $("#txtIdDistritoCL_Med").attr("disabled",boo);
    $("#txtIdSectorCL_Med").attr("disabled",boo);
    $("#txtIdCicloCL_Med").attr("disabled",boo);
    $("#txtDescProvinciaCL_Med").attr("disabled",boo);
    $("#txtDescDistritoCL_Med").attr("disabled",boo);
    $("#txtDescSectorCL_Med").attr("disabled",boo);
    $("#txtDescCicloCL_Med").attr("disabled",boo);
    if(boo==false){
        $("#txtIdProvinciaCL_Med").val('');
        $("#txtDescProvinciaCL_Med").val('');
        $("#txtIdDistritoCL_Med").val('');
        $("#txtDescDistritoCL_Med").val('');
        $("#txtIdSectorCL_Med").val('');
        $("#txtDescSectorCL_Med").val('');
        $("#txtIdCicloCL_Med").val('');
        $("#txtDescCicloCL_Med").val('');
        carga_Prov_Dist_Sec_BuscaCL_Med() ;
    }
}

function llenarTablaRutasCL_Med(datar){
    $("#div_tabla_rutasCL_Med").html("<table width='100%' align='left' id='id_tabla_rutasCL_Med' ></table><div style='width:100%;' id='pid_tabla_rutasCL_Med' align='center'></div>");
    var tamanio_datar=datar.length;
    var boo=false;
    for(var i in datar){
        datar[i].chk_numRuta='NO';
        if(eval(datar[i].nro_criticados)>0){
            boo=true;
            datar[i].nro_criticados="<label style='color: red'>"+datar[i].nro_criticados+"</label>";
        }
    }
    if(boo){
        $("#btn_GenerarCriticaCL_Med").button('option','disabled',true);
        $("#btn_GenerarCritica_PDFCL_Med").button('option','disabled',false);
        $("#btn_GenerarCritica_XLSCL_Med").button('option','disabled',false);

    }else{
        $("#btn_GenerarCriticaCL_Med").button('option','disabled',false);
        $("#btn_GenerarCritica_PDFCL_Med").button('option','disabled',true);
        $("#btn_GenerarCritica_XLSCL_Med").button('option','disabled',true);

    }


    var lastSel;
    jQuery("#id_tabla_rutasCL_Med").jqGrid({
        data: datar,
        datatype: "local",
        height: 'auto',
        width:580,
        url:'clientArray',
        rowNum: 10,
        rowList: [10,15,20],
        colNames:['Criticar Ruta','Id. Ruta','Tot. Suministros','Lect. Tomadas', 'Lect.x Criticar','Lect. Atipicas','Lect. Aprobadas','Selec. a Criticar'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        colModel:[
        {
            name:'num_ruta_lectura',
            index:'num_ruta_lectura', 
            width:4,
            align:'center',
            key:true,
            search:true,
            sorttype:'int',
            hidden:true
        },
        
        {
            name:'id_ruta',
            index:'id_ruta', 
            width:4,
            align:'center',
            key:true,
            search:true,
            sorttype:'int'
            
        },

        {
            name:'nro_suministros',
            index:'nro_suministros', 
            width:4,
            align:'center',
            search:false,
            sorttype:'int'
        },

        {
            name:'nro_leidos',
            index:'nro_leidos', 
            width:4,
            align:'center',
            search:false
        },

        {
            name:'nro_criticados',
            index:'nro_criticados', 
            width:4,
            align:'center',
            search:false
        },

        {
            name:'nro_atipicas',
            index:'nro_atipicas', 
            width:4,
            align:'center',
            search:false
        },

        {
            name:'nro_aprobados',
            index:'nro_aprobados', 
            width:4,
            editable:false,
            align:'center',
            search:false
        },

        {
            name:'chk_numRuta',
            index:'chk_numRuta', 
            width:1 , 
            align:'center',
            editable:true, 
            edittype:"checkbox", 
            editoptions: {
                value:"SI:NO",
                dataEvents:[dataEventsChkJqgrid("#id_tabla_rutasCL_Med",{
                    'num_ruta_lectura':'0',
                    'nro_suministros':'',
                    'nro_leidos':'',
                    'nro_criticados':'',
                    'nro_atipicas':'',
                    'nro_aprobados':'',
                    'chk_numRuta':''
                })]
            },
            search:false
        }
        ],
        pager: "#pid_tabla_rutasCL_Med",
        viewrecords: true,
        sortname: 'num_ruta_lectura',
        
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery("#id_tabla_rutasCL_Med").saveRow(lastSel,true,'clientArray');
                jQuery("#id_tabla_rutasCL_Med").editRow(id,true);
            }
            lastSel=id;
        },
        modal: false,
        groupingView : {
            groupField : ['num_ruta_lectura']
        },
        caption: "MONITOREO DE AVANCE RUTAS POR CRITICAR"
    }).navGrid('#pid_tabla_rutasCL_Med', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addFuncBuscar("#id_tabla_rutasCL_Med");
    $("#id_tabla_rutasCL_Med")[0].triggerToolbar();
    $.addBtnImprimir("#id_tabla_rutasCL_Med");
}
function llenarTablaObservacionesCL_Med(datar){
    $("#div_tabla_ObservacionesCL_Med").html("<table width='100%' id='id_tabla_ObservacionesCL_Med' ></table><div style='width:100%;' id='pid_tabla_ObservacionesCL_Med' align='center'></div>");
    var tamanio_datar=datar.length;
    for(var i in datar){
        datar[i].chk_Obser='SI';
    }
    var lastSel;
    jQuery("#id_tabla_ObservacionesCL_Med").jqGrid({
        data: datar,
        datatype: "local",
        height: 'auto',
        url:'clientArray',
        rowNum: 5,
        rowList: [5],
        colNames:['Cod. Observaci\xf3n','Observaci\xf3n', 'Costo','Tipo Impedimento','SELECCIONAR'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        colModel:[
        {
            name:'codTipoObservacion',
            index:'codTipoObservacion', 
            width:40,
            align:'center',
            key:true
        },

        {
            name:'descripcion',
            index:'descripcion', 
            width:250,
            align:'center'
        },

        {
            name:'flagValorizable',
            index:'flagValorizable', 
            width:50,
            align:'center'
        },

        {
            name:'tipoImpedimento',
            index:'tipoImpedimento', 
            width:90,
            align:'center'
        },

        {
            name:'chk_Obser',
            index:'chk_Obser', 
            width:40 ,
            align:'center',
            editable:true, 
            edittype:"checkbox", 
            editoptions: {
                value:"SI:NO"
            }
        }
        ],
        pager: "#pid_tabla_ObservacionesCL_Med",
        viewrecords: true,
        sortname: 'id',
        
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery("#id_tabla_ObservacionesCL_Med").saveRow(lastSel,true,'clientArray');
                jQuery("#id_tabla_ObservacionesCL_Med").editRow(id,true);
            }
            lastSel=id;
        },
        modal: false,
        groupingView : {
            groupField : ['num_ruta_lectura']
        },
        caption: "OBSERVACIONES DE IMPEDIMENTO"
    }).navGrid('#pid_tabla_ObservacionesCL_Med', {
        search:true,
        edit: false,
        add:false,
        del:false,
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#id_tabla_ObservacionesCL_Med");
}
function checkearTodasRutasCL_Med(boo){
    var dataTab = eval($("#id_tabla_rutasCL_Med").getGridParam('data'));
    for(var i in dataTab){
        dataTab[i].chk_numRuta=eval(boo)?"SI":"NO";
    }
    $("#id_tabla_rutasCL_Med").clearGridData();
    $("#id_tabla_rutasCL_Med").jqGrid('setGridParam',{
        data:dataTab
    });
    $("#id_tabla_rutasCL_Med").trigger('reloadGrid');
}

function carga_Prov_Dist_Sec_BuscaCL_Med() {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : generalListaProvincias,
        usuarioProvincia : generalUsuarioProvincia,
        usuarioDistrito: generalUsuarioDistrito,
        idCompProvincia : "#txtIdProvinciaCL_Med",
        descCompProvincia : "#txtDescProvinciaCL_Med",
        idCompDistrito : "#txtIdDistritoCL_Med",
        descCompDistrito : "#txtDescDistritoCL_Med",
        idCompSiguiente: "#txtIdCicloCL_Med",
        funcionDistrito : funcionDistritoAutoCompMed_CL
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompMed_CL(idProvincia){
    return function(idDistrito){
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorCL_Med", "#txtDescSectorCL_Med", "#btn_BuscarCL_Med",null,false,false);
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloCL_Med", "#txtDescCicloCL_Med", "#txtIdSectorCL_Med",null,false,false);
    };
}

