<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<div id="cob_generarProgramaCortesManualPorArchivo">
	<div class="toggler">
		<div id="effect" class="ui-widget-content ui-corner-all">
			<p class="titulo1 ui-widget-header ui-corner-all"
				id="tituloPrincipalRS_Cat">IMPORTAR ARCHIVO EXCEL CON SECTORES AGUAS NUEVOS</p>
			<div id="mensajeGPCMARCHIVO_Cob" class="mensaje">
				<c:if test="${isProcesoExitoso}">
					<span class="lbinfo">${mensajeGuardado}</span>
				</c:if>
				<c:if test="${!isProcesoExitoso}">
					<span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
				</c:if>
			</div>
			<br />
			<div class="mensaje" id="mensajeOpGPCMARCHIVO_Cob">
				<c:if test="${isProcesoExitoso}">
					<span class="lbinfo2">${mensajeArchivoProcesado}</span>
				</c:if>
				<c:if test="${!isProcesoExitoso}">
					<span class="lbFracaso">${mensajeArchivoProcesado}</span>
				</c:if>
			</div>
			<br />
			<div class="tdCent w100">
				<table>
					<thead>
						<tr>
							<th class="w40"></th>
							<th class="w60"></th>
						</tr>
					</thead>
					<tbody>
						<tr>
							<td class="tdTop">
								<!-- subirFicheroSuministroProgramaCortesManual -->

								<form enctype="multipart/form-data">
									<table cellspacing="4" class="tdIzq w95">
										<thead>
											<tr>
												<th class="w25"></th>
												<th class="w15"></th>
												<th class="w45"></th>
											</tr>
										</thead>
										<tbody>
											<tr>
												<td class="tdIzq">(*)ARCHIVO</td>
												<td colspan="2"><input
													id="archivoSubirFicheroProgramaCortesManual"
													name="archivoSubirFicheroProgramaCortesManual" type="file" />


												</td>
											</tr>
											<tr>
												<td class="tdCent" colspan="3">
													<button type="button" id="btnProcesarGPCMARCHIVO_Cat"
														name="btnProcesarGPCMARCHIVO_Cat">SUBIR</button>
												</td>
											</tr>
										</tbody>
									</table>
								</form>
							</td>
							<td class="tdTop">
							</td>
						</tr>
					</tbody>
				</table>
			</div>
			<br />
			<div id="zonasExisten"></div>
			<table id="listDetalleEN_Fac"></table>
		</div>
	</div>
</div>
<script type="text/javascript">


	function iniciarEN_Fac(sectoresAgua) {
		//zonas = zonas.filter(z => z.descripcionZona && z.descripcionZona.trim().length > 0);
		if(sectoresAgua.length == 0){
			return;
		}
		if(sectoresAgua.length > 0){
			let cabecera = document.getElementById('zonasExisten');
			cabecera.innerHTML = `<div class="mensaje">
            	<span class="lbFracaso">LAS SIGUIENTES SECTORES AGUA YA EXISTEN</span>                    
        	</div>   
        	`;
	    } 
		console.log('sectoresAgua', sectoresAgua);
    	$("#listDetalleEN_Fac").clearGridData();
    	    $("#listDetalleEN_Fac").jqGrid({
    	        datatype: "local",
    	        height: 'auto',
    	        width: 400,
    	        rowNum: 10,
    	        colNames: ['ID', 'Descripción', 'Horario de atención'],
    	        colModel: [
    	        	{ name: 'numSectorAgua', index: 'numSectorAgua', width: 80, align: "center", key: true },
    	            { name: 'descripcion', index: 'descripcion', width: 150, align: "left" },
    	            { name: 'horario', index: 'horario', width: 150, align: "left" }
    	        ],
    	        viewrecords: true,
    	        pager: "#pagerEN_Fac",
    	        caption: "Los siguientes datos ya estan registrados",
    	        onSelectRow: function (id) {
    	            if (id && id !== window.lastSel) {
    	                $('#listDetalleEN_Fac').saveRow(window.lastSel, true, 'clientArray');
    	                $('#listDetalleEN_Fac').editRow(id, true);
    	                window.lastSel = id;
    	            }
    	        }
    	    });

    	    // Agregar algunos datos de prueba:
    	    let datos = [];
    	    
    	    datos = sectoresAgua.map(function (sector) {
    	        return {
    	            numSectorAgua: sector.tbSectorAguaPK.numSectorAgua, // null-safe
    	            descripcion: sector.descripcion,
    	            horario: '10:00'
    	        };
    	    });
    	    for (let i = 0; i < datos.length; i++) {
    	        $("#listDetalleEN_Fac").jqGrid('addRowData', datos[i].numSectorAgua, datos[i]);
    	    }
    	}
	
  var contexto = "${pageContext.request.contextPath}";
	inicializar_cob_generarZonasManualPorArchivo();
	
    $(document).ready(function(){

        $('#btnProcesarGPCMARCHIVO_Cat').click(function () {
            let formData = new FormData();
            let archivo = $('#archivoSubirFicheroProgramaCortesManual')[0].files[0];
            let casoCierre = $('#txtIdCasoCorteGPCMARCHIVO_Cob').val();
            let otroCaso = $('#txtOtroCasoCierreSimpleGPCMARCHIVO_Cob').val();

            if (!archivo) {
                alert("Debe seleccionar un archivo Excel.");
                return;
            }

            formData.append("archivoSubirFicheroProgramaCortesManual", archivo);
            formData.append("casoCierre", casoCierre);
            formData.append("otroCaso", otroCaso);

            var url = '${pageContext.request.contextPath}/seguridadComercial/subirExcelSectorAguaCatastro.htm';
            console.log('url');
            console.log(url);
            $.ajax({
                url: url,
                type: 'POST',
                data: formData,
                processData: false,
                contentType: false,
                success: function (response) {
                    if (response.exito) {
                        $('#mensajeGPCMARCHIVO_Cob').html('<span class="lbinfo">' + response.mensaje + '</span>');
                        console.log("Datos del archivo:", response.datosExcel);
                        
                    } else {
                        $('#mensajeGPCMARCHIVO_Cob').html('<span class="lbFracaso">' + response.mensaje + '</span>');
                        var zonasListadas = response.datosExcel;
                        iniciarEN_Fac(zonasListadas);
                    }
                },
                error: function (xhr) {
                    $('#mensajeGPCMARCHIVO_Cob').html('<span class="lbFracaso">Error en la subida del archivo</span>');
                    console.error(xhr.responseText);
                }
            });
        });
    });
    
    
</script>