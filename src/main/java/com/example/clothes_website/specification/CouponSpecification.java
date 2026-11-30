package com.example.clothes_website.specification;

import com.example.clothes_website.dto.request.CouponFilterRequest;
import com.example.clothes_website.entity.Coupon;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class CouponSpecification {

    public static Specification<Coupon> filter(CouponFilterRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Exclude deleted coupons
            predicates.add(cb.isFalse(root.get("isDeleted")));

            // Search by couponCode
            if (request.getKeyword() != null &&
                    !request.getKeyword().isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("couponCode")),
                                "%" + request.getKeyword().toLowerCase() + "%"
                        )
                );
            }

            // Filter by active status
            if (request.getIsActive() != null) {
                predicates.add(
                        cb.equal(root.get("isActive"), request.getIsActive())
                );
            }

            if (request.getIsExpired() != null) {
                Instant now = Instant.now();

                if (request.getIsExpired()) {
                    predicates.add(
                            cb.lessThanOrEqualTo(root.get("expiredAt"), now)
                    );
                } else {
                    predicates.add(
                            cb.greaterThan(root.get("expiredAt"), now)
                    );
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
