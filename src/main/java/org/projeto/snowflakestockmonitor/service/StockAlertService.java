package org.projeto.snowflakestockmonitor.service;

import org.projeto.snowflakestockmonitor.model.StockAlert;

import java.util.List;

public interface StockAlertService {

    List<StockAlert> buildAlerts();
}