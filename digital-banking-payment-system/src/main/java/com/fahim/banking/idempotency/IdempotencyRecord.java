package com.fahim.banking.idempotency;
import com.fahim.banking.transfer.BankTransaction;import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="idempotency_records") public class IdempotencyRecord {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id;@Column(name="idem_key",nullable=false,unique=true) String key;@Column(name="request_hash",nullable=false) String requestHash;
@OneToOne(fetch=FetchType.LAZY) @JoinColumn(name="transaction_id") BankTransaction transaction;@Column(name="created_at",nullable=false) Instant createdAt=Instant.now();
protected IdempotencyRecord(){}public IdempotencyRecord(String k,String h,BankTransaction t){key=k;requestHash=h;transaction=t;}public String getRequestHash(){return requestHash;}public BankTransaction getTransaction(){return transaction;}
}