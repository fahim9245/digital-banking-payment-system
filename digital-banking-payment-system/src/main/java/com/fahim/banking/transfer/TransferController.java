package com.fahim.banking.transfer;
import jakarta.validation.Valid;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/transfers") public class TransferController {
private final TransferService s;public TransferController(TransferService s){this.s=s;}
@PostMapping public TransferDtos.Response transfer(@RequestHeader("Idempotency-Key") String key,@Valid @RequestBody TransferDtos.Request r,Authentication a){return s.transfer(a.getName(),key,r);}
}