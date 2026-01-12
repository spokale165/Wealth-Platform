package com.wealth.portfolio.controller;

import com.wealth.portfolio.entity.Portfolio;
import com.wealth.portfolio.repository.PortfolioRepository;
import org.springframework.web.bind.annotation.*;
import com.wealth.portfolio.service.PortfolioService;

import java.util.List;


@RestController
@RequestMapping("/portfolios")
public class PortfolioController {

    private final PortfolioService service;

    public PortfolioController(PortfolioService service) {
        this.service = service;
    }

    @PostMapping
    public Portfolio create(@RequestBody Portfolio portfolio) {
        return service.createPortfolio(portfolio);
    }

    @GetMapping("/user/{userId}")
    public List<Portfolio> getByUser(@PathVariable Long userId) {
        return service.getPortfoliosByUser(userId);
    }
}
