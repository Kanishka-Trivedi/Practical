package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@RestController
public class BankTransactionController {

    // Update these based on your MySQL setup
    private static final String URL = "jdbc:mysql://localhost:3306/lenden";
    private static final String USER = "root";
    private static final String PASSWORD = "Kanishka@651997";

    @PostMapping("/transaction")
    public String performTransaction(@RequestParam int account_number, @RequestParam double amount) {
        Connection con = null;
        try {
            // 1. Establish Connection
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            
            // 2. Disable Auto-Commit
            con.setAutoCommit(false);
            
            // 3. Check balance of the source account
            String checkBalanceQuery = "SELECT balance FROM accounts WHERE account_number = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkBalanceQuery);
            checkStmt.setInt(1, account_number);
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next()) {
                double currentBalance = rs.getDouble("balance");
                if (currentBalance < amount) {
                    // Insufficient balance -> rollback
                    con.rollback();
                    System.out.println("Transaction Failed: Insufficient balance in Account " + account_number);
                    return "Transaction Failed: Insufficient balance in Account " + account_number;
                }
            } else {
                // Account not found -> rollback
                con.rollback();
                System.out.println("Transaction Failed: Account " + account_number + " not found");
                return "Transaction Failed: Account " + account_number + " not found";
            }
            
            // 4. Debit the amount from the given account
            String debitQuery = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
            PreparedStatement debitStmt = con.prepareStatement(debitQuery);
            debitStmt.setDouble(1, amount);
            debitStmt.setInt(2, account_number);
            int rowsDebited = debitStmt.executeUpdate();
            
            // 5. Credit the same amount to account 102
            String creditQuery = "UPDATE accounts SET balance = balance + ? WHERE account_number = 102";
            PreparedStatement creditStmt = con.prepareStatement(creditQuery);
            creditStmt.setDouble(1, amount);
            int rowsCredited = creditStmt.executeUpdate();
            
            // 6. Check if both operations succeeded
            if (rowsDebited > 0 && rowsCredited > 0) {
                // If successful -> commit
                con.commit();
                System.out.println("Transaction Successful");
                return "Transaction Successful";
            } else {
                con.rollback();
                if (rowsDebited == 0) {
                    System.out.println("Transaction Failed: Could not debit from Account " + account_number);
                    return "Transaction Failed: Could not debit from Account " + account_number;
                } else {
                    System.out.println("Transaction Failed: Target Account 102 not found for crediting");
                    return "Transaction Failed: Target Account 102 not found for crediting";
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            System.out.println("Transaction Failed due to SQL Exception: " + e.getMessage());
            return "Transaction Failed due to a database error: " + e.getMessage();
        } finally {
            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
