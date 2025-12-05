package com.indus.source.service;
import java.util.List;
import com.indus.source.form.HIMS_ALLHIR;
import com.indus.source.form.HIMS_DLPL;
import com.indus.source.form.HIMS_IHP;
import com.indus.source.form.IHP_OFFER_MAILER;
import com.indus.source.form.MetaTag;
import com.indus.source.form.PromocodeDetails;
import com.indus.source.form.Source;
public interface HIMSService {
	public List<String> saveExcelData(List<HIMS_DLPL> fileContent);
	public List<String>  saveIHPExcelData(List<HIMS_IHP> fileContent);
    public List<HIMS_IHP> getIHPHIMSRecords(String startdate, String enddate);
    public List<HIMS_DLPL>  getHIRDLPLRecords(String startdate, String enddate);
    public List<HIMS_ALLHIR> getALLHIRRecords(String startdate, String enddate);
    public List<HIMS_IHP> GetDashboardData();
	public List<HIMS_ALLHIR> displayHimsReport(String startdate, String enddate,
			String hims_type, String age_range, String city);
    public List<String> GetYearlyData();
    public List<HIMS_ALLHIR> displayCityReport(String year, String month);
    public List<String> saveMetaTagExcelData(List<MetaTag> fileContent);
	public List<String> savePromoExcelData(List<PromocodeDetails> fileContent);
	public List<String> saveMailerExcelData(List<IHP_OFFER_MAILER> fileContent);
	public List<String> saveFacebookExcelData(List<Source> fileContent);
	
}
