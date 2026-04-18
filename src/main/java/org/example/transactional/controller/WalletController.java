package org.example.transactional.controller;

import org.example.transactional.dto.WalletRequest;
import org.example.transactional.service.WalletService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {
    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping
    public String createWallet(@RequestBody WalletRequest request) {
        walletService.createWallet(request);
        return "Wallet created";
    }

    @PutMapping("/top-up")
    public String topUp(@RequestBody WalletRequest request) {
        walletService.topUp(request);
        return "Top-up done";
    }
}
