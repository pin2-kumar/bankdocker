package com.BankApplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class BankService {

    @Autowired
    private BankRepository bankRepository;

    private int balance = 1000;
    private final List<String> logs = new ArrayList<>();

    public void deposit(int amount) {
        String thread = Thread.currentThread().getName();
        balance += amount;
        String log = thread + " deposited ₹" + amount + ", new balance: ₹" + balance;
        logs.add(log);
        bankRepository.save(new Bank(thread, amount, "SUCCESS", LocalDateTime.now()));
    }

    public synchronized void withdrawSafe(int amount) {
        String thread = Thread.currentThread().getName();
        if (balance >= amount) {
            logs.add(thread + " is withdrawing ₹" + amount);
            try { Thread.sleep(100); } catch (Exception ignored) {}
            balance -= amount;
            logs.add(thread + " completed. New balance: ₹" + balance);
            bankRepository.save(new Bank(thread, amount, "SUCCESS", LocalDateTime.now()));
        } else {
            String msg = thread + " – Not enough balance";
            logs.add(msg);
            bankRepository.save(new Bank(thread, amount, "INSUFFICIENT", LocalDateTime.now()));
        }
    }

    public void resetBalance() {
        balance = 1000;
        logs.clear();
        logs.add("Balance reset to ₹1000");
    }

    public int getBalance() {
        return balance;
    }

    public List<String> getLogs() {
        return logs;
    }

    public List<Bank> getDbLogs() {
        return bankRepository.findAll();
    }

}
