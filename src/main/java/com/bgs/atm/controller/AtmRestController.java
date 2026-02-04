package com.bgs.atm.controller;

import com.bgs.atm.service.AtmService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/atm")
public class AtmRestController {

    private final AtmService atmService;

    public AtmRestController(AtmService atmService) {
        this.atmService = atmService;
    }

    @PostMapping("/withdraw")
    public ResponseEntity<String> withdraw(@RequestParam String accNo, @RequestParam BigDecimal amount) {
        this.atmService.withdraw(accNo, amount);
        return ResponseEntity.ok("Transaction completed successfully");
    }

    @PostMapping("/deposit")
    public ResponseEntity<String> deposit(@RequestParam String accNo, @RequestParam BigDecimal amount) {
        this.atmService.deposit(accNo, amount);
        return ResponseEntity.ok("Transaction completed successfully");
    }

    @GetMapping("/balance/{accountNumber}")
    public ResponseEntity<BigDecimal> getBalance(@PathVariable String accountNumber) {
        return ResponseEntity.ok(this.atmService.getBalance(accountNumber));
    }
}
