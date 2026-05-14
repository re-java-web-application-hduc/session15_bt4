package com.ss15_01.service;

import com.ss15_01.InvalidDiscountException;
import com.ss15_01.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public String applyDiscount(
            String categoryName,
            Double discountPercentage
    ) {

        // ===== Bẫy 1 =====
        if (discountPercentage < 0
                || discountPercentage > 100) {

            throw new InvalidDiscountException(
                    "Phần trăm giảm giá phải từ 0 đến 100"
            );
        }

        // ===== Bẫy 2 =====
        long totalProducts =
                productRepository.countByCategoryAndStatus(
                        categoryName,
                        "ACTIVE"
                );

        if (totalProducts == 0) {
            throw new RuntimeException(
                    "Không tìm thấy sản phẩm nào để cập nhật"
            );
        }

        int updatedRows =
                productRepository.applyDiscountToCategory(
                        categoryName,
                        discountPercentage
                );

        return "Đã cập nhật "
                + updatedRows
                + " sản phẩm";
    }
}
