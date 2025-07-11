/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializa(){  

    $('#tabs_procesos').tabs({
        closable: true
    });
    
     $('#menuSeguridad').myMenu({
        content: $('#menuSeguridad').next().html(), 
        flyOut: true,
        width: 100,
        top:15
    //                widthHijo : 20
    });
    
    
//
//    $('#menuUsuario').myMenu({
//        content: $('#menuUsuario').next().html(), 
//        flyOut: true,
//        width: 100,
//        top:15
//    //                widthHijo : 20
//    });
//  
//    $('#menuRol').myMenu({
//        content: $('#menuRol').next().html(), 
//        flyOut: true,
//        width: 100,
//        top:15
//    //                widthHijo :  20
//    });  
//    
//    $('#menuSistema').myMenu({
//        content: $('#menuSistema').next().html(), 
//        flyOut: true,
//        width: 100,
//        top:15
//    //                widthHijo :  20
//    });  

 
}
