function inicializaLogin() {
	$("#btnIngresar_Login").button();
	$("#btnOlvidoContrasena_Login").button();
	$("#btnIngresar_Login").button("option", "icons", {
		primary: 'ui-icon-locked'
	});
	$("#btnOlvidoContrasena_Login").button("option", "icons", {
		primary: 'ui-icon-gear'
	});
	$("#txtUsuario_Login").keypress(function(event) {
		var key = event.which || event.keyCode;
		if (key === 13) {
			$("#txtPassword_Login").focus();
			return false;
		}
	});
	$("#txtPassword_Login").keypress(function(event) {
		if (event.which === 13) {
			intentaLogin();
		}
	});
	$('#btnIngresar_Login').click(function(event) {
		intentaLogin();
	});
	function intentaLogin() {
		if ($("#txtUsuario_Login").val().trim().length === 8) {
			if ($("#txtPassword_Login").val().trim().length > 0) {
				$("#btnIngresar_Login").button("option", "disabled", true);
				$("#btnOlvidoContrasena_Login").button("option", "disabled", true);
				$("#mensaje_login").removeClass("lbFracaso");
				$("#mensaje_login").addClass("lbinfo");
				$("#mensaje_login").text("VERIFICANDO USUARIO ...");
				$('#formLogin').submit();
			} else {
				$("#mensaje_login").removeClass("lbinfo");
				$("#mensaje_login").addClass("lbFracaso");
				$("#mensaje_login").text("CONTRASE\u00D1A INCORRECTA - NO PUEDE SER VAC\u00CDA");
			}
		} else {
			$("#mensaje_login").removeClass("lbinfo");
			$("#mensaje_login").addClass("lbFracaso");
			$("#mensaje_login").text("USUARIO INCORRECTO - NO ES UN DNI V\u00C1LIDO");
		}
	}
	$("#btnOlvidoContrasena_Login").click(function() {
		cargaDinamicoComercial("recuperarContrasena.htm", null, "#div_login", null);
	});
}

//****** Funciones de recuperar contrasena********//
function inicia_recupero_contrasenia() {
	$("#btnEnviarCorreo").button();
	$("#btnCancelar").button();
	estilizaBoton("#btnEnviarCorreo", BTN.ATENDER_ENVIAR);
	estilizaBoton("#btnCancelar", BTN.CANCELAR);
	$("#contrasena_actual").focus();
	$("#usuario").focus();
	$("#usuario").keypress(function(event) {
		if (event.which === 13) {
			$("#btnEnviarCorreo").focus();
			return false;
		}
	});
	$("#btnEnviarCorreo").click(function() {
		enviarCorreo();
	});

	$("#btnCancelar").click(function() {
		window.location.href = 'login.htm';
	});
}

function enviarCorreo() {
	$("#btnEnviarCorreo").button("option", "disabled", true);
	$("#btnCancelar").button("option", "disabled", true);
	$("#mensaje_login").html("<img src='resources/imagenes/loading_process.gif' align='absmiddle'> Enviando ...");
	$.ajax({
		type: 'POST',
		url: "enviaMail.htm",
		data: {
			idUsuario: $("#usuario").val()
		},
		success: function(datare) {
			var datar = JSON.parse(datare);
			if (datar.exito !== undefined) {
				$("#mensaje_login").html(datar.exito + "<br>" +
					"<img src='resources/imagenes/loading_process.gif' align='absmiddle'>Redirigiendo...");
				$("#btnEnviarCorreo").hide();
				setTimeout(function() {
					window.location.href = 'login.htm';
				}, T_NORMAL);
			}
			else
				$("#mensaje_login").html("<label class='lbFracaso'>" + datar.error + "</label>");
		},
		complete: function() {
			$("#btnEnviarCorreo").button("option", "disabled", false);
			$("#btnCancelar").button("option", "disabled", false);
		},
		error: function() {
		}
	});
}

function sesDebugDatabaseCredentials() {
	$.ajax({
		type: 'POST',
		url: "ses-debug/database-credentials.htm",
		data: {},
		success: function(data) {
			var jsonArray = JSON.parse(data);
			
			if (jsonArray == null || typeof jsonArray === 'undefined') {
				return;
			}
			
			var $form = $("form#database-debug");
			var $tbody = $form.find("table tbody");
			$tbody.empty();

			$.each(jsonArray, function(index, item) {
				var $row = $('<tr>');
				$row.append($('<td>').text(item.productName));
				$row.append($('<td>').text(item.productVersion));
				$row.append($('<td>').text(item.username));
				$row.append($('<td>').text(item.ip));
				$row.append($('<td>').text(item.databaseName));
				$tbody.append($row);
			});
		},
		complete: function() {
			var $form = $("form#database-debug");
			$form.show();
		},
		error: function(jqXHR, textStatus, errorThrown) {
			console.error('AJAX Error:', textStatus, errorThrown);
			console.error('Response Text:', jqXHR.responseText);
			console.error('Status Code:', jqXHR.status);
		}
	});
}