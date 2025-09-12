var suministroGPCMARCHIVO_Cob=null;
function inicializar_cob_generarZonasManualPorArchivo(){
    
    estilizaFileInputZonas($("#archivoSubirFicheroProgramaCortesManual"));
	
	//----------------------
	$("#btnProcesarGPCMARCHIVO_Cat").button();
	estilizaBoton("#btnProcesarGPCMARCHIVO_Cat", BTN.SUBIR_ARCHIVO);
	//-------------------------------------
	
	
  }
  
  function estilizaFileInputZonas(objeto) {
    $(objeto).filestyle({
      image: "resources/imagenes/examinar.png",
      imageheight: 20,
      imagewidth: 25,
      width: 100
    });
  }