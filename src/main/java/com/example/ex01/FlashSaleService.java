package com.example.ex01;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlashSaleService {
    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {
        logger.info("Đang xử lý mã: {} cho user: {}", code, userId);
        try {
            logger.info("Áp dụng mã giảm giá thành công! user: {}, code: {}", userId, code);
        } catch (Exception e) {
            logger.error("Lỗi khi xử lý mã giảm giá: {} cho user: {}", code, userId, e);
        }
    }
}