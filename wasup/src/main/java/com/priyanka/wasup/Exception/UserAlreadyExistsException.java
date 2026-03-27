package com.priyanka.wasup.Exception;

public class UserAlreadyExistsException extends RuntimeException{
	public UserAlreadyExistsException (String message ) {
		super(message);
	}
}
