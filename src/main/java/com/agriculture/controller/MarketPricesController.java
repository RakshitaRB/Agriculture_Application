package com.agriculture.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.agriculture.entity.MarketPrices;
import com.agriculture.service.MarketPricesService;

@RestController
@RequestMapping("/api/market-prices")
public class MarketPricesController {

    @Autowired
    private MarketPricesService marketPriceService;

    @PostMapping
    public MarketPrices saveMarketPrice(@RequestBody MarketPrices marketPrice) {
        return marketPriceService.saveMarketPrice(marketPrice);
    }

    @GetMapping
    public List<MarketPrices> getAllMarketPrices() {
        return marketPriceService.getAllMarketPrices();
    }

    @GetMapping("/{id}")
    public MarketPrices getMarketPriceById(@PathVariable Integer id) {
        return marketPriceService.getMarketPriceById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteMarketPrice(@PathVariable Integer id) {
        marketPriceService.deleteMarketPrice(id);
        return "Market price deleted successfully";
    }
}