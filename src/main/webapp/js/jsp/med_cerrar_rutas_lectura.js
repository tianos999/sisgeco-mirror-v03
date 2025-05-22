/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var tablaCRL_Mec = "#listaCRL_Med";  
var pieCRL_Mec ="#plistaCRL_Med";

function inicializar_med_cerrar_rutas_lectura(listaProvinciasCRL, usuarioProvincia, usuarioDistrito, objPeriodo,isPeriodoAbierto){    
    asignarEventosCRL_Med();   
    crearComponentesCRL_Med(listaProvinciasCRL, usuarioProvincia, usuarioDistrito, objPeriodo,isPeriodoAbierto);
    adcoui("#btnCerrarRuta_Med", false);         
    $("#txtMesCRL_Med").focus();
}

function crearComponentesCRL_Med(listaProvinciasCRL, usuarioProvincia, usuarioDistrito, objPeriodo,isPeriodoAbierto){
     
    $("#btnBuscarCRL_Med").button();
    $("#btnCerrarRuta_Med").button();
    $("#btn_seleccionar_rangoCRL_Med").button();
    $("#btn_chekear_todosCRL_Med").button();
    
    estilizaBoton("#btnBuscarCRL_Med", BTN.BUSCAR);
    estilizaBoton("#btnCerrarRuta_Med", BTN.GUARDAR);
    saltoSiguiente("#txtIdDistritoCRL_Med", "#txtIdCicloCRL_Med");
    saltoSiguiente("#txtIdCicloCRL_Med", "#btnBuscarCRL_Med");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaCRL_Med", null,
        function(){            
            confirmarCRL_Med();
            $("#dialog-ConfirmaCRL_Med").dialog("close");
        },
        function(){
            $("#dialog-ConfirmaCRL_Med").dialog("close");
        },
        "&#191EST&Aacute; SEGURO DE CERRAR RUTA DE LECTURA?");
    crearTablaCRL_Med();
    verificarCambiosAC("#txtIdProvinciaCRL_Med", ["#txtDescProvinciaCRL_Med","#txtIdDistritoCRL_Med", "#txtDescDistritoCRL_Med"]);
    var idSiguientePeriodo = usuarioProvincia==0?"#txtIdProvinciaCRL_Med":usuarioDistrito==0?"#txtIdDistritoCRL_Med":"#btnBuscarCRL_Med";
    if(isPeriodoAbierto){
        crearPeriodo("#txtMesCRL_Med", "#txtHPeriodoCRL_Med", "#txtAnioCRL_Med", "#txtHPeriodoCRL_Med", objPeriodo, idSiguientePeriodo);
    }else{
           $("#btnBuscarCRL_Med").button('option','disabled',true);
        setMensaje("#msjCierreRutaLectura_Med", "NO SE HA ENCONTRADO UN PERIODO ABIERTO",3);
    }
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasCRL,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,   
        idCompProvincia : "#txtIdProvinciaCRL_Med",
        descCompProvincia : "#txtDescProvinciaCRL_Med",
        idCompDistrito : "#txtIdDistritoCRL_Med",
        descCompDistrito : "#txtDescDistritoCRL_Med",            
        idCompSiguiente : "#btnBuscarCRL_Med",
        clickIguales : true,
        funcionDistrito : functionDistritoAutoCompMed_CRL
    }
   
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
       
}

function asignarEventosCRL_Med(){
    saltoSiguiente("#txt_num_ruta_inicioCRL_Med","#txt_num_ruta_finCRL_Med","num");
    saltoSiguiente("#txt_num_ruta_finCRL_Med","#btn_seleccionar_rangoCRL_Med","num");
    $("#btnCerrarRuta_Med").click(function(){        
        var data = $(tablaCRL_Mec).getGridParam('data');
        var contRutasCerrar = 0;
        for(var i in data){
            if(data[i].isCerrada=="SI"){
                contRutasCerrar++;
            }
        }
        if(contRutasCerrar===0){
            gotoHead();
            setMensaje("#msjCierreRutaLectura_Med","NO HA SELECCIONADO RUTAS PARA CERRAR",3);        
        }else{
            $("#msjCierreRutaLectura_Med").html("");
            $("#dialog-ConfirmaCRL_Med").dialog("open");                
        }
    });
    
    $("#btnBuscarCRL_Med").click(function(){        
        var prueba = [{
            id:"#txtMesCRL_Med",
            descripcion:"MES"
        },{
            id:"#txtAnioCRL_Med",
            descripcion:"A&Ntilde;O"
        },{
            id:"#txtIdProvinciaCRL_Med",
            descripcion:"PROVINCIA"
        },{
            id:"#txtIdDistritoCRL_Med",
            descripcion:"DISTRITO"
        },{
            id:"#txtIdCicloCRL_Med",
            descripcion:"CICLO"
        }];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            gotoHead();
            setMensaje("#msjCierreRutaLectura_Med","CAMPOS FALTANTES: "+mensaje,3);  
        }else{
            setMensaje("#msjCierreRutaLectura_Med","BUSCANDO...",1);
            $("#msjConfirmaCierreRutaLectura_Med").empty();
            obtenerRutasCRL_Med(true);
        } 
    });
    
    $("#btn_chekear_todosCRL_Med").click(function(){
        if($("#btn_chekear_todosCRL_Med").text()=="SELECCIONAR TODOS"){
            checkearTodasRutasCRL_Med(true);
            $("#btn_chekear_todosCRL_Med").html("<span class='ui-button-text'>DESMARCAR TODOS</span>");            
        }
        else{            
            $("#btn_chekear_todosCRL_Med").html("<span class='ui-button-text'>SELECCIONAR TODOS</span>");
            checkearTodasRutasCRL_Med(false);        
        }
    });
    
    $("#btn_seleccionar_rangoCRL_Med").click(function(){
        var a1=parseInt($("#txt_num_ruta_inicioCRL_Med").val());
        var a2=parseInt($("#txt_num_ruta_finCRL_Med").val());
        var boo1=false;
        var boo2=false;
        if(a1<=a2){
        
            var dataTab = eval($(tablaCRL_Mec).getGridParam('data'));
            for(var i in dataTab){
                var aux=parseInt(dataTab[i].idCorrRuta);
                if(aux==a1){
                    boo1=true;
                }
                if(aux==a2){
                    boo2=true;
                }
            }
            if(boo1&&boo2){
                for(var i in dataTab){
                    var aux=parseInt(dataTab[i].idCorrRuta);
                    if(aux>=a1&&aux<=a2){
                        dataTab[i].isCerrada="SI";
                    }
                }
                $(tablaCRL_Mec).clearGridData();                
                $(tablaCRL_Mec).jqGrid('setGridParam',{
                    data:dataTab
                });
                $(tablaCRL_Mec).trigger('reloadGrid');   
    
            }
            if(!boo1){
                $("#msjCierreRutaLectura_Med").html("<span class='lbFracaso'>EL RUTA DE INICIO INGRESADA NO EXISTE </span>");    
            }
            if(!boo2){
                $("#msjCierreRutaLectura_Med").html("<span class='lbFracaso'>EL RUTA DE FIN INGRESADA NO EXISTE </span>");    
            }
        }else{
            $("#msjCierreRutaLectura_Med").html("<span class='lbFracaso'>EL RUTA DE FIN DEBE SER MAYOR A LA RUTA DE INICIO</span>");
            $("#txt_num_ruta_inicioCRL_Med").focus();
        }
    });
}

function crearTablaCRL_Med(){
    var lastSel; 
    jQuery(tablaCRL_Mec).jqGrid({
        data: [],
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: 'auto',
        width:450,
        rowNum: 15,
        rowList: [15],
        colNames:['Id','Ruta','Ciclo','Sector','Atipicas','Criticadas','Leidas','Registradas','Resueltas','&#191Cerrar?'],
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
            name:'idCorrRuta',
            index:'idCorrRuta', 
            width:1,sorttype:"int",
            align:'center'
        },
        {
            name:'cic',
            index:'cic', 
            width:1,sorttype:"int",
            align:'center'
        },
        {
            name:'sec',
            index:'sec', 
            width:1,sorttype:"int",
            align:'center'
        },        
        {
            name:'ati',
            index:'ati', 
            width:1,sorttype:"int",
            align:'center'
        },
        {
            name:'cri',
            index:'cri', 
            width:1,sorttype:"int",
            align:'center'
        },
      
        {
            name:'lei',
            index:'lei', 
            width:1,sorttype:"int",
            align:'center'
        },
        {
            name:'reg',
            index:'reg', 
            width:1,sorttype:"int",
            align:'center'
        },
        {
            name:'res',
            index:'res', 
            width:1,sorttype:"int",
            align:'center'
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
            editable: true,
            edittype:"checkbox", 
            editoptions: {
                value:"SI:NO",
                dataEvents: [dataEventsChkJqgrid(tablaCRL_Mec,{
                    'id':'0',
                    'idCorrRuta':'',
                    'sec':'',
                    'cic':'',
                    'ati':'',
                    'cri':'',
                    'lei':'',
                    'reg':'',
                    'res':'',
                    'isCerrada':''
                })]
            }
        }

        ],
        pager: pieCRL_Mec,
//        sortname:'idCorrRuta',
//        sortorder:'asc',
        viewrecords: true,
        onSelectRow: function(id){
            if(id && id!==lastSel){ 
                $(tablaCRL_Mec).saveRow(lastSel,true,'clientArray'); 
                lastSel=id;                    
            }
            $(tablaCRL_Mec).editRow(id, true);
        }, 
        caption :'RUTAS DE LECTURA'
    }
    );     
        
    $.addBtnImprimir(tablaCRL_Mec);
}

function functionDistritoAutoCompMed_CRL(idProvincia){
    return function(idDistrito){
        $("#hIdProvinciaCRL_Med").val($("#txtIdProvinciaCRL_Med").val());
        $("#hIdDistritoCRL_Med").val($("#txtIdDistritoCRL_Med").val());
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloCRL_Med", "#txtDescCicloCRL_Med", "#btnBuscarCRL_Med");
    };
}

function obtenerRutasCRL_Med(mostrarMsjCierreRutaLectura_Med){    
    var dataSend = {
        anio: $("#txtAnioCRL_Med").val(),
        mes: $("#txtMesCRL_Med").val(),
        idProvincia: $("#txtIdProvinciaCRL_Med").val(),
        idDistrito: $("#txtIdDistritoCRL_Med").val(),
        idCiclo: $("#txtIdCicloCRL_Med").val()
    };
    
    ajaxGeneral("buscarRLHabilitadas.htm", dataSend, 
        function(){
            $("#txtHMesCRL_Med").val(dataSend.mes);
            $("#txtHAnioCRL_Med").val(dataSend.anio);
            $("#btnBuscarCRL_Med").button('option','disabled',true);                    
            $(tablaCRL_Mec).clearGridData();
            $(tablaCRL_Mec).setCaption("RUTAS DE LECTURA");
            if(mostrarMsjCierreRutaLectura_Med)
                setMensaje("#msjCierreRutaLectura_Med","BUSCANDO...",1);
        }, function(miData){
            ejecutarSuccessDefault(miData, function(msg,data){
                if(mostrarMsjCierreRutaLectura_Med)
                    $("#msjCierreRutaLectura_Med").html(msg);                
                var datare = JSON.parse(data);
                setListaATablaCRL_Med(datare, dataSend);
                if(datare.length>0){                    
                    adcoui("#btnCerrarRuta_Med", true);
                }            
            }, function(msg){
                $("#msjCierreRutaLectura_Med").html(msg);
                adcoui("#btnCerrarRuta_Med", false);                                
            }, function(msg){
                $("#msjCierreRutaLectura_Med").html(msg);
                adcoui("#btnCerrarRuta_Med", false);                
            });
        },function(){}, function(){
            adcoui("#btnBuscarCRL_Med", true);            
        }
        );
}
    
function setListaATablaCRL_Med(miData, dataSend){     
    for(var i in miData){
        //miData[i].id= miData[i].idCorrRuta;
        miData[i].isCerrada = miData[i].isCerrada === true? "SI":"NO";
    //        miData[i].idCorrRuta = "<span id='chkCRL"+parseId(miData[i].idCorrRuta, 8)+"'>"+miData[i].id+"</span>";
    
        
    }
    $(tablaCRL_Mec).jqGrid('setGridParam',{
        data:miData
    });
    $(tablaCRL_Mec).setCaption("RUTAS DE LECTURA DE: "+$("#txtDescProvinciaCRL_Med").val()+"-"+$("#txtDescDistritoCRL_Med").val() + "PERIODO: "+dataSend.mes+"-"+dataSend.anio);
    $(tablaCRL_Mec).trigger('reloadGrid');
}

function confirmarCRL_Med(){        
    var miData ={
        idProvincia:$("#hIdProvinciaCRL_Med").val(),
        idDistrito:$("#hIdDistritoCRL_Med").val(), 
        mes:$("#txtHMesCRL_Med").val(),        
        anio:$("#txtHAnioCRL_Med").val()     
    };
    var rutasSelecc=[];    
    var data = $(tablaCRL_Mec).getGridParam('data');    
    for(var i in data){
        if(data[i].isCerrada=="SI"){
            rutasSelecc.push({
                id:data[i].id, 
                ciclo: data[i].cic
            });
        }
    }    
    miData.rutasSelecc= JSON.stringify(rutasSelecc);    
    ajaxGeneral("cerrarRutasLectura.htm", miData, 
        function(){
            $("#btnCerrarRuta_Med").button('option','disabled',true);            
            setMensaje("#msjCierreRutaLectura_Med","CERRANDO RUTAS...",1);
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#msjCierreRutaLectura_Med").html(msg); 
                obtenerRutasCRL_Med(false);
            }, function(msg,dataFracaso){
                if(dataFracaso!=""){
                    var datare = JSON.parse(dataFracaso);
                    var ruta = "";
                    var mensaje = "";
                    for(var i in datare){
                        ruta = ruta + datare[i].key+", ";
                        mensaje = datare[i].value;
                    }
                    $("#msjCierreRutaLectura_Med").html(msg.split("</span>")[0] + " RUTA: "+ruta.substring(0,ruta.lastIndexOf(", "))+ "; " +mensaje+"</span>");
                }else{
                    $("#msjCierreRutaLectura_Med").html(msg);
                }
                $("#btnCerrarRuta_Med").button("option","disabled",false);
            }, function(msg){
                $("#msjCierreRutaLectura_Med").html(msg);
                $("#btnCerrarRuta_Med").button("option","disabled",false);
            });
            
        },function(){}, function(){
            $("#btnBuscarCRL_Med").button('option','disabled',false);
            
        }
        );
            
    
}



function checkearTodasRutasCRL_Med(boo){
    var dataTab = eval($(tablaCRL_Mec).getGridParam('data'));
    for(var i in dataTab){            
        dataTab[i].isCerrada=eval(boo)?"SI":"NO";
    }
    $(tablaCRL_Mec).clearGridData();                
    $(tablaCRL_Mec).jqGrid('setGridParam',{
        data:dataTab
    });
    $(tablaCRL_Mec).trigger('reloadGrid');   
}
