package com.leaveledger.LeaveLedger;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmplyeeEntityRepository extends JpaRepository<EmployeeEntity,Integer> {
    EmployeeEntity findByEmail(String email);

}
