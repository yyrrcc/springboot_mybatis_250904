package com.mycompany.mybatis;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import com.mycompany.mybatis.dao.MemberDao;
import com.mycompany.mybatis.dto.MemberDto;

@SpringBootTest
// 테스트 용으로 사용 할 DB가 설정된 파일을 불러와서 연습용 db로 사용하기
//@TestPropertySource(locations = "classpath:application_test.properties")
public class MemberTest {
	
	@Autowired
	private SqlSession sqlSession;
	
	@Test
	@DisplayName("모든 회원 리스트 불러오기 테스트")
	public void memberList() {
		 MemberDao memberDao= sqlSession.getMapper(MemberDao.class);
		 List<MemberDto> memberDtos = memberDao.memberListDao();
		 for (MemberDto memberDto : memberDtos) {
			System.out.println("회원 번호 : " + memberDto.getMembernum());
			System.out.println("회원 아이디 : " + memberDto.getMemberid());
			System.out.println("회원 이름 : " + memberDto.getMembername());
			System.out.println("회원 가입일 : " + memberDto.getMemberdate());
			System.out.println("------------------------------------");
		}
	}
	
	@Test
	@DisplayName("회원 아이디로 회원 삭제 테스트")
	public void memberDelete() {
		MemberDao memberDao= sqlSession.getMapper(MemberDao.class);
		memberDao.memberDeleteDao("doglove");
		memberList();
	}
	
	@Test
	@DisplayName("회원 가입 테스트")
	public void joinMember() {
		MemberDao memberDao= sqlSession.getMapper(MemberDao.class);
		memberDao.joinMemberDao("tiger123", "777", "김팔팔");
		memberList();
	}
}
