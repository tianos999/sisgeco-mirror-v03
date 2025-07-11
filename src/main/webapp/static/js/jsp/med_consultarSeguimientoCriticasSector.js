var reiniciaBusquedaCSCS_Med;
var generalListaProvinciasCSCS_Med  ;
var generalUsuarioProvinciaCSCS_Med;
var generalUsuarioDistritoCSCS_Med ;

function inicializar_med_consultarSeguimientoCriticasSector(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,isPeriodoAbierto){
    reiniciaBusquedaCSCS_Med= false;
    crearComponentesCSCS_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,isPeriodoAbierto);
    asignarEventosCSCS_Med();
    iniciarCSCS_Med();
}

function crearComponentesCSCS_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,isPeriodoAbierto){
    generalListaProvinciasCSCS_Med = listaProvinciasGenCarg;
    generalUsuarioProvinciaCSCS_Med = usuarioProvincia;
    generalUsuarioDistritoCSCS_Med =  usuarioDistrito;
    
    $("#btn_BuscarCSCS_Med").button();
    $("#btn_GenerarReporte_PDFCSCS_Med").button();
    estilizaBoton("#btn_BuscarCSCS_Med",BTN.BUSCAR);
    estilizaBoton("#btn_GenerarReporte_PDFCSCS_Med",BTN.IMPRIMIR);
    saltoSiguiente("#txtIdDistritoCSCS_Med", "#txtIdCicloCSCS_Med");
    saltoSiguiente("#txtIdCicloCSCS_Med", "#txtIdSectorCSCS_Med");
    saltoSiguiente("#txtIdSectorCSCS_Med", "#btn_BuscarCSCS_Med");
    var idSiguientePeriodo = usuarioProvincia==0?"#txtIdProvinciaCSCS_Med":usuarioDistrito==0?"#txtIdDistritoCSCS_Med":"#txtIdCicloCSCS_Med";
    if(isPeriodoAbierto){
        crearPeriodo( "#txtMesCSCS_Med",  "#txtHPeriodoCSCS_Med",  "#txtAnioCSCS_Med",  "#txtHPeriodoCSCS_Med", objPeriodo, idSiguientePeriodo);
          
        
    }else{
        $("#btn_BuscarCSCS_Med").button('option','disabled',true);
        setMensaje("#mensajeCSCS_Med", "NO SE HA ENCONTRADO UN PERIODO ABIERTO",3);
    }
    carga_Prov_Dist_Sec_BuscaCSCS_Med();  
    llenarTablaRutasCSCS_Med({});
}

function iniciarCSCS_Med(){
    adcoui("#btn_GenerarReporte_PDFCSCS_Med",false);
    $("#btn_GenerarReporte_PDFCSCS_Med").hide();
    $("#txtMesCSCS_Med").focus();
}

function asignarEventosCSCS_Med(){
    $("#btn_BuscarCSCS_Med").click(function(){
        if(!reiniciaBusquedaCSCS_Med){
            var compRutaCrit_MTSD = [
            {
                id:"#txtMesCSCS_Med",
                descripcion:"MES"
            },
            {
                id:"#txtAnioCSCS_Med",
                descripcion:"A&Ntilde;O"
            },{
                id:"#txtIdProvinciaCSCS_Med" , 
                descripcion : "ID_PROVINCIA"
            },

            {
                id:"#txtIdDistritoCSCS_Med" , 
                descripcion : "ID_DISTRITO"
            },

            {
                id:"#txtIdSectorCSCS_Med" , 
                descripcion : "ID_SECTOR"
            },

            {
                id:"#txtIdCicloCSCS_Med" , 
                descripcion : "ID_CICLO"
            }
            ];
            var mensaje = evaluarCamposVacios(compRutaCrit_MTSD);
            if($.trim(mensaje).length!=0){
                $("#mensajeCSCS_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
            }
            else
            {
                buscarRutasAvanzeMedicionCSCS_Med();
                $("#btn_BuscarCSCS_Med").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>NUEVA BUSQUEDA</span>");
            }
        }
        else {
            bloquearParametrosCriticaCSCS_Med(false);
            $("#btn_GenerarReporte_PDFCSCS_Med").button('option','disabled',true);
            $("#btn_seleccionar_rangoCSCS_Med").button('option','disabled',true);
            llenarTablaRutasCSCS_Med({});
            $("#txtIdProvinciaCSCS_Med").focus();
            $("#mensajeCSCS_Med").html("<span class=\u0027lbinfo\u0027>Consultar Cr&Iacute;ticas de Lecturas</span>");
            reiniciaBusquedaCSCS_Med=false;
            $("#btn_BuscarCSCS_Med").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>BUSCAR RUTAS</span>");
        }
    });
        
    $("#btn_GenerarReporte_PDFCSCS_Med").click(function(){
        $("#mensajeCSCS_Med").text("");
        $.download('GenerarReporte_ConsultarCriticaLecturasSector.htm','filename=reporte&format=pdf&idProvincia='+$("#txtIdProvinciaCSCS_Med").val()+'&idDistrito='+$("#txtIdDistritoCSCS_Med").val()+'&idSector='+$("#txtIdSectorCSCS_Med").val()+'&anio='+$("#txtAnioCSCS_Med").val()+'&mes='+$("#txtMesCSCS_Med").val()+'&idCiclo='+$("#txtIdCicloCSCS_Med").val()+'&tipo_archivo=pdf','btn_GenerarReporte_PDFCSCS_Med','mensajeCSCS_Med',"GENERANDO REPORTE...","REPORTE GENERADO SATISFACTORIAMENTE");
    });
    
}

function buscarRutasAvanzeMedicionCSCS_Med(){
    var data={
        mes:$("#txtMesCSCS_Med").val(),
        anio:$("#txtAnioCSCS_Med").val(),
        idProvincia:$("#txtIdProvinciaCSCS_Med").val(),
        idDistrito:$("#txtIdDistritoCSCS_Med").val(),
        idCiclo:$("#txtIdCicloCSCS_Med").val(),
        idSector:$("#txtIdSectorCSCS_Med").val()
    };
    ajaxGeneral("buscarRutasAvanceMedicionPorSector.htm", data, function(){
        $("#btn_BuscarCSCS_Med").button('option','disabled',true);
        $("#btn_GenerarReporte_PDFCSCS_Med").hide();
        setMensaje("#mensajeCSCS_Med","BUSCANDO...",1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,datar){
            var data=JSON.parse(datar);
            llenarTablaRutasCSCS_Med(data.data);
            reiniciaBusquedaCSCS_Med=true;
            bloquearParametrosCriticaCSCS_Med(true);
            if(data.flag_ciclo_cerrado){
                $("#mensajeCSCS_Med").html("<table><tr><td align='center'>"+msg+"</td></tr><tr><td align='center'><span class='lbFracaso'>EL CICLO YA SE ENCUENTRA CERRADO</span></td></tr></table>");
            }else{
                $("#mensajeCSCS_Med").html(msg);
            }
            $("#btn_GenerarReporte_PDFCSCS_Med").show();
        },
        function(msg){
            $("#mensajeCSCS_Med").html(msg);
        },
        function(msg){
            $("#mensajeCSCS_Med").html(msg);
        });

    }, null, function(){
        $("#btn_BuscarCSCS_Med").button('option','disabled',false);
    }, false);
}



function bloquearParametrosCriticaCSCS_Med(boo){
    $("#txtIdProvinciaCSCS_Med").attr("disabled",boo);
    $("#txtIdDistritoCSCS_Med").attr("disabled",boo);
    $("#txtIdSectorCSCS_Med").attr("disabled",boo);
    $("#txtIdCicloCSCS_Med").attr("disabled",boo);
    $("#txtDescProvinciaCSCS_Med").attr("disabled",boo);
    $("#txtDescDistritoCSCS_Med").attr("disabled",boo);
    $("#txtDescSectorCSCS_Med").attr("disabled",boo);
    $("#txtDescCicloCSCS_Med").attr("disabled",boo);
    if(boo==false){
        $("#txtIdProvinciaCSCS_Med").val('');
        $("#txtDescProvinciaCSCS_Med").val('');
        $("#txtIdDistritoCSCS_Med").val('');
        $("#txtDescDistritoCSCS_Med").val('');
        $("#txtIdSectorCSCS_Med").val('');
        $("#txtDescSectorCSCS_Med").val('');
        $("#txtIdCicloCSCS_Med").val('');
        $("#txtDescCicloCSCS_Med").val('');
        carga_Prov_Dist_Sec_BuscaCSCS_Med() ;
    }
}

function llenarTablaRutasCSCS_Med(datar){
    $("#div_tabla_rutasCSCS_Med").html("<table width='100%' align='left' id='id_tabla_rutasCSCS_Med' ></table><div style='width:100%;' id='pid_tabla_rutasCSCS_Med' align='center'></div>");
    var boo=false;
    for(var i in datar){
        datar[i].chk_numRuta='NO';
        if(eval(datar[i].nro_criticados)!=0){
            boo=true;
            datar[i].nro_criticados="<label style='color: red'>"+datar[i].nro_criticados+"</label>";
        }
    }
    $("#btn_GenerarReporte_PDFCSCS_Med").button('option','disabled',false);
    
    jQuery("#id_tabla_rutasCSCS_Med").jqGrid({
        data: datar,
        datatype: "local",
        height: 'auto',
        width:700,
        url:'clientArray',
        rowNum: 10,
        rowList: [10,15,20],
        colNames:['Criticar Ruta','Id. Ruta','Tot. Suministros','Lect. Tomadas', 'Lect.x Criticar','Lect. Atipicas','Lect. Aprobadas'],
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
        }
        ],
        pager: "#pid_tabla_rutasCSCS_Med",
        viewrecords: true,
        sortname: 'num_ruta_lectura',
        modal: false,
        groupingView : {
            groupField : ['num_ruta_lectura']
        },
        caption: "MONITOREO DE RUTAS DE AVANCE DE MEDICI\xD3N"
    }).navGrid('#pid_tabla_rutasCSCS_Med', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addFuncBuscar("#id_tabla_rutasCSCS_Med");
    $("#id_tabla_rutasCSCS_Med")[0].triggerToolbar();
    $.addBtnImprimir("#id_tabla_rutasCSCS_Med");
}

function carga_Prov_Dist_Sec_BuscaCSCS_Med() {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : generalListaProvinciasCSCS_Med,
        usuarioProvincia : generalUsuarioProvinciaCSCS_Med,
        usuarioDistrito: generalUsuarioDistritoCSCS_Med,
        idCompProvincia : "#txtIdProvinciaCSCS_Med",
        descCompProvincia : "#txtDescProvinciaCSCS_Med",
        idCompDistrito : "#txtIdDistritoCSCS_Med",
        descCompDistrito : "#txtDescDistritoCSCS_Med",
        idCompSiguiente: "#txtIdCicloCSCS_Med",
        funcionDistrito : funcionDistritoAutoCSCS_Med
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCSCS_Med(idProvincia){
    return function(idDistrito){
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorCSCS_Med", "#txtDescSectorCSCS_Med", "#btn_BuscarCSCS_Med",null,false,false);
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloCSCS_Med", "#txtDescCicloCSCS_Med", "#txtIdSectorCSCS_Med",null,false,false);
    };
}

