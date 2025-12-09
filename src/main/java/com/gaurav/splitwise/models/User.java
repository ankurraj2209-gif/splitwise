package com.gaurav.splitwise.models;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class User extends BaseModel{
    private String username;
    private String password;
    private String phone ;

    @Enumerated(EnumType.ORDINAL)
    private  UserStatus status;

    @ManyToMany(mappedBy = "members")
    private List<Group> groups;

}
