package com.office.library.user.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserMemberServiceImpl implements UserMemberService {
	
	final private String CLASS_NAME = "[UserMemberService] ";
	
	final private UserMemberDao userMemberDao;
	
	@Autowired
	public UserMemberServiceImpl(UserMemberDao userMemberDao) {
		this.userMemberDao = userMemberDao;
		
	}
	
	
	
}
