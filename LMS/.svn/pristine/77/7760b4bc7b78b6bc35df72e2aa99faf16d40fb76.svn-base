package com.indus.source.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.dao.GeneticDAO;
import com.indus.source.dao.GeneticOtherLabDAO;

@Service
public class GeneticOtherLabServiceImpl implements GeneticOtherLabService{
	
	@Autowired
	private GeneticOtherLabDAO geneticOtherLabDAO;

	@Override
	public List<GeneReportDataPojo> getListOfLabReportStatus(String startdate, String enddate, String language,
			String reportStatus, String version_type, String lab_name) {
		return geneticOtherLabDAO.getListLabOfReportStatus(startdate, enddate, language, reportStatus, version_type,lab_name);
	}

	@Override
	public List<GeneReportDataPojo> getListOfLabReportStatusForGSI(String startdate, String enddate, String language,
			String reportStatus, String version_type, String lab_name) {
		return geneticOtherLabDAO.getListOfLabReportStatusForGSI(startdate, enddate, language, reportStatus, version_type,lab_name);
	}

}
