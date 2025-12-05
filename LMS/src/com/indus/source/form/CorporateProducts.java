package com.indus.source.form;
import java.util.Date;
public class CorporateProducts {
		private int recordID;
		private String corpo_product_name;
		private Date creationDate;
		private Date modifiedDate = new Date();
		private String status;
		private boolean enabled;
		public int getRecordID() {
			return recordID;
		}
		public void setRecordID(int recordID) {
			this.recordID = recordID;
		}
		public String getCorpo_product_name() {
			return corpo_product_name;
		}
		public void setCorpo_product_name(String corpo_product_name) {
			this.corpo_product_name = corpo_product_name;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public boolean isEnabled() {
			return enabled;
		}
		public void setEnabled(boolean enabled) {
			this.enabled = enabled;
		}
		public Date getCreationDate() {
			return creationDate;
		}
		public void setCreationDate(Date creationDate) {
			this.creationDate = creationDate;
		}
		public Date getModifiedDate() {
			return modifiedDate;
		}
		public void setModifiedDate(Date modifiedDate) {
			this.modifiedDate = modifiedDate;
		}
		@Override
		public String toString()
		{
			return "CorporateProducts [recordID=" + recordID + ", corpo_product_name=" + corpo_product_name
					+ ", status=" + status + ", enabled=" + enabled +"]";
		}
	}
