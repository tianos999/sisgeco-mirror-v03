function inicializar_med_generarCargaInicial(listaProvinciasGenCarg,usuarioProvincia,
    usuarioDistrito,usuarioZonal){
    $("#btnSiguienteGenCarg_Med").button();
    $("#btnSiguienteGenCarg_Med").click(function(){        
        var prueba = [
        {
            id:"#txtIdProvinciaGenCarg_Med",
            descripcion:"PROVINCIA"
        },

        {
            id:"#txtIdDistritoGenCarg_Med",
            descripcion:"DISTRITO"
        }
        ];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#msjErrorGenCarg_Med").html("CAMPOS FALTANTES: "+mensaje);
        }else{
            var data = new Object();
            data.id_provincia = $("#txtIdProvinciaGenCarg_Med").val();
            data.id_distrito = $("#txtIdDistritoGenCarg_Med").val();
            data.provincia = $("#txtDescProvinciaGenCarg_Med").val();
            data.distrito = $("#txtDescDistritoGenCarg_Med").val();
            cargaDinamicoComercial($("#id_flujo_generarCargaInicial").val(),"accionCargaMedicion","#generarCargaInicialPadre",data);
        } 
    });

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasGenCarg,    
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaGenCarg_Med",
        descCompProvincia : "#txtDescProvinciaGenCarg_Med",
        idCompDistrito : "#txtIdDistritoGenCarg_Med",
        descCompDistrito : "#txtDescDistritoGenCarg_Med",
    
        idCompSiguiente : "#btnSiguienteGenCarg_Med"
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}