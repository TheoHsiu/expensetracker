package com.example.expensetracker;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ExpensePageController {

    @GetMapping({"/", "/expenses"})
    public String expensesPage() {
        return "forward:/expenses.html";
    }
}
