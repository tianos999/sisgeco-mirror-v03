function inicia_cmed_busquedaAvanzadaConsultar(){
    $("#mensa1C").html("<span class='lbinfo'>LA CANTIDAD MINIMA DE DIGITOS DEL C&Oacute;DIGO DEL MEDIDOR ES 4</span>");

    $("#txtCodMedidorBAC").keyup(function(event){
        if($("#txtCodMedidorBAC").val().length>=4){
            if($("#mensaC").val()!="BUSCANDO..." && $("#mensa").val()!="Buscando..." && $("#mensa").val()!="buscando...")
                $("#btnBuscarBAC").button("option","disabled", false);
        }
    });
    saltoSiguiente("#txtCodMedidorBAC","#btnBuscarBAC");
    
    function invocaBuscarCons(){
        if($("#txtCodMedidorBAC").val().length>=4){
            $("#btnBuscarBAC").button("option","disabled", true);
            funcion_ajax_buscar_avanzadaConsultar($("#txtCodMedidorBAC").val(),$('#idFlujoBAC_Cmed').val());
        }else{
            $("#btnBuscarBAC").button("option","disabled", true);
        }
    }
    $("#btnRegresarBAC").click(function(){
        cargaDinamicoComercial($('#idFlujoBAC_Cmed').val(),"accionAtras","#administrarMedidorPadre_Cons");
    });
    $("#btnBuscarBAC").click(function(){
        $("#btnBuscarBAC").blur();
        invocaBuscarCons();
    });
    $("#btnBuscarBAC").button();
    $("#btnRegresarBAC").button();
    estilizaBoton("#btnBuscarBAC", BTN.BUSCAR);
    estilizaBoton("#btnRegresarBAC", BTN.ATRAS_REGRESAR);
    $("#btnBuscarBAC").button("option","disabled", true);
    $("#administrarMedidorPadre_Cons_busqava").show();
}