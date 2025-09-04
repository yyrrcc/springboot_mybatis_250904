package com.mycompany.mybatis.dao;

import java.util.List;

import com.mycompany.mybatis.dto.MemberDto;

public interface MemberDao {
	
	public void joinMemberDao(String memberid, String memberpw, String membername);
	public List<MemberDto> memberListDao();
	public void memberDeleteDao(String memberid);

}
