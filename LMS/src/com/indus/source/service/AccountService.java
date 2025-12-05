package com.indus.source.service;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.indus.source.beans.FileUploadBean;

public interface AccountService {
	
	public void checkAndMoveFiles(List<String> filentries, String srcpath, String destpath, String ip);
	public String getClientAddress(HttpServletRequest request);
	public String separatePans(HttpServletRequest request, FileUploadBean file);

}
