package com.indus.user.model;
public class UserGrpUrlsMapping {
	private Integer recordid;
	private String urlGroup;
	private String userGroup;
	private Boolean enabled;
	public String getUrlGroup() {
		return urlGroup;
	}
	public String getUserGroup() {
		return userGroup;
	}
	public void setUrlGroup(String urlGroup) {
		this.urlGroup = urlGroup;
	}
	public void setUserGroup(String userGroup) {
		this.userGroup = userGroup;
	}
	public Integer getRecordid() {
		return recordid;
	}
	public void setRecordid(Integer recordid) {
		this.recordid = recordid;
	}
	public Boolean getEnabled() {
		return enabled;
	}
	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}
}
