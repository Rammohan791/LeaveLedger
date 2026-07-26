package com.leaveledger.LeaveLedger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class EmplyeeLeaveServiceimpl implements Employeeleaveservice{
    @Autowired
    private EmployeeLeaveRepository employeeLeaveRepository;
    @Override
    public boolean AddleaveDetails(EmployeeLeave employeeLeave){
        boolean status=false;
        try {
            employeeLeaveRepository.save(employeeLeave);
            status=true;
        } catch (Exception e) {
            e.printStackTrace();
            status=false;
        }
        return status;
    }
    @Override
    public List<EmployeeLeave> getdetails() {
        return employeeLeaveRepository.findAll();
    }
    @Override
    public EmployeeLeave updateDetails(Integer id) {
        // Optional se sidha EmployeeLeave object mil jayega
        EmployeeLeave employeeLeave = employeeLeaveRepository.findById(id).orElse(null);

        if (employeeLeave != null) {
            employeeLeave.setStatus("Accept");
            return employeeLeaveRepository.save(employeeLeave); // DB me Update
        }

        return null;
    }
    @Override
    public EmployeeLeave updateDetails2(Integer id) {
       EmployeeLeave employeeLeave1= employeeLeaveRepository.findById(id).orElse(null);
       if(employeeLeave1!=null){
           employeeLeave1.setStatus("Reject");
           return employeeLeaveRepository.save(employeeLeave1);
       }
       return null;
    }

    @Override
    public EmployeeLeave DeleteDetails3(Integer id) {
        employeeLeaveRepository.deleteById(id);
        return null;
    }
//    @Override
//    public EmployeeLeave updateDetails(Integer id) {
//
//        Optional<EmployeeLeave> employeeLeave=employeeLeaveRepository.findById(id);
//        if(employeeLeave!=null){
//          employeeLeave.get();
//        }
//        return null;
//    }

//    @Override
//    public EmployeeLeave updatedetailsthroughId(Integer id) {
//        EmployeeLeave employeeLeave=updateDetails(id);
//        if(employeeLeave!=null){
//            employeeLeave.setStatus("Accept");
//            employeeLeaveRepository.save(employeeLeave);
//        }
//        return null;
//    }


}
