package com.leaveledger.LeaveLedger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class ManagerServiceImpl implements ManagerService {
    @Autowired
    private ManagerRepository managerRepository;
    @Autowired
    private EmplyeeEntityRepository emplyeeEntityRepository;
   EmployeeLeave employeeLeave;
    @Override
    public boolean AddDetails(Manager manager) {
        boolean status=false;
        try {
            managerRepository.save(manager);
            status=true;
        } catch (Exception e) {
            status=false;
            e.printStackTrace();
        }
        return status;
    }
    @Override
    public boolean AddDetails2(EmployeeEntity employee) {
        boolean status=false;
        try {
            emplyeeEntityRepository.save(employee);
            status=true;
        } catch (Exception e) {
            status=false;
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public EmployeeEntity LoginByEmail(String email, String password) {
       EmployeeEntity validEmpl= emplyeeEntityRepository.findByEmail(email);
       if (validEmpl!=null && validEmpl.getPassword().equals(password)){
           return validEmpl;

       }
        return null;
    }

    @Override
    public Manager loginByEmail(String email, String password) {
        Manager validator =managerRepository.findByEmail(email);
        if (validator !=null && validator.getPassword().equals(password)){
            return validator;
        }
        return null;
    }


}
