package com.agriculture.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agriculture.entity.MarketPrices;
import com.agriculture.repository.MarketPricesRepository;

@Service
public class MarketPricesService {

    @Autowired
    private MarketPricesRepository marketPriceRepository;

    public MarketPrices saveMarketPrice(MarketPrices marketPrice) {
        return marketPriceRepository.save(marketPrice);
    }

    public List<MarketPrices> getAllMarketPrices() {
        return marketPriceRepository.findAll();
    }

    public MarketPrices getMarketPriceById(Integer id) {
        return marketPriceRepository.findById(id).orElse(null);
    }

    public void deleteMarketPrice(Integer id) {
        marketPriceRepository.deleteById(id);
    }
}