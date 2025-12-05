package com.indus.source.form;


import java.util.Comparator;




public class GeneReportDataPojoComparatoer implements Comparator<GeneReportDataPojo> {
	 
    @Override
    public int compare(GeneReportDataPojo obj1, GeneReportDataPojo obj2) {
        return obj1.getPRIORITY()- obj2.getPRIORITY();
        
    }

	
}