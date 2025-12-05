package com.indus.source.service;

import java.util.List;

import com.indus.source.form.GeneReportDataPojo;

public interface GeneticOtherLabService {

	List<GeneReportDataPojo> getListOfLabReportStatus(String startdate, String enddate, String language,
			String reportStatus, String version_type, String lab_name);

	List<GeneReportDataPojo> getListOfLabReportStatusForGSI(String startdate, String enddate, String language,
			String reportStatus, String version_type, String lab_name);

}
