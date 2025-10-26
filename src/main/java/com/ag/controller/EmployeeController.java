package com.ag.controller;

import com.ag.entity.ContactForm;
import com.ag.entity.EmployeeEntity;
import com.ag.service.EmployeeService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmployeeController {
  private Long count = 0L;

  @Autowired
  private EmployeeService employeeService;

  @GetMapping
  public String getHome() {
    return "index";
  }

  @GetMapping("/add-employee")
  public String addEmployeeForm(Model model) {
    model.addAttribute("employee", new EmployeeEntity());
    return "add-employee";
  }

  @PostMapping("/add-employee")
  public String addEmployee(
    @ModelAttribute("employee") EmployeeEntity employee,
    Model model
  ) {
    if (employee.getEmployeeId() != null) {
      employeeService.updateEmployeeById(employee);
      model.addAttribute("message", "Employee updated Successfully!");
    } else {
      employeeService.addEmployee(employee);
      model.addAttribute("message", "Employee added Successfully!");
    }
    model.addAttribute("employee", new EmployeeEntity());
    return "add-employee";
  }

  @GetMapping("/setUpdateEmployee")
  public String setUpdateEmployee(@RequestParam Long id, HttpSession httpSession, Model model) {
	  httpSession.setAttribute("employeeId", id);
    return "redirect:/update";
  }

  @GetMapping("/update")
  public String updateEmployee(HttpSession httpSession, Model model) {
	  Long id = (Long) httpSession.getAttribute("employeeId");
	  EmployeeEntity employee = employeeService.findEmployeeById(id).get();
	  model.addAttribute("employee", employee);
	  return "add-employee";
  }
  
  @GetMapping("/delete")
  public String deleteEmployee(@RequestParam Long id, Model model) {
    employeeService.deleteEmployeeById(id);
    model.addAttribute("employees", employeeService.getAllEmployees());
    return "redirect:/employees";
  }

  @GetMapping("/employees")
  public String getAllEmployees(Model model) {
    model.addAttribute("employees", employeeService.getAllEmployees());
    return "employees";
  }

  @GetMapping("/about")
  public String showAbout() {
    return "about";
  }

  @GetMapping("/contact")
  public String showContact(Model model) {
    model.addAttribute("contactForm", new ContactForm());
    return "contact";
  }

  @PostMapping("/contact")
  public String sendMail(
    @ModelAttribute("contactForm") ContactForm contactForm,
    Model model
  ) {
    contactForm.setId(++count);
    employeeService.sendMail(contactForm);
    return "redirect:/contact";
  }

  @GetMapping("/*")
  public String notFound() {
    return "not-found";
  }
}
