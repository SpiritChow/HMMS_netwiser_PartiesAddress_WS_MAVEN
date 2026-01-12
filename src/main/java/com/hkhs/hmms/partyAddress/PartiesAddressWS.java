package com.hkhs.hmms.partyAddress;


import javax.validation.Validator;

import org.apache.commons.lang.StringUtils;

import com.hkhs.hmms.util.ValidationUtils;

import net.sf.json.JsonConfig;

/**
 * @author TuWei 24/9/2020
 */
public class PartiesAddressWS {
	private PropertyBean propBean = new PropertyBean();

	JsonConfig jsonConfig = new JsonConfig();

	private Validator validator = ValidationUtils.getValidator();

	/*** MasterData Bean ***/
	public String helloWorld() {
		return "Hello world";
	}

	public String version() {
		return "Version 1.0.2 Build Date: 2026-01-07";
	}
	
		
	
	public String getAddressElements(String zone, String distinct, String streetName) {
		//JSONObject beanJSON = JSONObject.fromObject(parameter);
		String adrList = propBean.getAddressElement(zone, distinct, streetName).toString(); 
		//if (adrList.length()<300)
		//	adrList = ""+/**~ {*/" {\"errorCode\":1200,\"msg\":\"\",\"result\":[{\"distinct\":\"SHEUNG SHUI\",\"distinctChi\":\"上水\",\"streetName\":\"RICHMOND VILLA HANG TAU VILLAGE\",\"streetNameChi\":\"富有門 坑頭村\",\"zone\":\"NEW TERRITORIES\",\"zoneChi\":\"新界\"},{\"distinct\":\"KOWLOON BAY\",\"distinctChi\":\"九龍灣\",\"streetName\":\"RICHLAND GARDENS\",\"streetNameChi\":\"麗晶花園\",\"zone\":\"KOWLOON\",\"zoneChi\":\"九龍\"},{\"distinct\":\"KOWLOON BAY\",\"distinctChi\":\"KOWLOON BAY\",\"streetName\":\"RICHARD GARDENS\",\"streetNameChi\":\"RICHARD GARDENS\",\"zone\":\"KOWLOON\",\"zoneChi\":\"KOWLOON\"},{\"distinct\":\"TUEN MUN\",\"distinctChi\":\"屯門\",\"streetName\":\"RICHLAND GARDEN\",\"streetNameChi\":\"啟豐園\",\"zone\":\"NEW TERRITORIES\",\"zoneChi\":\"新界\"}],\"total\":4}"/**}*/;
		return adrList;  
	}
		
	public String createAddress(String user, String parameter ) {
		return propBean.createAddress(user, parameter).toString();  
	}
	
	//20220506
	public String updateExistAddress(String user, String parameter ) {		
//		JSONObject beanJSON = JSONObject.fromObject(parameter);
		return propBean.updateExistAddress(user, parameter).toString();  
	}
	
	//20230503
	public String getExistingAddress(String user, String parameter ) {	
//		JSONObject beanJSON = JSONObject.fromObject(parameter);
		return propBean.getExistingAddress(user, parameter).toString();  
	}
	
//	20250325
	public String getACL(String parameter) {
		return  propBean.getACL(parameter).toString();
	}
}
	
	