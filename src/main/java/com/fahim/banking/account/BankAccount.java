package com.fahim.banking.account;
import com.fahim.banking.user.AppUser; import jakarta.persistence.*; import java.math.BigDecimal; import java.time.Instant;
@Entity @Table(name="bank_accounts") public class BankAccount {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id",nullable=false) private AppUser user;
@Column(name="account_number",nullable=false,unique=true) private String accountNumber;
@Column(nullable=false,length=3) private String currency="INR";
@Column(nullable=false,precision=19,scale=2) private BigDecimal balance=BigDecimal.ZERO;
@Column(nullable=false) private String status="ACTIVE"; @Version private Long version;
@Column(name="created_at",nullable=false) private Instant createdAt=Instant.now();
protected BankAccount(){} public BankAccount(AppUser u,String n){user=u;accountNumber=n;}
public void debit(BigDecimal a){if(!"ACTIVE".equals(status))throw new IllegalStateException("Account inactive");if(balance.compareTo(a)<0)throw new IllegalArgumentException("Insufficient balance");balance=balance.subtract(a);}
public void credit(BigDecimal a){if(!"ACTIVE".equals(status))throw new IllegalStateException("Account inactive");balance=balance.add(a);}
public Long getId(){return id;} public AppUser getUser(){return user;} public String getAccountNumber(){return accountNumber;} public String getCurrency(){return currency;} public BigDecimal getBalance(){return balance;} public String getStatus(){return status;} public Instant getCreatedAt(){return createdAt;}
}