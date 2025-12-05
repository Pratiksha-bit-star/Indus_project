package com.indus.source.form;


import java.util.Comparator;




public class GeneSummaryReportDataPojoComparatoer implements Comparator<GeneSummaryReportPojo> {
	 
    @Override
    public int compare(GeneSummaryReportPojo obj1, GeneSummaryReportPojo obj2) {
        return obj1.getAge_of_relative()- obj2.getAge_of_relative();
        
    }

	
}