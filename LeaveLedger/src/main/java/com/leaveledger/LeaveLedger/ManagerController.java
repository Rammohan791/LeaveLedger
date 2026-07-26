package com.leaveledger.LeaveLedger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ManagerController {
    @Autowired
    private ManagerService managerService;
    @Autowired
    private Employeeleaveservice employeeleaveservice;
    @ModelAttribute
    public void addGlobalAttributes(Model model) {
        if (!model.containsAttribute("mngrobject")) {
            model.addAttribute("mngrobject", new Manager());
        }
        if (!model.containsAttribute("newmployee")) {
            model.addAttribute("newmployee", new EmployeeEntity());
        }
        if (!model.containsAttribute("employeelgn")) {
            model.addAttribute("employeelgn", new EmployeeEntity());
        }
        if (!model.containsAttribute("logging")) {
            model.addAttribute("logging", new Manager());
        }
    }
    // Root URL mapping: direct home page hit par bhi model setup rahega
    @GetMapping("/")
    public String home() {
        return "index";
    }
    @GetMapping("/index")
    public String indexp() {
        return "index";
    }
    @GetMapping("/PartsOfCodes")
    public String PartsOfCodesp() {
        return "PartsOfCodes";
    }
    @PostMapping("/mngrregister")
    public String addDetails(@ModelAttribute("mngrobject") Manager manager, Model model) {
        boolean status = managerService.AddDetails(manager);
        if (status) {

            model.addAttribute("Successmsg", "Successfully Registered: " + manager.getName());
         List<EmployeeLeave> list= employeeleaveservice.getdetails();
         model.addAttribute("list",list);
            return "ManagerProfile";
        }
        return "index";
    }
    @PostMapping("/addemployee")
    public String addemployee(@ModelAttribute("newmployee") EmployeeEntity employeeEntity, Model model) {
        boolean status = managerService.AddDetails2(employeeEntity);
        if (status) {
            model.addAttribute("Successmsg2", "Successfully Registered:");
            return "ManagerProfile";
        }
        else {
            model.addAttribute("errormsg","Something Wrong");
            return "index";
        }
    }

    @PostMapping("/employeelogin")
    public String loginemployee(@ModelAttribute("newmployee") EmployeeEntity employeeEntity, Model model) {
      EmployeeEntity employeeEntity1 = managerService.LoginByEmail(employeeEntity.getEmail(),employeeEntity.getPassword());
      if (employeeEntity1!=null){
          model.addAttribute("leaveRequest",new EmployeeLeave());
          List<EmployeeLeave> list= employeeleaveservice.getdetails();
          model.addAttribute("list",list);
          return "EmployeeProfile";
      }
      else {
          model.addAttribute("errormsg","Please Enter Write Information");
          return "index";
      }
    }
    @PostMapping("/mngrlgn")
    public String loginmngr(@ModelAttribute("logging") Manager manager,Model model){
        Manager manager1=managerService.loginByEmail(manager.getEmail(),manager.getPassword());
        if (manager1!=null){
            List<EmployeeLeave> list= employeeleaveservice.getdetails();
            model.addAttribute("list",list);
            return "ManagerProfile";
        }
  else {
            return "index";
        }
    }
}
