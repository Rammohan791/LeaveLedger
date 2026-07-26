package com.leaveledger.LeaveLedger;

import jakarta.persistence.*;

@Entity
@Table(name="Manager")
public class Manager {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer id;
    @Column
    private String name;
    @Column
    private String email;
    @Column
    private String mngrsecretcode;
    @Column
    private String password;
    public Manager(String mngrsecretcode) {
        this.mngrsecretcode= mngrsecretcode;
    }
    public Manager() {

    }
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
