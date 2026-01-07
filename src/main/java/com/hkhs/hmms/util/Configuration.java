package com.hkhs.hmms.util;

import java.io.FileInputStream;    
import java.io.FileNotFoundException;    
import java.io.FileOutputStream;    
import java.io.IOException;    
import java.io.InputStream;
import java.util.Properties;    

import javax.servlet.ServletContext;

import org.apache.axis2.context.MessageContext;
import org.apache.axis2.transport.http.HTTPConstants;
import javax.servlet.http.*; 
   
import org.apache.commons.logging.Log;    
import org.apache.commons.logging.LogFactory;    
   
/** *  
* ��ȡproperties�ļ�   
* 
* @author john.gao
* @version 1.0
*/   
public class Configuration    
{    
    private static final Log log = LogFactory.getLog(Configuration.class);    
    private Properties propertie;    
    private FileInputStream inputFile;    
    private FileOutputStream outputFile;    
   
    /**    
     * ��ʼ��Configuration��   
     */   
    public Configuration()    
    {    
        propertie = new Properties();    
    }    
        
    public ServletContext getServletContext()
    {
    	try {
	    	HttpServlet servlet = (HttpServlet)  
	    		    MessageContext.getCurrentMessageContext().getProperty(HTTPConstants.MC_HTTP_SERVLET); 
	    	ServletContext ctx = servlet.getServletContext(); 
	    	
	    	
	    	return ctx;
    	} catch (Exception ee) {
    		return null;
    	}
    	//MessageContext mc = MessageContext.getCurrentMessageContext();
    	
    	//return (ServletContext) mc.getProperty(HTTPConstants.MC_HTTP_SERVLETCONTEXT);
    }

    
    /**    
     * ��ʼ��Configuration��   
     * @param filePath Ҫ��ȡ�������ļ���·��+����   
     */   
    public Configuration(String filePath)    
    {    
    		    	
        propertie = new Properties();    
    	ServletContext context = getServletContext(); 
    	if (context == null)
    	{ //System.out.print("Context is null\n");
    	}
        
        try { 
        	// InputStream inputFile  =  this.getClass().getResourceAsStream(filePath);
            // propertie.load(inputFile);    
            // inputFile.close();    
            // 20260106-------
            InputStream inputFile = Thread.currentThread().getContextClassLoader().getResourceAsStream(filePath);
            if (inputFile == null) {
                throw new RuntimeException("Cannot load properties from classpath: " + filePath);
            }
            propertie.load(inputFile);
            inputFile.close();
            //----------------
        } catch (FileNotFoundException ex) {    
            System.out.println("Cannot find properties file: " + filePath);    
            ex.printStackTrace();    
        } catch (IOException ex) {    
            System.out.println("Failed to read properties file: " + filePath);    
            ex.printStackTrace();     
        }    
    }//end ReadConfigInfo()    
        
    /**   
     * ���غ������õ�key��ֵ   
     * @param key ȡ����ֵ�ļ�   
     * @return key��ֵ   
     */   
    public String getValue(String key)    
    {    
        if(propertie.containsKey(key)){    
            String value = propertie.getProperty(key);//�õ�ĳһ���Ե�ֵ    
            return value;    
        }    
        else     
            return "";    
    }//end getValue()    
        
    /**    
     * ���غ������õ�key��ֵ   
     * @param fileName properties�ļ���·��+�ļ���   
     * @param key ȡ����ֵ�ļ�   
     * @return key��ֵ   
     */   
    private String getValue(String fileName, String key)    
    {    
        try {    
            String value = "";    
            inputFile = new FileInputStream(fileName);    
            propertie.load(inputFile);    
            inputFile.close();    
            if(propertie.containsKey(key)){    
                value = propertie.getProperty(key);    
                return value;    
            }else   
                return value;    
        } catch (FileNotFoundException e) {    
            e.printStackTrace();    
            return "";    
        } catch (IOException e) {    
            e.printStackTrace();    
            return "";    
        } catch (Exception ex) {    
            ex.printStackTrace();    
            return "";    
        }    
    }//end getValue()    
        
    /**    
     * ���properties�ļ������е�key����ֵ   
     */   
    private void clear()    
    {    
        propertie.clear();    
    }//end clear();    
        
    /**  
     * �ı�����һ��key��ֵ����key������properties�ļ���ʱ��key��ֵ��value�����棬   
     * ��key������ʱ����key��ֵ��value   
     * @param key Ҫ����ļ�   
     * @param value Ҫ�����ֵ   
     */   
    private void setValue(String key, String value)    
    {    
        propertie.setProperty(key, value);    
    }//end setValue()    
        
    /**   
     * �����ĺ���ļ����ݴ���ָ�����ļ��У����ļ��������Ȳ����ڡ�   
     * @param fileName �ļ�·��+�ļ�����   
     * @param description �Ը��ļ�������   
     */   
    private void saveFile(String fileName, String description)    
    {    
        try {    
            outputFile = new FileOutputStream(fileName);    
            propertie.store(outputFile, description);    
            outputFile.close();    
        } catch (FileNotFoundException e) {    
            e.printStackTrace();    
        } catch (IOException ioe){    
            ioe.printStackTrace();    
        }    
    }//end saveFile()    
    
        
}