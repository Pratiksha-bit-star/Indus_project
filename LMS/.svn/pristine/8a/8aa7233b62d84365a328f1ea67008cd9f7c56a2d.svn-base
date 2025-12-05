package com.indus.source.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indus.source.dao.HIMSDao;
import com.indus.source.form.HIMS_ALLHIR;
import com.indus.source.form.HIMS_DLPL;
import com.indus.source.form.HIMS_IHP;
import com.indus.source.form.IHP_OFFER_MAILER;
import com.indus.source.form.MetaTag;
import com.indus.source.form.PromocodeDetails;
import com.indus.source.form.Source;

@Service
public class HIMSServiceImpl implements HIMSService {
	static final Logger logger = Logger.getLogger("HIMSServiceImpl.class");
	@Autowired
	private HIMSDao HIMSDao;

	public List<String> saveExcelData(List<HIMS_DLPL> fileContent) {
		int RANDOM_BLOOD_SUGAR, CHOLESTEROL_RESULT;
		List<HIMS_DLPL> filecontent = new ArrayList<HIMS_DLPL>(fileContent);
		for (HIMS_DLPL himsdlplinfo : filecontent) {

			// RANDOM_BLOOD_SUGAR Calculations
			RANDOM_BLOOD_SUGAR = himsdlplinfo.getRANDOM_BLOOD_SUGAR();
			if (RANDOM_BLOOD_SUGAR > 130) {
				himsdlplinfo.setR_RANDOM_BLOOD_SUGAR("High");
			} else if (RANDOM_BLOOD_SUGAR > 125) {
				himsdlplinfo.setR_RANDOM_BLOOD_SUGAR("Boderline High");
			} else if (RANDOM_BLOOD_SUGAR < 100) {
				himsdlplinfo.setR_RANDOM_BLOOD_SUGAR("Low");
			} else {
				himsdlplinfo.setR_RANDOM_BLOOD_SUGAR("Normal");
			}

			// CHOLESTEROL_RESULT Calculations
			CHOLESTEROL_RESULT = himsdlplinfo.getCHOLESTEROL_RESULT();
			if (CHOLESTEROL_RESULT >= 240) {
				himsdlplinfo.setR_SERUM_CHOLESTROL("High");
			} else if (CHOLESTEROL_RESULT > 200) {
				himsdlplinfo.setR_SERUM_CHOLESTROL("Boderline");
			} else {
				himsdlplinfo.setR_SERUM_CHOLESTROL("Normal");
			}
		}
		return HIMSDao.saveExcelData(filecontent);
	}

	@Override
	public List<String> saveIHPExcelData(List<HIMS_IHP> fileContent) {
		int SYSTOLIC_BP, DIASYSTOLIC_BP, Age = 0;
		Float BMI;
		List<HIMS_IHP> filecontent = new ArrayList<HIMS_IHP>(fileContent);
		for (HIMS_IHP himsinfo : filecontent) {
			Age = himsinfo.getP_AGE();
			if (Age >= 75) {
				himsinfo.setR_AGE_RANGE("75-85");
			} else if (Age >= 65) {
				himsinfo.setR_AGE_RANGE("65-75");
			} else if (Age >= 55) {
				himsinfo.setR_AGE_RANGE("55-65");
			} else if (Age >= 45) {
				himsinfo.setR_AGE_RANGE("45-55");
			} else if (Age >= 35) {
				himsinfo.setR_AGE_RANGE("35-45");
			} else if (Age >= 25) {
				himsinfo.setR_AGE_RANGE("25-35");
			} else {
				himsinfo.setR_AGE_RANGE("15-25");
			}

			// BMI Calculations
			BMI = himsinfo.getP_BMI();
			if (BMI >= 25) {
				himsinfo.setR_BMI("High");
			} else if (BMI < 18.5) {
				himsinfo.setR_BMI("Low");
			} else if(BMI >= 18.5 && BMI <= 24.9){
				himsinfo.setR_BMI("Normal");
			}


			// SYSTOLIC_BP Calculations
			SYSTOLIC_BP = himsinfo.getP_SYSTOLIC_BP();
			if (SYSTOLIC_BP > 130) {
				himsinfo.setR_SYSTOLIC_BP("High");
			} else if (SYSTOLIC_BP < 110) {
				himsinfo.setR_SYSTOLIC_BP("Low");
			} else {
				himsinfo.setR_SYSTOLIC_BP("Normal");
			}

			// DIASYSTOLIC_BP Calculations
			DIASYSTOLIC_BP = himsinfo.getP_DIASYSTOLIC_BP();
			if (DIASYSTOLIC_BP > 80) {
				himsinfo.setR_DIASYSTOLIC_BP("High");
			} else if (DIASYSTOLIC_BP < 60) {
				himsinfo.setR_DIASYSTOLIC_BP("Low");
			} else {
				himsinfo.setR_DIASYSTOLIC_BP("Normal");
			}

		}
		return HIMSDao.saveIHPExcelData(filecontent);
	}
	
	@Override
	public List<String> saveMetaTagExcelData(List<MetaTag> fileContent) {
		
		return HIMSDao.saveMetaTagExcelData(fileContent);
	}
	@Override
	public List<String> saveFacebookExcelData(List<Source> fileContent) {
		
		return HIMSDao.saveFacebookExcelData(fileContent);
	}
	
	@Override
	public List<String> savePromoExcelData(List<PromocodeDetails> fileContent) {
		
		return HIMSDao.savePromoExcelData(fileContent);
	}

	@Override
	public List<HIMS_IHP> getIHPHIMSRecords(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return HIMSDao.getIHPHIMSRecords(startdate, enddate);
	}

	@Override
	public List<HIMS_DLPL> getHIRDLPLRecords(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return HIMSDao.getHIRDLPLRecords(startdate, enddate);
	}

	@Override
	public List<HIMS_ALLHIR> getALLHIRRecords(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return HIMSDao.getALLHIRRecords(startdate, enddate);
	}

	@Override
	public List<HIMS_IHP> GetDashboardData() {
		return HIMSDao.GetDashboardData();
	}

	@Override
	public List<HIMS_ALLHIR> displayHimsReport(String startdate,
			String enddate, String hims_type, String age_range, String city) {
		return HIMSDao.displayHimsReport(startdate, enddate, hims_type,
				age_range, city);
	}

	@Override
	public List<String> GetYearlyData() {
	return HIMSDao.GetYearlyData();
	}

	@Override
	public List<HIMS_ALLHIR> displayCityReport(String year, String city) {
		return HIMSDao.displayCityReport(year, city);
	}
	
	@Override
	public List<String> saveMailerExcelData(List<IHP_OFFER_MAILER> fileContent) {
		
		return HIMSDao.saveMailExcelData(fileContent);
	}

}
