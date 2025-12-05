package com.indus.source.dao;

import java.util.Date;
import java.util.List;


import com.indus.source.form.MswipeFollowup;
import com.indus.source.form.MswipeProduct;
import com.indus.source.form.MswipeRunner;
import com.indus.source.form.MswipeTransactionReport;
public interface MswipeDao {

	List<MswipeTransactionReport> viewTransactionReport(Date startDate, Date endDate);

	List<MswipeTransactionReport> getExport(Date startDate, Date endDate);

	List<MswipeFollowup> viewFollowupReport(Date startdate, Date enddate, Integer mmid);
	
	List<MswipeRunner> listMswipeRunners();
	
	List<MswipeProduct> listMswipeProducts();

}
