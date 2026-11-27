package com.fahim.banking.account;
import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import jakarta.persistence.LockModeType; import java.util.*;
public interface BankAccountRepository extends JpaRepository<BankAccount,Long>{
List<BankAccount> findByUserId(Long userId); Optional<BankAccount> findByIdAndUserId(Long id,Long userId);
@Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select a from BankAccount a where a.id in :ids order by a.id") List<BankAccount> lockAccounts(@Param("ids") Collection<Long> ids);
}