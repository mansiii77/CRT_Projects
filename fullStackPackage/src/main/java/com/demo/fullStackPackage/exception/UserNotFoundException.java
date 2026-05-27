package com.demo.fullStackPackage.exception;

public class UserNotFoundException extends RuntimeException {

	
		// TODO Auto-generated method stub
		public UserNotFoundException(Long id) {

			super("could not found the user with id " + id);
	

}
}
