package com.fahim.banking.transfer;
import com.fahim.banking.account.BankAccount; import jakarta.persistence.*; import java.math.BigDecimal; import java.time.Instant;
@Entity @Table(name="bank_transactions") public class BankTransaction {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false,unique=true) private String reference;
@ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="from_account_id",nullable=false) private BankAccount fromAccount;
@ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="to_account_id",nullable=false) private BankAccount toAccount;
@Column(nullable=false,precision=19,scale=2) private BigDecimal amount; @Column(nullable=false,length=3) private String currency;
@Column(nullable=false) private String status="SUCCESS"; @Column(name="created_at",nullable=false) private Instant createdAt=Instant.now();
protected BankTransaction(){} public BankTransaction(String r,BankAccount f,BankAccount t,BigDecimal a){reference=r;fromAccount=f;toAccount=t;amount=a;currency=f.getCurrency();}
public Long getId(){return id;} public String getReference(){return reference;} public BankAccount getFromAccount(){return fromAccount;} public BankAccount getToAccount(){return toAccount;} public BigDecimal getAmount(){return amount;} public String getStatus(){return status;} public Instant getCreatedAt(){return createdAt;}
}