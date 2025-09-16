<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div id="divCAL_Med">
	<div class="toggler">
		<div id="effect" class="ui-widget-content ui-corner-all">

			<p class="titulo1 ui-widget-header ui-corner-all">&Aacute;REA DE
				MEDICI&Oacute;N - PROCESAR AVANCE LECTURAS</p>

			<div align="center" class="w100">
				<div id="mensajeInfoCAL_Med"></div>
				<div id="mensArchiSaveCAL_Med" class="mensaje"></div>
				<table border="0" class="w70" cellspacing="5" align="center">
					<thead>
						<tr>
							<th class="w50"></th>
							<th class="w50"></th>
						</tr>
					</thead>
					<tbody>
						<tr>
							<td class="tdDer">SUBIR ARCHIVO&nbsp;&nbsp; <input
								id="archivoSubirFicheroAvanceLecturas" type="file" />
								&nbsp;&nbsp;&nbsp;&nbsp;
							</td>
							<td class="tdDer">
								<button id="btnCargarCAL_Med" style="display: none;"
									name="btnCargarCAL_Med" type="button" value="PROCESAR">PROCESAR</button>
								<button type="button" id="btnMostrarCodigosCAL_Med">Ver
									c&oacute;digos</button>
							</td>
						</tr>
						<tr>
							<td><progress id="progressUpload" max="100" value="0"
									style="width: 80%"></progress><label id="lblpu"></label></td>
						</tr>
					</tbody>
				</table>
			</div>

			<div class="mensaje" id="mensArchiProcesadoCAL_Med"></div>

			<div class="mensaje" id="mensLecturasCAL_Med">
				<span class="lbFracaso">VERIFICAR LAS SIGUIENTES LECTURAS</span>
			</div>
			<div id="divVerificarLecturas_CAL_Med">
				<table id="tablaFormatoCAL_Med"></table>
				<div id="ptablaFormatoCAL_Med"></div>
				<br />
				<table id="tablaInconsistenciasCAL_Med"></table>
				<div id="ptablaInconsistenciasCAL_Med"></div>
				<br />
			</div>
			<div>
				<button id="btnCerrarCAL_Med" name="btnCerrarCAL_Med" type="button">
					CERRAR
				</button>
				<button id="updateScheduledTask" name="updateScheduledTask" type="button">
					Actualizar Status
				</button>
			</div>
		</div>
		<input type="hidden" id="flujoCAL_Med" value="${flowExecutionUrl}" />
		<input type="" id="nombreArchivo" name="nombreArchivo" />
	</div>
</div>

<script type="text/javascript">
    $(document).ready(function () {
        var isSave = ${isSave};
        var isProcesado = ${isArchivoProcesado};
        var mensajeGuardado = '${mensajeGuardado}';
        var mensajeArchivoProcesado = '${mensajeArchivoProcesado}';
        
        <c:choose>
	        <c:when test="${empty lecturaRechazo}">
	        	var lecturaRechazo = {};
	        </c:when>
	        <c:otherwise>
				var lecturaRechazo = ${lecturaRechazo};
				let lecturasMalFormatoExist = lecturaRechazo?.lecturasMalFormato?.length;
				let lecturasRechazadasExist = lecturaRechazo?.lecturasRechazadas?.length;
				
		        if (typeof lecturasMalFormatoExist !== "undefined" || typeof lecturasRechazadasExist !== "undefined") {
		            $("#btnCerrarCAL_Med").button();
		            estilizaBoton("#btnCerrarCAL_Med", BTN.CANCELAR);
		            $("#btnCerrarCAL_Med").click(function () {
		                cerrarPestania();
		            });
		            $("#mensLecturasCAL_Med").show();
		            $("#btnCerrarCAL_Med").show();
		        }
		        
		        if (typeof lecturasMalFormatoExist !== "undefined") {
		            crearTablaFormatoCAL_Med(setDataTablaFormatoCAL_Med(lecturaRechazo.lecturasMalFormato, lecturaRechazo.mapNombreColumnas));
		        }
		        
		        if (typeof lecturasRechazadasExist !== "undefined") {
		            crearTablaInconsistenciaCAL_Med(setDataTablaInconsistenciaCAL_Med(lecturaRechazo.lecturasRechazadas, lecturaRechazo.mapaMensajes));
		        }
	        </c:otherwise>
    	</c:choose>

        inicializar_med_cargarAvanceLecturas(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado);
    });
</script>
<script>
    var ajaxPool = new Array();
    var ajaxEjecutando = false;
    
    function readBlob() {
        var files = document.getElementById('archivoSubirFicheroAvanceLecturas').files;
        
        if (!files.length) {
            alert('Seleccione Archivo!');
            return;
        }
        var file = files[0];
        //*Lectura Completa del Archivo*//
        var longitudTotal = file.size;
        var buffer = 1000;
        var blob = null;
        var continuarLectura = true;
        var partes = Math.ceil(longitudTotal / buffer);
        var readers = new Array();
        
        for (var k = 1; k <= partes; k++) {
            readers[k] = new FileReader();
        }
        
        $("#progressUpload").data("parte", "0");
        $("#progressUpload").data("partes", partes);
        
        $.ajax({
            url: "seguridadComercial/uploadArchivoAvanceLecturas0.htm",
            type: 'POST',
            data: {
                partes: partes,
                extension: file.name.split('.').pop().toLowerCase()
            },
            beforeSend: function (xhr) {
                $("#mensLecturasCAL_Med").hide();
                $("#btnCerrarCAL_Med").hide();
                limpiarMensajesProcesadoCargarAvanceLecturas();
                $("#divVerificarLecturas_CAL_Med").children().remove();
                $("#divVerificarLecturas_CAL_Med").html('<table id="tablaFormatoCAL_Med"></table><div id="ptablaFormatoCAL_Med"></div><br/><table id="tablaInconsistenciasCAL_Med"></table><div id="ptablaInconsistenciasCAL_Med"></div><br/>');
            },
            success: function (data, textStatus, jqXHR) {
                var nombreArchivo = data;
                
                $("#nombreArchivo").val(nombreArchivo);
                
                for (var i = 0, parte = 1; parte <= partes && continuarLectura; i += buffer, parte++) {
                    blob = file.slice(i, i + buffer);
                    readers[parte].parte = parte;
                    readers[parte].partes = partes;
                    readers[parte].onloadend = function (evt) {
                        var target = evt.target;
                        if (target.readyState == FileReader.DONE) {
                            var opciones = {
                                url: "seguridadComercial/uploadArchivoAvanceLecturas1.htm",
                                type: 'POST',
                                data: {
                                    nombre: nombreArchivo,
                                    datos: target.result.replace(/^[^,]*,/, ''),
                                    parte: evt.target.parte - 1,
                                    partes: evt.target.partes,
                                    final: ((evt.target.parte + 1) > partes)
                                },
                                success: function (data, textStatus, jqXHR) {
                                    $("#progressUpload").data("parte", parseInt($("#progressUpload").data("parte")) + 1);
                                    var avance = Math.round((Number($("#progressUpload").data("parte")) * 100) / Number($("#progressUpload").data("partes")));
                                    $("#progressUpload").val(avance);
                                    $("#lblpu").text("" + avance + "%");
                                    continuarLectura = Boolean(data);
                                    try {
                                        var rptaFinal = JSON.parse(data);
                                        var isSave = rptaFinal.subidaExitosa;
                                        var isProcesado = rptaFinal.archivoProcesado;
                                        var mensajeGuardado = rptaFinal.mensaje;
                                        var mensajeArchivoProcesado = rptaFinal.mensajeArchivoProcesado;
                                        var lecturaRechazo = rptaFinal.lecturaRechazo;
                                        
                                        if (isSave !== undefined || isProcesado !== undefined || mensajeGuardado !== undefined || mensajeArchivoProcesado !== undefined) {
                                            verMensajeSaveProcesadoCargarAvanceLecturas(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado);
                                            if (lecturaRechazo.lecturasMalFormato.length > 0 || lecturaRechazo.lecturasRechazadas.length > 0) {
                                                $("#btnCerrarCAL_Med").button();
                                                estilizaBoton("#btnCerrarCAL_Med", BTN.CANCELAR);
                                                $("#btnCerrarCAL_Med").click(function () {
                                                    cerrarPestania();
                                                });
                                                $("#mensLecturasCAL_Med").show();
                                                $("#btnCerrarCAL_Med").show();
                                            }
                                            
                                            if (lecturaRechazo.lecturasMalFormato.length > 0) {
                                                crearTablaFormatoCAL_Med(setDataTablaFormatoCAL_Med(lecturaRechazo.lecturasMalFormato, lecturaRechazo.mapNombreColumnas));
                                            }
                                            if (lecturaRechazo.lecturasRechazadas.length > 0) {
                                                crearTablaInconsistenciaCAL_Med(setDataTablaInconsistenciaCAL_Med(lecturaRechazo.lecturasRechazadas, lecturaRechazo.mapaMensajes));
                                            }
                                        }
                                    } catch (e) {
                                        //console.error(e);
                                    }
                                },
                                error: function (jqXHR, textStatus, errorThrown) {
                                    continuarLectura = false;
                                    for (var k = 1; k < partes; k++) {
                                        readers[k] = null;
                                    }
                                    ajaxEjecutando = false;
                                },
                                complete: function () {
                                    ajaxEjecutando = false;
                                }
                            };
                            ajaxPool.push(opciones);
                        }
                    };
                    readers[parte].readAsDataURL(blob);
                }
                //*Fin Lectura Completa del Archivo*//
            }
        });
    }
    
    function ejecutarAjax(opciones) {
        $.ajax(opciones);
    }
    
    setInterval(function () {
        if (ajaxPool.length < 1) {
            return;
        } else if (ajaxEjecutando == false) {
            ajaxEjecutando = true;
            ejecutarAjax(ajaxPool.shift());
        }
    }, 10);

    $("#archivoSubirFicheroAvanceLecturas").change(function (e) {
        readBlob();
    });
</script>
<script>
$("button#updateScheduledTask").click(function() {
	var nombreArchivo = $("#nombreArchivo").val();
	
	if ($.trim(nombreArchivo)) {
		updateScheduledTask(nombreArchivo);
	}
});

function updateScheduledTask(nombreArchivo) {
	$.ajax({
	    url: "seguridadComercial/uploadArchivoAvanceLecturas2.htm",
	    type: 'POST',
	    data: {
	    	nombre: nombreArchivo
	    },
	    beforeSend: function (xhr) {
	        $("#mensLecturasCAL_Med").hide();
	        $("#btnCerrarCAL_Med").hide();
	        limpiarMensajesProcesadoCargarAvanceLecturas();
	        $("#divVerificarLecturas_CAL_Med").children().remove();
	        $("#divVerificarLecturas_CAL_Med").html('<table id="tablaFormatoCAL_Med"></table><div id="ptablaFormatoCAL_Med"></div><br/><table id="tablaInconsistenciasCAL_Med"></table><div id="ptablaInconsistenciasCAL_Med"></div><br/>');
	    },
	    success: function (data, textStatus, jqXHR) {
	    	try {
                var rptaFinal = JSON.parse(data);
                var isSave = rptaFinal.subidaExitosa;
                var isProcesado = rptaFinal.archivoProcesado;
                var mensajeGuardado = rptaFinal.mensaje;
                var mensajeArchivoProcesado = rptaFinal.mensajeArchivoProcesado;
                var lecturaRechazo = rptaFinal.lecturaRechazo;
                
                if (isSave !== undefined || isProcesado !== undefined || mensajeGuardado !== undefined || mensajeArchivoProcesado !== undefined) {
                    verMensajeSaveProcesadoCargarAvanceLecturas(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado);
                    if (lecturaRechazo.lecturasMalFormato.length > 0 || lecturaRechazo.lecturasRechazadas.length > 0) {
                        $("#btnCerrarCAL_Med").button();
                        estilizaBoton("#btnCerrarCAL_Med", BTN.CANCELAR);
                        $("#btnCerrarCAL_Med").click(function () {
                            cerrarPestania();
                        });
                        $("#mensLecturasCAL_Med").show();
                        $("#btnCerrarCAL_Med").show();
                    }
                    
                    if (lecturaRechazo.lecturasMalFormato.length > 0) {
                        crearTablaFormatoCAL_Med(setDataTablaFormatoCAL_Med(lecturaRechazo.lecturasMalFormato, lecturaRechazo.mapNombreColumnas));
                    }
                    if (lecturaRechazo.lecturasRechazadas.length > 0) {
                        crearTablaInconsistenciaCAL_Med(setDataTablaInconsistenciaCAL_Med(lecturaRechazo.lecturasRechazadas, lecturaRechazo.mapaMensajes));
                    }
                }
            } catch (e) {
                console.error(e);
            }
	    }
	});
}
</script>