package com.klef.fsad.sdp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.sdp.entity.Admin;
import com.klef.fsad.sdp.service.AdminService;

@RestController
// controller finds for files , Restcontroller return the data 
@CrossOrigin("*") //* allows any frontend url  
@RequestMapping("adminapi")
public class AdminController {
  @Autowired
  private AdminService adminService;
  
  
  @GetMapping("/")
  public String index() {
    return "Full Stack SDP Project";
  }
  @PostMapping
  ("/verifyadminlogin")
  public ResponseEntity<?> checkadminlogin(@RequestBody Admin admin) {
    try {
      Admin a = adminService.verifyAdminLogin(admin.getUsername() , admin.getPassword());
      
      if(a!=null) {
        return ResponseEntity.status(200).body(a);
      }else {
        return ResponseEntity.status(401).body("Login Invalid");
      }
      
    }catch(Error e) {
      System.out.println(e.getMessage());
      return ResponseEntity.status(500).body("Internal server error");
      
      
    }
    
  }
  
  
  
}