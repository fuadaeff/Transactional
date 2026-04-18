package org.example.transactional.service;

import org.springframework.transaction.annotation.Transactional;
import org.example.transactional.dto.WalletRequest;
import org.example.transactional.model.Wallet;
import org.example.transactional.repo.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;

@Service
public class WalletService {

    private final WalletRepository walletRepository;
    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public Wallet createWallet(WalletRequest walletRequest) {
        Wallet wallet = new Wallet(walletRequest.getOwner(),0);
        return walletRepository.save(wallet);
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void topUp(WalletRequest request) {
        Wallet wallet = walletRepository.findByOwner(request.getOwner()).orElseThrow(() -> new RuntimeException("Wallet not found"));
        wallet.setBalance(wallet.getBalance() + request.getAmount());
        walletRepository.save(wallet);
        try {
            addBonus(wallet);
        } catch (Exception e) {
            System.out.println("Bonus failed but main transaction OK");
        }
        System.out.println("Top-up completed");
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void addBonus(Wallet wallet) {

        wallet.setBalance(wallet.getBalance() + 5);
        walletRepository.save(wallet);

        System.out.println("Bonus added");
        //test
        throw new RuntimeException("Bonus failed intentionally");
    }
}
