package com.indus.listener;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.sql.DataSource;
import org.apache.log4j.Logger;
import com.mchange.v2.c3p0.C3P0Registry;
import com.mchange.v2.c3p0.DataSources;
public class ShutdownListener implements ServletContextListener 
{
	static final Logger logger = Logger.getLogger("ShutdownListener.class"); 
	@Override
	public void contextInitialized(ServletContextEvent sce) 
	{	
	}
   @Override
	public void contextDestroyed(ServletContextEvent sce) 
   {
	   deregisterJdbcDrivers();  
	}
	private void deregisterJdbcDrivers() 
	{
		@SuppressWarnings("rawtypes")
		Set set = C3P0Registry.getPooledDataSources(); 
		Set<Object> currentApplicationPool = new HashSet<Object>();
		for(Object o : set)
		{
         if( getClass().getClassLoader().equals(o.getClass().getClassLoader()))
         {
         	currentApplicationPool.add(o);
         }
		}
		int count = 0;
		while(!Collections.disjoint(C3P0Registry.getPooledDataSources(), currentApplicationPool))
		{
			count++;
			if( count > 10)
			{
				break; 
			}
			for(Object o : currentApplicationPool)
			{
				try
				{
				   DataSources.destroy((DataSource)o);
				   Thread.sleep(500);
				}
				catch(Exception e)
				{
					logger.info("Exception occured while destroying pooled datasource : " + o);
				}
			}		
		}
		Enumeration<Driver> drivers = DriverManager.getDrivers();
		
		while(drivers.hasMoreElements())
		{
			Driver driver = drivers.nextElement();
         if( getClass().getClassLoader().equals(driver.getClass().getClassLoader()))
         {
         	try
				{
					DriverManager.deregisterDriver(driver);
				} 
         	catch (SQLException e)
				{
         		logger.info("Exception occured while deregistering drivers..", e );
				}
         }
		}
		logger.info("unregistering drivers complete..." );	
   }
}