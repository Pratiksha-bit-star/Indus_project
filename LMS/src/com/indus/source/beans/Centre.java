package com.indus.source.beans;
import java.util.Arrays;
public class Centre
{
   int centreNumber;
   String centreName;
   String city;
   String[] appointmentsList;
   public int getCentreNumber()
   {
      return centreNumber;
   }
   public String getCentreName()
   {
      return centreName;
   }
   public String getCity()
   {
      return city;
   }
   public String[] getAppointmentsList()
   {
      return appointmentsList;
   }
   public void setCentreNumber(int centreNumber)
   {
      this.centreNumber = centreNumber;
   }
   public void setCentreName(String centreName)
   {
      this.centreName = centreName;
   }
   public void setCity(String city)
   {
      this.city = city;
   }
   public void setAppointmentsList(String[] appointmentsList)
   {
      this.appointmentsList = appointmentsList;
   }
   @Override
   public String toString()
   {
      return "Centre [centreNumber=" + centreNumber + ", centreName=" + centreName + ", city="
               + city + ", appointmentsList=" + Arrays.toString(appointmentsList) + "]";
   }
}
