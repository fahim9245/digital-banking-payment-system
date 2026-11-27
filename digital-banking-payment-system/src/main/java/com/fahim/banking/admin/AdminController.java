package com.fahim.banking.admin;
import com.fahim.banking.user.*;import com.fahim.banking.account.*;import com.fahim.banking.transfer.*;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/v1/admin") public class AdminController {
private final UserRepository users;private final BankAccountRepository accounts;private final BankTransactionRepository txs;
public AdminController(UserRepository u,BankAccountRepository a,BankTransactionRepository t){users=u;accounts=a;txs=t;}
@GetMapping("/users") public List<?> users(){return users.findAll().stream().map(u->Map.of("id",u.getId(),"name",u.getFullName(),"email",u.getEmail(),"role",u.getRole())).toList();}
@GetMapping("/accounts") public List<?> accounts(){return accounts.findAll().stream().map(a->Map.of("id",a.getId(),"accountNumber",a.getAccountNumber(),"balance",a.getBalance(),"status",a.getStatus())).toList();}
@GetMapping("/transactions") public List<?> transactions(){return txs.findAll().stream().map(t->Map.of("reference",t.getReference(),"amount",t.getAmount(),"status",t.getStatus())).toList();}
}