package com.fahim.banking.ledger;
import com.fahim.banking.account.BankAccount; import com.fahim.banking.transfer.BankTransaction; import jakarta.persistence.*; import java.math.BigDecimal; import java.time.Instant;
@Entity @Table(name="ledger_entries") public class LedgerEntry {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="transaction_id",nullable=false) private BankTransaction transaction;
@ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="account_id",nullable=false) private BankAccount account;
@Column(name="entry_type",nullable=false) private String entryType; @Column(nullable=false,precision=19,scale=2) private BigDecimal amount;
@Column(name="created_at",nullable=false) private Instant createdAt=Instant.now();
protected LedgerEntry(){} public LedgerEntry(BankTransaction t,BankAccount a,String e,BigDecimal n){transaction=t;account=a;entryType=e;amount=n;}
}