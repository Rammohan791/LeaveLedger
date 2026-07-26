package com.leaveledger.LeaveLedger;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ManagerRepository extends JpaRepository<Manager,Integer> {
    Manager findByEmail(String email);
}
