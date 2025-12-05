function compareData(prevRemark, newRemark) {
	
	var fieldStr = "Contact No, Email Id, Caller Name, Client Name, Query, Lead Date, City, Source, Enabled, Age, Alternate No, Gender"; 
	
	var fieldArr = fieldStr.split(", ");
	var theArray = prevRemark.split(", ");	
	var nxtArray = newRemark.split(", ");
	
	var obj = {}, matched = [], unmatched = [], prvList = [], nxtList = [], fldList = [], fi = [];
	for (var i = 0, l = theArray.length; i < l; i++) {
		obj[theArray[i] + fieldArr[i]] = (obj[theArray[i]] || 0) + 1;
	}
    console.log("Object : " + JSON.stringify(obj, null, 4));
	for (i = 0; i < nxtArray.length; i++) {
		var val = nxtArray[i] + fieldArr[i];
		if (val in obj) {
			matched.push(i);
		} else {
			unmatched.push(i);
		}
	}
	
	for (i = 0; i < unmatched.length; i++) {
		prvList.push(theArray[unmatched[i]]);
		nxtList.push(nxtArray[unmatched[i]]);
		fldList.push(fieldArr[unmatched[i]]);
		fi.push(fldList[i] + "- [" + "Previous : " + prvList[i] + " - Updated : " + nxtList[i] + "]");
		
	}
	
	/*alert(fi);*/

	return fi;
}


function inArrayCaseInsensitive(array, searchString){
    //Iterates over an array of items to return the index of the first item that matches the provided val ('needle') in a case-insensitive way.  Returns -1 if no match found.
    var defaultResult = -1;
    var result = defaultResult;
    $.each(array, function(index, value) { 
        if (result == defaultResult && searchString.toLowerCase() == value.toLowerCase()) {
            result = index;
        }
    });
    return result > -1;
}

function reloadIfSessionTimeout( response )
{
	if( response != null  && response.status === 200 )
	{
	   var contentType = response.getResponseHeader("Content-Type");
	   if( contentType != null && contentType.toLowerCase().indexOf("text/html") > -1 )	
	   {
		   var responseText = response.responseText;
		   if( responseText != null && responseText.toLowerCase().indexOf("<title>login</title>") > -1)
		   {
			  window.location.reload();
		   }
	   }
	}
}