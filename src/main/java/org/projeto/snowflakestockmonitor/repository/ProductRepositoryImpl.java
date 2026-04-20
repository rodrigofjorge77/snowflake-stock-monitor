package org.projeto.snowflakestockmonitor.repository;

import lombok.RequiredArgsConstructor;
import org.projeto.snowflakestockmonitor.model.StockAlert;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final String SQL =
            "SELECT ID, NAME, STOCK_QUANTITY FROM PRODUCT";

    @Override
    public List<StockAlert> findAllWithStock() {
        return jdbcTemplate.query(SQL, (rs, rowNum) -> StockAlert.builder()
                .productId(rs.getLong("ID"))
                .productName(rs.getString("NAME"))
                .stockQuantity(rs.getInt("STOCK_QUANTITY"))
                .build());
    }
}