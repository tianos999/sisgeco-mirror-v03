/* 
 * @autor pk
 */
var arrayComponentes_CobJud;


function after_ready_cob_reportes_judiciales(listaProceso,usuarioProvincia,usuarioDistrito,listaProvincias){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txt_id_provincia_REP_COB",
        descCompProvincia : "#txt_desc_provincia_REP_COB",
        idCompDistrito : "#txt_id_distrito_REP_COB",
        descCompDistrito : "#txt_desc_distrito_REP_COB",
        idCompSiguiente : "#txt_fec_inicial_REP_JUD_COB",
        clickIguales : true
    }
//    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    
    
    $("#btnGenerarREP_JUD_COB").button();
    estilizaBoton("#btnGenerarREP_JUD_COB", BTN.GENERAR);
    var mydata = [        
    {
        id:"1",
        invdate:"PROCESOS JUDICIALES",
        name:"<input  type=radio id=b1REP_JUD_COB name=bREP_JUD_COB value='1' onclick='habilitar_REP_JUD_COB()' />"
    }
    
    ];
    jQuery("#list48REP_JUD_COB").jqGrid({
        data: mydata,
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowList: [15],
        colNames:['N&#176','Tipo de Reporte', 'Reporte'],
        colModel:[
        {
            name:'id',
            index:'id', 
            width:25, 
            sorttype:"int", 
            align: 'center'
        },

        {
            name:'invdate',
            index:'invdate', 
            width:400,
            align:'left',
            classes:'textUpper'
        },

        {
            name:'name',
            index:'name', 
            width:200, 
            align:'center',
            editable:true
        },
        ],
        pager: "#plist48REP_JUD_COB",
        viewrecords: true,
        sortname: 'id',
        groupingView : {
            groupField : ['name']
        }
    });
    $.addBtnImprimir("#list48REP_JUD_COB");
    cargaDataAutoComp(agregaItemTodos(listaProceso),"#txt_id_proceso_REP_COB" ,"#txt_desc_proceso_REP_COB","#btnGenerarREP_JUD_COB");
//    asignarValorAC("#txt_id_proceso_REP_COB", "#txt_desc_proceso_REP_COB",'-1');
    $(".divReporteCobJud").each(function(){
        $(this).hide()
    });
    $("#btnGenerarREP_JUD_COB").button("option","disabled", true);  
    registrarFechasDependientes("txt_fec_inicial_REP_JUD_COB","txt_fec_final_REP_JUD_COB", null,null ,null, true);
    $("#txt_fechaInicioRep_Mac").click(function(){
        $("#txt_fechaInicioRep_Mac").val("")  ;
        $("#txt_fechaFinRep_Mac").val("")  ;
    });
    
    $("input[name=bREP_JUD_COB]").click(function () {
        
        $("#btnGenerarREP_JUD_COB").button("option","disabled", false);  
        var sel=$('input[name=bREP_JUD_COB]:checked').attr('value');
        $(".divReporteCobJud").each(function(){
            $(this).hide()
        });
        switch(sel){
            case '1':
                
                $("#divPD_Jud_Cob11").show(); 
                $("#divPD_Jud_Cob21").show();
                $("#divPD_Jud_Cob31").show();
//                $("#txt_id_provincia_REP_COB").focus();
                completaValores_CobJud([0,1,2]);
                autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
                break;             

        } 
            
    }); 
    
}
function completaValores_CobJud(arrComponentes){
    arrayComponentes_CobJud= [];
    for(var i in arrComponentes){
        switch(arrComponentes[i]){
            case 0:
                arrayComponentes_CobJud= arrayComponentes_CobJud.concat([{
                    "id":"#txt_id_provincia_REP_COB" , 
                    "descripcion":"PROVINCIA"
                },
                {
                    "id":"#txt_id_distrito_REP_COB" , 
                    "descripcion":"DISTRITO"
                }]);
                break;            
            case 1:
                arrayComponentes_CobJud= arrayComponentes_CobJud.concat([{
                    "id":"#txt_fec_inicial_REP_JUD_COB" , 
                    "descripcion":"FECHA_INICIAL"
                },
                {
                    "id":"#txt_fec_final_REP_JUD_COB" , 
                    "descripcion":"FECHA_FINAL"
                }
                ]);
                break;                                     
            case 2:
                arrayComponentes_CobJud= arrayComponentes_CobJud.concat([{
                    "id":"#txt_id_proceso_REP_COB" , 
                    "descripcion":"PROCESO"
                }]);
                break; 
        
        }    
    }           
}
function habilitar_REP_JUD_COB(){
    $("#msjReporte").text("");
    $("#btnGenerarREP_JUD_COB").button("option", "disabled", false);
}  
function limpia_espacios(id){
    return $.trim(id);
}
function generarReporteCOB(){
    
    $("#mensaje_COB_REP").text("");
    $("#txt_id_provincia_REP_COB_H").val($("#txt_id_provincia_REP_COB").val());
    $("#txt_id_distrito_REP_COB_H").val($("#txt_id_distrito_REP_COB").val());
    var form=$("#formREP_JUD_COB").serialize();
    var mensaje = evaluarCamposVacios(arrayComponentes_CobJud);
    if($.trim(mensaje).length!=0)
    { 
        $("#mensaje_COB_REP").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>"); 
    }else{
        /*$.download('GenerarReporteMAC.htm','filename=reporte&format=pdf&'+form,"btnGenerarREP_JUD_COB","msjReporte");
        $("#btnGenerarREP_JUD_COB").button("option", "disabled", true);    */
        var data={
            nro_reporte:$('input[name=bREP_JUD_COB]:checked').attr('value')
        }
        ajaxGeneral("verificarReportesCobranza.htm", data, 
            function(){
                $("#btnGenerarREP_JUD_COB").button("option","disabled",true);
            }, 
            function(datar){
                ejecutarSuccessDefault(datar, function(msg,datat){
                    $("#mensaje_COB_REP").html(msg);                    
                    $.download('GenerarReporteProcesosJudiciales.htm','filename=reporte&format=pdf&' + form,"btnGenerarREP_JUD_COB","mensaje_COB_REP", "GENERANDO REPORTE",
                        "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
                }, function(msg){
                    $("#mensaje_COB_REP").html(msg);
                }, function(msg){
                    $("#mensaje_COB_REP").html(msg);
                })
                
            },function(){},function(){
                $("#btnGenerarREP_JUD_COB").button("option","disabled",false);
            }, true);
    }
          
}
function limpia_espacios(id){
    return $.trim(id);
}
function habilitar_REP_JUD_COB()
{
    $("#mensaje_COB_REP").text("");
    $("#btnGenerarREP_JUD_COB").button("option", "disabled", false);
}