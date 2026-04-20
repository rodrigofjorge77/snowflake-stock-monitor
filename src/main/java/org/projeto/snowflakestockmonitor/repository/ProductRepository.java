package org.projeto.snowflakestockmonitor.repository;

import org.projeto.snowflakestockmonitor.model.StockAlert;

import java.util.List;

public interface ProductRepository {

    List<StockAlert> findAllWithStock();
}