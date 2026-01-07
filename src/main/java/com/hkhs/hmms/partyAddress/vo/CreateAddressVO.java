package com.hkhs.hmms.partyAddress.vo;

import java.util.List;

public class CreateAddressVO {
    String flat;
    String flatChi;
    String floor;
    String floorChi;
    String block;
    String blockChi;
    String estate;
    String estateChi;
    String streetNo;
    String streetNoChi;
    String streetName;
    String streetNameChi;
    String distinct;
    String distinctChi;
    String zone;
    String zoneChi;
    String streetIndexCode;
    List<AddressElementVO> adeList;
    
    String adrRefNo; //20220506
    
    String fullAddress; //20230525
    
    
	
	public String getFullAddress() {
		return fullAddress;
	}

	public void setFullAddress(String fullAddress) {
		this.fullAddress = fullAddress;
	}

	public String getAdrRefNo() {
		return adrRefNo;
	}

	public void setAdrRefNo(String adrRefNo) {
		this.adrRefNo = adrRefNo;
	}

	public List<AddressElementVO> getAdeList() {
		return adeList;
	}

	public void setAdeList(List<AddressElementVO> adeList) {
		this.adeList = adeList;
	}

	public String getStreetIndexCode() {
		return streetIndexCode;
	}

	public void setStreetIndexCode(String streetIndexCode) {
		this.streetIndexCode = streetIndexCode;
	}

	public String getFlat() {
		return flat;
	}
	
	public void setFlat(String flat) {
		this.flat = flat;
	}
	public String getFlatChi() {
		return flatChi;
	}
	public void setFlatChi(String flatChi) {
		this.flatChi = flatChi;
	}
	public String getFloor() {
		return floor;
	}
	public void setFloor(String floor) {
		this.floor = floor;
	}
	public String getFloorChi() {
		return floorChi;
	}
	public void setFloorChi(String floorChi) {
		this.floorChi = floorChi;
	}
	public String getBlock() {
		return block;
	}
	public void setBlock(String block) {
		this.block = block;
	}
	public String getBlockChi() {
		return blockChi;
	}
	public void setBlockChi(String blockChi) {
		this.blockChi = blockChi;
	}
	public String getEstate() {
		return estate;
	}
	public void setEstate(String estate) {
		this.estate = estate;
	}
	public String getEstateChi() {
		return estateChi;
	}
	public void setEstateChi(String estateChi) {
		this.estateChi = estateChi;
	}
	public String getStreetNo() {
		return streetNo;
	}
	public void setStreetNo(String streetNo) {
		this.streetNo = streetNo;
	}
	public String getStreetNoChi() {
		return streetNoChi;
	}
	public void setStreetNoChi(String streetNoChi) {
		this.streetNoChi = streetNoChi;
	}
	public String getStreetName() {
		return streetName;
	}
	public void setStreetName(String streetName) {
		this.streetName = streetName;
	}
	public String getStreetNameChi() {
		return streetNameChi;
	}
	public void setStreetNameChi(String streetNameChi) {
		this.streetNameChi = streetNameChi;
	}
	public String getDistinct() {
		return distinct;
	}
	public void setDistinct(String distinct) {
		this.distinct = distinct;
	}
	public String getDistinctChi() {
		return distinctChi;
	}
	public void setDistinctChi(String distinctChi) {
		this.distinctChi = distinctChi;
	}
	public String getZone() {
		return zone;
	}
	public void setZone(String zone) {
		this.zone = zone;
	}
	public String getZoneChi() {
		return zoneChi;
	}
	public void setZoneChi(String zoneChi) {
		this.zoneChi = zoneChi;
	}
    
    
    
}
