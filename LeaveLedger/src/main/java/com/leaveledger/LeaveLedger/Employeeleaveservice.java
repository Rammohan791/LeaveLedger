package com.leaveledger.LeaveLedger;

import java.util.List;

public interface Employeeleaveservice {
    public  boolean AddleaveDetails(EmployeeLeave employeeLeave);
    public List<EmployeeLeave> getdetails();
    public EmployeeLeave updateDetails(Integer id);
//=======================for reject===========================
    public EmployeeLeave updateDetails2(Integer id);
    //=======================for delete===========================
    public EmployeeLeave DeleteDetails3(Integer id);

}
