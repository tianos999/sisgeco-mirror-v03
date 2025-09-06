var SisgecoWs = {};

SisgecoWs.socket = null;

SisgecoWs.connect = (function (host) {
    if ('WebSocket' in window) {
        SisgecoWs.socket = new WebSocket(host);
    } else if ('MozWebSocket' in window) {
        SisgecoWs.socket = new MozWebSocket(host);
    } else {
        return;
    }

    SisgecoWs.socket.onopen = function () {
		
    };
    SisgecoWs.socket.onerror = function () {
        console.log("ws->error");
    };

    SisgecoWs.socket.onclose = function () {
        fn_alertaProblemaConectividad();
        //location = "login.htm";
    };

    SisgecoWs.socket.onmessage = function (message) {
        console.log("ws-->recibido->>" + message);
        var datos = JSON.parse(message.data);
//        console.log(datos.mensaje);
        if (datos.mensaje.indexOf("WEBSOCKET:1000") !== -1) {
            cargarMensajesUsuarioWS(datos);
        } else if (datos.mensaje.indexOf("WEBSOCKET:1100") !== -1) {
            cargarNotificacionesUsuarioWS(datos);
        } else if (datos.mensaje.indexOf("WEBSOCKET:1200") !== -1) {
            fn_alertaSesionTerminar(datos.mensaje);
        }
    };
});

SisgecoWs.initialize = function () {
    var url;
    if (window.location.protocol === 'http:') {
        url = replaceAll(urlpadredetodo(), "http://", "");
        SisgecoWs.connect('ws://' + url + '/ws/salirsisgeco');
    } else if (window.location.protocol === 'https:') {
        url = replaceAll(urlpadredetodo(), "https://", "");
        SisgecoWs.connect('wss://' + url + '/ws/salirsisgeco');
    }
};

SisgecoWs.sendMessage = (function () {

});
