package com.hkhs.hmms.partyAddress;

import java.sql.CallableStatement;
import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;

import java.util.List;

import org.apache.commons.lang.StringUtils;

import com.hkhs.hmms.partyAddress.vo.AddressElementVO;
import com.hkhs.hmms.partyAddress.vo.CreateAddressRetVO;
import com.hkhs.hmms.partyAddress.vo.CreateAddressVO;
import com.hkhs.hmms.partyAddress.vo.AclVO;
import com.hkhs.hmms.util.DBConnection;
import com.hkhs.hmms.util.DataUtil;

import com.hkhs.hmms.util.Result;
import com.hkhs.hmms.util.ResultBuilder;

import net.sf.json.JSONObject;



public class PropertyBean {

	private final String SQL_GET_ADDRESS_ELEMENT = ""+/**~ {*/""
   		+ "SELECT DISTINCT AEL_COUNTY,AEL_TOWN,AEL_STREET, AEL_COUNTY_MLANG, AEL_TOWN_MLANG, AEL_STREET_MLANG, AEL_STREET_INDEX_CODE"
   		+ "\r\nFROM ADDRESS_ELEMENTS"
   		+ "\r\nWHERE (AEL_COUNTY like <`county`> or  rtrim ( <`county`>) is null) and"
   		+ "\r\n	  (AEL_TOWN like <`town`> or  rtrim ( <`town`>) is null) and"
   		+ "\r\n	  (AEL_STREET like <`street`> or  rtrim ( <`street`>) is null)"
	 + "\r\n"/**}*/
	;

	private final String SQL_GET_ADDR_REFNO = "SELECT FSC.ADR_REFNO_SEQ.nextval FROM DUAL";

	private final String SQL_UPDATE_ADDRESS_FULL_LINE = "update FSC.ADDRESSES set adr_line_all=<`ADR_LINE_ALL`>, adr_line_all_mlang=<`ADR_LINE_ALL_MLANG`> where adr_refno=<`ADR_REFNO`> ";

	private final String SQL_INSERT_ADDRESS = ""+/**~ {*/""
    		+ "INSERT INTO FSC.ADDRESSES(		"
    		+ "\r\nADR_REFNO,"
    		+ "\r\nADR_TYPE,"
    		+ "\r\nADR_LOCAL_IND,"
    		+ "\r\nADR_ABROAD_IND,"
    		+ "\r\nADR_AEL_STREET_INDEX_CODE,"
    		+ "\r\nADR_POSTCODE,"
    		+ "\r\nADR_FLAT,"
    		+ "\r\nADR_BUILDING,"
    		+ "\r\nADR_STREET_NUMBER,"
    		+ "\r\nADR_WAL_PCODE,"
    		+ "\r\nADR_WAL_CODE,"
    		+ "\r\nADR_FREE_TEXT1,"
    		+ "\r\nADR_FREE_TEXT2,"
    		+ "\r\nADR_FREE_TEXT3,"
    		+ "\r\nADR_FREE_TEXT4,"
    		+ "\r\nADR_FREE_TEXT5,"
    		+ "\r\nADR_FREE_TEXT6,"
    		+ "\r\nADR_FREE_TEXT7,"
    		+ "\r\nADR_FREE_TEXT8,"
    		+ "\r\nADR_FREE_TEXT9,"
    		+ "\r\nADR_FREE_TEXT10,"
    		+ "\r\nADR_VALID_IND,"
    		+ "\r\nADR_CURRENT_IND,"
    		+ "\r\nADR_VALIDATION_TYPE,"
    		+ "\r\nADR_ORGANISATION_NAME,"
    		+ "\r\nADR_DEPARTMENT_NAME,"
    		+ "\r\nADR_POST_BOX_NUMBER,"
    		+ "\r\nADR_SAON,"
    		+ "\r\nADR_PAON,"
    		+ "\r\nADR_LINE_1,"
    		+ "\r\nADR_LINE_2,"
    		+ "\r\nADR_LINE_3,"
    		+ "\r\nADR_LINE_4,"
    		+ "\r\nADR_LINE_5,"
    		+ "\r\nADR_LINE_6,"
    		+ "\r\nADR_LINE_ALL,"
    		+ "\r\nADR_CONCATENATION_IND,"
    		+ "\r\nADR_POSTCODE_MLANG,"
    		+ "\r\nADR_ORGANISATION_NAME_MLANG,"
    		+ "\r\nADR_DEPARTMENT_NAME_MLANG,"
    		+ "\r\nADR_FLAT_MLANG,"
    		+ "\r\nADR_BUILDING_MLANG,"
    		+ "\r\nADR_STREET_NUMBER_MLANG,"
    		+ "\r\nADR_FREE_TEXT1_MLANG,"
    		+ "\r\nADR_FREE_TEXT2_MLANG,"
    		+ "\r\nADR_FREE_TEXT3_MLANG,"
    		+ "\r\nADR_FREE_TEXT4_MLANG,"
    		+ "\r\nADR_FREE_TEXT5_MLANG,"
    		+ "\r\nADR_FREE_TEXT6_MLANG,"
    		+ "\r\nADR_FREE_TEXT7_MLANG,"
    		+ "\r\nADR_FREE_TEXT8_MLANG,"
    		+ "\r\nADR_FREE_TEXT9_MLANG,"
    		+ "\r\nADR_FREE_TEXT10_MLANG,"
    		+ "\r\nADR_LINE_1_MLANG,"
    		+ "\r\nADR_LINE_2_MLANG,"
    		+ "\r\nADR_LINE_3_MLANG,"
    		+ "\r\nADR_LINE_4_MLANG,"
    		+ "\r\nADR_LINE_5_MLANG,"
    		+ "\r\nADR_LINE_6_MLANG,"
    		+ "\r\nADR_LINE_ALL_MLANG,"
    		+ "\r\nADR_UPRN,"
    		+ "\r\nADR_EASTINGS,"
    		+ "\r\nADR_NORTHINGS,"
    		+ "\r\nADR_REUSABLE_REFNO)"
    	+ "\r\nValues("
    		+ "\r\n<`ADR_REFNO`>,"
    		+ "\r\n'SIA',"
    		+ "\r\n'N',"
    		+ "\r\n'N',"
    		+ "\r\n<`STREET_INDEX_NO`>,"
    		+ "\r\nnull,"
    		+ "\r\n<`ADR_FLAT`>,"
    		+ "\r\n<`ADR_BUILDING`>,"
    		+ "\r\n<`ADR_STREET_NUMBER`>,"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\n<`ADR_FREE_TEXT1`>,"
    		+ "\r\n<`ADR_FREE_TEXT2`>,"
    		+ "\r\n<`ADR_FREE_TEXT3`>,"
    		+ "\r\n<`ADR_FREE_TEXT4`>,"
    		+ "\r\n<`ADR_FREE_TEXT5`>,"
    		+ "\r\n<`ADR_FREE_TEXT6`>,"
    		+ "\r\n<`ADR_FREE_TEXT7`>,"
    		+ "\r\n<`ADR_FREE_TEXT8`>,"
    		+ "\r\n<`ADR_FREE_TEXT9`>,"
    		+ "\r\n<`ADR_FREE_TEXT10`>,"
    		+ "\r\n'N',"
    		+ "\r\n'Y',"
    		+ "\r\n'NC',"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\n<`ADR_SAON`>,"
    		+ "\r\n<`ADR_PAON`>,"
    		+ "\r\n<`ADR_LINE_1`>,"
    		+ "\r\n<`ADR_LINE_2`>,"
    		+ "\r\n<`ADR_LINE_3`>,"
    		+ "\r\n<`ADR_LINE_4`>,"
    		+ "\r\n<`ADR_LINE_5`>,"
    		+ "\r\n<`ADR_LINE_6`>,"
    		+ "\r\n<`ADR_LINE_ALL`>,"
    		+ "\r\n'N',"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\n<`ADR_FLAT_MLANG`>,"
    		+ "\r\n<`ADR_BUILDING_MLANG`>,"
    		+ "\r\n<`ADR_STREET_NUMBER_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT1_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT2_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT3_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT4_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT5_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT6_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT7_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT8_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT9_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT10_MLANG`>,"
    		+ "\r\n<`ADR_LINE_1_MLANG`>,"
    		+ "\r\n<`ADR_LINE_2_MLANG`>,"
    		+ "\r\n<`ADR_LINE_3_MLANG`>,"
    		+ "\r\n<`ADR_LINE_4_MLANG`>,"
    		+ "\r\n<`ADR_LINE_5_MLANG`>,"
    		+ "\r\n<`ADR_LINE_6_MLANG`>,"
    		+ "\r\n<`ADR_LINE_ALL_MLANG`>,"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\n<`ADR_REUSABLE_REFNO`>)"
     	+ "\r\n	"/**}*/
	;
	
	
	private final String SQL_UPDATE_ADDRESS = ""+/**~ {*/""
    		+ "UPDATE FSC.ADDRESSES "
    		+ "\r\n SET		"
    		+ "\r\n(ADR_AEL_STREET_INDEX_CODE,"
    		+ "\r\nADR_POSTCODE,"
    		+ "\r\nADR_FLAT,"
    		+ "\r\nADR_BUILDING,"
    		+ "\r\nADR_STREET_NUMBER,"
    		+ "\r\nADR_WAL_PCODE,"
    		+ "\r\nADR_WAL_CODE,"
    		+ "\r\nADR_FREE_TEXT1,"
    		+ "\r\nADR_FREE_TEXT2,"
    		+ "\r\nADR_FREE_TEXT3,"
    		+ "\r\nADR_FREE_TEXT4,"
    		+ "\r\nADR_FREE_TEXT5,"
    		+ "\r\nADR_FREE_TEXT6,"
    		+ "\r\nADR_FREE_TEXT7,"
    		+ "\r\nADR_FREE_TEXT8,"
    		+ "\r\nADR_FREE_TEXT9,"
    		+ "\r\nADR_FREE_TEXT10,"
    		+ "\r\nADR_VALID_IND,"
    		+ "\r\nADR_CURRENT_IND,"
    		+ "\r\nADR_VALIDATION_TYPE,"
    		+ "\r\nADR_ORGANISATION_NAME,"
    		+ "\r\nADR_DEPARTMENT_NAME,"
    		+ "\r\nADR_POST_BOX_NUMBER,"
    		+ "\r\nADR_SAON,"
    		+ "\r\nADR_PAON,"
    		+ "\r\nADR_LINE_1,"
    		+ "\r\nADR_LINE_2,"
    		+ "\r\nADR_LINE_3,"
    		+ "\r\nADR_LINE_4,"
    		+ "\r\nADR_LINE_5,"
    		+ "\r\nADR_LINE_6,"
    		+ "\r\nADR_LINE_ALL,"
    		+ "\r\nADR_CONCATENATION_IND,"
    		+ "\r\nADR_POSTCODE_MLANG,"
    		+ "\r\nADR_ORGANISATION_NAME_MLANG,"
    		+ "\r\nADR_DEPARTMENT_NAME_MLANG,"
    		+ "\r\nADR_FLAT_MLANG,"
    		+ "\r\nADR_BUILDING_MLANG,"
    		+ "\r\nADR_STREET_NUMBER_MLANG,"
    		+ "\r\nADR_FREE_TEXT1_MLANG,"
    		+ "\r\nADR_FREE_TEXT2_MLANG,"
    		+ "\r\nADR_FREE_TEXT3_MLANG,"
    		+ "\r\nADR_FREE_TEXT4_MLANG,"
    		+ "\r\nADR_FREE_TEXT5_MLANG,"
    		+ "\r\nADR_FREE_TEXT6_MLANG,"
    		+ "\r\nADR_FREE_TEXT7_MLANG,"
    		+ "\r\nADR_FREE_TEXT8_MLANG,"
    		+ "\r\nADR_FREE_TEXT9_MLANG,"
    		+ "\r\nADR_FREE_TEXT10_MLANG,"
    		+ "\r\nADR_LINE_1_MLANG,"
    		+ "\r\nADR_LINE_2_MLANG,"
    		+ "\r\nADR_LINE_3_MLANG,"
    		+ "\r\nADR_LINE_4_MLANG,"
    		+ "\r\nADR_LINE_5_MLANG,"
    		+ "\r\nADR_LINE_6_MLANG,"
    		+ "\r\nADR_LINE_ALL_MLANG,"
    		+ "\r\nADR_UPRN,"
    		+ "\r\nADR_EASTINGS,"
    		+ "\r\nADR_NORTHINGS)"
    	+ "\r\n= ("
    		+ "\r\nSELECT "
    		+ "\r\n<`STREET_INDEX_NO`>,"
    		+ "\r\nnull,"
    		+ "\r\n<`ADR_FLAT`>,"
    		+ "\r\n<`ADR_BUILDING`>,"
    		+ "\r\n<`ADR_STREET_NUMBER`>,"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\n<`ADR_FREE_TEXT1`>,"
    		+ "\r\n<`ADR_FREE_TEXT2`>,"
    		+ "\r\n<`ADR_FREE_TEXT3`>,"
    		+ "\r\n<`ADR_FREE_TEXT4`>,"
    		+ "\r\n<`ADR_FREE_TEXT5`>,"
    		+ "\r\n<`ADR_FREE_TEXT6`>,"
    		+ "\r\n<`ADR_FREE_TEXT7`>,"
    		+ "\r\n<`ADR_FREE_TEXT8`>,"
    		+ "\r\n<`ADR_FREE_TEXT9`>,"
    		+ "\r\n<`ADR_FREE_TEXT10`>,"
    		+ "\r\n'N',"
    		+ "\r\n'Y',"
    		+ "\r\n'NC',"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\n<`ADR_SAON`>,"
    		+ "\r\n<`ADR_PAON`>,"
    		+ "\r\n<`ADR_LINE_1`>,"
    		+ "\r\n<`ADR_LINE_2`>,"
    		+ "\r\n<`ADR_LINE_3`>,"
    		+ "\r\n<`ADR_LINE_4`>,"
    		+ "\r\n<`ADR_LINE_5`>,"
    		+ "\r\n<`ADR_LINE_6`>,"
    		+ "\r\n<`ADR_LINE_ALL`>,"
    		+ "\r\n'N',"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\n<`ADR_FLAT_MLANG`>,"
    		+ "\r\n<`ADR_BUILDING_MLANG`>,"
    		+ "\r\n<`ADR_STREET_NUMBER_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT1_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT2_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT3_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT4_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT5_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT6_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT7_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT8_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT9_MLANG`>,"
    		+ "\r\n<`ADR_FREE_TEXT10_MLANG`>,"
    		+ "\r\n<`ADR_LINE_1_MLANG`>,"
    		+ "\r\n<`ADR_LINE_2_MLANG`>,"
    		+ "\r\n<`ADR_LINE_3_MLANG`>,"
    		+ "\r\n<`ADR_LINE_4_MLANG`>,"
    		+ "\r\n<`ADR_LINE_5_MLANG`>,"
    		+ "\r\n<`ADR_LINE_6_MLANG`>,"
    		+ "\r\n<`ADR_LINE_ALL_MLANG`>,"
    		+ "\r\nnull,"
    		+ "\r\nnull,"
    		+ "\r\nnull FROM dual)  where ADR_REFNO=<`ADR_REFNO`>"
     	+ "\r\n	"/**}*/
	;
	
	private final String SQL_GET_EXISTING_ADDRESS = ""+/**~ {*/""
	   		+ "SELECT DISTINCT ADR_LINE_ALL, ADR_REFNO,ADR_FREE_TEXT1,ADR_FREE_TEXT1_MLANG,ADR_FREE_TEXT2,ADR_FREE_TEXT2_MLANG,"
	   		+ "\r\n	ADR_FREE_TEXT3,ADR_FREE_TEXT3_MLANG, ADR_FREE_TEXT4,ADR_FREE_TEXT4_MLANG, ADR_FREE_TEXT5,ADR_FREE_TEXT5_MLANG "
	   		+ "\r\n FROM ADDRESSES "
	   		+ "\r\n WHERE (ADR_FREE_TEXT1 like '%'||<`flat`>||'%' or  rtrim (<`flat`>) is null) and"
	   		+ "\r\n	  (ADR_FREE_TEXT1_MLANG like  '%'||<`flat_chi`>||'%' or  rtrim (<`flat_chi`>) is null) and"
	   		+ "\r\n	  (ADR_FREE_TEXT2 like  '%'||<`floor`>||'%' or  rtrim (<`floor`>) is null) and"
	   		+ "\r\n	  (ADR_FREE_TEXT2_MLANG like  '%'||<`floor_chi`>||'%' or  rtrim (<`floor_chi`>) is null) and"
	   		+ "\r\n	  (ADR_FREE_TEXT3 like  '%'||<`block`>||'%' or  rtrim (<`block`>) is null) and"
	   		+ "\r\n	  (ADR_FREE_TEXT3_MLANG like  '%'||<`block_chi`>||'%' or  rtrim (<`block_chi`>) is null) and"
	   		+ "\r\n	  (ADR_FREE_TEXT4 like  '%'||<`estate`>||'%' or  rtrim (<`estate`>) is null) and"
	   		+ "\r\n	  (ADR_FREE_TEXT4_MLANG like  '%'||<`estate_chi`>||'%' or  rtrim (<`estate_chi`>) is null) and"
	   		+ "\r\n	  (ADR_FREE_TEXT5 like  '%'||<`streetNo`>||'%' or  rtrim (<`streetNo`>) is null) and"
	   		+ "\r\n	  (ADR_FREE_TEXT5_MLANG like  '%'||<`streetNo_chi`>||'%' or  rtrim (<`streetNo_chi`>) is null)"
	   		+ "\r\n	  order  by ADR_LINE_ALL"
	   		+ "\r\n	  "
		 + "\r\n"/**}*/
		;
	
	
	private final String SQL_GET_ACL = ""+/**~ {*/""
	        + "SELECT distinct hst_hmms_profile_functions.function_id, function_name,object_name FROM hst_hmms_profile_functions "
			+ "\r\nLEFT JOIN hst_hmms_functions on hst_hmms_functions.function_id=hst_hmms_profile_functions.function_id"
			+ "\r\nWHERE function_name like 'Parties Address%' and "
			+ "\r\n(hst_hmms_profile_functions.profile_id in (SELECT profile_id FROM hst_hmms_profiles WHERE profile_name in (`<profiles>`))   )"
		+ "\r\n"/**}*/
		;
	
	private Connection conn = null;
	private PreparedStatement psmt = null;
	private CallableStatement proc = null;
	private ResultSet rs = null;
	
	//20220506
	public Result updateExistAddress(String user, String parameter) {
		long adrRefNo = 1234;

		JSONObject beanJSON = JSONObject.fromObject(parameter);
		CreateAddressVO addrVO = (CreateAddressVO) JSONObject.toBean(beanJSON, CreateAddressVO.class);

		String fullAddress = "";
		// get add refno
//		String sql = this.SQL_GET_ADDR_REFNO;
		adrRefNo = Long.parseLong(addrVO.getAdrRefNo());
		String sql = "";
		try {
			conn = DBConnection.getConnection();
			DBConnection.beginTransaction(conn);

//			psmt = conn.prepareStatement(sql);
//			rs = psmt.executeQuery();
//			if (rs != null && rs.next()) {
//				adrRefNo = rs.getLong(1);
//			}
//			DBConnection.closeResultSet(rs);
//			DBConnection.closePreparedStatement(psmt);

			sql = this.SQL_UPDATE_ADDRESS;
			 System.out.println(sql);

			sql = this.replaceSQL(sql, "<`ADR_REFNO`>", adrRefNo + "");
			sql = this.replaceSQL(sql, "<`STREET_INDEX_NO`>", addrVO.getStreetIndexCode());

//			sql = this.replaceSQL(sql, "<`ADR_FLAT`>",
//					"Flat " + addrVO.getFlat() + ", " + addrVO.getFloor() + "th Floor"); // Flat 0477, 4th Floor
			sql = this.replaceSQL(sql, "<`ADR_FLAT`>", addrVO.getFlat() + ", " + addrVO.getFloor()); //  0477, 4

//			sql = this.replaceSQL(sql, "<`ADR_BUILDING`>", addrVO.getBlock());
			sql = this.replaceSQL(sql, "<`ADR_BUILDING`>", addrVO.getBlock() + ", " + addrVO.getEstate()); // LAI KIT LAU, LAI TAI TSUEN

			sql = this.replaceSQL(sql, "<`ADR_STREET_NUMBER`>", addrVO.getStreetNo());

			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT1`>", addrVO.getFlat()); // 0477
//			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT1`>", "Flat " + addrVO.getFlat()); // Flat 0477

			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT2`>", addrVO.getFloor());
//			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT2`>", addrVO.getFloor() + "th Floor"); // 4th Floor

			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT3`>", addrVO.getBlock()); // LAI KIT LAU
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT4`>", addrVO.getEstate()); // LAI TAI TSUEN
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT5`>", addrVO.getStreetNo()); // 38
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT6`>", addrVO.getStreetName()); // LAI TAI TSUEN ROAD
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT7`>", addrVO.getDistinct()); // TAI HANG
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT8`>", addrVO.getZone()); // HONG KONG
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT9`>", addrVO.getFlat()); // 0407
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT10`>", addrVO.getFloor()); // 4

//			sql = this.replaceSQL(sql, "<`ADR_SAON`>",
//					("Flat " + addrVO.getFlat() + ", " + addrVO.getFloor() + "th Floor").trim()); // Flat 0477, 4th Floor
			sql = this.replaceSQL(sql, "<`ADR_SAON`>", ( addrVO.getFlat() + ", " + addrVO.getFloor()).trim()); // 0477, 4
																									 

//			sql = this.replaceSQL(sql, "<`ADR_PAON`>", addrVO.getStreetNo() + " " + addrVO.getStreetName());
			sql = this.replaceSQL(sql, "<`ADR_PAON`>",
					(addrVO.getStreetNo().trim() + " " + addrVO.getBlock() + ", " + addrVO.getEstate()).trim()); // 38 LAI KIT LAU,	LAI TAI TSUEN

			String adrAllLines = addrVO.getFlat() +", "+addrVO.getFloor() + ", " 
							   + addrVO.getBlock() + ", " + addrVO.getEstate()+ ", " +addrVO.getStreetNo() + " " 
							   + addrVO.getStreetName() + ", " + addrVO.getDistinct() + ", " + addrVO.getZone();
			// FLAT 0477, 4TH FLOOR, LAI KIT LAU, LAI TAI TSUEN, 38 LAI TAI TSUEN ROAD, TAI	HANG, HONG KONG
//			String adrAllLines = "Flat " + addrVO.getFlat() + ", " + addrVO.getFloor() + "th Floor, "
//					+ addrVO.getBlock() + ", " + addrVO.getEstate() + ", " + addrVO.getStreetNo() + " "
//					+ addrVO.getStreetName() + ", " + addrVO.getDistinct() + ", " + addrVO.getZone();

			fullAddress = adrAllLines;

//			sql = this.replaceSQL(sql, "<`ADR_LINE_1`>",
//					"Flat " + addrVO.getFlat() + ", " + addrVO.getFloor() + "th Floor"); // Flat 0477, 4th Floor
			sql = this.replaceSQL(sql, "<`ADR_LINE_1`>",addrVO.getFlat() + ", " + addrVO.getFloor()); // 0477, 4

//			sql = this.replaceSQL(sql, "<`ADR_LINE_2`>", addrVO.getFloor());
			sql = this.replaceSQL(sql, "<`ADR_LINE_2`>", (addrVO.getBlock() + ", " + addrVO.getEstate())); // LAI KIT LAU, LAI TAI TSUEN

//			sql = this.replaceSQL(sql, "<`ADR_LINE_3`>", addrVO.getBlock()+" "+addrVO.getEstate());
			sql = this.replaceSQL(sql, "<`ADR_LINE_3`>", addrVO.getStreetNo() + " " + addrVO.getStreetName()); // 38 LAI TAI TSUEN ROAD

//			sql = this.replaceSQL(sql, "<`ADR_LINE_4`>", addrVO.getStreetNo() + " " + addrVO.getStreetName());
			sql = this.replaceSQL(sql, "<`ADR_LINE_4`>", addrVO.getDistinct()); // TAI HANG

//			sql = this.replaceSQL(sql, "<`ADR_LINE_5`>", addrVO.getDistinct());
			sql = this.replaceSQL(sql, "<`ADR_LINE_5`>", addrVO.getZone()); // HONG KONG

//			sql = this.replaceSQL(sql, "<`ADR_LINE_6`>", addrVO.getZone());
			sql = this.replaceSQL(sql, "<`ADR_LINE_6`>", null);

			sql = this.replaceSQL(sql, "<`ADR_LINE_ALL`>", null);// adrAllLines

//			sql = this.replaceSQL(sql, "<`ADR_FLAT_MLANG`>", addrVO.getFloorChi() + "樓" + addrVO.getFlatChi() + "室"); //  4樓0473室
			sql = this.replaceSQL(sql, "<`ADR_FLAT_MLANG`>", addrVO.getFloorChi() + " " + addrVO.getFlatChi()); // 4 0473

			sql = this.replaceSQL(sql, "<`ADR_BUILDING_MLANG`>", addrVO.getEstateChi() + addrVO.getBlockChi()); // 勵德邨勵潔樓

//			sql = this.replaceSQL(sql, "<`ADR_STREET_NUMBER_MLANG`>", addrVO.getStreetNoChi() + "號");// 38號
			sql = this.replaceSQL(sql, "<`ADR_STREET_NUMBER_MLANG`>", addrVO.getStreetNoChi());// 38

//			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT1_MLANG`>", addrVO.getFlatChi() + "室");// 0473室
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT1_MLANG`>", addrVO.getFlatChi()); // 0473

//			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT2_MLANG`>", addrVO.getFloorChi() + "樓"); // 4樓
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT2_MLANG`>", addrVO.getFloorChi()); // 4

			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT3_MLANG`>", addrVO.getBlockChi()); // 勵潔樓
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT4_MLANG`>", addrVO.getEstateChi()); // 勵德邨
//			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT5_MLANG`>", addrVO.getStreetNoChi() + "號"); // 38號
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT5_MLANG`>", addrVO.getStreetNoChi()); // 38
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT6_MLANG`>", addrVO.getStreetNameChi());
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT7_MLANG`>", addrVO.getDistinctChi());
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT8_MLANG`>", addrVO.getZoneChi());
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT9_MLANG`>", addrVO.getFlatChi()); // 0407
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT10_MLANG`>", addrVO.getFloorChi()); // 4

			// 4樓0473室 勵德邨勵潔樓,38號 勵德邨道,大坑,香港
//			String adrAllLinesChi = addrVO.getFloor() + "樓" + addrVO.getFlat() + "室 " + addrVO.getEstateChi()
//					+ addrVO.getBlockChi() + "," + addrVO.getStreetNo() + "號 " + addrVO.getStreetNameChi() + ","
//					+ addrVO.getDistinctChi() + "," + addrVO.getZoneChi();
			String adrAllLinesChi = addrVO.getFloor() + " " + addrVO.getFlat() + "  " + addrVO.getEstateChi()
					+ addrVO.getBlockChi() + "," + addrVO.getStreetNo() + "  " + addrVO.getStreetNameChi() + ","
					+ addrVO.getDistinctChi() + "," + addrVO.getZoneChi(); // 4 0473  勵德邨勵潔樓,38號 勵德邨道,大坑,香港

//			sql = this.replaceSQL(sql, "<`ADR_LINE_1_MLANG`>", addrVO.getFloorChi() + "樓" + addrVO.getFlatChi() + "室"
//					+ " " + addrVO.getEstateChi() + addrVO.getBlockChi()); // 4樓0473室 勵德邨勵潔樓
			sql = this.replaceSQL(sql, "<`ADR_LINE_1_MLANG`>", addrVO.getFloorChi() + " " + addrVO.getFlatChi() + " "
					+ " " + addrVO.getEstateChi() + addrVO.getBlockChi()); // 4 0473  勵德邨勵潔樓

//			sql = this.replaceSQL(sql, "<`ADR_LINE_2_MLANG`>", addrVO.getStreetNo() + "號 " + addrVO.getStreetNameChi()); // 38號勵德邨道
			sql = this.replaceSQL(sql, "<`ADR_LINE_2_MLANG`>", addrVO.getStreetNo() + " " + addrVO.getStreetNameChi()); // 38 勵德邨道
			sql = this.replaceSQL(sql, "<`ADR_LINE_3_MLANG`>", addrVO.getDistinctChi()); // 大坑
			sql = this.replaceSQL(sql, "<`ADR_LINE_4_MLANG`>", addrVO.getZoneChi()); // 香港
			sql = this.replaceSQL(sql, "<`ADR_LINE_5_MLANG`>", null);
			sql = this.replaceSQL(sql, "<`ADR_LINE_6_MLANG`>", null);
			sql = this.replaceSQL(sql, "<`ADR_LINE_ALL_MLANG`>", null);// adrAllLinesChi
//			sql = this.replaceSQL(sql, "<`ADR_REUSABLE_REFNO`>", null);

			//System.out.println(sql);
			psmt = conn.prepareStatement(sql);
			psmt.executeUpdate();
			DBConnection.closePreparedStatement(psmt);

			sql = this.SQL_UPDATE_ADDRESS_FULL_LINE;
			sql = this.replaceSQL(sql, "<`ADR_LINE_ALL`>", adrAllLines);
			sql = this.replaceSQL(sql, "<`ADR_LINE_ALL_MLANG`>", adrAllLinesChi);
			sql = this.replaceSQL(sql, "<`ADR_REFNO`>", adrRefNo + "");
			psmt = conn.prepareStatement(sql);
			psmt.executeUpdate();
			DBConnection.closePreparedStatement(psmt);
			DBConnection.commit(conn);
		} catch (Exception e) {
			e.printStackTrace();
			DBConnection.rollback(conn);
//			ResultBuilder.buildResult().setMsg(e.getMessage()); //--
//			return ResultBuilder.buildResult().setErrorCode(Result.ERROR_CODE_FAIL);
			return ResultBuilder.buildResult(Result.ERROR_CODE_FAIL, e.getMessage());
		} finally {
			DBConnection.closeResultSet(rs);
			DBConnection.closePreparedStatement(psmt);
			DBConnection.closeConnection(conn);
		}
		// create address here
		CreateAddressRetVO aro = new CreateAddressRetVO();
		aro.setAdrRefNo(adrRefNo + "");
		aro.setFullAddress(fullAddress);
		return ResultBuilder.buildSuccessResult(aro, 1);
		
//		return null;
	}

	public Result createAddress1(String user, String parameter) {
		long adrRefNo = 1234;

		JSONObject beanJSON = JSONObject.fromObject(parameter);
		CreateAddressVO addrVO = (CreateAddressVO) JSONObject.toBean(beanJSON, CreateAddressVO.class);

		String fullAddress = "";
		// get add refno
		String sql = this.SQL_GET_ADDR_REFNO;
		try {
			conn = DBConnection.getConnection();
			DBConnection.beginTransaction(conn);

			psmt = conn.prepareStatement(sql);
			rs = psmt.executeQuery();
			if (rs != null && rs.next()) {
				adrRefNo = rs.getLong(1);
			}
			DBConnection.closeResultSet(rs);
			DBConnection.closePreparedStatement(psmt);

			sql = this.SQL_INSERT_ADDRESS;
			// System.out.println(sql);

			// create status
			sql = this.replaceSQL(sql, "<`ADR_REFNO`>", adrRefNo + "");
			sql = this.replaceSQL(sql, "<`STREET_INDEX_NO`>", addrVO.getStreetIndexCode());

//			sql = this.replaceSQL(sql, "<`ADR_FLAT`>",
//					"Flat " + addrVO.getFlat() + ", " + addrVO.getFloor() + "th Floor"); // Flat 0477, 4th Floor
			sql = this.replaceSQL(sql, "<`ADR_FLAT`>", addrVO.getFlat() + ", " + addrVO.getFloor()); // 0477, 4

			sql = this.replaceSQL(sql, "<`ADR_BUILDING`>", addrVO.getBlock() + ", " + addrVO.getEstate()); // LAI KIT LAU, LAI TAI TSUEN
			sql = this.replaceSQL(sql, "<`ADR_STREET_NUMBER`>", addrVO.getStreetNo());

//			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT1`>", "Flat " + addrVO.getFlat()); // Flat 0477
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT1`>", addrVO.getFlat()); //  0477

//			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT2`>", addrVO.getFloor() + "th Floor"); // 4th Floor
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT2`>", addrVO.getFloor()); // 4

			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT3`>", addrVO.getBlock()); // LAI KIT LAU
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT4`>", addrVO.getEstate()); // LAI TAI TSUEN
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT5`>", addrVO.getStreetNo()); // 38
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT6`>", addrVO.getStreetName()); // LAI TAI TSUEN ROAD
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT7`>", addrVO.getDistinct()); // TAI HANG
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT8`>", addrVO.getZone()); // HONG KONG
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT9`>", addrVO.getFlat()); // 0407
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT10`>", addrVO.getFloor()); // 4

//			sql = this.replaceSQL(sql, "<`ADR_SAON`>",
//					("Flat " + addrVO.getFlat() + ", " + addrVO.getFloor() + "th Floor").trim()); // Flat 0477, 4th Floor
			sql = this.replaceSQL(sql, "<`ADR_SAON`>",	( addrVO.getFlat() + ", " + addrVO.getFloor()).trim()); // 0477, 4

			sql = this.replaceSQL(sql, "<`ADR_PAON`>",
					(addrVO.getStreetNo().trim() + " " + addrVO.getBlock() + ", " + addrVO.getEstate()).trim()); // 38 LAI KIT LAU,	LAI TAI TSUEN

			// FLAT 0477, 4TH FLOOR, LAI KIT LAU, LAI TAI TSUEN, 38 LAI TAI TSUEN ROAD, TAI HANG, HONG KONG
//			String adrAllLines = "Flat " + addrVO.getFlat() + ", " + addrVO.getFloor() + "th Floor, "
//					+ addrVO.getBlock() + ", " + addrVO.getEstate() + ", " + addrVO.getStreetNo() + " "
//					+ addrVO.getStreetName() + ", " + addrVO.getDistinct() + ", " + addrVO.getZone();
			String adrAllLines = addrVO.getFlat() + ", " + addrVO.getFloor() + ", "
					+ addrVO.getBlock() + ", " + addrVO.getEstate() + ", " + addrVO.getStreetNo() + " "
					+ addrVO.getStreetName() + ", " + addrVO.getDistinct() + ", " + addrVO.getZone();

			fullAddress = adrAllLines;

//			sql = this.replaceSQL(sql, "<`ADR_LINE_1`>",
//					"Flat " + addrVO.getFlat() + ", " + addrVO.getFloor() + "th Floor"); // Flat 0477, 4th Floor
			sql = this.replaceSQL(sql, "<`ADR_LINE_1`>", addrVO.getFlat() + ", " + addrVO.getFloor()); //  0477, 4
			sql = this.replaceSQL(sql, "<`ADR_LINE_2`>", (addrVO.getBlock() + ", " + addrVO.getEstate())); // LAI KIT LAU, LAI TAI TSUEN
			sql = this.replaceSQL(sql, "<`ADR_LINE_3`>", addrVO.getStreetNo() + " " + addrVO.getStreetName()); // 38 LAI TAI TSUEN ROAD
			sql = this.replaceSQL(sql, "<`ADR_LINE_4`>", addrVO.getDistinct()); // TAI HANG
			sql = this.replaceSQL(sql, "<`ADR_LINE_5`>", addrVO.getZone()); // HONG KONG
			sql = this.replaceSQL(sql, "<`ADR_LINE_6`>", null);
			sql = this.replaceSQL(sql, "<`ADR_LINE_ALL`>", null);// adrAllLines

//			sql = this.replaceSQL(sql, "<`ADR_FLAT_MLANG`>", addrVO.getFloorChi() + "樓" + addrVO.getFlatChi() + "室"); // 4樓0473室
			sql = this.replaceSQL(sql, "<`ADR_FLAT_MLANG`>", addrVO.getFloorChi() + " " + addrVO.getFlatChi()); // 4 0473

			sql = this.replaceSQL(sql, "<`ADR_BUILDING_MLANG`>", addrVO.getEstateChi() + addrVO.getBlockChi()); // 勵德邨勵潔樓

//			sql = this.replaceSQL(sql, "<`ADR_STREET_NUMBER_MLANG`>", addrVO.getStreetNoChi() + "號");// 38號
			sql = this.replaceSQL(sql, "<`ADR_STREET_NUMBER_MLANG`>", addrVO.getStreetNoChi());// 38

//			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT1_MLANG`>", addrVO.getFlatChi() + "室");// 0473室
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT1_MLANG`>", addrVO.getFlatChi());  //  0473

//			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT2_MLANG`>", addrVO.getFloorChi() + "樓"); // 4樓
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT2_MLANG`>", addrVO.getFloorChi()); // 4

			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT3_MLANG`>", addrVO.getBlockChi()); // 勵潔樓
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT4_MLANG`>", addrVO.getEstateChi()); // 勵德邨
//			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT5_MLANG`>", addrVO.getStreetNoChi() + "號"); // 38號
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT5_MLANG`>", addrVO.getStreetNoChi()); // 38
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT6_MLANG`>", addrVO.getStreetNameChi());
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT7_MLANG`>", addrVO.getDistinctChi());
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT8_MLANG`>", addrVO.getZoneChi());
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT9_MLANG`>", addrVO.getFlatChi()); // 0407
			sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT10_MLANG`>", addrVO.getFloorChi()); // 4

			// 4樓0473室 勵德邨勵潔樓,38號 勵德邨道,大坑,香港
//			String adrAllLinesChi = addrVO.getFloor() + "樓" + addrVO.getFlat() + "室 " + addrVO.getEstateChi()
//					+ addrVO.getBlockChi() + "," + addrVO.getStreetNo() + "號 " + addrVO.getStreetNameChi() + ","
//					+ addrVO.getDistinctChi() + "," + addrVO.getZoneChi();
			String adrAllLinesChi = addrVO.getFloor() + " " + addrVO.getFlat() + "  " + addrVO.getEstateChi()
			+ addrVO.getBlockChi() + "," + addrVO.getStreetNo() + "  " + addrVO.getStreetNameChi() + ","
			+ addrVO.getDistinctChi() + "," + addrVO.getZoneChi();

//			sql = this.replaceSQL(sql, "<`ADR_LINE_1_MLANG`>", addrVO.getFloorChi() + "樓" + addrVO.getFlatChi() + "室"
//					+ " " + addrVO.getEstateChi() + addrVO.getBlockChi()); // 4樓0473室 勵德邨勵潔樓
			sql = this.replaceSQL(sql, "<`ADR_LINE_1_MLANG`>", addrVO.getFloorChi() + " " + addrVO.getFlatChi() + " "
					+ " " + addrVO.getEstateChi() + addrVO.getBlockChi()); // 4 0473   勵德邨勵潔樓

//			sql = this.replaceSQL(sql, "<`ADR_LINE_2_MLANG`>", addrVO.getStreetNo() + "號 " + addrVO.getStreetNameChi()); // 38號勵德邨道
			sql = this.replaceSQL(sql, "<`ADR_LINE_2_MLANG`>", addrVO.getStreetNo() + "  " + addrVO.getStreetNameChi()); // 38  勵德邨道

			sql = this.replaceSQL(sql, "<`ADR_LINE_3_MLANG`>", addrVO.getDistinctChi()); // 大坑
			sql = this.replaceSQL(sql, "<`ADR_LINE_4_MLANG`>", addrVO.getZoneChi()); // 香港
			sql = this.replaceSQL(sql, "<`ADR_LINE_5_MLANG`>", null);
			sql = this.replaceSQL(sql, "<`ADR_LINE_6_MLANG`>", null);
			sql = this.replaceSQL(sql, "<`ADR_LINE_ALL_MLANG`>", null);// adrAllLinesChi
			sql = this.replaceSQL(sql, "<`ADR_REUSABLE_REFNO`>", null);

			System.out.println("SQL_INSERT_ADDRESS= " + sql);
			psmt = conn.prepareStatement(sql);
			psmt.executeUpdate();
			DBConnection.closePreparedStatement(psmt);

			sql = this.SQL_UPDATE_ADDRESS_FULL_LINE;
			sql = this.replaceSQL(sql, "<`ADR_LINE_ALL`>", adrAllLines);
			sql = this.replaceSQL(sql, "<`ADR_LINE_ALL_MLANG`>", adrAllLinesChi);
			sql = this.replaceSQL(sql, "<`ADR_REFNO`>", adrRefNo + "");
			System.out.println("SQL_UPDATE_ADDRESS_FULL_LINE= " + sql);
			psmt = conn.prepareStatement(sql);
			psmt.executeUpdate();
			DBConnection.closePreparedStatement(psmt);
			DBConnection.commit(conn);
		} catch (Exception e) {
			e.printStackTrace();
			DBConnection.rollback(conn);
//			ResultBuilder.buildResult().setMsg(e.getMessage()); //--
//			return ResultBuilder.buildResult().setErrorCode(Result.ERROR_CODE_FAIL);
			return ResultBuilder.buildResult(Result.ERROR_CODE_FAIL, e.getMessage());
		} finally {
			DBConnection.closeResultSet(rs);
			DBConnection.closePreparedStatement(psmt);
			DBConnection.closeConnection(conn);
		}
		// create address here
		CreateAddressRetVO aro = new CreateAddressRetVO();
		aro.setAdrRefNo(adrRefNo + "");
		aro.setFullAddress(fullAddress);
		return ResultBuilder.buildSuccessResult(aro, 1);
	}
	
//	20250725  except for estate. Allow user to create new address without input them
	public Result createAddress(String user, String parameter) {
	    long adrRefNo = 1234;
	    JSONObject beanJSON = JSONObject.fromObject(parameter);
	    CreateAddressVO addrVO = (CreateAddressVO) JSONObject.toBean(beanJSON, CreateAddressVO.class);
							  																	  
	    String fullAddress = "";
	    // 获取地址引用号
	    String sql = this.SQL_GET_ADDR_REFNO;
	    try {
	        conn = DBConnection.getConnection();
	        DBConnection.beginTransaction(conn);
										 																		
	        psmt = conn.prepareStatement(sql);
	        rs = psmt.executeQuery();
	        if (rs != null && rs.next()) {
	            adrRefNo = rs.getLong(1);
	        }
	        DBConnection.closeResultSet(rs);
	        DBConnection.closePreparedStatement(psmt);

	        sql = this.SQL_INSERT_ADDRESS;

	        // 处理可能为空的字段
	        String flat = StringUtils.isNotBlank(addrVO.getFlat()) ? addrVO.getFlat() : "";
	        String flatChi = StringUtils.isNotBlank(addrVO.getFlatChi()) ? addrVO.getFlatChi() : "";
	        String block = StringUtils.isNotBlank(addrVO.getBlock()) ? addrVO.getBlock() : "";
	        String blockChi = StringUtils.isNotBlank(addrVO.getBlockChi()) ? addrVO.getBlockChi() : "";
	        String floor = StringUtils.isNotBlank(addrVO.getFloor()) ? addrVO.getFloor() : "";
	        String floorChi = StringUtils.isNotBlank(addrVO.getFloorChi()) ? addrVO.getFloorChi() : "";
	        String estateChi = StringUtils.isNotBlank(addrVO.getEstateChi()) ? addrVO.getEstateChi() : "";
	        String streetNo = StringUtils.isNotBlank(addrVO.getStreetNo()) ? addrVO.getStreetNo() : "";
	        String streetNoChi = StringUtils.isNotBlank(addrVO.getStreetNoChi()) ? addrVO.getStreetNoChi() : "";

	        // 创建状态
	        sql = this.replaceSQL(sql, "<`ADR_REFNO`>", adrRefNo + "");
	        sql = this.replaceSQL(sql, "<`STREET_INDEX_NO`>", addrVO.getStreetIndexCode());

	        // 处理地址拼接
	        String flatFloor = "";
	        if (!flat.isEmpty() || !floor.isEmpty()) {
	            flatFloor = flat + (!flat.isEmpty() && !floor.isEmpty() ? ", " : "") + floor;
	        }
	        sql = this.replaceSQL(sql, "<`ADR_FLAT`>", flatFloor);

	        String blockEstate = "";
	        if (!block.isEmpty() || !addrVO.getEstate().isEmpty()) {
	            blockEstate = block + (!block.isEmpty() && !addrVO.getEstate().isEmpty() ? ", " : "") + addrVO.getEstate();
	        }
	        sql = this.replaceSQL(sql, "<`ADR_BUILDING`>", blockEstate);

	        sql = this.replaceSQL(sql, "<`ADR_STREET_NUMBER`>", streetNo);

	        // 设置各个字段
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT1`>", flat);
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT2`>", floor);
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT3`>", block);
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT4`>", addrVO.getEstate());
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT5`>", streetNo);
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT6`>", addrVO.getStreetName());
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT7`>", addrVO.getDistinct());
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT8`>", addrVO.getZone());
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT9`>", flat);
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT10`>", floor);

	        sql = this.replaceSQL(sql, "<`ADR_SAON`>", flatFloor.trim());
	        sql = this.replaceSQL(sql, "<`ADR_PAON`>", (streetNo.trim() + " " + block + ", " + addrVO.getEstate()).trim());

	        // 构建完整地址
	        List<String> addressParts = new ArrayList<>();
	        if (!flatFloor.isEmpty()) addressParts.add(flatFloor);
	        if (!blockEstate.isEmpty()) addressParts.add(blockEstate);
	        if (!streetNo.isEmpty() && !addrVO.getStreetName().isEmpty()) {
	            addressParts.add(streetNo + " " + addrVO.getStreetName());
	        }
	        if (!addrVO.getDistinct().isEmpty()) addressParts.add(addrVO.getDistinct());
	        if (!addrVO.getZone().isEmpty()) addressParts.add(addrVO.getZone());
	        
	        String adrAllLines = String.join(", ", addressParts);
	        fullAddress = adrAllLines;

	        // 设置地址行
	        sql = this.replaceSQL(sql, "<`ADR_LINE_1`>", flatFloor.isEmpty() ? null : flatFloor);
	        sql = this.replaceSQL(sql, "<`ADR_LINE_2`>", blockEstate.isEmpty() ? null : blockEstate);
	        sql = this.replaceSQL(sql, "<`ADR_LINE_3`>", 
	            (streetNo.isEmpty() || addrVO.getStreetName().isEmpty()) ? null : 
	            streetNo + " " + addrVO.getStreetName());
	        sql = this.replaceSQL(sql, "<`ADR_LINE_4`>", addrVO.getDistinct().isEmpty() ? null : addrVO.getDistinct());
	        sql = this.replaceSQL(sql, "<`ADR_LINE_5`>", addrVO.getZone().isEmpty() ? null : addrVO.getZone());
	        sql = this.replaceSQL(sql, "<`ADR_LINE_6`>", null);
	        sql = this.replaceSQL(sql, "<`ADR_LINE_ALL`>", null);

	        // 处理中文部分
	        String flatFloorChi = "";
	        if (!floorChi.isEmpty() || !flatChi.isEmpty()) {
	            flatFloorChi = floorChi + (!floorChi.isEmpty() && !flatChi.isEmpty() ? " " : "") + flatChi;
	        }
	        sql = this.replaceSQL(sql, "<`ADR_FLAT_MLANG`>", flatFloorChi.isEmpty() ? null : flatFloorChi);

	        String blockEstateChi = "";
	        if (!estateChi.isEmpty() || !blockChi.isEmpty()) {
	            blockEstateChi = estateChi + blockChi;
	        }
	        sql = this.replaceSQL(sql, "<`ADR_BUILDING_MLANG`>", blockEstateChi.isEmpty() ? null : blockEstateChi);
	        sql = this.replaceSQL(sql, "<`ADR_STREET_NUMBER_MLANG`>", streetNoChi.isEmpty() ? null : streetNoChi);

	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT1_MLANG`>", flatChi.isEmpty() ? null : flatChi);
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT2_MLANG`>", floorChi.isEmpty() ? null : floorChi);
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT3_MLANG`>", blockChi.isEmpty() ? null : blockChi);
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT4_MLANG`>", estateChi.isEmpty() ? null : estateChi);
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT5_MLANG`>", streetNoChi.isEmpty() ? null : streetNoChi);
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT6_MLANG`>", addrVO.getStreetNameChi().isEmpty() ? null : addrVO.getStreetNameChi());
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT7_MLANG`>", addrVO.getDistinctChi().isEmpty() ? null : addrVO.getDistinctChi());
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT8_MLANG`>", addrVO.getZoneChi().isEmpty() ? null : addrVO.getZoneChi());
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT9_MLANG`>", flatChi.isEmpty() ? null : flatChi);
	        sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT10_MLANG`>", floorChi.isEmpty() ? null : floorChi);

	        // 构建中文完整地址
	        List<String> addressPartsChi = new ArrayList<>();
	        if (!flatFloorChi.isEmpty()) addressPartsChi.add(flatFloorChi);
	        if (!blockEstateChi.isEmpty()) addressPartsChi.add(blockEstateChi);
	        if (!streetNoChi.isEmpty() && !addrVO.getStreetNameChi().isEmpty()) {
	            addressPartsChi.add(streetNoChi + " " + addrVO.getStreetNameChi());
	        }
	        if (!addrVO.getDistinctChi().isEmpty()) addressPartsChi.add(addrVO.getDistinctChi());
	        if (!addrVO.getZoneChi().isEmpty()) addressPartsChi.add(addrVO.getZoneChi());
	        
	        String adrAllLinesChi = String.join(",", addressPartsChi);

	        sql = this.replaceSQL(sql, "<`ADR_LINE_1_MLANG`>", 
	            (flatFloorChi.isEmpty() || blockEstateChi.isEmpty()) ? null : 
	            flatFloorChi + " " + blockEstateChi);
	        sql = this.replaceSQL(sql, "<`ADR_LINE_2_MLANG`>", 
	            (streetNoChi.isEmpty() || addrVO.getStreetNameChi().isEmpty()) ? null : 
	            streetNoChi + " " + addrVO.getStreetNameChi());
	        sql = this.replaceSQL(sql, "<`ADR_LINE_3_MLANG`>", addrVO.getDistinctChi().isEmpty() ? null : addrVO.getDistinctChi());
	        sql = this.replaceSQL(sql, "<`ADR_LINE_4_MLANG`>", addrVO.getZoneChi().isEmpty() ? null : addrVO.getZoneChi());
	        sql = this.replaceSQL(sql, "<`ADR_LINE_5_MLANG`>", null);
	        sql = this.replaceSQL(sql, "<`ADR_LINE_6_MLANG`>", null);
	        sql = this.replaceSQL(sql, "<`ADR_LINE_ALL_MLANG`>", null);
	        sql = this.replaceSQL(sql, "<`ADR_REUSABLE_REFNO`>", null);

	        System.out.println("SQL_INSERT_ADDRESS= " + sql);
	        psmt = conn.prepareStatement(sql);
	        psmt.executeUpdate();
	        DBConnection.closePreparedStatement(psmt);

	        sql = this.SQL_UPDATE_ADDRESS_FULL_LINE;
	        sql = this.replaceSQL(sql, "<`ADR_LINE_ALL`>", adrAllLines.isEmpty() ? null : adrAllLines);
	        sql = this.replaceSQL(sql, "<`ADR_LINE_ALL_MLANG`>", adrAllLinesChi.isEmpty() ? null : adrAllLinesChi);
	        sql = this.replaceSQL(sql, "<`ADR_REFNO`>", adrRefNo + "");
	        System.out.println("SQL_UPDATE_ADDRESS_FULL_LINE= " + sql);
	        psmt = conn.prepareStatement(sql);
	        psmt.executeUpdate();
	        DBConnection.closePreparedStatement(psmt);
	        DBConnection.commit(conn);
	    } catch (Exception e) {
	        e.printStackTrace();
	        DBConnection.rollback(conn);
	        return ResultBuilder.buildResult(Result.ERROR_CODE_FAIL, e.getMessage());
	    } finally {
	        DBConnection.closeResultSet(rs);
	        DBConnection.closePreparedStatement(psmt);
	        DBConnection.closeConnection(conn);
	    }
	    
	    CreateAddressRetVO aro = new CreateAddressRetVO();
	    aro.setAdrRefNo(adrRefNo + "");
	    aro.setFullAddress(fullAddress);
	    return ResultBuilder.buildSuccessResult(aro, 1);
	}
	

	private String replaceSQL(String sql, String find, String replace) {
		if (replace != null)
			replace = DataUtil.strReplaceAll(replace, "'", "''");
		return replace == null ? StringUtils.replace(sql, find, "NULL")
				: StringUtils.replace(sql, find, "'" + replace + "'");
	}

	public Result getAddressElement(String zone, String distinct, String street) {
		String sql = this.SQL_GET_ADDRESS_ELEMENT;

		List<AddressElementVO> adeList = new ArrayList<AddressElementVO>();

		try {
			conn = DBConnection.getConnection();

			sql = replaceSQL(sql, "<`town`>", distinct.trim());
			sql = replaceSQL(sql, "<`county`>", zone.trim());
			sql = replaceSQL(sql, "<`street`>", street.trim());

			psmt = conn.prepareStatement(sql);

			rs = psmt.executeQuery();
			while (rs != null && rs.next()) {
				AddressElementVO ade = new AddressElementVO();
				ade.setZone(rs.getString(1));
				ade.setDistinct(rs.getString(2));
				ade.setStreetName(rs.getString(3));

				ade.setZoneChi(rs.getString(4));
				ade.setDistinctChi(rs.getString(5));
				ade.setStreetNameChi(rs.getString(6));
				ade.setStreetIndexCode(rs.getString(7));

				adeList.add(ade);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return ResultBuilder.buildResult().setErrorCode(Result.ERROR_CODE_FAIL);
		} finally {
			DBConnection.closeResultSet(rs);
			DBConnection.closePreparedStatement(psmt);
			DBConnection.closeConnection(conn);
		}
		return ResultBuilder.buildSuccessResult(adeList, adeList.size());
	}

	
		//20230503 zgl
		public Result getExistingAddress(String user, String parameter) {

			JSONObject beanJSON = JSONObject.fromObject(parameter);
			CreateAddressVO addrVO = (CreateAddressVO) JSONObject.toBean(beanJSON, CreateAddressVO.class);

			String sql = this.SQL_GET_EXISTING_ADDRESS;
			
//			List<CreateAddressRetVO> existAdrList = new ArrayList<CreateAddressRetVO>();
			List<CreateAddressVO> existAdrList = new ArrayList<CreateAddressVO>();
			try {
				conn = DBConnection.getConnection();
//				sql = this.replaceSQL(sql, "<`ADR_STREET_NUMBER`>", addrVO.getStreetNo());
//				sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT1`>", addrVO.getFlat()); //  0477
//				sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT2`>", addrVO.getFloor()); // 4
//				sql = this.replaceSQL(sql, "<`DataUtil111EE_TEXT3`>", addrVO.getBlock()); // LAI KIT LAU
//				sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT4`>", addrVO.getEstate()); // LAI TAI TSUEN
//				sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT5`>", addrVO.getStreetNo()); // 38
//
//				sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT1_MLANG`>", addrVO.getFlatChi());  //  0473
//				sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT2_MLANG`>", addrVO.getFloorChi()); // 4
//				sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT3_MLANG`>", addrVO.getBlockChi()); // 勵潔樓
//				sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT4_MLANG`>", addrVO.getEstateChi()); // 勵德邨
//				sql = this.replaceSQL(sql, "<`ADR_FREE_TEXT5_MLANG`>", addrVO.getStreetNoChi()); // 38
				
				sql = this.replaceSQL(sql, "<`flat`>", addrVO.getFlat()==null? "":addrVO.getFlat().trim()); //  0477
				sql = this.replaceSQL(sql, "<`floor`>", addrVO.getFloor()==null? "":addrVO.getFloor().trim()); // 4
				sql = this.replaceSQL(sql, "<`block`>", addrVO.getBlock()==null? "":addrVO.getBlock().trim()); // LAI KIT LAU
				sql = this.replaceSQL(sql, "<`estate`>", addrVO.getEstate()==null? "":addrVO.getEstate().trim()); // LAI TAI TSUEN
				sql = this.replaceSQL(sql, "<`streetNo`>", addrVO.getStreetNo()==null? "":addrVO.getStreetNo().trim()); // 38
	
				sql = this.replaceSQL(sql, "<`flat_chi`>", addrVO.getFlatChi()==null? "":addrVO.getFlatChi().trim());  //  0473
				sql = this.replaceSQL(sql, "<`floor_chi`>", addrVO.getFloorChi()==null? "":addrVO.getFloorChi().trim()); // 4
				sql = this.replaceSQL(sql, "<`block_chi`>", addrVO.getBlockChi()==null? "":addrVO.getBlockChi().trim()); // 勵潔樓
				sql = this.replaceSQL(sql, "<`estate_chi`>", addrVO.getEstateChi()==null? "":addrVO.getEstateChi().trim()); // 勵德邨
				sql = this.replaceSQL(sql, "<`streetNo_chi`>", addrVO.getStreetNoChi()==null? "":addrVO.getStreetNoChi().trim()); // 38
				System.out.println(sql);
////				String cond1 = " (ADR_FLAT like %<`flat`>%)";
//				if(!addrVO.getFlat().trim().isEmpty())
//					sql +=" (ADR_FLAT like %<`flat`>%) " ;
//					sql = this.replaceSQL(sql, "<`flat`>", addrVO.getFlat().trim()); //  0477
//				if(!addrVO.getFloor().trim().isEmpty())
//					sql +=" and (ADR_FREE_TEXT2 like <`floor`>) ";
//					sql = this.replaceSQL(sql, "<`floor`>", addrVO.getFloor().trim()); // 4
//				if(!addrVO.getBlock().trim().isEmpty())	
//					sql +=" and (ADR_FREE_TEXT3 like %<`block`>%) ";
//					sql = this.replaceSQL(sql, "<`block`>", addrVO.getBlock().trim()); // LAI KIT LAU
//				if(!addrVO.getEstate().trim().isEmpty())	
//					sql +=" and (ADR_FREE_TEXT4 like %<`estate`>%) ";	
//					sql = this.replaceSQL(sql, "<`estate`>", addrVO.getEstate().trim()); // LAI TAI TSUEN
//				if(!addrVO.getStreetNo().trim().isEmpty())	
//					sql +=" and (ADR_FREE_TEXT5 like %<`streetNo`>%) ";	
//				sql = this.replaceSQL(sql, "<`streetNo`>", addrVO.getStreetNo().trim()); // 38
//				
//				
//				if(!addrVO.getFlatChi().trim().isEmpty())
//					sql +=" and (ADR_FLAT_MLANG like %<`flat_chi`>%) ";
//					sql = this.replaceSQL(sql, "<`flat_chi`>", addrVO.getFlatChi().trim());  //  0473
//				if(!addrVO.getFloorChi().trim().isEmpty())
//					sql +=" and (ADR_FREE_TEXT2_MLANG like <`floor_chi`>) ";	
//					sql = this.replaceSQL(sql, "<`floor_chi`>", addrVO.getFloorChi().trim()); // 4
//				if(!addrVO.getBlockChi().trim().isEmpty())
//					sql +=" and (ADR_FLAT_MLANG3 like %<`block_chi`>%) ";		
//					sql = this.replaceSQL(sql, "<`block_chi`>", addrVO.getBlockChi().trim()); // 勵潔樓
//				if(!addrVO.getEstateChi().trim().isEmpty())
//					sql +=" and (ADR_FLAT_MLANG4 like %<`estate_chi`>%) ";
//					sql = this.replaceSQL(sql, "<`estate_chi`>", addrVO.getEstateChi().trim()); // 勵德邨
//				if(!addrVO.getStreetNoChi().trim().isEmpty())
//					sql +=" and (ADR_FLAT_MLANG5 like %<`streetNo_chi`>%)";	
//					sql = this.replaceSQL(sql, "<`streetNo_chi`>", addrVO.getStreetNoChi().trim()); // 38

				psmt = conn.prepareStatement(sql);
				rs = psmt.executeQuery();
				while (rs != null && rs.next()) {
//					CreateAddressRetVO carv = new CreateAddressRetVO();
					CreateAddressVO carv = new CreateAddressVO();
					carv.setFullAddress(rs.getString("ADR_LINE_ALL")); //carv.setFullAddress(rs.getString(1));
					carv.setAdrRefNo(rs.getString("ADR_REFNO"));
					carv.setFlat(rs.getString("ADR_FREE_TEXT1"));//carv.setFlat(rs.getString(2));
					carv.setFlatChi(rs.getString("ADR_FREE_TEXT1_MLANG"));//carv.setFlatChi(rs.getString(3));
					carv.setFloor(rs.getString("ADR_FREE_TEXT2"));//carv.setFloor(rs.getString(4));
					carv.setFloorChi(rs.getString("ADR_FREE_TEXT2_MLANG"));//carv.setFloorChi(rs.getString(5));
					carv.setBlock(rs.getString("ADR_FREE_TEXT3"));//carv.setBlock(rs.getString(6));
					carv.setBlockChi(rs.getString("ADR_FREE_TEXT3_MLANG"));//carv.setBlockChi(rs.getString(7));
					carv.setEstate(rs.getString("ADR_FREE_TEXT4"));//carv.setEstate(rs.getString(8));
					carv.setEstateChi(rs.getString("ADR_FREE_TEXT4_MLANG"));//carv.setEstateChi(rs.getString(9));
					carv.setStreetNo(rs.getString("ADR_FREE_TEXT5"));//carv.setStreetNo(rs.getString(10));
					carv.setStreetNoChi(rs.getString("ADR_FREE_TEXT5_MLANG"));//carv.setStreetNoChi(rs.getString(11));
					existAdrList.add(carv);
				}
			} catch (Exception e) {
				e.printStackTrace();
				DBConnection.rollback(conn);
				return ResultBuilder.buildResult(Result.ERROR_CODE_FAIL, e.getMessage());
			} finally {
				DBConnection.closeResultSet(rs);
				DBConnection.closePreparedStatement(psmt);
				DBConnection.closeConnection(conn);
			}
			return ResultBuilder.buildSuccessResult(existAdrList, existAdrList.size());
		}
	
		//
		public Result getACL(String profiles) {
			String sql = this.SQL_GET_ACL;

			List<AclVO> aclList = new ArrayList<AclVO>();

			try {
				conn = DBConnection.getConnection();
				sql = StringUtils.replace(sql, "`<profiles>`", profiles);
				psmt = conn.prepareStatement(sql);
				rs = psmt.executeQuery();
				while (rs != null && rs.next()) {
					AclVO acl = new AclVO();
					acl.setFunctionId(rs.getString(1));
					acl.setFunctionName(rs.getString(2));
					acl.setObjectName(rs.getString(3));
					aclList.add(acl);
				}
			} catch (Exception e) {
				e.printStackTrace();
				return ResultBuilder.buildResult().setErrorCode(Result.ERROR_CODE_FAIL);
			} finally {
				DBConnection.closeResultSet(rs);
				DBConnection.closePreparedStatement(psmt);
				DBConnection.closeConnection(conn);
			}
			return ResultBuilder.buildSuccessResult(aclList, aclList.size());
		}

			
}