//FUNCIONES AJAX DE PROCESAR ESTADISTICAS
$.jsDate.config.defaultLocale='es';
$.jqplot.config.enablePlugins = true;
$.jqplot.config.catchErrors = true;
$.jqplot.config.errorMessage = 'UN ERROR OCURRI\xd3 AL OBTENER LA INFORMACI&Oacute;N DEL SUMINISTRO';
$.jqplot.config.errorBackground = '#fbeddf';
$.jqplot.config.errorBorder = '2px solid #aaaaaa';
$.jqplot.config.errorFontFamily = 'Tahoma';
$.jqplot.config.errorFontSize = '25pt';

function verificarEntradasCEP_ACon(){
    var test = [{
        id:"#txtPeriodoCEP_ACon",
        descripcion:"PERIODO"
    },{
        id:"#txtIdProvinciaCEP_ACon",
        descripcion:"PROVINCIA"
    },{
        id:"#txtIdDistritoCEP_ACon",
        descripcion:"DISTRITO"
    },{
        id:"#txtVolPromCEP_ACon",
        descripcion:"VOLUMEN"
    }];
    var mensaje = evaluarCamposVacios(test);
    if(mensaje.length !==0){
        setMensaje("#mensajeCons_ACon","CAMPOS FALTANTES: "+ mensaje, 3);
        return false;
    }   
    
    var periodoIn = $("#txtPeriodoCEP_ACon").val();
    var periodoMax = $("#txtHPeriodoCEP_ACon").val();
    var mes = Number(periodoIn.split("/")[0]);
    if( !(mes>0 && mes<13 )){
        setMensaje("#mensajeCons_ACon", "EL MES DEBE ESTAR ENTRE 01 Y 12", 3);
        return false;
    }
    var anio = Number(periodoIn.split("/")[1]);
    var periodo = anio * 100 + mes;    
    if(periodo> periodoMax){
        setMensaje("#mensajeCons_ACon", "EL PERIODO NO DEBE SER MAYOR A "+ periodoMax.substr(4, 2) +"/"+ periodoMax.substr(0, 4),  3);
        return false;
    }
    return true;   
}

function verificarEntradasSCEP_ACon(){
    setMensaje("#mensajeCons_ACon", "",1);
    var test = [{
        id:"#txtPeriodoSCEP_ACon",
        descripcion:"PERIODO"
    },{
        id:"#txtNumInscripcionSCEP_ACon",
        descripcion:"NUMERO_INSCRIPCI&Oacute;N"
    }];
    var mensaje = evaluarCamposVacios(test);
    if(mensaje.length !==0){
        setMensaje("#mensajeCons_ACon","CAMPOS FALTANTES: "+ mensaje, 3);
        return false;
    }
    var periodoIn = $("#txtPeriodoSCEP_ACon").val();
    var periodoMax = $("#txtHPeriodoCEP_ACon").val();
    var mes = Number(periodoIn.split("/")[0]);
    if( !(mes>0 && mes<13 )){
        setMensaje("#mensajeCons_ACon", "EL MES DEBE ESTAR ENTRE 01 Y 12", 3);
        return false;
    }
    var anio = Number(periodoIn.split("/")[1]);
    var periodo = anio * 100 + mes;    
    if(periodo> periodoMax){
        setMensaje("#mensajeCons_ACon", "EL PERIODO NO DEBE SER MAYOR A "+ periodoMax.substr(4, 2) +"/"+ periodoMax.substr(0, 4),  3);
        return false;
    }
    return true;
}

function getNomColACCEC(){
    var array = ['NInsc.','Cod.Cat.', 'Nombre','Reclamo','Situacion','Est. Cli.','Per. Ini','Per. Fin','Prob.','Prov.','Dist.'];
    return array;
}

function getColModACCEC(){
    var array=[
    hacerColumna('num_inscripcion','num_inscripcion',70,'center','num_inscripcion',true),
    hacerColumna('cod_catastral','cod_catastral',90,'left','cod_catastral',true),
    hacerColumna('nombre','nombre',200,'left','nombre',true),
    hacerColumna('reclamo_actual','reclamo_actual',40,'center','reclamo_actual',true),
    hacerColumna('situacion_con','situacion_con',50,'center','situacion_con',true),
    hacerColumna('estado_cliente','estado_cliente',50,'center','estado_cliente',true),
    hacerColumna('per_ini_usuario','per_ini_usuario',50,'center','per_ini_usuario',true),
    hacerColumna('per_fin_usuario','per_fin_usuario',50,'center','per_fin_usuario',true),
    hacerColumna('prob_subregistro','prob_subregistro',35,'center','prob_subregistro',true),
    hacerColumna('provincia','provincia',35,'center','provincia',true),
    hacerColumna('distrito','distrito',35,'center','distrito',true)
    ];
    return array;
}

function hacerColumna(n,i,w,a,j,s){
    var ob = {};
    ob.name=n;
    ob.index=i;
    ob.width=w;
    ob.align=a;
    ob.jsonmap=j;
    ob.sortable=s;
    return ob;
}

function hacerReaderJsonACCEC(){
    var ob = {};
    ob.root="rows";
    ob.page="page";
    ob.records="records";
    ob.repeatitems=false;
    ob.cell="cell";
    ob.id="0";
    return ob;
}

function consultarCEP_ACon(){    
    var periodo=$("#txtPeriodoCEP_ACon").val();
    periodo = periodo.replace("/", "");
    var datos = {
        periodo:periodo,
        provincia:$("#txtIdProvinciaCEP_ACon").val(),
        distrito:$("#txtIdDistritoCEP_ACon").val(),
        sector:$("#txtIdSectorCEP_ACon").val(),
        zona:$("#txtIdZonaCEP_ACon").val(),
        via:$("#txtIdViaCEP_ACon").val(),
        categoria:$("#txtIdCategoriaCEP_ACon").val(),
        subgrupo:$("#txtIdGrupoCEP_ACon").val(),
        prob_sub:$("#txtIdProbSubCEP_ACon").val(),
        volumen:$("#txtVolPromCEP_ACon").val(),
        fec_instalacion:$("#txtFecInsCEP_ACon").val()
    };
    var cadena = JSON.stringify(datos);
    var colNombres=getNomColACCEC();
    var columnas=getColModACCEC();
    var readerjson = hacerReaderJsonACCEC();    
    jQuery("#listCEP_ACon").jqGrid({
        loadui:"block",
        loadtext: "Cargando Suministros...",
        url:'seguridadComercial/cargarACConsultarEstadisticasConsumo.htm?data='+cadena,
        datatype: 'json',
        height: 'auto',
        rowNum: 5,
        rowList: [5,10,15],        
        mtype:'POST',
        jsonReader : readerjson,
        colNames:colNombres,
        colModel:columnas,
        pager: "#plistCEP_ACon",
        viewrecords: true,
        caption: "DETALLE DE ESTADISTICAS DE CONSUMO",
        loadBeforeSend: function(xhr){            
            $("#btnAnalizarCEP_ACon").show();
            $("#btnAnalizarCEP_ACon").button('option','disabled',true);
            $("#btnConsultarCEP_ACon").button('option','disabled',true);            
            setMensaje("#mensajeCons_ACon", "OBTENIENDO SUMINISTROS...",1);
        },
        onSelectRow: function(id){
            if(id){
                $("#btnAnalizarCEP_ACon").button("option", "disabled", false);
            }else{
                $("#btnAnalizarCEP_ACon").button("option", "disabled", true);
            }
        },
        gridComplete: function(){
            setMensaje("#mensajeCons_ACon", "LA CONSULTA HA RETORNADO "+$("#listCEP_ACon").getGridParam('records')+" SUMINISTRO(S)",2); 
            $("#btnConsultarCEP_ACon").button('option','disabled',false);
        }
    });
    $.addBtnImprimir("#listCEP_ACon");
}

function consultarSCEP_ACon(){    
    var colNombres=getNomColACCEC();
    var columnas=getColModACCEC();
    var periodo=$("#txtPeriodoSCEP_ACon").val();
    periodo = periodo.replace("/", "");
    var num_inscripcion = $("#txtNumInscripcionSCEP_ACon").val();
    var dataPost = {
        periodo : periodo, 
        num_inscripcion: num_inscripcion
    };
    ajaxGeneral("cargarACConsultarEstadisticasConsumoSuministro.htm", 
        dataPost, 
        function(){            
            setMensaje("#mensajeCons_ACon", "OBTENIENDO SUMINISTROS...",1);
            $("#btnConsultarSCEP_ACon").button('option','disabled',true);
        }, function(datar){  
            ejecutarSuccessDefault(datar, function(mensaje,datare){
                setMensaje("#mensajeCons_ACon", mensaje, 0);
                var mydata = JSON.parse(datare);
                $("#btnAnalizarSCEP_ACon").show();
                $("#btnAnalizarSCEP_ACon").button('option','disabled',true);                
                jQuery("#listSCEP_ACon").jqGrid({
                    loadui:"block",
                    loadtext: "Cargando Suministros...",
                    data: mydata,
                    datatype: 'local',
                    height: 'auto',
                    numRow: 5,
                    rowList: [1],
                    colNames:colNombres,
                    colModel:columnas,
                    pager: "#plistSCEP_ACon",
                    viewrecords: true,                                 
                    caption: "DETALLE DE ESTADISTICAS DE CONSUMO DE SUMINISTRO",
                    onSelectRow: function(id){
                        if(id){
                            $("#btnAnalizarSCEP_ACon").button("option", "disabled", false);
                        }else{
                            $("#btnAnalizarSCEP_ACon").button("option", "disabled", true);
                        }
                    }                
                });
            }, function(mensaje){
                setMensaje("#mensajeCons_ACon", mensaje, 3);
            }, function(mensaje){
                setMensaje("#mensajeCons_ACon", mensaje, 3);
            });
        }, function(a,b,errorThrow){
            setMensaje("#mensajeCons_ACon", errorThrow, 4);
        }, function(){
            $("#btnConsultarSCEP_ACon").button('option','disabled',false);
        }
        );
}

function verificarEntradasACCECS(){
    setMensaje("#mensajeCons_ACon", "",1);
    var test = [{
        id:"#txtPeriodoSCEP_ACon",
        descripcion:"PERIODO"
    },{
        id:"#txtNumInscripcionSCEP_ACon",
        descripcion:"NUMERO_INSCRIPCI&Oacute;N"
    }];
    var mensaje = evaluarCamposVacios(test);
    if(mensaje.length !==0){
        setMensaje("#mensajeCons_ACon","CAMPOS FALTANTES: "+ mensaje, 3);
        return;
    }
    var periodoIn = $("#txtPeriodoSCEP_ACon").val();
    var periodoMax = $("#txtHPeriodoCEP_ACon").val();
    var mes = Number(periodoIn.split("/")[0]);
    if( !(mes>0 && mes<13 )){
        setMensaje("#mensajeCons_ACon", "EL MES DEBE ESTAR ENTRE 1 Y 12", 3);
        return;
    }
    var anio = Number(periodoIn.split("/")[1]);
    var periodo = anio * 100 + mes;    
    if(periodo> periodoMax){
        setMensaje("#mensajeCons_ACon", "EL PERIODO NO DEBE SER MAYOR A "+ periodoMax%100 +"/"+ Number(periodoMax/100).toFixed(),  3);
        return;
    }
    setMensaje("#mensajeCons_ACon", "",1);
}

function funcion_cargar_acPeriodos_procesados(){    
    $("#refreshgridACperiodosProcesados").html("<table id='gridACperiodosProcesados' align='center'></table> \u000A   <div id='pgridACperiodosProcesados' align='center'></div>");
    var mydata;
    ajaxGeneral("cargarACPeriodosProcesados.htm", {
        seleccion:$("#txtPeriodoConsultar").val()
    },
    function(){
        $("#mensaACPEPCinfo").html("<span class='lbinfo'>PROCESANDO ...</span>");
        $("#btnACConsultarPeriodos").button("option","disabled",true);
    }, function(datar){
        mydata = JSON.parse(datar);
        if(mydata.length >0){
            jQuery("#gridACperiodosProcesados").jqGrid({
                data: mydata,
                datatype: "local",
                height: 'auto',
                rowNum: 10,
                rowList: [10,20,30],
                colNames:['PROVINCIA','DISTRITO', 'AÑO','MES','CATEGOR&Iacute;A','TOTAL'],
                colModel:[
                {
                    name:'descripcion_provincia',
                    index:'descripcion_provincia',
                    width:60,
                    align:'center'
                },

                {
                    name:'descripcion_distrito',
                    index:'descripcion_distrito',
                    width:90,
                    align:'center'
                },

                {
                    name:'anio',
                    index:'anio',
                    width:100,
                    align:'center'
                },

                {
                    name:'mes',
                    index:'mes',
                    width:100,
                    align:'center'
                },

                {
                    name:'categoria',
                    index:'categoria',
                    width:100,
                    align:'center'
                },

                {
                    name:'num',
                    index:'num',
                    width:100,
                    align:'center'
                }
                ],
                pager: "#gridACperiodosProcesados",
                viewrecords: true,
                sortname: 'descripcion_provincia',
                groupingView : {
                    groupField : ['descripcion_provincia']
                },
                caption: "PERIODOS PROCESADOS - ESTADISTICAS DE CONSUMOS"
            });
        }else
        {
            $("#mensaACPEPCinfo").html("<span class='lbinfo2'>NO SE ENCONTR&Oacute; DATOS</span>");
        }
    }, function(){ }, function(){
        $("#btnACConsultarPeriodos").button("option","disabled",false);
    });
}

function funcion_construir_acPeriodos_procesados(datos_periodos_procesados){
    $("#refreshgridACperiodosProcesados").html("<table id='gridACperiodosProcesados' align='center'></table> \u000A <div id='pgridACperiodosProcesados' align='center'></div>");
    jQuery("#gridACperiodosProcesados").jqGrid({
        data: datos_periodos_procesados,
        datatype: "local",
        height: 'auto',
        rowNum: 10,
        rowList: [10,20,30],
        colNames:['PROVINCIA','DISTRITO', 'ANO','MES','CATEGOR&Iacute;A','TOTAL'],
        colModel:[
        {
            name:'descripcion_provincia',
            index:'descripcion_provincia',
            width:60,
            align:'center'
        },

        {
            name:'descripcion_distrito',
            index:'descripcion_distrito',
            width:90,
            align:'center'
        },

        {
            name:'anio',
            index:'anio',
            width:100,
            align:'center'
        },

        {
            name:'mes',
            index:'mes',
            width:100,
            align:'center'
        },

        {
            name:'categoria',
            index:'categoria',
            width:100,
            align:'center'
        },

        {
            name:'num',
            index:'num',
            width:100,
            align:'center'
        }
        ],
        pager: "#gridACperiodosProcesados",
        viewrecords: true,
        sortname: 'descripcion_provincia',
        groupingView : {
            groupField : ['descripcion_provincia']
        },
        caption: "PERIODOS PROCESADOS - ESTADISTICAS DE CONSUMOS"
    });    
}

function funcion_acprocesar(){ 
    var data={};
    data.provincia=$("#txtIdProvinciaACP").val();
    data.distrito=$("#txtIdDistritoACP").val();
    data.categoria=$("#txtIdCategoriaACP").val();
    data.periodo=$("#txtPeriodoACP").val();
    
    ajaxGeneral("acverificarestadisticas.htm",data, 
        function(){
            $("#btnACProcesarEstadisticas").button("option","disabled", true);
        },
        function(datar){
            var data=JSON.parse(datar);
            var procesar;  
            if(data.id=="1"){               
                //preguntar antes de procesar
                $("#dialog-mensajeConfirmacionPEP_Acon").dialog("open");
            /*  if(confirm("Este periodo ya ha sido procesado anteriormente. \u00BFDesea procesarlo otra vez?")){
                    procesar ="1";
                }else{
                    procesar ="0";
                }*/
            }else{
                procesar ="1";
            }
            if(procesar=="1"){                
                funcion_acprocesar_estadisticas();
            }else{
                $("#cmbProvinciaAC").focus();
            }
        },function(){}, function(){});
  
}

function prepararGraficoS(){
    var nrow = $("#listSCEP_ACon").getGridParam('selrow');
    var row = jQuery("#listSCEP_ACon").getRowData(nrow);
    crearGrafico(row);
}

function prepararGrafico(){
    var nrow = $("#listCEP_ACon").getGridParam('selrow');
    var row = jQuery("#listCEP_ACon").getRowData(nrow);
    crearGrafico(row);
}

function crearGrafico(row){
    var ajaxloadin="<div class='divCargaChart'><p class='lblinfo2'>Construyendo Grafico...</p><p align='center' style='margin-top:150px;width=100%'><img src='resources/imagenes/loading_ajax.gif'></p></div>";

    $.ajax({
        type: 'POST',
        async:true,
        data:{
            num_inscripcion: row.num_inscripcion,
            periodo_inicial: row.per_ini_usuario,
            periodo_fin: row.per_fin_usuario,
            provincia: row.provincia,
            distrito: row.distrito
        },
        url: "seguridadComercial/obtenerConsumosDeSuministro.htm",
        beforeSend: function(){
            $("#dialog-charACCEC").html(ajaxloadin);
            $("#dialog-charACCEC").append("<div id='contenidoDialog' style='width:100%; height:370px;'></div>");
            $("#dialog-charACCEC").dialog("open");
        },
        success: function(datar){
            //$("#chart").html(datar);
            var mydata = JSON.parse(datar);
            var line1= [];
            for(var  i in mydata){
                line1[i]= [mydata[i].fecha,mydata[i].consumo];
            }
            dibujar(line1);
            llenarGridHistConsumo(mydata);
        },
        complete: function(){
          
        },
        error: function(A,B,C){
       
        }
    });
}

function dibujar(line1){
    //30 le doy en promedio qe va a hacer el ancho de cada periodo en el char

    var ancho=150+line1.length*30;
    $("#contenidoDialog").html("<div id='chart' style='margin-top:20px; width:"+ancho+"px; height:350px;'></div>");
    plot1 = $.jqplot('chart', [line1], {
        title:'CONSUMO DE SUMINISTROS <html><br></html>',
        seriesDefaults: {
            pointLabels:{
                location:'n',
                ypadding:5,
                hideZeros: true
            }
        },
        axes:{
            xaxis:{
                label:'Periodos',
                renderer:$.jqplot.DateAxisRenderer,
                tickInterval:'1 month',
                rendererOptions:{
                    tickRenderer:$.jqplot.CanvasAxisTickRenderer
                },
                tickOptions:{
                    formatString:'%b, %Y',
                    fontSize:'10pt',
                    fontFamily:'Tahoma',
                    angle:-90,
                    fontWeight:'normal',
                    fontStretch:1
                }
            },
            yaxis:{
                label:'Volumen',
                labelRenderer:$.jqplot.CanvasAxisLabelRenderer
            }
        },
        series:[{
            lineWidth:1,
            markerOptions:{
                style:'filledCircle',
                size: 5
            }            
        }]
    });

    $('div').remove('.divCargaChart');
}

function verificarEntradasACPEPP(){
    var mensaje ="";
    var periodo = $("#txtPeriodoACP").attr("value");
    var provincia = $("#txtIdProvinciaACP").val();
    var distrito = $("#txtIdDistritoACP").val();
    var categoria = $("#txtIdCategoriaACP").val();
    var verificar = true;
    if(periodo.length  !=6){
        mensaje = mensaje + " periodo (6 caracteres)";
        verificar=false;
    }
    if(provincia>0){}
    else{
        mensaje=mensaje +" provincia.";
        verificar=false;
    }
    if(distrito>0){}else{
        mensaje=mensaje +" distrito.";
        verificar=false;
    }
    if(categoria>0){}else{
        if(categoria==-1){}else{
            mensaje=mensaje +" categoria.";
            verificar=false;
        }
    }
    $("#mensajeACPEPPinfo").html(mensaje===""?"":"<span class='lbFracaso'>Completar campos: "+mensaje+"</span>");
    return verificar;
}

function verificarEntradasACPEPC(){
    var mensaje ="";
    var periodo = $("#txtPeriodoConsultar").attr("value");
    var verificar = true;
    if(periodo.length  != 6){
        mensaje = mensaje + " periodo (6 caracteres)";
        verificar=false;
    }
    
    $("#mensaACPEPCinfo").html(mensaje===""?"":"<span class='lbFracaso'>Error en los campos: "+mensaje+"</span>");
    return verificar;
}



function llenarGridHistConsumo(mydata){
    $("#contenidoDialog").append("<div id='refreshgridHistConsumo' align='center' style='margin-bottom:10px; margin-left:50px; margin-top: 20px; width: 400px; height: auto;'> </div>");
    $("#refreshgridHistConsumo").html("<table id='gridHistConsumo' align='center'></table>");
    $("#refreshgridHistConsumo").append("<div id='pgridHistConsumo' align='center'></div> ");
    
    jQuery("#gridHistConsumo").jqGrid({
        data: mydata,
        datatype: "local",
        height: 'auto',
        rowNum: 6,
        rowList: [6,12],
        colNames:['Mes','Ano', 'Consumo'],
        colModel:[
        {
            name:'mesL',
            index:'mesL',
            width:120,
            align:'left'
        },

        {
            name:'anoL',
            index:'anoL',
            width:120,
            align:'center'
        },

        {
            name:'consumo',
            index:'consumo',
            width:120,
            align:'center'
        }
        ],
        pager: "#pgridHistConsumo",
        viewrecords: true,        
        caption: "HIST&Oacute;RICO DE CONSUMO DEL SUMINISTRO"
    });
}