package kr.ac.kopo.roleman.dao;

import java.util.List;

import kr.ac.kopo.roleman.model.Role;

public interface RoleDao {

	List<Role> list();

	void add(Role item);

	Role item(String role);

	void update(Role item);

	void delete(String role);

	List<Role> list(String id);

	void add_member(Role item);

	void delete_member(Role item);

}
