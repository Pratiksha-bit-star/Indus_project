package com.indus.source.form;
import java.util.Date;
public class MetaTag {
	private Integer recordID;
	private String page_url;
	private String canonical_url = "";
	private String twitter_card = "";
	private Integer twitter_data1;
	private String twitter_label1 = "";
	private String facebook_image = "";
	private String og_type = "";
	private Boolean enable;
	private String page_type = "";
	private String images = "";
	private String meta_title;
	private String meta_desc;
	private String meta_keywords;
	private Date creation_date;
	private Date modified_date;
	private String created_by;
	private String updated_by;
	private String country;
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getPage_url() {
		return page_url;
	}
   public void setPage_url(String page_url) {
		this.page_url = page_url;
	}
  public String getCanonical_url() {
		return canonical_url;
	}
	public void setCanonical_url(String canonical_url) {
		if (canonical_url != null) {
			this.canonical_url = canonical_url;
		}
	}
  public String getTwitter_card() {
		return twitter_card;
	}
	public void setTwitter_card(String twitter_card) {
		if (twitter_card != null) {
			this.twitter_card = twitter_card;
		}
	}
  public Integer getRecordID() {
	return recordID;
}
public void setRecordID(Integer recordID) {
	this.recordID = recordID;
}

public Boolean getEnable() {
	return enable;
}
public void setEnable(Boolean enable) {
	this.enable = enable;
}
public Integer getTwitter_data1() {
	return twitter_data1;
}
public void setTwitter_data1(Integer twitter_data1) {
	this.twitter_data1 = twitter_data1;
}
public String getTwitter_label1() {
		return twitter_label1;
	}
	public void setTwitter_label1(String twitter_label1) {
		if (twitter_label1 != null) {
			this.twitter_label1 = twitter_label1;
		}
	}
 public String getFacebook_image() {
		return facebook_image;
	}
	public void setFacebook_image(String facebook_image) {
		if (facebook_image != null) {
			this.facebook_image = facebook_image;
		}
	}
 public String getOg_type() {
		return og_type;
	}
	public void setOg_type(String og_type) {
		if (og_type != null) {
			this.og_type = og_type;
		}
	}
 public String getPage_type() {
		return page_type;
	}
	public void setPage_type(String page_type) {
		if (page_type != null) {
			this.page_type = page_type;
		}
	}
 public String getImages() {
		return images;
	}
	public void setImages(String images) {
		if (images != null) {
			this.images = images;
		}
	}
 public String getMeta_title() {
		return meta_title;
	}
 public void setMeta_title(String meta_title) {
		this.meta_title = meta_title;
	}
 public String getMeta_desc() {
		return meta_desc;
	}
 public void setMeta_desc(String meta_desc) {
		this.meta_desc = meta_desc;
	}
 public String getMeta_keywords() {
		return meta_keywords;
	}
 public void setMeta_keywords(String meta_keywords) {
		this.meta_keywords = meta_keywords;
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
 public String getCreated_by() {
		return created_by;
	}
 public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
 public String getUpdated_by() {
		return updated_by;
	}

 public void setUpdated_by(String updated_by) {
		this.updated_by = updated_by;
	}
@Override
	public String toString() {
		return "MetaTag [recordID=" + recordID + ", page_url=" + page_url
				+ ", canonical_url=" + canonical_url + ", twitter_card="
				+ twitter_card + ", twitter_data1=" + twitter_data1
				+ ", twitter_label1=" + twitter_label1 + ", facebook_image="
				+ facebook_image + ", og_type=" + og_type + ", enable="
				+ enable + ", page_type=" + page_type + ", images=" + images
				+ ", meta_title=" + meta_title + ",meta_desc=" + meta_desc
				+ ",meta_keywords=" + meta_keywords + ",creation_date="
				+ creation_date + "," + "modified_date=" + modified_date
				+ ",created_by=" + created_by + ",updated_by=" + updated_by
				+ "]";
	}
}
