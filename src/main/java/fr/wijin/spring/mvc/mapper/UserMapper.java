package fr.wijin.spring.mvc.mapper;

import org.springframework.stereotype.Component;

import fr.wijin.spring.mvc.dto.UserDto;
import fr.wijin.spring.mvc.model.User;

@Component
public class UserMapper {

	public UserDto mapUserToUserDto(User user) {
		UserDto userDto = new UserDto();
		userDto.setId(user.getId());
		userDto.setUsername(user.getUsername());
		userDto.setPassword(user.getPassword());
		userDto.setMail(user.getMail());
		userDto.setGrants(user.getGrants());
		return userDto;
	}

	public User mapUserDtoToUser(UserDto userDto) {
		User user = new User();
		user.setId(userDto.getId());
		user.setUsername(userDto.getUsername());
		user.setPassword(userDto.getPassword());
		user.setMail(userDto.getMail());
		user.setGrants(userDto.getGrants());
		return user;
	}

}
