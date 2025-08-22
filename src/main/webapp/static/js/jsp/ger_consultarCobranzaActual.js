
var listaRecaudacion;
function inicializar_ger_consultarCobranzaActual(){
    
    $("#btnActualizar_ger").button();
    estilizaBoton("#btnActualizar_ger", BTN.ACTUALIZAR_RECARGAR);
    
    $("#btnActualizar_ger").click(function(){
       $("#btnActualizar_ger").show();
       actualizarCobranza_CCA_ger(); 
    });
}
function after_ready_ger_consultarCobranzaActual(){
     $("#btnActualizar_ger").click();
}
function actualizarCobranza_CCA_ger(){
    
     ajaxGeneral("consultarCobranzaActual.htm", null, 
        function(){
            $("#btnActualizar_ger").button('option','disabled',true);
            setMensaje("#mensajeConsultarCobranzaActual", "ACTUALIZANDO...", 1);
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                listaRecaudacion=JSON.parse(data);
                $("#treeGrid_GER_CONCOBRACT").html(generaTablaGerConCobActual(listaRecaudacion));
                $("#mensajeConsultarCobranzaActual").html(msg);
                //cargarTreeGrid_CCA_ger();
            }, function(msg){
                $("#mensajeConsultarCobranzaActual").html(msg);
                $("#btnActualizar_ger").button("option","disabled",false);
            }, function(msg){
                $("#mensajeConsultarCobranzaActual").html(msg);
                $("#btnActualizar_ger").button("option","disabled",false);
            });
            
        },function(){}, function(){$("#btnActualizar_ger").button('option','disabled',false);}
        );
}

function generaTablaGerConCobActual(dataJson){
    var margenizq = 10;
    var html='<table width="70%">';
    html+='<tr><td>OFICINAS DE RECAUDACION</td><td style="text-align:right;">MONTO RECAUDADO</td></tr>';
    html+="<tr><td colspan=2><hr/></td></tr>";
    for(var i in dataJson){
        html+="<tr>";
        if(dataJson[i].tableBeanBinding_Cobranza_ActualPK.nivel != 0 && dataJson[i].tableBeanBinding_Cobranza_ActualPK.posicion == 0){
            html+='<td style="padding-left:'+(1*margenizq)+'px;" >';
        }else if(dataJson[i].tableBeanBinding_Cobranza_ActualPK.nivel != 0 && dataJson[i].tableBeanBinding_Cobranza_ActualPK.posicion != 0){
            html+='<td style="padding-left:'+(2*margenizq)+'px;" >';
        }else{
            html+='<td>';
        }
        html+=dataJson[i].descripcion;
        html+='</td>';
        html+='<td style="text-align:right;">';
        html+=parseFloat(dataJson[i].montoRecaudado).toFixed(2);
        html+="</td>";
        html+="</tr>";
    }
    html+="</table>";
    return html;
}

function obtenerRecaudacionPorNivelYPosicion(nivel, posicion){
    var recaudacion="0.00";
    for(var i in listaRecaudacion)
        if(listaRecaudacion[i].tableBeanBinding_Cobranza_ActualPK.nivel==nivel && listaRecaudacion[i].tableBeanBinding_Cobranza_ActualPK.posicion==posicion){
              recaudacion= listaRecaudacion[i].montoRecaudado;
              break;
        }
    return recaudacion;
}

function cargarTreeGrid_CCA_ger(){

        var data = [
        {
            "id": "0", 
            "nivel": "TODA LA EMPRESA", 
            "recaudado": obtenerRecaudacionPorNivelYPosicion(1,0),
            "children":
            [
            {
                "id": "1", 
                "nivel": "CHULUCANAS-MORROPON", 
                "recaudado": obtenerRecaudacionPorNivelYPosicion(2,2),
                "children":
                [
                {
                    "id": "2", 
                    "nivel": "CHULUCANAS", 
                    "recaudado": obtenerRecaudacionPorNivelYPosicion(3,4)
                },
                {
                    "id": "3", 
                    "nivel": "MORROPON", 
                    "recaudado":obtenerRecaudacionPorNivelYPosicion(3,5) 
                }
                ]
            },
            {
                "id": "4", 
                "nivel": "CUZCO-CATACAOS-LAS LOMAS", 
                "recaudado": obtenerRecaudacionPorNivelYPosicion(2,1),
                "children":
                [
                {
                    "id": "5", 
                    "nivel": "CUZCO", 
                    "recaudado": obtenerRecaudacionPorNivelYPosicion(3,1)
                },

                {
                    "id": "6", 
                    "nivel": "CATACAOS", 
                    "recaudado":obtenerRecaudacionPorNivelYPosicion(3,3) 
                },
                {
                    "id": "8", 
                    "nivel": "LAS LOMAS", 
                    "recaudado": obtenerRecaudacionPorNivelYPosicion(3,2)
                }
                ]
            },
            {
                "id": "9", 
                "nivel": "PAITA-EL ARENAL", 
                "recaudado": obtenerRecaudacionPorNivelYPosicion(2,3),
                "children":
                [
                {
                    "id": "10", 
                    "nivel": "PAITA", 
                    "recaudado": obtenerRecaudacionPorNivelYPosicion(3,6)
                }
                ]
            },
            {
                "id": "12", 
                "nivel": "TALARA", 
                "recaudado": obtenerRecaudacionPorNivelYPosicion(2,5),
                "children":
                [
                {
                    "id": "13", 
                    "nivel": "TALARA", 
                    "recaudado": obtenerRecaudacionPorNivelYPosicion(3,8)
                },
                {
                    "id": "14", 
                    "nivel": "NEGRITOS", 
                    "recaudado":obtenerRecaudacionPorNivelYPosicion(3,9)
                },
                {
                    "id": "15", 
                    "nivel": "ORGANOS", 
                    "recaudado": obtenerRecaudacionPorNivelYPosicion(3,10)
                },
                {
                    "id": "16", 
                    "nivel": "MANCORA", 
                    "recaudado": obtenerRecaudacionPorNivelYPosicion(3,11)
                }
                ]
            },
            {
                "id": "17", 
                "nivel": "SULLANA", 
                "recaudado": obtenerRecaudacionPorNivelYPosicion(2,4),
                "children":
                [
                {
                    "id": "18", 
                    "nivel": "SULLANA", 
                    "recaudado": obtenerRecaudacionPorNivelYPosicion(3,7)
                }
                ]
            }
            ]
        }
        ];

        var source =
        {
            dataType: "json",
            dataFields: [
            {
                name: "nivel", 
                type: "string"
            },
            {
                name: "recaudado", 
                type: "number"
            },
            {
                name: "id", 
                type: "number"
            },
            {
                name: "children", 
                type: "array"
            }
            //{ name: "location", type: "string" }
            ],
            hierarchy:
            {
                root: "children"
            },
            localData: data,
            id: "id"
        };

        var dataAdapter = new $.jqx.dataAdapter(source, {
            loadComplete: function () {

            }
        });
        // create jqxTreeGrid.
        $("#treeGrid").jqxTreeGrid(
        {
            source: dataAdapter,
            altRows: true,
            columnsResize: true,
            //checkboxes:true,
            ready: function () {
            //$("#treeGrid").jqxTreeGrid('expandRow', '1'); 
            //$("#treeGrid").jqxTreeGrid('expandRow', '2');
            },
            columns: [
            {
                text: "<font color=#2e6e9e><b>Nivel</b></font>", 
                columnGroup: "colGroup", 
                align: "center", 
                dataField: "nivel", 
                width: 300
            },
            {
                text: "<font color=#2e6e9e><b>Recaudado (S/)</b></font>", 
                columnGroup: "colGroup", 
                cellsAlign: "center", 
                align: "center", 
                dataField: "recaudado", 
                cellsFormat: "f2", 
                width: 250
            }//,
            //{ text: "Location", columnGroup: "colGroup", dataField: "location", cellsAlign: "center", align: "center", width: 250 }
            ],
            columnGroups:
            [
            {
                text: "<font color=#2e6e9e><b>COBRANZA ACTUAL</b></font>", 
                name: "colGroup", 
                align: "center"
            }
            ]
        });
    
}