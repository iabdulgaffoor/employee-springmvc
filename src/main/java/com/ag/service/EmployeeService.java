package com.ag.service;

import com.ag.entity.ContactForm;
import com.ag.entity.EmployeeEntity;
import com.ag.repository.EmployeeRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
  @Autowired
  private EmployeeRepository employeeRepository;

  @Autowired
  private JavaMailSender javaMailSender;

  public void addEmployee(EmployeeEntity employee) {
    EmployeeEntity employeeEntity = new EmployeeEntity();
    employeeEntity.setEmployeeName(employee.getEmployeeName());
    employeeEntity.setEmployeeAge(employee.getEmployeeAge());
    employeeEntity.setEmployeeDepartment(employee.getEmployeeDepartment());
    employeeEntity.setEmployeeSalary(employee.getEmployeeSalary());
    employeeRepository.save(employeeEntity);
  }

  public EmployeeEntity updateEmployeeById(EmployeeEntity employee) {
    EmployeeEntity employeeEntity = employeeRepository
      .findById(employee.getEmployeeId())
      .get();
    employeeEntity.setEmployeeName(employee.getEmployeeName());
    employeeEntity.setEmployeeAge(employee.getEmployeeAge());
    employeeEntity.setEmployeeDepartment(employee.getEmployeeDepartment());
    employeeEntity.setEmployeeSalary(employee.getEmployeeSalary());
    employeeRepository.save(employeeEntity);
    return employeeEntity;
  }

  public Optional<EmployeeEntity> findEmployeeById(Long id) {
    return employeeRepository.findById(id);
  }

  public void deleteEmployeeById(Long id) {
    employeeRepository.deleteById(id);
  }

  public List<EmployeeEntity> getAllEmployees() {
    return employeeRepository.findAll();
  }

  public void sendMail(ContactForm contactForm) {
    SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
    simpleMailMessage.setTo("shaikgaffoorbhai@gmail.com");
    simpleMailMessage.setReplyTo(contactForm.getEmail());
    simpleMailMessage.setSubject("ContactForm: " + contactForm.getSubject());
    simpleMailMessage.setText(
      "EmailId: " +
      contactForm.getId() +
      "\nName: " +
      contactForm.getName() +
      "\nEmail: " +
      contactForm.getEmail() +
      "\nMessage: " +
      contactForm.getMessage()
    );
    javaMailSender.send(simpleMailMessage);
  }
}
