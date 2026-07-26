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
public class EmployeeLeavecontroller {
    @Autowired
    private Employeeleaveservice employeeleaveservice;
    @ModelAttribute
    public void addGlobalAttributes(Model model) {
        if (!model.containsAttribute("leaveRequest")) {
            model.addAttribute("leaveRequest", new EmployeeLeave());
        }
        if (!model.containsAttribute("newmployee")) {
            model.addAttribute("newmployee", new EmployeeEntity());
        }
    }
    @PostMapping("/applyleave")
    public String adddetails(@ModelAttribute("leaveRequest")EmployeeLeave employeeLeave,Model model){
        employeeLeave.setStatus("pending");
        boolean status=employeeleaveservice.AddleaveDetails(employeeLeave);
        if(status){
            List<EmployeeLeave> list= employeeleaveservice.getdetails();
            model.addAttribute("list",list);
            return "EmployeeProfile";
        }
     return "EmployeeProfile";
    }

    @PostMapping("/accept")
    public String Accept(@RequestParam("acceptid")Integer id,Model model){
        EmployeeLeave employeeLeave= employeeleaveservice.updateDetails(id);
        if(employeeLeave!=null){
            List<EmployeeLeave> list= employeeleaveservice.getdetails();
            model.addAttribute("list",list);
            return "ManagerProfile";

        }
        return "ManagerProfile";
    }
    @PostMapping("/reject")
    public String reject(@RequestParam("rejectid")Integer id,Model model){
    EmployeeLeave employeeLeave=employeeleaveservice.updateDetails2(id);
        if(employeeLeave!=null){
            List<EmployeeLeave> list= employeeleaveservice.getdetails();
            model.addAttribute("list",list);
            return "ManagerProfile";
        }
        return "ManagerProfile";
    }
    @PostMapping("/delete")
    public String delete(@RequestParam("deleted")Integer id,Model model){
EmployeeLeave employeeLeave=employeeleaveservice.DeleteDetails3(id);
        if(employeeLeave!=null){
            List<EmployeeLeave> list= employeeleaveservice.getdetails();
            model.addAttribute("list",list);
            return "ManagerProfile";
        }
        List<EmployeeLeave> list= employeeleaveservice.getdetails();
        model.addAttribute("list",list);
        return "ManagerProfile";

    }
}
