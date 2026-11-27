package com.fahim.banking.account;
import com.fahim.banking.user.UserRepository; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.security.SecureRandom; import java.util.*;
@Service public class AccountService {
private final BankAccountRepository accounts;private final UserRepository users;public AccountService(BankAccountRepository a,UserRepository u){accounts=a;users=u;}
@Transactional public BankAccount create(String email){var u=users.findByEmail(email).orElseThrow();String n="FHM"+String.format("%012d",new SecureRandom().nextLong(1_000_000_000_000L));return accounts.save(new BankAccount(u,n));}
@Transactional(readOnly=true) public List<BankAccount> mine(String email){var u=users.findByEmail(email).orElseThrow();return accounts.findByUserId(u.getId());}
@Transactional(readOnly=true) public BankAccount get(Long id,String email){var u=users.findByEmail(email).orElseThrow();return accounts.findByIdAndUserId(id,u.getId()).orElseThrow(()->new NoSuchElementException("Account not found"));}
}