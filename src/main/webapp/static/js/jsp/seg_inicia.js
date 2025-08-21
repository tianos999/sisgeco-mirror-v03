function inicializa(){  

    $('#tabs_procesos').tabs({
        closable: true
    });
    
     $('#menuSeguridad').myMenu({
        content: $('#menuSeguridad').next().html(), 
        flyOut: true,
        width: 100,
        top:15
    });
}
