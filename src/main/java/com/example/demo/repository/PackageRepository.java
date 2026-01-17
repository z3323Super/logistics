package com.example.demo.repository;

import com.example.demo.entity.Package;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface PackageRepository extends JpaRepository<Package, Long> {
    // 可以添加自定义查询，例如按单号查询
//    List<Package> findByTrackingNumberContaining(String trackingNumber);
    List<Package> findByTrackingNumberContaining(String keyword);
}
