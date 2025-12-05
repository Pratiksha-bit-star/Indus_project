package com.indus.source.form;


import java.util.Comparator;




public class SourceLeadPriorityComparatoer implements Comparator<Source> {
	 
    @Override
    public int compare(Source obj1, Source obj2) {
        return obj1.getPagePriority() - obj2.getPagePriority();
        
    }
}