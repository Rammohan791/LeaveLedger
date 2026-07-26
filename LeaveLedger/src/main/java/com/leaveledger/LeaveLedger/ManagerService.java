package com.leaveledger.LeaveLedger;

import org.springframework.stereotype.Service;

@Service
public interface ManagerService {
    boolean AddDetails(Manager manager);
    boolean AddDetails2(EmployeeEntity employee);
    public EmployeeEntity LoginByEmail(String email, String password);
    public Manager loginByEmail(String email, String password);

}
