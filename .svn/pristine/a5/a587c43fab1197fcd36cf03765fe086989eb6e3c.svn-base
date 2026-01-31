package com.credentek.fantailpm.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailpm.Entity.FTP_USER_MST;
import com.credentek.fantailpm.Entity.Password_Policy;
import com.credentek.fantailpm.Repository.ComBankMstRepository;
import com.credentek.fantailpm.Repository.UserLoginRepository;
import com.credentek.fantailpm.common.Utils;
import com.credentek.fantailpm.dao.UserLoginDaoImpl;
import com.credentek.fantailpm.dto.Menu;
import com.credentek.fantailpm.exception.UserNotFoundException;
import com.credentek.fantailpm.model.CheckBoxStatus;
import com.credentek.fantailpm.model.PasswordPolicyResponse;
import com.credentek.fantailpm.model.UserModel;
import com.credentek.fantailpm.util.PasswordValidator;
@Service
public class UserLoginService
{
	protected Logger log = LoggerFactory.getLogger(UserLoginService.class);
	
	@Autowired
	private UserLoginRepository userLoginRepository;
	
	@Autowired
	UserLoginDaoImpl userLoginDaoImpl;
	
	
	private DateTimeFormatter otpExpirationFormatter = DateTimeFormatter.ofPattern("yyMMddHHmmss");

	@Autowired
	private JavaMailSender javaMailSender;
	
	@Autowired
	private ComBankMstRepository comBankMstRepository;
	
	@Transactional
	public UserModel validateuser(@Valid UserModel user)
	{
		log.info("UserLIst : " + user.toString());
		String result = null;
		UserModel l_user = new UserModel();

		try {
			log.info("Inside service");
			
			String password = "";
			
			FTP_USER_MST list = userLoginRepository.findByUserCdAndUserPassword(user.getUserId(), user.getUserPassword());
			if (list != null) 
			{
				password = Utils.safeString(list.getUserPassword());
				l_user.setRoleId(Utils.safeString(list.getRoleId()));
				l_user.setUserId(user.getUserId());
				
				if (list.getLastLoginDt() != null) 
				{
					l_user.setLastLoginDt(Utils.stringToDate(Utils.safeString(list.getLastLoginDt()), "yyyy-MM-dd HH:mm:ss").toLocaleString());
				}
				
				l_user.setUserName(Utils.safeString(list.getUserName()));
				l_user.setTwoFactorAuthFlag(list.getTwoFactorAuthFlag());
				l_user.setLogOutDate(String.valueOf(list.getLogoutDate()));
			}
			log.info("password:" + password);

			log.info("password:" + user.getDisabledUser());

			if (password.equals(user.getUserPassword()) && list.getDisabledUser().equals("N")) {
				result = "Success";
			} else {
				result = "Error";
			}
		} catch (Exception e) {
			log.error("Exception: ", e);
			result = "Error";
		} catch (Throwable e) {
			log.error("Throwable: ", e);
			result = "Error";
		}
		l_user.setErrorMessage(result);
		return l_user;
	}
	
	public boolean twoFactorAuthentication(UserModel userModel) {
		log.info("Inside twoFactorAuthentication() method : " + userModel.getUserId());
		try {
			String email = userModel.getEmail();
			String userCode = userModel.getUserId();
			FTP_USER_MST existUser = userLoginRepository.findByUserCd(userModel.getUserId());
			BeanUtils.copyProperties(existUser, userModel);

			// Retrieve the 2FA flag from the user's record in the database
			String flag = existUser.getTwoFactorAuthFlag();

			if (existUser != null && flag.equals("Y")) {
				send2FAOtpByEmail(userModel);
				return true;
			} else {
				return false;
			}
		} catch (Exception ex) {
			log.error("Failed to get User By User Code : " + userModel.getUserId() + ", " + ex.getMessage(), ex);
			return false;
		}
	
}
	public boolean send2FAOtpByEmail(UserModel userModel) {
		String otp = generateRandomOtp();
		String email = userModel.getEmail();
		String userCode = userModel.getUserId();

		Optional<FTP_USER_MST> optionalUser = userLoginRepository.findByUserCdAndEmail(userCode, email);
		log.info("Inside twoFactorAuthentication() method : " + otp);

		if (optionalUser.isPresent()) {
			FTP_USER_MST user = optionalUser.get();
			LocalDateTime otpExpiration = LocalDateTime.now().plusMinutes(10);
			String formattedOtpExpiration = otpExpiration.format(otpExpirationFormatter);
			LocalDateTime parsedOtpExpiration = LocalDateTime.parse(formattedOtpExpiration, otpExpirationFormatter);
			user.setOtp(otp);
			user.setOtpExpiration(parsedOtpExpiration);
			userLoginRepository.save(user);

			send2FAOtpEmail(email, otp);
			return true;
		} else {
			return false;
		}
	}	
	
	private String generateRandomOtp() {
		Random random = new Random();
		int otpValue = 100000 + random.nextInt(900000);
		return String.valueOf(otpValue);
	}
	
	private void send2FAOtpEmail(String email, String otp) {
		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setTo(email);
		mailMessage.setSubject("2FA OTP");
		mailMessage.setText("Your OTP for two factor authentication is: " + otp + ". OTP will be valid for 10 minutes");

		try {
			javaMailSender.send(mailMessage);
		} catch (MailException e) {
			e.printStackTrace();
			throw new RuntimeException("Error sending 2FA OTP email");
		}
}

	public UserModel singleuser(UserModel user)
	{
		log.info("UserLIst : " + user.toString());
		String result = "Success";
		UserModel l_user = new UserModel();

		try {
			log.info("Inside service");
			String password = "";
			
			FTP_USER_MST list = userLoginRepository.findByUserCdAndUserPassword(user.getUserId(), user.getUserPassword());
			
			if (list != null) {

				password = Utils.safeString(list.getUserPassword());
				l_user.setRoleId(Utils.safeString(list.getRoleId()));
				l_user.setUserId(user.getUserId());
				l_user.setTwoFactorAuthFlag(list.getTwoFactorAuthFlag());
				if (list.getLastLoginDt() != null) {
					l_user.setLastLoginDt(
							Utils.stringToDate(Utils.safeString(list.getLastLoginDt()), "yyyy-MM-dd HH:mm:ss")
									.toLocaleString());
				}
				l_user.setUserName(Utils.safeString(list.getUserName()));
			}

			if (password.equals(user.getUserPassword()) && list.getDisabledUser().equals("N")) {
				result = "Success";
			} else {
				result = "Error";
			}
			if ("Success".equals(result)) {
				List<Object[]> menuDataList = userLoginRepository.findMenuDataByUserCd(user.getUserId());
				List<Menu> menuLists = new ArrayList<>();
				for (Object[] menuData : menuDataList) {
					Menu menu = new Menu();
					menu.setId(Utils.safeLong(menuData[0]));
					menu.setMenuId(Utils.safeString(menuData[1]));
					menu.setAction(Utils.safeString(menuData[2]));
					menuLists.add(menu);
				}

				l_user.setMenu(menuLists);
			} else {
				log.info("User not found or invalid credentials have been entered!!!!");
				result = "Error";
			}
		} catch (Exception e) {
			log.error("Exception: ", e);
			result = "Error";
		} catch (Throwable e) {
			log.error("Throwable: ", e);
			result = "Error";
		}
		l_user.setErrorMessage(result);
		return l_user;
	}
	
	public String updateLoginDate(String userCd) {
		log.info("inside updateLoginDate userId:[" + userCd+"]");
		String msg = null;
		FTP_USER_MST userUpdate = null;
		try {

			if (userCd != null) {
				FTP_USER_MST user = userLoginRepository.findByUserCd(userCd);

				if (user != null) {
					user.setLastLoginDt(new Date());
					user.setLogoutDate(new Date());
					userUpdate = userLoginRepository.save(user);
				}
			}
		} catch (Exception e) {
			log.error("Exception: ", e);
		}

		if (userUpdate != null) {
			msg = "Success";
			log.info("Exit from updateLoginDate: " + new Date());
		} else {
			msg = "Fail";

		}
		return msg;
	}
	
	@Transactional
	public UserModel validateOtpuser(UserModel user) {
		log.info("UserLIst : " + user.toString());
		String result = "Success";
		UserModel l_user = new UserModel();

		try {
			log.info("Inside service");
			String userCode = "";
			String email = "";
			String password = "";
			FTP_USER_MST list = userLoginRepository.findByUserCd(user.getUserId());
			if (list != null) {
				userCode = list.getUserCd();
				email = list.getEmail();
				password = list.getUserPassword();
				l_user.setRoleId(Utils.safeString(list.getRoleId()));
				l_user.setUserId(user.getUserId());
				if (list.getLastLoginDt() != null) {
					l_user.setLastLoginDt(
							Utils.stringToDate(Utils.safeString(list.getLastLoginDt()), "yyyy-MM-dd HH:mm:ss")
									.toLocaleString());
				}
				l_user.setUserName(Utils.safeString(list.getUserName()));
			}

			if (userCode.equals(user.getUserId()) && email.equals(user.getEmail())) {
				result = "Success";
			} else if (userCode.equals(user.getUserId()) && password.equals(user.getUserPassword())) {
				result = "Success";
			} else {
				result = "Error";
			}
		} catch (Exception e) {
			log.error("Exception: ", e);
			result = "Error";
		} catch (Throwable e) {
			log.error("Throwable: ", e);
			result = "Error";
		}
		l_user.setErrorMessage(result);
		return l_user;
	}
	

	public boolean sendOtpByEmail(UserModel userModel) {
		String otp = generateRandomOtp();
		String email = userModel.getEmail();
		String userCode = userModel.getUserId();

		Optional<FTP_USER_MST> optionalUser = userLoginRepository.findByUserCdAndEmail(userCode, email);

		if (optionalUser.isPresent()) {
			FTP_USER_MST user = optionalUser.get();
			user.setOtp(otp);
			user.setOtpExpiration(LocalDateTime.now().plusMinutes(10));
			userLoginRepository.save(user);

			sendOtpEmail(email, otp);
			return true;
		} else {
			return false;
		}
	}
	
	private void sendOtpEmail(String email, String otp) {
		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setTo(email);
		mailMessage.setSubject("Password Reset OTP");
		mailMessage.setText("Your OTP for password reset is: " + otp + ". OTP will be valid for 10 minutes");

		try {
			javaMailSender.send(mailMessage);
		} catch (MailException e) {
			e.printStackTrace();
			throw new RuntimeException("Error sending OTP email");
		}
	}
	
	public String validateOtp(UserModel userModel) {
		String email = userModel.getEmail();
		String userCode = userModel.getUserId();
		String otp = userModel.getOtp();
		try {
			Optional<FTP_USER_MST> userOptional = userLoginRepository.findByUserCdAndEmail(userCode, email);

			if (!userOptional.isPresent()) {
				return "User not found";
			}

			FTP_USER_MST user = userOptional.get();
			if (!user.getOtp().equals(otp)) {
				return "Invalid OTP";
			}

			LocalDateTime currentDateTime = LocalDateTime.now();
			if (user.getOtpExpiration().isBefore(currentDateTime)) {
				return "OTP has expired";
			}

			return "Success";
		} catch (Exception e) {
			return "An error occurred";
		}
	}
	
	public String validate2FAOtp(UserModel userModel) {
		String userCode = userModel.getUserId();
		String otp = userModel.getOtp();
		try {
			FTP_USER_MST user = userLoginRepository.findByUserCd(userCode);

			if (user == null) {
				return "User not found";
			}

			if (!user.getOtp().equals(otp)) {
				return "Invalid OTP";
			}

			LocalDateTime currentDateTime = LocalDateTime.now();
			if (user.getOtpExpiration().isBefore(currentDateTime)) {
				return "OTP has expired";
			}

			return "Success";
		} catch (Exception e) {
			e.printStackTrace();
			return "An error occurred";
		}
	}
	
	public void setPassword(UserModel userModel) {
		String email = userModel.getEmail();
		String userCode = userModel.getUserId();
		String newPassword = userModel.getUserPassword();
		try {
			Optional<FTP_USER_MST> userOptional = userLoginRepository.findByUserCdAndEmail(userCode, email);
			FTP_USER_MST user = userOptional.orElseThrow(() -> new UserNotFoundException("User not found"));

			user.setUserPassword(newPassword);
			userLoginRepository.save(user);
		} catch (UserNotFoundException e) {
			throw e;
		} catch (Exception e) {
			throw new RuntimeException("An error occurred while setting the password", e);
		}
	}
	
	public boolean changePassword(UserModel userModel) throws UserNotFoundException {
		try {
			String oldPassword = userModel.getUserPassword();
			String userCode = userModel.getUserId();
			String newPassword = userModel.getNewPassword();
			FTP_USER_MST user = userLoginRepository.findByUserCd(userCode);

			// Use your logic to obtain the policy ID
			Long policyId = 1L;
			Password_Policy passwordPolicy = getPasswordPolicyById(policyId).orElse(null);

			// Extract min and max password lengths
			int minPasswordLength = Integer.parseInt(passwordPolicy.getMinPasswordLength());
			int maxPasswordLength = Integer.parseInt(passwordPolicy.getMaxPasswordLength());

			if (!isPasswordPolicyValid2(passwordPolicy, newPassword)) {
				return false; // New password does not comply with the password policy
			}

			if (user == null) {
				throw new UserNotFoundException("User not found");
			}

			if (!user.getUserPassword().equals(oldPassword)) {
				return false;
			}

			// Check if the new password meets length requirements
			if (newPassword.length() < minPasswordLength || newPassword.length() > maxPasswordLength) {
				return false;
			}

			user.setUserPassword(newPassword);
			user.setLastPasswdChangeDt(new Date());
			userLoginRepository.save(user);
			return true;

		} catch (Exception e) {
			throw new RuntimeException("Failed to change password", e);
		}
	}
	
	private boolean isPasswordPolicyValid2(Password_Policy passwordPolicy, String newPassword) {

		int minPasswordLength;
		int passNewLenght = newPassword.length();

		CheckBoxStatus checkStatus = passwordPolicy.getCheckBoxStatus();

		try {

			minPasswordLength = Integer.parseInt(passwordPolicy.getMinPasswordLength());

			if (passNewLenght > 29) {
				return false; // Invalid passwordExpiry
			}
//
			if (minPasswordLength > passNewLenght) {
				return false; // Minimum password length requirement not met
			}

			if (checkStatus.isUppercase() && !PasswordValidator.isUppercasePresent(newPassword)) {
				return false; // Uppercase character required but not found
			}

			if (checkStatus.isNumeric() && !PasswordValidator.isNumericPresent(newPassword)) {
				return false; // Numeric character required but not found
			}

			if (checkStatus.isSpecial() && !PasswordValidator.isSpecialCharacterPresent(newPassword)) {
				return false; // Special character required but not found
			}

			return true; // Password policy is valid
		} catch (NumberFormatException e) {
			return false; // Failed to parse integer values
		}
	}
	
	public Optional<Password_Policy> getPasswordPolicyById(Long id) {
		return comBankMstRepository.findById(id);
	}
	
	public Map<String, Object> savePasswordPolicy(Password_Policy passwordPolicy) {
		if (isPasswordPolicyValid(passwordPolicy)) {
			Optional<Password_Policy> existingPolicyOptional = getPasswordPolicyById(passwordPolicy.getId());

			if (existingPolicyOptional.isPresent()) {
				// Password policy with the specified ID exists; update it
				Password_Policy existingPolicy = existingPolicyOptional.get();

				// Update the existing policy with the new values
				existingPolicy.setPasswordExpiry(passwordPolicy.getPasswordExpiry());
				existingPolicy.setMinPasswordLength(passwordPolicy.getMinPasswordLength());
				existingPolicy.setMaxPasswordLength(passwordPolicy.getMaxPasswordLength());

				// Convert boolean values to "Y" or "N"
				existingPolicy.setRequireUppercase(passwordPolicy.getCheckBoxStatus().isUppercase() ? "Y" : "N");
				existingPolicy.setRequireSpecial(passwordPolicy.getCheckBoxStatus().isSpecial() ? "Y" : "N");
				existingPolicy.setRequireNumeric(passwordPolicy.getCheckBoxStatus().isNumeric() ? "Y" : "N");

				// Update CheckBoxStatus fields
				CheckBoxStatus checkBoxStatus = existingPolicy.getCheckBoxStatus();

				if (checkBoxStatus == null) {
					checkBoxStatus = new CheckBoxStatus();
					existingPolicy.setCheckBoxStatus(checkBoxStatus);
				}

				checkBoxStatus.setUppercase(passwordPolicy.getCheckBoxStatus().isUppercase());
				checkBoxStatus.setNumeric(passwordPolicy.getCheckBoxStatus().isNumeric());
				checkBoxStatus.setSpecial(passwordPolicy.getCheckBoxStatus().isSpecial());

				// Save the updated policy
				comBankMstRepository.save(existingPolicy);

				// Create the response map for an existing policy
				Map<String, Object> dataMap = new HashMap<>();
				dataMap.put("passwordExpiry", existingPolicy.getPasswordExpiry());
				dataMap.put("minPasswordLength", existingPolicy.getMinPasswordLength());
				dataMap.put("maxPasswordLength", existingPolicy.getMaxPasswordLength());

				Map<String, Object> checkBoxStatusMap = new HashMap<>();
				checkBoxStatusMap.put("uppercase", checkBoxStatus.isUppercase());
				checkBoxStatusMap.put("numeric", checkBoxStatus.isNumeric());
				checkBoxStatusMap.put("special", checkBoxStatus.isSpecial());

				dataMap.put("checkBoxStatus", checkBoxStatusMap);

				Map<String, Object> response = new HashMap<>();

				response.put("data", dataMap);
				return response;
			} else {
				// Password policy with the specified ID is not found; create a new one
				// You can use the existing code for creating a new password policy
				// ...

				// Create the response map for a new policy
				Map<String, Object> dataMap = new HashMap<>();
				dataMap.put("passwordExpiry", passwordPolicy.getPasswordExpiry());
				dataMap.put("minPasswordLength", passwordPolicy.getMinPasswordLength());
				dataMap.put("maxPasswordLength", passwordPolicy.getMaxPasswordLength());

				Map<String, Object> checkBoxStatusMap = new HashMap<>();
				checkBoxStatusMap.put("requireUppercase", passwordPolicy.getCheckBoxStatus().isUppercase() ? "Y" : "N");
				checkBoxStatusMap.put("requireNumeric", passwordPolicy.getCheckBoxStatus().isNumeric() ? "Y" : "N");
				checkBoxStatusMap.put("requireSpecial", passwordPolicy.getCheckBoxStatus().isSpecial() ? "Y" : "N");

				dataMap.put("checkBoxStatus", checkBoxStatusMap);
				
				comBankMstRepository.save(passwordPolicy);
				Map<String, Object> response = new HashMap<>();
				response.put("message", "Password policy created successfully");
				response.put("data", dataMap);
				return response;
			}
		} else {
			// Password policy is not valid; return an error response
			Map<String, Object> errorResponse = new HashMap<>();
			errorResponse.put("error", "Invalid password policy, please check policy requirements");
			return errorResponse;
		}
	}
	
	
	private boolean isPasswordPolicyValid(Password_Policy passwordPolicy) {

		int maxPasswordLenght;
		String newPassword = "samplePassword"; // Replace with actual password

		CheckBoxStatus chechStatus = new CheckBoxStatus();

		try {

			maxPasswordLenght = Integer.parseInt(passwordPolicy.getMaxPasswordLength());

			if (maxPasswordLenght > 29) {
				return false; // Invalid passwordExpiry
			}

			if (chechStatus.isUppercase() && !PasswordValidator.isUppercasePresent(newPassword)) {
				return false; // Uppercase character required but not found
			}

			if (chechStatus.isNumeric() && !PasswordValidator.isNumericPresent(newPassword)) {
				return false; // Numeric character required but not found
			}

			if (chechStatus.isSpecial() && !PasswordValidator.isSpecialCharacterPresent(newPassword)) {
				return false; // Special character required but not found
			}

			return true; // Password policy is valid
		} catch (NumberFormatException e) {
			return false; // Failed to parse integer values
		}
	}
	
	public List<PasswordPolicyResponse> getpasswordPolicy() {
		try {
			List<Password_Policy> passwordPolicies = comBankMstRepository.findAll();
			List<PasswordPolicyResponse> responseList = passwordPolicies.stream().map(PasswordPolicyResponse::new)
					.collect(Collectors.toList());

			log.info("Retrieved {} passwordPolicy from the database.", responseList.size());
			return responseList;
		} catch (Exception e) {
			log.error("An error occurred while fetching all passwordPolicy: {}", e.getMessage());
			throw new RuntimeException("Failed to retrieve passwordPolicy.", e);
		}
	}
}
