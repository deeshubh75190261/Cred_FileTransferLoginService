package com.credentek.fantailpm.controller;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.credentek.fantailpm.Entity.FTP_USER_MST;
import com.credentek.fantailpm.Entity.Password_Policy;
import com.credentek.fantailpm.Service.UserLoginService;
import com.credentek.fantailpm.dao.UserLoginDaoImpl;
import com.credentek.fantailpm.exception.UserNotFoundException;
import com.credentek.fantailpm.model.PasswordPolicyResponse;
import com.credentek.fantailpm.model.UserModel;
import com.credentek.fantailpm.util.CaptchaResponse;
import com.credentek.fantailpm.util.CaptchaUtil;
import com.credentek.fantailpm.util.CustomResponse;
import com.credentek.fantailpm.util.DataLoader;
import com.credentek.fantailpm.util.PasswordValidator;

@RestController
//@Validated
@CrossOrigin("*")//origins = "http://localhost:8088")
public class UserLoginController {

	public static final Logger log = LoggerFactory.getLogger(UserLoginController.class);
	
	@Autowired
	private UserLoginService userLoginService;
	
	@Autowired
	UserLoginDaoImpl dao;
	
	@Autowired
	ObjectFactory<HttpSession> httpSessionFactory;
	
	@Autowired
	private CaptchaUtil captchaUtil;
	
	@Autowired
	private Environment env;
	
	private final Map<String, String> parameterMap;
	
	
	@Autowired
	public UserLoginController(DataLoader dataLoader) {
		this.parameterMap = dataLoader.getParameterMap();
	}
	
	private final Map<String, String> captchaTokenMap = new HashMap<>();
	
	
	@PostMapping("/login")
	public ResponseEntity<UserModel> login(@Valid @RequestBody UserModel user) {
		log.info("User Details: {}", user);
		String msg = "";
		String captcha="";
		String userEnterCaptcha ="";
		
		UserModel validateUser = userLoginService.validateuser(user);
		
		if ("Success".equals(validateUser.getErrorMessage())) 
		{
			if ("Y".equals(user.getCaptchaFlag())) {
				 captcha = captchaTokenMap.get(user.getCaptchaToken());
				 userEnterCaptcha = user.getUserEnteredCaptcha();

				if (captcha != null && (captcha.replace(" ", "")).equals(userEnterCaptcha)) 
				{
					if (validateUser.getLogOutDate().equals("null") || validateUser.getLogOutDate() == null) 
					{
						user.setErrorMessage("error");
						user.setMessage("User already logged in");
						return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(user);
					} 
					if ("Y".equals(validateUser.getTwoFactorAuthFlag())) {
						boolean twoFactorAuthenticationStatus = userLoginService.twoFactorAuthentication(user);
						if (twoFactorAuthenticationStatus) 
						{
							if (validateUser.getLogOutDate().equals("null") || validateUser.getLogOutDate() == null) 
							{
								user.setErrorMessage("error");
								user.setMessage("User already logged in");
								return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(user);
							} 
							UserModel response = new UserModel();
							response.setErrorMessage("Success");
							response.setTwoFactorAuthFlag(validateUser.getTwoFactorAuthFlag());
							dao.updateLogoutDate(validateUser.getUserId());
							return ResponseEntity.status(HttpStatus.OK).body(response);
						}else 
						{
							UserModel response = new UserModel();
							response.setMessage("Email session timeout");
							response.setErrorMessage("error");
							return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
						}
					}

				} else {
					log.info("Invalid Captcha");
					UserModel response = new UserModel();
					response.setMessage("Invalid Captcha");
					return ResponseEntity.badRequest().body(response);
				}
			}
			else if("N".equals(user.getCaptchaFlag()))
			{
				if (validateUser.getLogOutDate().equals("null") || validateUser.getLogOutDate() == null) 
				{
					user.setErrorMessage("error");
					user.setMessage("User already logged in");
					return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(user);
				} 
				if ("Y".equals(validateUser.getTwoFactorAuthFlag())) {
					boolean twoFactorAuthenticationStatus = userLoginService.twoFactorAuthentication(user);
					if (twoFactorAuthenticationStatus) 
					{
						if (validateUser.getLogOutDate().equals("null") || validateUser.getLogOutDate() == null) 
						{
							user.setErrorMessage("error");
							user.setMessage("User already logged in");
							return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(user);
						} 
						UserModel response = new UserModel();
						response.setErrorMessage("Success");
						response.setTwoFactorAuthFlag(validateUser.getTwoFactorAuthFlag());
						dao.updateLogoutDate(validateUser.getUserId());
						return ResponseEntity.status(HttpStatus.OK).body(response);
					}else 
					{
						UserModel response = new UserModel();
						response.setMessage("Email session timeout");
						response.setErrorMessage("error");
						return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
					}
				}
			}
			// If twoFactorAuthenticationStatus fails or captchaFlag is not "Y", proceed to
			// the else part
			UserModel response = performLogin(user);
			dao.updateLogoutDate(validateUser.getUserId());
			if ("Success".equals(response.getErrorMessage()) || "N".equals(response.getTwoFactorAuthFlag())) {
				response.setMessage(response.getMessage());
				return ResponseEntity.status(HttpStatus.OK).body(response);
			} else {
				return ResponseEntity.ok(response);

			}
		} else {
			if (validateUser.getMessage() == null || validateUser.getMessage().isEmpty()) {
				msg = "Sorry. You have entered an incorrect username/password";
			} else {
				msg = validateUser.getMessage();
			}
			user.setMessage(msg);
		}
		user.setErrorMessage(validateUser.getErrorMessage());
		return ResponseEntity.status(HttpStatus.OK).body(user);
	}

	private UserModel performLogin(UserModel user) {
		UserModel l_user = null;
		String msg = "";
		try {
			l_user = userLoginService.singleuser(user);
			if ("Success".equals(l_user.getErrorMessage())) {
				// msg = "Hello " + l_user.getUserName();
				msg = "Hello " + l_user.getUserName();
				user.setLastLoginDt(l_user.getLastLoginDt());
				user.setMenu(l_user.getMenu());
				user.setMessage(msg);
				user.setUserName(l_user.getUserName());
				user.setUserPassword("");
				user.setErrorMessage(l_user.getErrorMessage());
				user.setTwoFactorAuthFlag(l_user.getTwoFactorAuthFlag());
				return user;
			} else {
				if (l_user.getMessage() == null || l_user.getMessage().isEmpty()) {
					msg = "Sorry, You have entered an incorrect user name/password";
				} else {
					msg = l_user.getMessage();
				}
				user.setMessage(msg);
			}
			user.setErrorMessage(l_user.getErrorMessage());
		} catch (Exception e) {
			log.error("Exception: ", e);
			msg = "Sorry " + user.getUserId() + ", Unable to login due to a technical issue. Please try again later!";
			user.setMessage(msg);
			user.setErrorMessage(msg);
		} catch (Throwable e) {
			log.error("Throwable: ", e);
			msg = "Sorry " + user.getUserId() + ", Unable to login due to a technical issue. Please try again later!";
			user.setMessage(msg);
			user.setErrorMessage(msg);
		}

		user.setUserPassword("");

		return user;
	}
	
	@PostMapping("/logOut")
	public String logoutUser(@RequestBody UserModel user) {
		log.info("logoutUser Details: " + user.getUserId());
		String msg = null;
		try {
			msg = userLoginService.updateLoginDate(user.getUserId());
		} catch (Exception e) {
			log.error("Error", e);
		}
		return msg;
	}
	
	@GetMapping("/captcha")
	public ResponseEntity<CaptchaResponse> getCaptchas() 
	{
		String c_flag = parameterMap.get("CAPTCHA_FLAG"); //CAPTCHA_FLAG

		if (c_flag != null && c_flag.equals("Y")) {
			String captchaText = captchaUtil.generateCaptchaText();
			BufferedImage captchaImage = captchaUtil.generateCaptchaImage(captchaText);

			if (captchaImage != null) {
				String base64Image = captchaUtil.encodeImageToBase64(captchaImage);
				String captchaToken = UUID.randomUUID().toString();

				captchaTokenMap.put(captchaToken, captchaText);

				HttpHeaders headers = new HttpHeaders();
				headers.setContentType(MediaType.APPLICATION_JSON);

				CaptchaResponse captchaResponse = new CaptchaResponse(base64Image, captchaToken, c_flag);

				return new ResponseEntity<>(captchaResponse, headers, HttpStatus.OK);
			} else {
				return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} else {
			CaptchaResponse captchaResponse = new CaptchaResponse("", "", c_flag);
			return ResponseEntity.ok(captchaResponse);
		}
	}
	
	@PostMapping("/sendOtp")
	public ResponseEntity<CustomResponse<String>> sendOtp(@RequestBody UserModel userModel) {
		try {
			String msg;
			UserModel validateUser = userLoginService.validateOtpuser(userModel);
			if ("Success".equals(validateUser.getErrorMessage())) {
				boolean success = userLoginService.sendOtpByEmail(userModel);

				if (success) {
					return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>("success", null));
				} else {
					return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>("fail", null));
				}
			} else {
				if (validateUser.getMessage() == null || validateUser.getMessage().isEmpty()) {
					msg = "Sorry, You have entered an incorrect User Name/Email Id";
				} else {
					msg = validateUser.getMessage();
				}
				userModel.setMessage(msg);
				return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>(msg, null));
			}
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>("Internal server error", null));
		}
	}
	
	@PostMapping("/validateOtp")
	public ResponseEntity<CustomResponse<String>> validateOtp(@RequestBody UserModel userModel) {
		try {
			String validationMessage = userLoginService.validateOtp(userModel);

			if ("Success".equals(validationMessage)) {
				return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>("success", null));
			} else {
				return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>(validationMessage, null));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>("An error occurred", null));
		}
	}
	
	@PostMapping("/validate2FAOtp")
	public ResponseEntity<UserModel> validate2FAOtp(@RequestBody UserModel userModel) {
		try {
			String validationMessage = userLoginService.validate2FAOtp(userModel);
			// String validationMessage = "Success";
			if ("Success".equals(validationMessage)) {
				return ResponseEntity.ok(performLogin(userModel));
			} else {
				UserModel response = new UserModel();
				response.setMessage("Authentication Failed,You have entered an incorrect otp");

				return ResponseEntity.badRequest().body(response);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	public ResponseEntity<String> twoFactorAuthentication(@RequestBody UserModel userModel) {
		try {
			boolean twoFactorAuthenticationSatus = userLoginService.twoFactorAuthentication(userModel);
			if (twoFactorAuthenticationSatus) {
				return ResponseEntity.status(HttpStatus.OK).body("success");
			} else {
				return ResponseEntity.status(HttpStatus.OK).body("Failed to authenticate");
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred");
		}
	}
	
	@PostMapping("/setPassword")
	public ResponseEntity<CustomResponse<String>> setPassword(@RequestBody UserModel userModel) {
		try {
			userLoginService.setPassword(userModel);
			return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>("success", null));
		} catch (UserNotFoundException e) {
			return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>(e.getMessage(), null));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>("An error occurred", null));
		}
	}
	
	@PostMapping("/changePassword")
	public ResponseEntity<CustomResponse<List<String>>> changePassword(@RequestBody UserModel userModel) {
		try {
			String msg = "";
			UserModel validateUser = userLoginService.validateOtpuser(userModel);

			if ("Success".equals(validateUser.getErrorMessage())) {
				boolean passwordChanged = userLoginService.changePassword(userModel);

				if (passwordChanged) {
					return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>("success", null));
				} else {
					Long policyId = 1L; // Your logic to obtain the policy ID
					Password_Policy passwordPolicy = userLoginService.getPasswordPolicyById(policyId).orElseThrow(
							() -> new UserNotFoundException("Password policy not found with ID: " + policyId));
					int minPasswordLength = Integer.parseInt(passwordPolicy.getMinPasswordLength());
					int maxPasswordLength = Integer.parseInt(passwordPolicy.getMaxPasswordLength());

					List<String> errorMessages = new ArrayList<>();

					// Check for uppercase requirement
					if ("Y".equals(passwordPolicy.getRequireUppercase())
							&& !PasswordValidator.isUppercasePresent(userModel.getNewPassword())) {
						errorMessages.add("- Uppercase Letter is required");
					}

					// Check for numeric requirement
					if ("Y".equals(passwordPolicy.getRequireNumeric())
							&& !PasswordValidator.isNumericPresent(userModel.getNewPassword())) {
						errorMessages.add("- Numeric Character is required");
					}

					// Check for special character requirement
					if ("Y".equals(passwordPolicy.getRequireSpecial())
							&& !PasswordValidator.isSpecialCharacterPresent(userModel.getNewPassword())) {
						errorMessages.add("- Special Character is required");
					}

					// Check for minimum length requirement
					if (userModel.getNewPassword().length() < minPasswordLength) {
						errorMessages.add("- Minimum password length is " + minPasswordLength);
					}

					// Check for maximum length requirement
					if (userModel.getNewPassword().length() > maxPasswordLength) {
						errorMessages.add("- Maximum password length is " + maxPasswordLength);
					}

					if (!errorMessages.isEmpty()) {
						String listAsString = errorMessages.toString().replace(",", "\n").replace("[", "").replace("]",
								"");
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new CustomResponse<>(listAsString, null));
					} else {
						// Handle other requirements or return a generic message
					}
				}
			} else {
				if (validateUser.getMessage() == null || validateUser.getMessage().isEmpty()) {
					msg = "Sorry, You have entered an incorrect User Name/Password";
				} else {
					msg = validateUser.getMessage();
				}
				userModel.setMessage(msg);
				return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>(msg, null));
			}
		} catch (UserNotFoundException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new CustomResponse<>(e.getMessage(), null));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>("An error occurred", null));
		}
		return null;
	}
	
	@PostMapping("/setPasswordPolicy")
	public ResponseEntity<CustomResponse<Map<String, Object>>> setPasswordPolicy(
			@RequestBody Password_Policy passwordPolicy) {
		try {
			// Check if required fields are empty
			if (passwordPolicy.getPasswordExpiry() == null || passwordPolicy.getPasswordExpiry().isEmpty()
					|| passwordPolicy.getMinPasswordLength() == null
					|| passwordPolicy.getMinPasswordLength().isEmpty()) {
				return ResponseEntity.badRequest()
						.body(new CustomResponse<>("Please Pass Appropriate Parameters", null));
			}

			Map<String, Object> setPasswordPolicy = userLoginService.savePasswordPolicy(passwordPolicy);

			if (setPasswordPolicy.containsKey("error")) {
				return ResponseEntity.badRequest()
						.body(new CustomResponse<>(setPasswordPolicy.get("error").toString(), null));
			} else {
				return ResponseEntity.ok()
						.body(new CustomResponse<>("Password updated successfully", setPasswordPolicy));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<Map<String, Object>>("An error occurred", null));
		}
	}
	
	@GetMapping("/getPassword")
	public ResponseEntity<CustomResponse<List<PasswordPolicyResponse>>> getCityCode() {
	    log.info("Inside getPassword");
	    try {
	        List<PasswordPolicyResponse> passwordPolicyResponses = userLoginService.getpasswordPolicy();

	        if (!passwordPolicyResponses.isEmpty()) {
	            log.info("getPassword: {} results", passwordPolicyResponses.size());
	            return ResponseEntity.status(HttpStatus.OK)
	                    .body(new CustomResponse<>(env.getProperty("data.found"), passwordPolicyResponses));
	        } else {
	            log.info("getPassword.");
	            return ResponseEntity.status(HttpStatus.OK)
	                    .body(new CustomResponse<>(env.getProperty("data.notFound"), null));
	        }
	    } catch (Exception e) {
	        log.error("Error occurred during getPassword:", e);
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new CustomResponse<>(env.getProperty("server.error.msg"), null));
	    }
	}
	
	@GetMapping("/lst")
	public List<FTP_USER_MST> list ()
	{
		List<FTP_USER_MST> list = new ArrayList<FTP_USER_MST>();
		try 
		{
			list = dao.fetchByUserIdAndPassword();
		}catch(Exception e) 
		{
			log.info("Ec" +e);
		}
		
		return list;
		}
	
}
