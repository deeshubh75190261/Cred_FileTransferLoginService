package com.credentek.fantailpm.entity.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="COM_ROLE_MENU_MAPPING")
public class Com_Role_Menu_Mapping implements Serializable{

private static final long serialVersionUID = 1L;

public Com_Role_Menu_Mapping() {
		
	this.activeFlag="Y";
	
	}

	@Id
	@Column(name="ROLE_ID")
	private String roleID;
	
	@Id
	@Column(name="MENU_ID")
	private int menuID;
	
	@Column(name="MAKER_CD")
	private String makerCode;
	
	@Column(name="MAKER_DT")
	private Date makerDate;
	
	@Column(name="AUTHOR_CD")
	private String authorCode;
	
	@Column(name="AUTHOR_DT")
	private Date authorDate;
	
	@Column(name="ACTIVE_FLAG")
	private String activeFlag;

	public String getRoleID() {
		return roleID;
	}

	public void setRoleID(String roleID) {
		this.roleID = roleID;
	}

	public int getMenuID() {
		return menuID;
	}

	public void setMenuID(int menuID) {
		this.menuID = menuID;
	}

	public String getMakerCode() {
		return makerCode;
	}

	public void setMakerCode(String makerCode) {
		this.makerCode = makerCode;
	}

	public Date getMakerDate() {
		return makerDate;
	}

	public void setMakerDate(Date makerDate) {
		this.makerDate = makerDate;
	}

	public String getAuthorCode() {
		return authorCode;
	}

	public void setAuthorCode(String authorCode) {
		this.authorCode = authorCode;
	}

	public Date getAuthorDate() {
		return authorDate;
	}

	public void setAuthorDate(Date authorDate) {
		this.authorDate = authorDate;
	}

	public String getActiveFlag() {
		return activeFlag;
	}

	public void setActiveFlag(String activeFlag) {
		this.activeFlag = activeFlag;
	}
	
	


}
