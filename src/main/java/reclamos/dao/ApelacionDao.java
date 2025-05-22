/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.dao;

import java.util.List;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pojo.mac_TableBeanBinding_ApelacionesParaSunass;

/**
 *
 * @author christian
 */
public class ApelacionDao implements ApelacionDaoLocal{    
    
    private static Logger verlog = LoggerFactory.getLogger(ApelacionDao.class);
    
    @Override
    public List<mac_TableBeanBinding_ApelacionesParaSunass> obtenerApelacionesParaSunass(Session s,Integer idProvincia,Integer idDistrito){
        List<mac_TableBeanBinding_ApelacionesParaSunass> lista=null;
        try{
            lista=s.getNamedQuery("mac_TableBeanBinding_ApelacionesParaSunass.getApelaciones").setInteger(0, idProvincia).setInteger(1, idDistrito).list();
        }catch(RuntimeException ex){
            verlog.debug("ApelacionDao.java",ex);
        }
        return lista;
    }
    
}
