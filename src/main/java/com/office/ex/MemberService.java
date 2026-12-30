package com.office.ex;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MemberService {

	public int signupConform(HttpServletRequest request, HttpServletResponse response) {
		
		 String memId = request.getParameter("memId");
		 String memPw = request.getParameter("memPw");
		 String memMail = request.getParameter("memMail");
		
		System.out.println("memId:" + memId);
		System.out.println("memPw:" + memPw);
		System.out.println("memMail:" + memMail);
		
		MemberDao memberDao = new MemberDao();
		int result = memberDao.insertNewMember(memId, memPw, memMail);
		
		if (result > 0) {
			System.out.println("signup success!!");
		
		} else {
			System.out.println("signup fail!!");
			
		}
		
		return result;
	
	}
	

}
