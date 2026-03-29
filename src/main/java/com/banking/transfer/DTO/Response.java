package com.banking.transfer.DTO;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.stereotype.Component;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Response(Integer code, String message, Transaction transaction) {
}
