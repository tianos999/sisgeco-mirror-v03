package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbFileExcelPadronMuestreo;

/**
 *
 * @author jacostap
 */
@Repository
public class TbFileExcelPadronMuestreoFacade extends AbstractFacade<TbFileExcelPadronMuestreo>implements TbFileExcelPadronMuestreoFacadeLocal{
    public TbFileExcelPadronMuestreoFacade(){
        super(TbFileExcelPadronMuestreo.class);
    }

	@Override
	public List<TbFileExcelPadronMuestreo> findRange(int[] range) {
		return null;
	}
}
