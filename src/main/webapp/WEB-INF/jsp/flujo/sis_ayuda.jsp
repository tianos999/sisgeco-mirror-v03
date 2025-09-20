<%-- 
    Document   : mac_ayuda
    Created on : 2012, 09:40:31 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<c:choose>
	<c:when test="${idAreaAyuda==1}">
		<c:set var="area" value="MAC"></c:set>
		<c:set var="sufijo" value="Mac"></c:set>
		<c:set var="pdf_manual" value="https://www.sedacusco.com/docs/MOF_Res_068-01-GG_11.pdf"></c:set>
	</c:when>
	<c:when test="${idAreaAyuda==3}">
		<c:set var="area" value="CATASTRO"></c:set>
		<c:set var="sufijo" value="Cat"></c:set>
		<c:set var="pdf_manual" value="https://www.sedacusco.com/docs/MOF_Res_068-01-GG_11.pdf"></c:set>
	</c:when>
	<c:when test="${idAreaAyuda==13}">
		<c:set var="area" value="CONTROL DE MEDIDORES"></c:set>
		<c:set var="sufijo" value="CM"></c:set>
		<c:set var="pdf_manual" value="https://www.sedacusco.com/docs/MOF_Res_068-01-GG_11.pdf"></c:set>
	</c:when>
	<c:when test="${idAreaAyuda==4}">
		<c:set var="area" value="MEDICI&Oacute;N"></c:set>
		<c:set var="sufijo" value="Med"></c:set>
		<c:set var="pdf_manual" value="https://www.sedacusco.com/docs/MOF_Res_068-01-GG_11.pdf"></c:set>
	</c:when>
	<c:when test="${idAreaAyuda==5}">
		<c:set var="area" value="FACTURACI&Oacute;N"></c:set>
		<c:set var="sufijo" value="Fac"></c:set>
		<c:set var="pdf_manual" value="https://www.sedacusco.com/docs/MOF_Res_068-01-GG_11.pdf"></c:set>
	</c:when>
	<c:when test="${idAreaAyuda==6}">
		<c:set var="area" value="COBRANZA"></c:set>
		<c:set var="sufijo" value="Cob"></c:set>
		<c:set var="pdf_manual" value="https://www.sedacusco.com/docs/MOF_Res_068-01-GG_11.pdf"></c:set>
	</c:when>
	<c:when test="${idAreaAyuda==10}">
		<c:set var="area" value="RECAUDACI&Oacute;N"></c:set>
		<c:set var="sufijo" value="Rec"></c:set>
		<c:set var="pdf_manual" value="https://www.sedacusco.com/docs/MOF_Res_068-01-GG_11.pdf"></c:set>
	</c:when>
	<c:when test="${idAreaAyuda==14}">
		<c:set var="area" value="CAS"></c:set>
		<c:set var="sufijo" value="CAS"></c:set>
		<c:set var="pdf_manual" value="https://www.sedacusco.com/docs/MOF_Res_068-01-GG_11.pdf"></c:set>
	</c:when>
	<c:otherwise>
		<script>
			alert("NO SE HA ESCOGIDO UNA AYUDA");
		</script>
	</c:otherwise>
</c:choose>

<div class="toggler">
	<div id="effect" class="ui-widget-content ui-corner-all">
		<p class="titulo1 ui-widget-header ui-corner-all">AYUDA - ${area}</p>
		<hr />
		<div id="mensajeA_${sufijo}" class="mensaje">
			<span class="lbinfo">Manual de Usuario</span>
		</div>
		<div id="div_pdf">
			<section>
				<iframe
					src="${pdf_manual}"
					style="width: 100%; height: 2000px;" frameborder="0"></iframe>
			</section>
		</div>
		<hr />
		<br />
		<button id="btnAyuda_${sufijo}">Boton Ayuda ${sufijo}</button>
	</div>
</div>

<script type="text/javascript">
	$(document).ready(function() {
		$("#btnAyuda_${sufijo}").button();
		estilizaBoton("#btnAyuda_${sufijo}", BTN.BUSCAR);
		$("#btnAyuda_${sufijo}").click(function() {
			alert("click en el boton btnAyuda_${sufijo}");
		});
	});
</script>