function mostrarPlanMantenimiento(){
    $("#refreshgridCMPM").html('');
    $("#msjPlanMan").html('');
    var data={};
    data.tipoPlan=$("#txtIdTipoPlanManCMPM").val();
    data.anio=$("#txt_id_anio_CMPM").val();
    data.mes=$("#txt_id_mes_CMPM").val();
//    data.id_region=$("#txtIdProvinciaCMPM").val();
//    data.id_zona=$("#txtIdDistritoCMPM").val();
    var compPlanMan= [{
        id:"#txtIdTipoPlanManCMPM",
        descripcion:"TIPO_PLAN_MANTENIMIENTO"
    },
//    {
//        id:"#txtIdProvinciaCMPM",
//        descripcion:"PROVINCIA"
//    },
//    {
//        id:"#txtIdDistritoCMPM",
//        descripcion:"DISTRITO"
//    },
    {
        id:"#txt_id_mes_CMPM",
        descripcion:"MES"
    },
    {
        id:"#txt_id_anio_CMPM",
        descripcion:"A\u00D1O"
    },
    ];
    var mensaje = evaluarCamposVacios(compPlanMan);
    if($.trim(mensaje).length!=0) {
        $("#msjPlanMan").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        return;
    }
  
    ajaxGeneral("cargaTablaPlanesMantto.htm", data, 
        function(){            
            setMensaje("#msjPlanMan","BUSCANDO...",1);
            $("#btnMostrarCMPM").button("option","disabled",true);
        }, 
        function(datar){
            ejecutarSuccessDefault(datar,function(msg,datat){
                $("#msjPlanMan").html(msg);
                var mydata = JSON.parse(datat);
                $("#refreshgridCMPM").html("<table id='gridPlanMantto' align='center'></table><div id='pgridPlanMantto' align='center'></div>");
                for(var i in mydata){
                    mydata[i].numPlanMantenimiento="<input type='button' class='btnTr' onclick='cargarDetallePlanMant(this.value)' id='btn"+mydata[i].numPlanMantenimiento +"' name='btn"+mydata[i].numPlanMantenimiento +"' value='"+ mydata[i].numPlanMantenimiento +"'  />";
                }                          
                jQuery("#gridPlanMantto").jqGrid({
                    data: mydata,
                    datatype: "local",
                    height: 'auto',
                    rowNum: 10,
                    rowList: [10],
                    colNames:['N\u00B0 Plan','Tipo Plan', 'Cantidad', 'Fecha'/*, 'Distrito','Provincia'*/],
                    colModel:[
                    {
                        name:'numPlanMantenimiento',
                        index:'numPlanMantenimiento', 
                        sorttype:"int",
                        width:100,
                        align:"center"
                    },

                    {
                        name:'idTipoPlanT',
                        index:'idTipoPlanT', 
                        width:200,
                        align:"center"
                    },

                    {
                        name:'cantidad',
                        index:'cantidad', 
                        width:100,
                        align:"center"
                    },

                    {
                        name:'fecha',
                        index:'fecha', 
                        width:150,
                        align:"center"
                    },

                    /*{
                        name:'desczona',
                        index:'desczona', 
                        width:100,
                        align:"center"
                    },

                    {
                        name:'descregion',
                        index:'descregion', 
                        width:100,
                        align:"center"
                    }*/
                       
                    ],
                    pager: "#pgridPlanMantto",
                    viewrecords: true,
                    sortname: 'numPlanMantenimiento',
                    loadtext:'cargando',
                    emptyrecords: 'No hay resultados',
                    caption: "PLANES DE MANTENIMIENTO"
                });
                $.addBtnImprimir("#gridPlanMantto");
            },function(msg){
                $("#msjPlanMan").html(msg);
            },function(msg){
                $("#msjPlanMan").html(msg);
            });     
        }, 
        function(a,b,c){
            $("#btnMostrarCMPM").button("option","disabled",false);
        }, function(){
            $("#btnMostrarCMPM").button("option","disabled",false);
        });  
}

function cargarDetallePlanMant(num_plan) {
    cargaDinamicoComercial($("#id_flujo_CMPM").val(),"detallePlanMantenimiento", "#div_Plan_Mant",{
        numPlan:num_plan
    });
}

function inicia_cmed_planesMantenimiento(){
    $("#btnMostrarCMPM").button();
    $("#btnGenPlanCMPM").button();
    estilizaBoton("#btnMostrarCMPM", BTN.BUSCAR);
    estilizaBoton("#btnGenPlanCMPM", BTN.GENERAR);
    //$("#txtIdTipoPlanManCMPM").attr('disabled',true);
    $("#txtDescTipoPlanManCMPM").attr('disabled',true);
   
    $("#btnGenPlanCMPM").click(function(){
        cargaDinamicoComercial($("#id_flujo_CMPM").val(),"generarPlanMantenimiento", "#div_Plan_Mant",{
            tipoPlan:$("#txtIdTipoPlanManCMPM").val()/*, 
            provincia: $("#txtIdProvinciaCMPM").val(), 
            distrito:$("#txtIdDistritoCMPM").val()*/
        });
    });
    $("#btnMostrarCMPM").click(function(){
        mostrarPlanMantenimiento();
    });  
//    saltoSiguiente("#txt_id_anio_CMPM","#txt_id_mes_CMPM");
//    saltoSiguiente("#txt_id_mes_CMPM","#txt_id_anio_CMPM");
}

//function cargarListas_cmed_planesMantenimiento(listaTipoMant,listaMes, listaAnio, listaProvincia,usuarioProv, usuarioDist, usuarioZonal){    
function cargarListas_cmed_planesMantenimiento(listaTipoMant,listaMes, listaAnio){    
    cargaDataAutoComp(listaMes,"#txt_id_mes_CMPM" ,"#txt_desc_mes_CMPM","#btnMostrarCMPM",null, null, "20002");
    cargaDataAutoComp(listaAnio,"#txt_id_anio_CMPM" ,"#txt_desc_anio_CMPM","#txt_id_mes_CMPM",null, null, "20001");
    cargaDataAutoComp(listaTipoMant, "#txtIdTipoPlanManCMPM", "#txtDescTipoPlanManCMPM", "#btnGenPlanCMPM",null, null, "701");
    asignarValorAC("#txtIdTipoPlanManCMPM", "#txtDescTipoPlanManCMPM","01");
   
    /*cargaDataAutoComp(listaProvincia, "#txtIdProvinciaCMPM", "#txtDescProvinciaCMPM", "#txtIdDistritoCMPM",function(idProvincia){
        obtenerDistritos(idProvincia, usuarioDist , "#txtIdDistritoCMPM", "#txtDescDistritoCMPM", "#txt_id_anio_CMPM",function(id){
            $("#txt_id_anio_CMPM").focus();
        }, true);
    });
    var dataAutoSeleccionaProvinciaDistrito = {
        usuarioProvincia:usuarioProv,
        usuarioDistrito: usuarioDist,
        usuarioZonal: usuarioZonal,
        idCompProvincia : "#txtIdProvinciaCMPM",
        descCompProvincia : "#txtDescProvinciaCMPM",
        idCompDistrito : "#txtIdDistritoCMPM",
        descCompDistrito : "#txtDescDistritoCMPM"
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);     
    saltoSiguiente("#txtIdDistritoCMPM","#txt_id_anio_CMPM");
    saltoSiguiente("#txt_id_anio_CMPM","#txt_id_mes_CMPM");*/
}