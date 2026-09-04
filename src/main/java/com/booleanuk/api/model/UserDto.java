package com.booleanuk.api.model;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

	private String email;

	private String firstName;

	private String lastName;

	private String username;

	private String phone;

}
