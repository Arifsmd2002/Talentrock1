package com.talentrox.repository;

import com.talentrox.entity.Wallet;
import com.talentrox.entity.WalletTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, Long> {
    List<WalletTransaction> findByWalletOrderByTimestampDesc(Wallet wallet);
}
