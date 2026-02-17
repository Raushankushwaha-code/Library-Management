package com.rau.LibraryM.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String memberName;
    private String contactNum;

    Member(){ }

    Member(String memberName,String contactNum){
        this.memberName=memberName;
        this.contactNum=contactNum;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getContactNum() {
        return contactNum;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setContactNum(String contactNum) {
        this.contactNum = contactNum;
    }

}

