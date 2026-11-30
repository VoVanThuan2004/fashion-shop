package com.example.clothes_website.repository;

import com.example.clothes_website.entity.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CouponRepository extends
        JpaRepository<Coupon, Integer>,
        JpaSpecificationExecutor<Coupon>
{
    @Query("""
        SELECT c
        FROM Coupon c
        WHERE c.isActive = true AND c.isDeleted = false
        ORDER BY c.expiredAt DESC
    """)
    List<Coupon> findAllCoupons();

    Boolean existsByCouponCode(String couponCode);
}
