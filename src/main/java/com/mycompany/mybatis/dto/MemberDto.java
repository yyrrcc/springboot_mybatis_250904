package com.mycompany.mybatis.dto;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MemberDto {
	
	private int membernum;
	private String memberid;
	private String memberpw;
	private String membername;
	private Timestamp memberdate;

}
