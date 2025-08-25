<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<jsp:useBean id="suministroRechazo" scope="request"
	class="pojo.SuministrosProgramaCortesRechazo"></jsp:useBean>
<jsp:useBean id="suministrosAptosCorte" scope="request"
	class="pojo.SuministrosAptosProgramaCortesArchivo"></jsp:useBean>
<c:set var="hayConMalFormato"
	value="${suministroRechazo.parseExcelExceptions.size()>0}"></c:set>
<c:set var="hayConInconsistencias"
	value="${suministroRechazo.suministros.size()>0}"></c:set>
<c:set var="haySuministrosAptosCorte"
	value="${suministrosAptosCorte.suministrosAptosCorte.size()>0}"></c:set>
<div id="cob_generarProgramaCortesManualPorArchivo">
	<div class="toggler">
		<div id="effect" class="ui-widget-content ui-corner-all">
			<p class="titulo1 ui-widget-header ui-corner-all"
				id="tituloPrincipalRS_Cat">IMPORTAR ARCHIVO EXCEL CON ZONAS
				NUEVAS</p>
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
							<td class="tdTop"><c:if test="${haySuministrosAptosCorte}">
									<c:set var="suministrosAptosParaCorte"
										value="${suministrosAptosCorte.suministrosAptosCorte}"></c:set>
									<table id="tablaGPCMARCHIVO_Cob">
										<thead>
											<tr>
												<th>id</th>
												<th>numInscripcion</th>
												<th>nombre</th>
												<th>btnEliminar</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach items="${suministrosAptosParaCorte}"
												var="suministroApto">
												<tr>
													<td>${suministroApto.numInscripcion}</td>
													<td>${suministroApto.numInscripcion}</td>
													<td>${suministroApto.nombre}</td>
													<td><button class='btnatend' type='button'
															id='btnDelGPCMARCHIVO_Cob_${suministroApto.numInscripcion}'
															onclick='delSuministroGPCMARCHIVO_Cob(${suministroApto.numInscripcion});'>
															<img src='resources/imagenes/delete_icon.png'
																width='16px' height='16px' />
														</button></td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
									<div id="ptablaGPCMARCHIVO_Cob"></div>
								</c:if> <!-- <div id="tablaGPCMARCHIVO_Cob" class="w95"></div> --> <br />
							</td>
						</tr>
					</tbody>
				</table>
			</div>
			<br />
			<div id="zonasExisten"></div>
			<table id="listDetalleEN_Fac"></table>
			<table id="tablaZonasListadas"></table>
			<div id="ptablaInconsistenciasGPCMARCHIVO_Cob"></div>
			<br />

			<div id="mensaje2GPCMARCHIVO_Cob" class="lbFracaso mensaje"></div>
			<input type="hidden" id="txtNumProgramaCortesGPCMARCHIVO_Cob"
				name="txtNumProgramaCortesGPCMARCHIVO_Cob" />
			<div>
				<input type="hidden" id="flujoGPCMARCHIVO_Cob"
					value="${flowExecutionUrl}" />
			</div>
		</div>
	</div>
</div>
<script type="text/javascript">


	function iniciarEN_Fac(zonas) {
		zonas = zonas.filter(z => z.descripcionZona && z.descripcionZona.trim().length > 0);
		if(zonas.length == 0){
			return;
		}
		if(zonas.length > 0){
			let cabecera = document.getElementById('zonasExisten');
			cabecera.innerHTML = `<div class="mensaje">
            	<span class="lbFracaso">LAS SIGUIENTES ZONAS YA EXISTEN</span>                    
        	</div>   
        	`;
	    } 
    	$("#listDetalleEN_Fac").clearGridData();
    	    $("#listDetalleEN_Fac").jqGrid({
    	        datatype: "local",
    	        height: 'auto',
    	        width: 400,
    	        rowNum: 10,
    	        colNames: ['ID', 'Descripción', 'Horario de atención'],
    	        colModel: [
    	            { name: 'idConcepto', index: 'idConcepto', width: 70, align: "center", key: true },
    	            { name: 'descripcion', index: 'descripcion', width: 100, align: "left" },
    	            { name: 'monto', index: 'monto', width: 100, align: "left" }
    	        ],
    	        viewrecords: true,
    	        pager: "#pagerEN_Fac",
    	        caption: "Ejemplo simplificado",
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
    	    
    	    zonas.forEach(function(zona) {
				let zonaTemp = { 
					idConcepto: zona.idZona, 
					descripcion: zona.descripcionZona, 
					monto: zona.horarioAtencion
				};
    			datos.push(zonaTemp);
    	    });
    	    for (let i = 0; i < datos.length; i++) {
    	        $("#listDetalleEN_Fac").jqGrid('addRowData', datos[i].idConcepto, datos[i]);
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

            var url = '${pageContext.request.contextPath}/seguridadComercial/uploadAjax.htm';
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
                        var zonasListadas = response.datosExcel;
                        iniciarEN_Fac(zonasListadas);
                    } else {
                        $('#mensajeGPCMARCHIVO_Cob').html('<span class="lbFracaso">' + response.mensaje + '</span>');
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