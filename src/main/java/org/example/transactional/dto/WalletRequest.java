package org.example.transactional.dto;

public class WalletRequest {

    private String owner;

    private int amount;

    public String getOwner() { return owner; }
    public int getAmount() { return amount; }

    public void setOwner(String owner) { this.owner = owner; }
    public void setAmount(int amount) { this.amount = amount; }
}
