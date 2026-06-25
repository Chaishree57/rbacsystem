package com.chaya.rbacsystem.dto;

import lombok.Data;
import java.util.List;

@Data
public class ShareRequest {

    private Long fileId;

    private List<String> emails;   // multiple users

}