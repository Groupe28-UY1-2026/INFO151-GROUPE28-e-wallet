package com.wallet.model;

import java.math.BigDecimal;

public class Wallet {

    private long id;
    private User owner;
    private Currency currency;
    private BigDecimal balance;

    public Wallet(long id, User owner, Currency currency, BigDecimal balance)
    {
        this.id = id;
        this.owner = owner;
        this.currency = currency;
        this.balance = balance;
    }
     
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
{
   throw new IllegalArgumentException("Amount must be positive.");
  }

  balance = balance.add(amount);
  }  
    public void withdraw(BigDecimal amount) {
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new IllegalArgumentException("Amount must be postive.");
        }
        if(!hasSufficientBalance(amount)) {
            throw new IllegalArgumentException("Insufficient balance.");
        }
        balance = balance.subtract(amount);
    }
      public boolean hasSufficientBalance(BigDecimal amount) {
        return amount != null
        &&amount.compareTo(BigDecimal.ZERO) > 0
        &&balance.compareTo(amount) >= 0;
      }
    
}
