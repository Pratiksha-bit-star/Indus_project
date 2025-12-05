package com.indus.source.beans;
import java.util.Arrays;
public class CentreDetail
{
   String cityName;
   Centre[] centres;
   public String getCityName()
   {
      return cityName;
   }
   public Centre[] getCentres()
   {
      return centres;
   }
   public void setCityName(String cityName)
   {
      this.cityName = cityName;
   }
   public void setCentres(Centre[] centres)
   {
      this.centres = centres;
   }
   @Override
   public String toString()
   {
      return "CentreDetail [cityName=" + cityName + ", centres=" + Arrays.toString(centres) + "]";
   }
}
