package com.fahim.banking.account;
import org.springframework.http.*;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/v1/accounts") public class AccountController {
private final AccountService s;public AccountController(AccountService s){this.s=s;}
@PostMapping public ResponseEntity<?> create(Authentication a){var x=s.create(a.getName());return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id",x.getId(),"accountNumber",x.getAccountNumber(),"balance",x.getBalance(),"currency",x.getCurrency(),"status",x.getStatus()));}
@GetMapping public List<?> mine(Authentication a){return s.mine(a.getName()).stream().map(x->Map.of("id",x.getId(),"accountNumber",x.getAccountNumber(),"balance",x.getBalance(),"currency",x.getCurrency(),"status",x.getStatus())).toList();}
@GetMapping("/{id}") public Object get(@PathVariable Long id,Authentication a){var x=s.get(id,a.getName());return Map.of("id",x.getId(),"accountNumber",x.getAccountNumber(),"balance",x.getBalance(),"currency",x.getCurrency(),"status",x.getStatus());}
}