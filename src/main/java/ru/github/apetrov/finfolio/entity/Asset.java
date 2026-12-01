package ru.github.apetrov.finfolio.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "assets")
public class Asset {

    public Asset() {
    }

    public Asset(String ticker, String name, BigDecimal currentPrice, LocalDateTime updatedAt) {
        this.ticker = ticker;
        this.name = name;
        this.currentPrice = currentPrice;
        this.updatedAt = updatedAt;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
    биржевой код бумаги
    */
    @Column(name = "ticker", length = 20, nullable = false, unique = true)
    private String ticker;

    /*
    полное название компании
    */
    @Column(name = "name", nullable = false)
    private String name;

    /*
    последняя известная цена акции с Мосбиржи
    */
    @Column(name = "current_price", precision = 19, scale = 4)
    private BigDecimal currentPrice;

    /*
    время последнего обновления цены
    */
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTicker() {
        return ticker;
    }
    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(BigDecimal currentPrice) {
        this.currentPrice = currentPrice;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}