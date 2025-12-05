package com.indus.source.form;


import java.util.Comparator;




public class GeneRecommendationDataComparatoer implements Comparator<GeneSummaryAutoMasterDataPojo> {
	 
    @Override
    public int compare(GeneSummaryAutoMasterDataPojo obj1, GeneSummaryAutoMasterDataPojo obj2) {
        return obj1.getPriority()- obj2.getPriority();
        
    }

	
}