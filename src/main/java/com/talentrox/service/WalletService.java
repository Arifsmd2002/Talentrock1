package com.talentrox.service;

import com.talentrox.entity.User;
import com.talentrox.entity.Wallet;
import com.talentrox.entity.WalletTransaction;
import com.talentrox.repository.WalletRepository;
import com.talentrox.repository.WalletTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private WalletTransactionRepository transactionRepository;

    public Wallet findByUser(User user) {
        return walletRepository.findByUser(user).orElse(null);
    }

    @Transactional
    public void addBalance(User user, BigDecimal amount) {
        Wallet wallet = findByUser(user);
        wallet.setBalance(wallet.getBalance().add(amount));
        walletRepository.save(wallet);

        WalletTransaction tx = WalletTransaction.builder()
                .wallet(wallet)
                .amount(amount)
                .type(WalletTransaction.TransactionType.DEPOSIT)
                .description("Balance added by user")
                .timestamp(LocalDateTime.now())
                .build();
        transactionRepository.save(tx);
    }

    @Transactional
    public void transferPayment(User client, User freelancer, BigDecimal amount) {
        Wallet clientWallet = findByUser(client);
        Wallet freelancerWallet = findByUser(freelancer);

        // Deduct from client
        clientWallet.setBalance(clientWallet.getBalance().subtract(amount));
        walletRepository.save(clientWallet);

        WalletTransaction clientTx = WalletTransaction.builder()
                .wallet(clientWallet)
                .amount(amount.negate())
                .type(WalletTransaction.TransactionType.PAYMENT_SENT)
                .description("Payment for project")
                .timestamp(LocalDateTime.now())
                .build();
        transactionRepository.save(clientTx);

        // 5% commission
        BigDecimal commission = amount.multiply(new BigDecimal("0.05"));
        BigDecimal netAmount = amount.subtract(commission);

        // Add to freelancer
        freelancerWallet.setBalance(freelancerWallet.getBalance().add(netAmount));
        walletRepository.save(freelancerWallet);

        WalletTransaction freelancerTx = WalletTransaction.builder()
                .wallet(freelancerWallet)
                .amount(netAmount)
                .type(WalletTransaction.TransactionType.PAYMENT_RECEIVED)
                .description("Payment received (after 5% commission)")
                .timestamp(LocalDateTime.now())
                .build();
        transactionRepository.save(freelancerTx);

        // Add commission to Admin wallet (find admin first)
        // For simplicity, we can just skip or add a separate admin wallet logic
    }

    public List<WalletTransaction> getTransactionHistory(User user) {
        Wallet wallet = findByUser(user);
        return transactionRepository.findByWalletOrderByTimestampDesc(wallet);
    }
}
