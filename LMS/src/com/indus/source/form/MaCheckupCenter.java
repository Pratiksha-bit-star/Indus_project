package com.indus.source.form;
import java.util.Date;
public class MaCheckupCenter {
	private Integer slNo;
	private String domain;
	private String hospital_name;
	private String url;
	private String hospital_image;
	private String hospitial_address;
	private String city;
	private String state;
	private String hospital_desc;
	private String services;
	private String cc_name;
	private Date creation_date;
	private Date modified_date;
	private String product_idfr;
	private Boolean enabled;
	private Float cc_latitude;
	private Float cc_longitude;
	private Integer centerCode;
	private Long cc_number;
	private String cc_email;
	private String country;
	private Integer product_code;
	public Integer getSlNo() {
		return slNo;
	}
	public void setSlNo(Integer slNo) {
		this.slNo = slNo;
	}
	public String getDomain() {
		return domain;
	}
	public void setDomain(String domain) {
		this.domain = domain;
	}
	public String getHospital_name() {
		return hospital_name;
	}
	public void setHospital_name(String hospital_name) {
		this.hospital_name = hospital_name;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getHospital_image() {
		return hospital_image;
	}
	public void setHospital_image(String hospital_image) {
		this.hospital_image = hospital_image;
	}
	public String getHospitial_address() {
		return hospitial_address;
	}
	public void setHospitial_address(String hospitial_address) {
		this.hospitial_address = hospitial_address;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getHospital_desc() {
		return hospital_desc;
	}
	public void setHospital_desc(String hospital_desc) {
		this.hospital_desc = hospital_desc;
	}
	public String getServices() {
		return services;
	}
	public void setServices(String services) {
		this.services = services;
	}
	public String getCc_name() {
		return cc_name;
	}
	public void setCc_name(String cc_name) {
		this.cc_name = cc_name;
	}
	public Date getCreation_date() {
		return creation_date;
	}
	public void setCreation_date(Date creation_date) {
		this.creation_date = creation_date;
	}
	public Date getModified_date() {
		return modified_date;
	}
	public void setModified_date(Date modified_date) {
		this.modified_date = modified_date;
	}
	public String getProduct_idfr() {
		return product_idfr;
	}
	public void setProduct_idfr(String product_idfr) {
		this.product_idfr = product_idfr;
	}
	public Boolean getEnabled() {
		return enabled;
	}
	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}
	public Float getCc_latitude() {
		return cc_latitude;
	}
	public void setCc_latitude(Float cc_latitude) {
		this.cc_latitude = cc_latitude;
	}
	public Float getCc_longitude() {
		return cc_longitude;
	}
	public void setCc_longitude(Float cc_longitude) {
		this.cc_longitude = cc_longitude;
	}
	public Integer getCenterCode() {
		return centerCode;
	}
	public void setCenterCode(Integer centerCode) {
		this.centerCode = centerCode;
	}
	public Long getCc_number() {
		return cc_number;
	}
	public void setCc_number(Long cc_number) {
		this.cc_number = cc_number;
	}
	public String getCc_email() {
		return cc_email;
	}
	public void setCc_email(String cc_email) {
		this.cc_email = cc_email;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public Integer getProduct_code() {
		return product_code;
	}
	public void setProduct_code(Integer product_code) {
		this.product_code = product_code;
	}
	
	@Override
	public String toString() {
		return "MaCheckupCenter [slNo=" + slNo + ", domain=" + domain
				+ ", hospital_name=" + hospital_name + ", url=" + url
				+ ", hospital_image=" + hospital_image + ", hospitial_address="
				+ hospitial_address + ", city=" + city + ", state=" + state
				+ ", hospital_desc=" + hospital_desc + ", services=" + services
				+ ", cc_name=" + cc_name + ", creation_date=" + creation_date
				+ ", modified_date=" + modified_date + ", product_idfr="
				+ product_idfr + ", enabled=" + enabled + ", cc_latitude="
				+ cc_latitude + ", cc_longitude=" + cc_longitude
				+ ", centerCode=" + centerCode + ", cc_number=" + cc_number
				+ ", cc_email=" + cc_email + ", country=" + country
				+ ", product_code=" + product_code + "]";
	}
}
