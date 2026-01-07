package com.boot.controller;

import java.util.List;
import java.util.jar.Attributes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.boot.BootMvcApplication;
import com.boot.entity.Employee;
import com.boot.repositary.EmployeeRepositary;


@Controller
public class EmployeeController {

    private final BootMvcApplication bootMvcApplication;
	
//	private final EmployeeRepositary repository;
	@Autowired
	EmployeeRepositary repository;

    EmployeeController(BootMvcApplication bootMvcApplication) {
        this.bootMvcApplication = bootMvcApplication;
    }
	
	@GetMapping({"/","/main"})
	public String loadMain() {
		return "main.html";
	}
	
	@GetMapping("/add")
	public String loadAdd() {
		return "add.html";
	}
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable Integer id,ModelMap map) {
		Employee emp = repository.findById(id).get();
		map.put("emp", emp);
		return "edit";
		
		}
	
	@GetMapping("/manage")
	public String manage(ModelMap map,RedirectAttributes attributes) {
		List<Employee> list=repository.findAll();
		if(list.isEmpty()) {
			attributes.addFlashAttribute("message","No records present");
			return "redirect:/main";
		}
		map.put("list",list);
		return "manage.html";
	}
	
	@PostMapping("/update")
	public String update(@ModelAttribute Employee employee,RedirectAttributes attributes) {
		repository.save(employee);
		attributes.addFlashAttribute("message", "Record updated successfully");
		return "redirect:/manage";
	}
//	-------------------------------------------------
	@PostMapping("/add")
	public String add(Employee employee,RedirectAttributes attributes) {
		repository.save(employee);
		attributes.addFlashAttribute("message","Record added successfully");
		return "redirect:/main";
		
	}
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Integer id,RedirectAttributes attributes) {
		repository.deleteById(id);
		attributes.addFlashAttribute("message","record deleted successfully");
		return "redirect:/manage";
	}
//	

}
