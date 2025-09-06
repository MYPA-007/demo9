package com.myntra.dto;

import java.math.BigDecimal;

public record ProductRequest(String name, BigDecimal price, String description) {
}
