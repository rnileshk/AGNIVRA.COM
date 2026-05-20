package com.agnivra.backend.request.dto;

import com.agnivra.backend.enums.RequestStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestFilter {

    private RequestStatus status;

    private String keyword;

    private Integer page = 0;

    private Integer size = 10;

    private String sortBy = "createdAt";

    private String sortDirection = "desc";
}