package com.banking.transfer.Controller;

import com.banking.transfer.DTO.Response;
import com.banking.transfer.DTO.Transaction;
import com.banking.transfer.Entity.TransactionType;
import com.banking.transfer.Repository.TransactionRepo;
import com.banking.transfer.Service.DatabaseService;
import com.banking.transfer.Service.TransactionService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transfer")
@Slf4j
public class Controller {

    private final DatabaseService databaseService;

    public Controller(DatabaseService databaseService){
        this.databaseService = databaseService;
    }

    @PostMapping("/v1")
    public ResponseEntity<Response> processTransaction(@RequestParam String accountNumber){
        try {
            Transaction transaction = databaseService.viewAccount(accountNumber);
            return ResponseEntity.ok().body(new Response(200, "Account sumamry", transaction));
        }
        catch (Exception ex){
            return ResponseEntity.badRequest().body(new Response(400, "Bad Request "+ex.getMessage(), null));
        }
    }
}
