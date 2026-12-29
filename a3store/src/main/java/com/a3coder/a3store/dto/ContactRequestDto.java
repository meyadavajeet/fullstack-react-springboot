package com.a3coder.a3store.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContactRequestDto {

    private String name;
    private String email;
    private String mobileNumber;
    private String message;

}