package com.office.ex;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class MemberDao {
	
	final private String DRIVER = "com.mysql.cj.jdbc.Driver";
	final private String URL = "jdbc:mysql://192.168.56.101:3306/db_member";
	final private String USERNAME = "root";
	final private String PASSWORD = "1234";

	public int insertNewMember(String memId, String memPw, String memMail) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);
			
			// 2. Connection
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			// 3. QUery문 작성 (작업 지시서)
			String sql = "insert into tbl_member(memId, memPw, memMail) values(?, ?, ?)";
			
			// 4. PreparedStatment (일꾼 구하기)
			pstmt = conn.prepareStatement(sql);
			
			// 5. Set data 
			pstmt.setString(1, memId);
			pstmt.setString(2, memPw);
			pstmt.setString(3, memMail);
			
			// 6. run(작업지시)
			result = pstmt.executeUpdate();
			
		} catch (Exception e) {
			
		} finally {
			
			try {
				// 7. 외부 자원 해제
				if (pstmt != null) pstmt.close();
				if (conn != null) pstmt.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		
		return result;
	}

}
