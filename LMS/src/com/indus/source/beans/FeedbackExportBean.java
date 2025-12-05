package com.indus.source.beans;
import java.io.BufferedReader;
import java.io.IOException;
import java.sql.Clob;
import java.sql.SQLException;
import java.sql.Timestamp;
public class FeedbackExportBean implements Comparable<FeedbackExportBean>
{
	private int recordid;
	private int feebackId;
	private Timestamp currentdate;
	private String updatedBy;
	private Clob closerremark;
	private String toDataString;
	@Override
	public int compareTo(FeedbackExportBean exportObject)
	{
      if(this.recordid == exportObject.recordid)
      {
      	if(this.feebackId > exportObject.feebackId)
      	{
      		return 1;
      	}
      	else if(this.feebackId < exportObject.feebackId)
      	{
      		return -1;
      	}
      	return 0;
      }
      if(this.recordid > exportObject.recordid)
      {
         return 1;
      }
      else
      {
      	return -1;
      }
	}
	public String getToDataString()
	{
		return toDataString;
	}
	public void setToDataString(String toDataString)
	{
		this.toDataString = toDataString;
	}
	public int getRecordid()
	{
		return recordid;
	}
	public void setRecordid(int recordid)
	{
		this.recordid = recordid;
	}
	public Timestamp getCurrentdate()
	{
		return currentdate;
	}
	public void setCurrentdate(Timestamp currentdate)
	{
		this.currentdate = currentdate;
	}
	public String getUpdatedBy()
	{
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy)
	{
		this.updatedBy = updatedBy;
	}
	public int getFeebackId()
	{
		return feebackId;
	}

	public void setFeebackId(int feebackId)
	{
		this.feebackId = feebackId;
	}
	public Clob getCloserremark()
	{
		return closerremark;
	}
	public void setCloserremark(Clob closerremark)
	{
		if( closerremark != null )
		{
			StringBuffer sb = new StringBuffer();
			String strng;
			try
			{
			    BufferedReader bufferRead = new BufferedReader(closerremark.getCharacterStream());
				 while ((strng=bufferRead .readLine())!=null)
					 sb.append(strng);
				 this.toDataString = sb.toString();
			} 
			catch (SQLException e)
			{
				e.printStackTrace();
			}
			catch (IOException e)
			{
				e.printStackTrace();
			}
		}
	}
}
