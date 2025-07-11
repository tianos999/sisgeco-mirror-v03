
function inicializar_med_Consulta_Aviso_Consumos_Elevados(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo){
    crearComponentesCACE_Med(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo);
    asignarEventosCACE_Med();
    iniciarCACE_Med();
}

function crearComponentesCACE_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo){
    $("#btnBuscarCACE_Med").button();
    $("#btn_ReiniciarCACE_Med").button();
    $("#btnGenerarCACE_Med").button();    
    estilizaBoton("#btnBuscarCACE_Med", BTN.BUSCAR)
    estilizaBoton("#btn_ReiniciarCACE_Med",BTN.ACTUALIZAR_RECARGAR); 
    estilizaBoton("#btnGenerarCACE_Med", BTN.GENERAR);
    carga_Prov_Dist_Sec_BuscaCACE_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito);
    llenarTablaRutasCACE_Med({});
    var idSiguientePeriodo = usuarioProvincia==0?"#txtIdProvinciaCACE_Med":usuarioDistrito==0?"#txtIdDistritoCACE_Med":"#txtIdSectorCACE_Med";
    crearPeriodo("#txtMesCACE_Med", "#txtHPeriodoCACE_Med", "#txtAnioCACE_Med", "#txtHPeriodoCACE_Med", objPeriodo, idSiguientePeriodo);    
    if(objPeriodo.periodo.mes==13)
        $("#txtMesCACE_Med").focus();
}

function asignarEventosCACE_Med(){
    saltoSiguiente("#fechaCACE_Med","#txtIdProvinciaCACE_Med");    
    saltoSiguiente("#txtIdProvinciaCACE_Med", "#txtIdDistritoCACE_Med");
    saltoSiguiente("#txtIdDistritoCACE_Med", "#txtIdCicloCACE_Med");
    saltoSiguiente("#txtIdCicloCACE_Med", "#txtIdSectorCACE_Med");
    saltoSiguiente("#txtIdSectorCACE_Med", "#txtIdManzanaCACE_Med");
    saltoSiguiente("#txtIdManzanaCACE_Med", "#btnBuscarCACE_Med");       
    
    $("#btn_ReiniciarCACE_Med").click(function(){
        bloquearParametrosCACE_Med(false);
        $("#mensajeCACE_Med").html("<p class='lbinfo'>COMPLETE LA INFORMACI&Oacute;N  PARA CONSULTAR NOTIFICACIONES DE CONSUMOS ELEVADOS</p>");        
        llenarTablaRutasCACE_Med({});
    });       
        
    $("#btnBuscarCACE_Med").click(function(){
        var comp_parametros_CACA_Med = [
        {
            id:"#txtMesCACE_Med" , 
            descripcion : "MES_PERIODO"
        },

        {
            id:"#txtAnioCACE_Med" , 
            descripcion : "ANIO_PERIODO"
        },

        {
            id:"#txtIdProvinciaCACE_Med" , 
            descripcion : "ID_PROVINCIA"
        },

        {
            id:"#txtIdDistritoCACE_Med" , 
            descripcion : "ID_DISTRITO"
        },
        {
            id:"#txtIdCicloCACE_Med" , 
            descripcion : "ID_CICLO"
        },
        {
            id:"#txtIdSectorCACE_Med" , 
            descripcion : "ID_SECTOR"
        },

        {
            id:"#txtIdManzanaCACE_Med" , 
            descripcion : "ID_MANZANA"
        },              
        ];
        var mensaje = evaluarCamposVacios(comp_parametros_CACA_Med);

        if($.trim(mensaje).length!=0)
            $("#mensajeCACE_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        else
        {
            buscarNotificacion_ConsumosElevadosCACE_Med();
        }
    });
    
    $("#btnGenerarCACE_Med").click(function () {
        generarReporteMedicionCACE_Med()
    });
}

function iniciarCACE_Med(){       
    adcoui("#btnGenerarCACE_Med", false);    
}


function buscarNotificacion_ConsumosElevadosCACE_Med(){
    var data={
        fecha:"01/"+$("#txtMesCACE_Med").val()+"/"+$("#txtAnioCACE_Med").val(),
        idProvincia:$("#txtIdProvinciaCACE_Med").val(),
        idDistrito:$("#txtIdDistritoCACE_Med").val(),
        idCiclo:$("#txtIdCicloCACE_Med").val(),
        idManzana:$("#txtIdManzanaCACE_Med").val()=='0'?'-1':$("#txtIdManzanaCACE_Med").val(),
        idSector:$("#txtIdSectorCACE_Med").val()=='0'?'-1':$("#txtIdSectorCACE_Med").val()                
    }
    $("#btnBuscarCACE_Med").button('option','disabled',true);

    ajaxGeneral("buscar_notificaciones_consumos_elevados.htm", data, function(){
        $("#btnBuscarCACE_Med").button('option','disabled',true);        
        setMensaje("#mensajeCACE_Med","BUSCANDO...",1);
    }, function(datar){

        ejecutarSuccessDefault(datar, 
            function(msg,datar){
                $("#mensajeCACE_Med").html(msg);
                var data=JSON.parse(datar);
                llenarTablaRutasCACE_Med(data);
                bloquearParametrosCACE_Med(true);
                $("#btnBuscarCACE_Med").button('option','disabled',true);
            },
            function(msg){
                $("#btnBuscarCACE_Med").button('option','disabled',false);
                $("#mensajeCACE_Med").html(msg);
            },
            function(msg){
                $("#mensajeCACE_Med").html(msg);
            })

    }, null, function(){

        }, false);
}

function bloquearParametrosCACE_Med(boo){
    $("#btnGenerarCACE_Med").button("option", "disabled", !boo);
    $("#btnBuscarCACE_Med").button('option','disabled',boo);
    $("#fechaCACE_Med").attr('disabled',boo);
    $("#txtIdProvinciaCACE_Med").attr("disabled",boo);
    $("#txtIdDistritoCACE_Med").attr("disabled",boo);
    $("#txtIdSectorCACE_Med").attr("disabled",boo);
    $("#txtIdManzanaCACE_Med").attr("disabled",boo);
    $("#txtDescProvinciaCACE_Med").attr("disabled",boo);
    $("#txtDescDistritoCACE_Med").attr("disabled",boo);
    $("#txtDescSectorCACE_Med").attr("disabled",boo);
    $("#txtDescManzanaCACE_Med").attr("disabled",boo);
    if(boo==false){
        $("#fechaCACE_Med").val('');
        $("#txtIdProvinciaCACE_Med").val('');
        $("#txtDescProvinciaCACE_Med").val('');
        $("#txtIdDistritoCACE_Med").val('');
        $("#txtDescDistritoCACE_Med").val('');
        $("#txtIdSectorCACE_Med").val('');
        $("#txtDescSectorCACE_Med").val('');
        $("#txtIdManzanaCACE_Med").val('');
        $("#txtDescManzanaCACE_Med").val('');
    }

}

function llenarTablaRutasCACE_Med(datar){
    $("#div_tabla_rutasCACE_Med").html("<table width='100%' id='id_tabla_notificacionesCACE_Med' ></table><div style='width:100%;' id='pid_tabla_notificacionesCACE_Med' align='center'></div>");
    var tamanio_datar=datar.length;
    for(var i in datar){
        datar[i].chk_numRuta='NO';
        datar[i].num_ruta_lectura='<input type=button class=btnTr id=btnCC_'+datar[i].num_ruta_lectura+'  value='+datar[i].num_ruta_lectura+' onclick=mostrar_Suministros_RutaCACE_Med(this.value);  />';
        if(eval(datar[i].nro_criticados)>0){
            datar[i].nro_criticados="<label style='color: red'>"+datar[i].nro_criticados+"</label>";
        }

    }
    var lastSel;
    jQuery("#id_tabla_notificacionesCACE_Med").jqGrid({
        data: datar,
        datatype: "local",
        height: 'auto',
        width:740,
        url:'clientArray',
        rowNum: 10,
        rowList: [10,15,20],
        colNames:['N\u00B0 Inscripcion','Nombre','Direccion', 'Cod. Catastral','Fec. Inspeccion','Hora Inspec.','Fec. Emision','Usuario'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        colModel:[
        {
            name:'num_inscrip',
            index:'num_inscrip', 
            width:40,
            align:'center',
            key:true
        },

        {
            name:'nombre',
            index:'nombre', 
            width:120,
            align:'center'
        },

        {
            name:'direccion',
            index:'direccion', 
            width:120,
            align:'center'
        },

        {
            name:'cod_catastral',
            index:'cod_catastral', 
            width:50,
            align:'center'
        },

        {
            name:'fec_inspeccion',
            index:'fec_inspeccion', 
            width:50,
            align:'center'
        },

        {
            name:'hora_insp',
            index:'hora_insp', 
            width:50,sorttype:"int",
            editable:false,
            align:'center'
        },

        {
            name:'fec_emision',
            index:'fec_emision', 
            width:50 , 
            align:'center'
        },

        {
            name:'id_usuar',
            index:'id_usuar', 
            width:50,
            editable:false,
            align:'center'
        },

        ],
        pager: "#num_inscrip",
        viewrecords: true,
        sortname: 'num_ruta_lectura',
        
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery("#id_tabla_notificacionesCACE_Med").saveRow(lastSel,true,'clientArray');   
                jQuery("#id_tabla_notificacionesCACE_Med").editRow(id,true);
            }  
            lastSel=id
        },
        modal: false,
        groupingView : {
            groupField : ['num_ruta_lectura']
        },
        caption: "RUTAS POR CRITICAR"
    }).navGrid('#pid_tabla_notificacionesCACE_Med', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#id_tabla_notificacionesCACE_Med");
}

function generarReporteMedicionCACE_Med(){
    $.download('imprimirNotificaciones_ConsumosAltos.htm','filename=reporte&format=pdf&anio='+$("#txtAnioCACE_Med").val()+'&mes='+$("#txtMesCACE_Med").val()+'&idProvincia='+$("#txtIdProvinciaCACE_Med").val()+'&idDistrito='+$("#txtIdDistritoCACE_Med").val()+'&idCiclo='+$("#txtIdCicloCACE_Med").val()+'&idSector='+($("#txtIdSectorCACE_Med").val()=='0'?'-1':$("#txtIdSectorCACE_Med").val())+'&idManzana='+($("#txtIdManzanaCACE_Med").val()=='0'?'-1':$("#txtIdManzanaCACE_Med").val())+'',"btnGenerarCACE_Med","mensajeCACE_Med", "GENERANDO REPORTE",
        "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    $("#btnGenerarCACE_Med").button("option", "disabled", true);        
}

function carga_Prov_Dist_Sec_BuscaCACE_Med(listaProvinciasGenCarg, usuarioProvincia,usuarioDistrito) {        
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasGenCarg,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaCACE_Med",
        descCompProvincia : "#txtDescProvinciaCACE_Med",
        idCompDistrito : "#txtIdDistritoCACE_Med",
        descCompDistrito : "#txtDescDistritoCACE_Med",            
        idCompSiguiente : "#txtIdCicloCACE_Med",
        funcionDistrito : funcionDistritoAutoCompMed_CACE
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito); 
}

function funcionDistritoAutoCompMed_CACE(idProvincia){
    return function(idDistrito){
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorCACE_Med", "#txtDescSectorCACE_Med", "#txtIdManzanaCACE_Med",
            function(idSectorComercial){
                obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txtIdManzanaCACE_Med", "#txtDescManzanaCACE_Med", "#btnBuscarCACE_Med",null,true);
            },true,false);
            obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloCACE_Med", "#txtDescCicloCACE_Med", "#txtIdSectorCACE_Med",null,false,false);
    }
}