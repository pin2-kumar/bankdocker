package com.BankApplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/bank")
public class BankController {

    @Autowired
    private BankService bankService;

    @Autowired
    private BankRepository bankRepository;

    @GetMapping
    public String view() {
        return "bank"; // loads bank.html from templates/
    }

    @ResponseBody
    @PostMapping("/deposit")
    public String deposit(@RequestParam int amount) {
        bankService.deposit(amount);
        return "Deposited ₹" + amount + " successfully!";
    }

    @ResponseBody
    @PostMapping("/withdraw-safe")
    public String withdrawSafe(@RequestParam int amount) {
        Thread t1 = new Thread(() -> bankService.withdrawSafe(amount), "Thread-1");
        //Thread t2 = new Thread(() -> bankService.withdrawSafe(amount), "Thread-2");
        t1.start();
       // t2.start();
        return "Started SAFE withdrawal. Check logs below.";
    }

    @ResponseBody
    @PostMapping("/reset")
    public String reset() {
        bankService.resetBalance();
        return "Balance reset to ₹1000";
    }

    @ResponseBody
    @GetMapping("/balance")
    public String getBalance() {
        return "₹" + bankService.getBalance();
    }

    // ✅ JSON logs for frontend (used in updateLogs JS)
    @ResponseBody
    @GetMapping("/logs")
    public List<String> getLogsAsText() {
        List<Bank> logs = bankRepository.findAll();
        return logs.stream()
                .map(log -> log.getThreadName() + " " + log.getStatus() + " ₹" + log.getAmount())
                .toList();
    }

    // ✅ Show full logs in Thymeleaf table
    @GetMapping("/view-logs")
    public String showLogs(Model model) {
        List<Bank> logs = bankRepository.findAll();
        model.addAttribute("logs", logs);
        return "logs"; // logs.html in templates/
    }

    @ResponseBody
    @GetMapping("/dblogs")
    public List<Bank> getDbLogs() {
        return bankService.getDbLogs();
    }
}


