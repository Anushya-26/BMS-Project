package com.springboot.bank.dto.request;

import jakarta.persistence.Column;

public record BranchRegisterDto (
    String name,

    String location,

     String ifsc,

     String contact
){}
