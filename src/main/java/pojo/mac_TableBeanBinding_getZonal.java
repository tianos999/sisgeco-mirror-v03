/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "mac_TableBeanBinding_getZonal.getZonal",
query = "select * from f_get_zonal(?)",
resultSetMapping = "mac_TableBeanBinding_getZonal")
@SqlResultSetMapping(name = "mac_TableBeanBinding_getZonal", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_getZonal.class, fields = {
        @FieldResult(name = "zonal", column = "zonal")
    })})
public class mac_TableBeanBinding_getZonal implements Serializable {
    
    @Id
    private String zonal;
    
    public mac_TableBeanBinding_getZonal(){}
    
    public mac_TableBeanBinding_getZonal(String zonal){
        this.zonal = zonal;
    }
    
    public void setZonal(String zonal){
        this.zonal = zonal;
    }
    
    public String getZonal(){
        return zonal;
    }
}
