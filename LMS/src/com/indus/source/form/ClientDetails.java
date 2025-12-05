package com.indus.source.form;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Lob;
import javax.persistence.OneToMany;

import org.springframework.web.multipart.MultipartFile;

public class ClientDetails {

	private Long record_id;
	private Long clientId;
	private String companyName;
	private String appName;
	private String customerCareDetails;
	private String termsAndConditions;
	private String aboutUs;
	private List<String> bannerUrls;
	private List<String> productNames;
	private String dashboardMenu;
	private List<String> burgerMenus;
	private String copyRightYear;

	@Lob
	private String companyLogo;
	@Lob
	private String appLogo;
	@Lob
	private String splashScreen;
	@Lob
	private String clientsLogo;
	@Lob
	private String helpCenterIcon;
	@Lob
	private String termsAndConditionsIcon;
	@Lob
	private String aboutUsIcon;
	@Lob
	private List<MultipartFile> productImages;
	@Lob
	private List<MultipartFile> burgerIcons;
	@Lob
	private List<String> bannerImages;

	public List<String> getBannerImages() {
		return bannerImages;
	}

	public void setBannerImages(List<String> bannerImages) {
		this.bannerImages = bannerImages;
	}

	private String appBgImage;
	@OneToMany(mappedBy = "clientDetails", cascade = CascadeType.ALL)
	private List<Banner> banner;
	@OneToMany(mappedBy = "clientDetails", cascade = CascadeType.ALL)
	private List<Banner> product;
	@OneToMany(mappedBy = "clientDetails", cascade = CascadeType.ALL)
	private List<Banner> burger;

	@OneToMany(mappedBy = "clientDetails", cascade = CascadeType.ALL)
	public List<Banner> getBanner() {
		return banner;
	}

	public List<Banner> getProduct() {
		return product;
	}

	public void setProduct(List<Banner> product) {
		this.product = product;
	}

	public List<Banner> getBurger() {
		return burger;
	}

	public void setBurger(List<Banner> burger) {
		this.burger = burger;
	}

	public void setBanner(List<Banner> banner) {
		this.banner = banner;
	}

	public Long getRecord_id() {
		return record_id;
	}

	public void setRecord_id(Long record_id) {
		this.record_id = record_id;
	}

	public Long getClientId() {
		return clientId;
	}

	public void setClientId(Long clientId) {
		this.clientId = clientId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getAppName() {
		return appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public String getCustomerCareDetails() {
		return customerCareDetails;
	}

	public void setCustomerCareDetails(String customerCareDetails) {
		this.customerCareDetails = customerCareDetails;
	}

	public String getTermsAndConditions() {
		return termsAndConditions;
	}

	public void setTermsAndConditions(String termsAndConditions) {
		this.termsAndConditions = termsAndConditions;
	}

	public String getAboutUs() {
		return aboutUs;
	}

	public void setAboutUs(String aboutUs) {
		this.aboutUs = aboutUs;
	}

	public List<String> getBannerUrls() {
		return bannerUrls;
	}

	public void setBannerUrls(List<String> bannerUrls2) {
		this.bannerUrls = bannerUrls2;
	}

	public String getDashboardMenu() {
		return dashboardMenu;
	}

	public void setDashboardMenu(String dashboardMenu) {
		this.dashboardMenu = dashboardMenu;
	}

	public List<String> getProductNames() {
		return productNames;
	}

	public void setProductNames(List<String> productNames) {
		this.productNames = productNames;
	}

	public List<String> getBurgerMenus() {
		return burgerMenus;
	}

	public void setBurgerMenus(List<String> burgerMenus2) {
		this.burgerMenus = burgerMenus2;
	}

	public String getCopyRightYear() {
		return copyRightYear;
	}

	public void setCopyRightYear(String copyRightYear) {
		this.copyRightYear = copyRightYear;
	}

	public String getCompanyLogo() {
		return companyLogo;
	}

	public void setCompanyLogo(String companyLogoPath) {
		this.companyLogo = companyLogoPath;
	}

	public String getAppLogo() {
		return appLogo;
	}

	public void setAppLogo(String bs) {
		this.appLogo = bs;
	}

	public String getSplashScreen() {
		return splashScreen;
	}

	public void setSplashScreen(String bs) {
		this.splashScreen = bs;
	}

	public String getClientsLogo() {
		return clientsLogo;
	}

	public void setClientsLogo(String bs) {
		this.clientsLogo = bs;
	}

	public String getHelpCenterIcon() {
		return helpCenterIcon;
	}

	public void setHelpCenterIcon(String bs) {
		this.helpCenterIcon = bs;
	}

	public String getTermsAndConditionsIcon() {
		return termsAndConditionsIcon;
	}

	public void setTermsAndConditionsIcon(String bs) {
		this.termsAndConditionsIcon = bs;
	}

	public String getAboutUsIcon() {
		return aboutUsIcon;
	}

	public void setAboutUsIcon(String bs) {
		this.aboutUsIcon = bs;
	}

	public List<MultipartFile> getProductImages() {
		return productImages;
	}

	public void setProductImages(List<MultipartFile> productImages2) {
		this.productImages = productImages2;
	}

	public List<MultipartFile> getBurgerIcons() {
		return burgerIcons;
	}

	public void setBurgerIcons(List<MultipartFile> burgerIcons2) {
		this.burgerIcons = burgerIcons2;
	}

	public String getAppBgImage() {
		return appBgImage;
	}

	public void setAppBgImage(String bs) {
		this.appBgImage = bs;
	}

}
