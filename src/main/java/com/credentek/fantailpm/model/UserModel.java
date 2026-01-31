package com.credentek.fantailpm.model;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.credentek.fantailpm.dto.Menu;

@Component
public class UserModel {

	private Long id;

	private String userId;

	private String userName;

	private String userPassword;

	private String customerName;

	private String userType;
	
	private String logOutDate;

	private String lastLoginDt;

	private String status;

	private String disabledUser;

	private String inactiveUser;

	private String makerId;

	private Date makeDate;

	private String authId;

	private Date authDate;

	private String employeeNo;

	private Long mobile;

	private String email;

	private String validUpto;

	private String loggedIn;

	private Long loginAttempts;

	private List<Menu> menu;

	private Map<String, String> mapData = new HashMap();

	private String errorMessage;

	private String message;

	private String roleId;

	private String otp;

	private LocalDateTime otpExpiration;

	private String userEnteredCaptcha;

	private String captchaToken;

	private String captchaFlag;

	private String newPassword;

	private String twoFactorAuthFlag;

	private String admin;

	private String adAuthenticateFlag;

	public String getAdAuthenticateFlag() {
		return adAuthenticateFlag;
	}

	public void setAdAuthenticateFlag(String adAuthenticateFlag) {
		this.adAuthenticateFlag = adAuthenticateFlag;
	}

	public String getAdmin() {
		return admin;
	}

	public void setAdmin(String admin) {
		this.admin = admin;
	}

	public String getTwoFactorAuthFlag() {
		return twoFactorAuthFlag;
	}

	public void setTwoFactorAuthFlag(String twoFactorAuthFlag) {
		this.twoFactorAuthFlag = twoFactorAuthFlag;
	}

	public String getNewPassword() {
		return newPassword;
	}

	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}

	public String getCaptchaFlag() {
		return captchaFlag;
	}

	public void setCaptchaFlag(String captchaFlag) {
		this.captchaFlag = captchaFlag;
	}

	public String getCaptchaToken() {
		return captchaToken;
	}

	public void setCaptchaToken(String captchaToken) {
		this.captchaToken = captchaToken;
	}

	public String getUserEnteredCaptcha() {
		return userEnteredCaptcha;
	}

	public void setUserEnteredCaptcha(String userEnteredCaptcha) {
		this.userEnteredCaptcha = userEnteredCaptcha;
	}

	public LocalDateTime getOtpExpiration() {
		return otpExpiration;
	}

	public void setOtpExpiration(LocalDateTime otpExpiration) {
		this.otpExpiration = otpExpiration;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}



	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getLastLoginDt() {
		return lastLoginDt;
	}

	public void setLastLoginDt(String date) {
		this.lastLoginDt = date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDisabledUser() {
		return disabledUser;
	}

	public void setDisabledUser(String disabledUser) {
		this.disabledUser = disabledUser;
	}

	public String getInactiveUser() {
		return inactiveUser;
	}

	public void setInactiveUser(String inactiveUser) {
		this.inactiveUser = inactiveUser;
	}

	public String getMakerId() {
		return makerId;
	}

	public void setMakerId(String makerId) {
		this.makerId = makerId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getMakeDate() {
		return makeDate;
	}

	public void setMakeDate(Date makeDate) {
		this.makeDate = makeDate;
	}

	public String getAuthId() {
		return authId;
	}

	public void setAuthId(String authId) {
		this.authId = authId;
	}

	public Date getAuthDate() {
		return authDate;
	}

	public void setAuthDate(Date authDate) {
		this.authDate = authDate;
	}

	public String getEmployeeNo() {
		return employeeNo;
	}

	public void setEmployeeNo(String employeeNo) {
		this.employeeNo = employeeNo;
	}

	public Long getMobile() {
		return mobile;
	}

	public void setMobile(Long mobile) {
		this.mobile = mobile;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getValidUpto() {
		return validUpto;
	}

	public void setValidUpto(String validUpto) {
		this.validUpto = validUpto;
	}

	public String getLoggedIn() {
		return loggedIn;
	}

	public void setLoggedIn(String loggedIn) {
		this.loggedIn = loggedIn;
	}

	public Long getLoginAttempts() {
		return loginAttempts;
	}

	public void setLoginAttempts(Long loginAttempts) {
		this.loginAttempts = loginAttempts;
	}

	public List<Menu> getMenu() {
		return menu;
	}

	public void setMenu(List<Menu> menu) {
		this.menu = menu;
	}

	public Map<String, String> getMapData() {
		return mapData;
	}

	public void setMapData(Map<String, String> mapData) {
		this.mapData = mapData;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getRoleId() {
		return roleId;
	}

	public void setRoleId(String roleId) {
		this.roleId = roleId;
	}

	public String getLogOutDate() {
		return logOutDate;
	}

	public void setLogOutDate(String logOutDate) {
		this.logOutDate = logOutDate;
	}


}
