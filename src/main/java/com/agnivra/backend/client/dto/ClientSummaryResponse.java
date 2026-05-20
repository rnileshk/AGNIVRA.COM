package com.agnivra.backend.client.dto;

import com.agnivra.backend.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientSummaryResponse {

    private Long id;

    private String clientCode;

    private String name;

    private String email;

    private String phone;

    private String companyName;

    private AccountStatus status;
}