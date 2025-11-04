package com.gabriel.emplms.service;
import com.gabriel.emplms.model.Member;
public interface MemberService {
	Member[] getAll() throws Exception;
	Member get(Integer id) throws Exception;
	Member create(Member member) throws Exception;
	Member update(Member member) throws Exception;
	void delete(Integer id) throws Exception;
	Member[] searchByFirstName(String firstName) throws Exception;
	Member[] searchByLastName(String lastName) throws Exception;
	Member[] searchByEmail(String email) throws Exception;
}
