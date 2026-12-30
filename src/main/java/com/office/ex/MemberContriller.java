package com.office.ex;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("*.mem")
public class MemberContriller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public MemberContriller() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String requestURI = request.getRequestURI();  // /NewMemPjt/signup_form.mem
		String contextPath = request.getContextPath();// /NewMemPjt
		String command = requestURI.substring(contextPath.length()); // /signup_form.mem
		String nextPage = "";
		
		// 한번만 만들고 아래 case들 에게 같이 적용 
		MemberService memberService = 
				new MemberService();
		
		switch (command) {
		case "/signup_form.mem" :		// 회원가입 양식
			nextPage = "signup_form.jsp";
			break;
			
		case "/signup_conform.mem" :		// 회원가입 확인
			nextPage = "signup_ok.jsp";
			
			int resultForSignup = memberService.signupConform(request, response); // 0 or 1 결과 먼저 받고 if문 에서 검사 받는다  
			
			if (resultForSignup <= 0)
				nextPage = "signup_ng.jsp";
			
			break;

		case "/signin_form.mem" : 			// 로그인 양식
			nextPage = "signin_form.jsp";
			break;
			
		case "/signin_conform.mem" : 		
			nextPage = "signin_ok.jsp";
			
			int resultForSignin = memberService.signinConform(request, response); // 각 케이스 안에 둬야 그 요청일때만 실행 됨 
			
			if (resultForSignin <= 0) 
				nextPage = "signin_ng.jsp";
			
			break;
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		doGet(request, response);
		
	}

}
