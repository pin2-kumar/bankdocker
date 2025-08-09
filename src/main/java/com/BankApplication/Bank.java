package com.BankApplication;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
    @Table(name = "transaction_logs")
    public class Bank {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String Name;

        private int amount;

        private String status; // e.g., "Success", "Failed", "Insufficient Balance"

        private LocalDateTime timestamp;


        public Bank() {
        }

        public Bank(String threadName, int amount, String status, LocalDateTime timestamp) {
            this.Name = threadName;
            this.amount = amount;
            this.status = status;
            this.timestamp = timestamp;
        }


        public Long getId() {
            return id;
        }

        public String getThreadName() {
            return Name;
        }

        public void setThreadName(String threadName) {
            this.Name = threadName;
        }

        public int getAmount() {
            return amount;
        }

        public void setAmount(int amount) {
            this.amount = amount;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
        }
    }


