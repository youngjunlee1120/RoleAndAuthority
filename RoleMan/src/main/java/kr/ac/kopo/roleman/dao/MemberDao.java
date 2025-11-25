package kr.ac.kopo.roleman.dao;

import java.util.List;

import kr.ac.kopo.roleman.model.Member;

public interface MemberDao {

	List<Member> list();

	void add(Member item);

	void update(Member item);

	void delete(String id);

	Member item(String id);

}
