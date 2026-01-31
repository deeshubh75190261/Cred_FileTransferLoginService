package com.credentek.fantailpm.exception;

public class UserNotFoundException extends RuntimeException 
{
	public UserNotFoundException(String message) 
	{
		super(message);
	}
}
