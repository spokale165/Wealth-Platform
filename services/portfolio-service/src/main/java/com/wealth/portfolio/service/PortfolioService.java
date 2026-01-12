package com.wealth.portfolio.service;

import com.wealth.portfolio.entity.Portfolio;
import com.wealth.portfolio.repository.PortfolioRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PortfolioService {

    private final PortfolioRepository repository;

    public PortfolioService(PortfolioRepository repository) {
        this.repository = repository;
    }

    @Cacheable(value = "portfolios", key = "#userId")
    public List<Portfolio> getPortfoliosByUser(Long userId) {
        System.out.println("🔴 DB HIT for userId=" + userId);
        return repository.findByUserId(userId);
    }

    @CacheEvict(value = "portfolios", key = "#portfolio.userId")
    public Portfolio createPortfolio(Portfolio portfolio) {
        return repository.save(portfolio);
    }
}
