/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var tablaCCM_Mec = "#listaCCM_Med";  
var pieCCM_Mec ="#plistaCCM_Med";

function inicia_med_cerrar_ciclo_medicion(listaProvinciasCCM,usuarioProvincia,usuarioDistrito, objPeriodo){    
    asignarEventosCCM_Med();
    crearComponentesCCM_Med(listaProvinciasCCM, usuarioProvincia, usuarioDistrito, objPeriodo);   
    iniciarCCM_Med();
}

function iniciarCCM_Med(){
    $("#txtIdProvinciaCCM_Med").focus();
    adcoui("#btnCerrarCicloMedicion_Med", false);
    $("#txtMesCCM_Med").focus();
}

function crearComponentesCCM_Med(listaProvinciasCCM,usuarioProvincia,usuarioDistrito, objPeriodo){
    $("#btnBuscarCCM_Med").button();
    $("#btnCerrarCicloMedicion_Med").button();
    estilizaBoton("#btnBuscarCCM_Med", BTN.BUSCAR);    
    estilizaBoton("#btnCerrarCicloMedicion_Med", BTN.GUARDAR);     
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaCCM_Med", null,
        function(){
            confirmaCierreCiclosMedi();
            $("#dialog-ConfirmaCCM_Med").dialog("close");
        },
        function(){
            
            $("#dialog-ConfirmaCCM_Med").dialog("close");
        },
        "&#191; EST&Aacute; SEGURO DE CERRAR CICLO DE MEDICI&Oacute;N?");
        
    var idSiguientePeriodo = usuarioProvincia==0?"#txtIdProvinciaCCM_Med":usuarioDistrito==0?"#txtIdDistritoCCM_Med":"#btnBuscarCCM_Med";
    crearPeriodo("#txtMesCCM_Med", "#txtHPeriodoCCM_Med", "#txtAnioCCM_Med", "#txtHPeriodoCCM_Med", objPeriodo, idSiguientePeriodo);
    verificarCambiosAC("#txtIdProvinciaCCM_Med", ["#txtDescProvinciaCCM_Med","#txtIdDistritoCCM_Med", "#txtDescDistritoCCM_Med"]);
    crearTablaCCM_Med();
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasCCM,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,   
        idCompProvincia : "#txtIdProvinciaCCM_Med",
        descCompProvincia : "#txtDescProvinciaCCM_Med",
        idCompDistrito : "#txtIdDistritoCCM_Med",
        descCompDistrito : "#txtDescDistritoCCM_Med",            
        clickIguales : true,
        idCompSiguiente : "#btnBuscarCCM_Med",
        funcionDistrito : functionDistritoAutoCompCCM_Med
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    
}
function functionDistritoAutoCompCCM_Med(idProvincia){
    return function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloCCM_Med", "#txtDescCicloCCM_Med", "#btnBuscarCCM_Med");
    };
}
function asignarEventosCCM_Med(){
    saltoSiguiente("#txtIdDistritoCCM_Med","#txtIdCicloCCM_Med","");
    saltoSiguiente("#txtIdCicloCCM_Med", "#btnBuscarCCM_Med");
    $("#btnBuscarCCM_Med").click(function(){
        var prueba = [{
            id:"#txtMesCCM_Med",
            descripcion:"MES"
        },{
            id:"#txtAnioCCM_Med",
            descripcion:"A&Ntilde;O"
        },{
            id:"#txtIdProvinciaCCM_Med",
            descripcion:"PROVINCIA"
        },{
            id:"#txtIdDistritoCCM_Med",
            descripcion:"DISTRITO"
        },
        {
            id:"#txtIdCicloCCM_Med",
            descripcion:"CICLO"
        }];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            gotoHead();
            setMensaje("#msjCierreCicloMedicion_Med","CAMPOS FALTANTES: "+mensaje,3);  
            $("#txtIdProvinciaCCM_Med").focus();
        }else{
            setMensaje("#msjCierreCicloMedicion_Med","BUSCANDO...",1);                        
            $("#msjConfirmaCierreCicloMedicion_Med").empty();
            obtenerCiclosCCM_Med(true);
        } 
    });
   
    $("#btnCerrarCicloMedicion_Med").click(function(){                
        var data = $(tablaCCM_Mec).getGridParam('data');
        var contCiclosCerrar = 0;
        for(var i in data){
            if(data[i].isCerrada=="SI"){
                contCiclosCerrar++;
            }
        }
        if(contCiclosCerrar===0){
            gotoHead();
            setMensaje("#msjCierreCicloMedicion_Med","NO HA SELECCIONADO CICLO PARA CERRAR",3);        
        }else{
            $("#msjCierreCicloMedicion_Med").html("");
            $("#dialog-ConfirmaCCM_Med").dialog("open");                
        }              
    });
}


function crearTablaCCM_Med(){    
    var lastSel; 
    jQuery(tablaCCM_Mec).jqGrid({
        data: [],
        datatype: "local",
        height: 'auto',
        rowNum: 15,
        width:350,
        rowList: [15],        
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        colNames:['id','Ciclo','Distrito','Cr&iacute;ticas','Cr&iacute;t. Levantadas','At&iacute;picas','At&iacute;p. Levantadas','&#191Cerrar?'],
        colModel:[
        {
            name:'id',
            index:'id', 
            key:true,
            hidden:true,
            width:1,
            align:'center'
        },
        {
            name:'idCiclo',
            index:'idCiclo', 
            width:1,sorttype:"int",
            align:'center'
        },
        {
            name:'distrito',
            index:'distrito', 
            width:2,
            align:'center'
        },
        {
            name:'numCriti',
            index:'numCriti', 
            width:1,sorttype:"int",
            align:'center',
            hidden:true
        },
        {
            name:'numCritiLeva',
            index:'numCritiLeva', 
            width:1,sorttype:"int",
            align:'center',
            hidden:true
        },
        {
            name:'numAtip',
            index:'numAtip', 
            width:1,sorttype:"int",
            align:'center',
            hidden:true
        },
        {
            name:'numAtipLeva',
            index:'numAtipLeva', 
            width:1,sorttype:"int",
            align:'center',
            hidden:true
        },
        {
            name:'isCerrada',
            index:'isCerrada', 
            sortable:true, 
            width:1,
            align:'center',
            formatoptions: {
                disabled : false
            }, 
            editable:true, 
            edittype:"checkbox", 
            editoptions: {
                value:"SI:NO",
                dataEvents:[dataEventsChkJqgrid(tablaCCM_Mec,{
                    'id':'0',
                    'idCiclo':'',
                    'distrito':'',
                    'numCriti':'',
                    'numCritiLeva':'',
                    'numAtip':'',
                    'numAtipLeva':'',        
                    'isCerrada':''
                })]
            }
            
        }
        ],
        pager: pieCCM_Mec,
        viewrecords: true,
        sortname:'id_ciclo',
        sortorder:'asc',
        onSelectRow: function(id){
            if(id && id!==lastSel){ 
                $(tablaCCM_Mec).saveRow(lastSel,true,'clientArray'); 
                lastSel=id;                    
            }
            $(tablaCCM_Mec).editRow(id, true); 
        },
        caption: "CICLOS DE MEDICI&Oacute;N"
    });
    $.addBtnImprimir(tablaCCM_Mec);
}


function obtenerCiclosCCM_Med(mostrarMsjCierreCicloMedicion_Med){    
    var dataSend = {
        anio: $("#txtAnioCCM_Med").val(),
        mes: $("#txtMesCCM_Med").val(),
        idProvincia: $("#txtIdProvinciaCCM_Med").val(),
        idDistrito: $("#txtIdDistritoCCM_Med").val(),
        idCiclo: $("#txtIdCicloCCM_Med").val()
    }
    ajaxGeneral("buscarCiclosMedicionCerrar.htm",dataSend, 
        function(){
            $("#txtHMesCCM_Med").val(dataSend.mes);
            $("#txtHAnioCCM_Med").val(dataSend.anio);
            $("#btnBuscarCCM_Med").button('option','disabled',true);            
            $(".rstCajasCCM_Med").val("");        
            $(tablaCCM_Mec).clearGridData();
            $(tablaCCM_Mec).setCaption("CICLOS DE MEDICI&Oacute;N");
        }, function(miData){
            ejecutarSuccessDefault(miData, function(msg,data){                
                if(mostrarMsjCierreCicloMedicion_Med){
                    $("#msjCierreCicloMedicion_Med").html(msg);
                }
                
                var datare = JSON.parse(data);
                setListaATablaCCM_Med(datare, dataSend);
                
                if(datare.length>0){
                    $("#btnCerrarCicloMedicion_Med").button('option','disabled',false);                    
                }           
                $("#hddIdProvinCCM_Med").val($("#txtIdProvinciaCCM_Med").val());
                $("#hddIdDistriCCM_Med").val($("#txtIdDistritoCCM_Med").val());
            }, function(msg){
                if(mostrarMsjCierreCicloMedicion_Med){
                    $("#msjCierreCicloMedicion_Med").html(msg);
                }                
                $("#btnCerrarCicloMedicion_Med").button("option","disabled",true);
                //$("#divTablaCCM_Med").html("");
            }, function(msg){
                if(mostrarMsjCierreCicloMedicion_Med){
                    $("#msjCierreCicloMedicion_Med").html(msg);
                }                
                $("#btnCerrarCicloMedicion_Med").button("option","disabled",true);
                //$("#divTablaCCM_Med").html("");
            });
        },function(){}, function(){
            $("#btnBuscarCCM_Med").button('option','disabled',false);
        });
}
function setListaATablaCCM_Med(miData, dataSend){
    for(var i in miData){
        miData[i].id= miData[i].idCiclo;
        miData[i].isCerrada = miData[i].isCerrada === true? "SI":"NO";
        miData[i].idCorrRuta = "<span id='chkCRL"+parseId(miData[i].idCiclo, 8)+"'>"+miData[i].id+"</span>";
    }
   
    $(tablaCCM_Mec).jqGrid('setGridParam',{
        data:miData
    });
//    $(tablaCCM_Mec).setCaption("CICLOS DE MEDICI&Oacute;N DE: "+$("#txtDescProvinciaCCM_Med").val()+"-"+$("#txtDescDistritoCCM_Med").val() + "PERIODO: "+dataSend.mes+"-"+dataSend.anio);
    $(tablaCCM_Mec).trigger('reloadGrid');
}

function confirmaCierreCiclosMedi(){
    var miData = {
        ciclosSelecc:[],
        idProvincia:$("#hddIdProvinCCM_Med").val(),
        idDistrito:$("#hddIdDistriCCM_Med").val(),
        mes:$("#txtHMesCCM_Med").val(),
        anio:$("#txtHAnioCCM_Med").val()
    }
    var data = $(tablaCCM_Mec).getGridParam('data');
    for(var i in data){
        if(data[i].isCerrada=="SI"){
            miData.ciclosSelecc.push(data[i].id);
        }
    }
    ajaxGeneral("cerrarCiclosMedicion.htm", miData,
        function(){
            $("#btnCerrarCicloMedicion_Med").button('option','disabled',true);
            setMensaje("#msjCierreCicloMedicion_Med","CERRANDO CICLO...",1);
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#msjCierreCicloMedicion_Med").html(msg);
            }, function(msg){
                $("#msjCierreCicloMedicion_Med").html(msg);
                $("#btnCerrarCicloMedicion_Med").button("option","disabled",false);
            }, function(msg){
                $("#msjCierreCicloMedicion_Med").html(msg);
                $("#btnCerrarCicloMedicion_Med").button("option","disabled",false);
            });
            obtenerCiclosCCM_Med(false);
        },function(){}, function(){
            $("#btnBuscarCCM_Med").button('option','disabled',false);
        });
}