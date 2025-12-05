package com.indus.source.service;

import java.util.Date;
import java.util.List;

import com.indus.source.form.MswipeFollowup;
import com.indus.source.form.MswipeProduct;
import com.indus.source.form.MswipeRunner;
import com.indus.source.form.MswipeTransactionReport;

public interface MswipeMasterService {

	List<MswipeTransactionReport> viewTransactionReport(Date stardate, Date enddate);
	
	List<MswipeRunner> listMswipeRunners();

	List<MswipeTransactionReport> getExport(Date startdate, Date enddate);

	List<MswipeFollowup> viewFollowupReport(Date startdate, Date enddate, Integer mmid);
	
	List<MswipeProduct> listMswipeProducts();
}
