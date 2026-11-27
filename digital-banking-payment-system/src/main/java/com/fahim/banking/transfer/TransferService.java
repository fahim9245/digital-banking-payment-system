package com.fahim.banking.transfer;
import com.fahim.banking.account.*;import com.fahim.banking.idempotency.*;import com.fahim.banking.ledger.*;import com.fahim.banking.user.UserRepository;
import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import java.math.BigDecimal;import java.nio.charset.StandardCharsets;import java.security.MessageDigest;import java.util.*;
@Service public class TransferService {
private final BankAccountRepository accounts;private final BankTransactionRepository txs;private final LedgerEntryRepository ledger;private final IdempotencyRepository idem;private final UserRepository users;
public TransferService(BankAccountRepository a,BankTransactionRepository t,LedgerEntryRepository l,IdempotencyRepository i,UserRepository u){accounts=a;txs=t;ledger=l;idem=i;users=u;}
@Transactional public TransferDtos.Response transfer(String email,String key,TransferDtos.Request r){
if(key==null||key.isBlank()||key.length()>100)throw new IllegalArgumentException("Valid Idempotency-Key required");
if(r.fromAccountId().equals(r.toAccountId()))throw new IllegalArgumentException("Accounts must differ");
if(r.amount().signum()<=0||r.amount().scale()>2)throw new IllegalArgumentException("Amount must be positive with at most 2 decimals");
var owner=users.findByEmail(email).orElseThrow();String hash=hash(r.fromAccountId()+":"+r.toAccountId()+":"+r.amount().toPlainString());
var old=idem.findByKey(key);if(old.isPresent()){if(!old.get().getRequestHash().equals(hash))throw new IllegalArgumentException("Idempotency key reused with different request");var prior=old.get().getTransaction();if(prior==null||!prior.getFromAccount().getUser().getId().equals(owner.getId()))throw new NoSuchElementException("Transaction not found");return dto(prior);}
var locked=accounts.lockAccounts(List.of(r.fromAccountId(),r.toAccountId()));if(locked.size()!=2)throw new NoSuchElementException("Account not found");
var from=locked.stream().filter(a->a.getId().equals(r.fromAccountId())).findFirst().orElseThrow();var to=locked.stream().filter(a->a.getId().equals(r.toAccountId())).findFirst().orElseThrow();
if(!from.getUser().getId().equals(owner.getId()))throw new NoSuchElementException("Source account not found");if(!from.getCurrency().equals(to.getCurrency()))throw new IllegalArgumentException("Currency mismatch");
from.debit(r.amount());to.credit(r.amount());var tx=txs.save(new BankTransaction("TXN-"+UUID.randomUUID(),from,to,r.amount()));
ledger.save(new LedgerEntry(tx,from,"DEBIT",r.amount()));ledger.save(new LedgerEntry(tx,to,"CREDIT",r.amount()));idem.save(new IdempotencyRecord(key,hash,tx));return dto(tx);
}
private TransferDtos.Response dto(BankTransaction t){return new TransferDtos.Response(t.getReference(),t.getAmount(),t.getStatus(),t.getCreatedAt());}
private String hash(String v){try{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(v.getBytes(StandardCharsets.UTF_8)));}catch(Exception e){throw new IllegalStateException(e);}}
}