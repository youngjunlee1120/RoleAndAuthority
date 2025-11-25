package kr.ac.kopo.roleman.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.ac.kopo.roleman.model.Authority;
import kr.ac.kopo.roleman.model.Member;
import kr.ac.kopo.roleman.model.Role;
import kr.ac.kopo.roleman.service.AuthorityService;
import kr.ac.kopo.roleman.service.MemberService;
import kr.ac.kopo.roleman.service.RoleService;

@Controller
@RequestMapping("/member")
public class MemberController {
	private final String path = "member/";
	
	@Autowired
	MemberService service;
	
	@Autowired
	RoleService  roleService;
	
	@GetMapping("/list")
	String list(Model model) {
		List<Member> list = service.list();
		
		model.addAttribute("list",list);
		
		return path + "list";
	} 
	
	@GetMapping("/add")
	String add() {
		return path + "add";
	}
	
	@PostMapping("/add")
	String add(Member item) {
		service.add(item);
		
		return "redirect:list";
	}
	
	@GetMapping("/update/{id}")
	String update(@PathVariable String id, Model model) {
		Member item = service.item(id);
		
		model.addAttribute("item", item);
		
		return path + "update";
	}
	
	@PostMapping("/update/{id}")
	String update(@PathVariable String id, Member item) {
		item.setId(id);
		
		service.update(item);
		
		return "redirect:../list";
	}
	
	@GetMapping("/delete/{id}")
	String delete(@PathVariable String id) {
		service.delete(id);
		
		return "redirect:../list";
	}
	//역할 부여창
	@GetMapping("/role/{id}/list")
	String authority(@PathVariable String id, Model model) {
		List<Role> list = roleService.list(id);
		
		model.addAttribute("list",list);
		
		return path + "role";
	}
	//역할 추가
	@GetMapping("/role/{id}/add/{role}")
	String authority_add(@PathVariable String id, @PathVariable String role) {
		Role item = new Role();
		item.setId(id);
		item.setRole(role);
		
		roleService.add_member(item);
		
		return "redirect:../list";
	}
	
	//역할 삭제
	@GetMapping("/role/{id}/delete/{role}")
	String authority_delete(@PathVariable String id, @PathVariable String role) {
		Role item = new Role();
		item.setId(id);
		item.setRole(role);
		
		roleService.delete_member(item);
		
		return "redirect:../list";
	}

}
