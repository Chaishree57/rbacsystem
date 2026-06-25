package com.chaya.rbacsystem.dto;

import lombok.Data;
import java.util.List;

@Data
public class FileShareRequest {
    private Long fileId;
    private List<Long> userIds;
}