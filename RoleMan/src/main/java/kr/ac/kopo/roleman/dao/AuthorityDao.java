package kr.ac.kopo.roleman.dao;

import java.util.List;

import kr.ac.kopo.roleman.model.Authority;

public interface AuthorityDao {

	List<Authority> list();

	void add(Authority item);

	Authority item(String authority);

	void update(Authority item);

	void delete(String authority);

	List<Authority> list(String id);

	void add_role(Authority item);

	void delete_role(Authority item);

}
