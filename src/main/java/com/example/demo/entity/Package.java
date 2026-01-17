package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
@Entity
@Data
public class Package {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 快递单号
    private String trackingNumber;

    // 寄件人
    private String senderName;

    // 收件人
    private String receiverName;

    // 当前位置/状态 (例如：北京集散中心)
    private String currentLocation;

    // 物流状态 (PENDING, IN_TRANSIT, DELIVERED)
    private String status;

    // 更新时间
    private LocalDateTime updateTime;

    @PrePersist
    public void prePersist() {
        this.updateTime = LocalDateTime.now();
        if (this.status == null) {
            this.status = "已揽收";
        }
    }
}
