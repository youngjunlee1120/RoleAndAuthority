package kr.ac.kopo.roleman.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import kr.ac.kopo.roleman.model.Authority;
import kr.ac.kopo.roleman.model.Member;
import kr.ac.kopo.roleman.model.Role;
import kr.ac.kopo.roleman.service.AuthorityService;
import kr.ac.kopo.roleman.service.RoleService;

@Controller
@RequestMapping("/role")
public class RoleController {
	private final String path = "role/";
	
	@Autowired
	RoleService service;
	
	@Autowired
	AuthorityService authorityService;
	
	@GetMapping("/list")
	String list(Model model) {
		List<Role> list = service.list();
		model.addAttribute("list", list);
		
		return path + "list";
	}
	
	@GetMapping("/add")
	String add() {
		return path + "add";
	}
	
	@PostMapping("/add")
	String add(Role item) {
		service.add(item);
		return "redirect:list";
	}
	
	@GetMapping("/update/{role}")
	String update(@PathVariable String role, Model model) {
		Role item = service.item(role);
		
		model.addAttribute("item", item);
		
		return path + "update";
	}
	
	@PostMapping("/update/{role}")
	String update(@PathVariable String role, Role item) {
		item.setRole(role);
		
		service.update(item);
		
		return "redirect:../list";
	}
	
	@GetMapping("/delete/{role}")
	String delete(@PathVariable String role) {
		service.delete(role);
		
		return "redirect:../list";
	}
	
	
	@GetMapping("/authority/{role}/list")
	String authority(@PathVariable String role, Model model) {
		List<Authority> list = authorityService.list(role);
		
		model.addAttribute("list",list);
		
		return path + "authority";
	}
	
	@GetMapping("/authority/{role}/add/{authority}")
	String authority_add(@PathVariable String role, @PathVariable String authority) {
		Authority item = new Authority();
		item.setRole(role);
		item.setAuthority(authority);
		
		authorityService.add_role(item);
		
		return "redirect:../list";
	}
	
	@GetMapping("/authority/{role}/delete/{authority}")
	String authority_delete(@PathVariable String role, @PathVariable String authority) {
		Authority item = new Authority();
		item.setRole(role);
		item.setAuthority(authority);
		
		authorityService.delete_role(item);
		
		return "redirect:../list";
	}

}
