package com.wfw.ecommerce.product.dto;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Min;
import java.math.BigDecimal;

public class ProductUpdateRequest {

    private String name;
    private String description;

    @DecimalMin(value = "0.00", inclusive = true, message = "价格必须大于等于 0")
    private BigDecimal price;

    @Min(value = 0, message = "库存不能小于 0")
    private Integer stock;

    private Integer status;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
}
