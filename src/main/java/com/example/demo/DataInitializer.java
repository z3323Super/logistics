package com.example.demo;

import com.example.demo.entity.Package;
import com.example.demo.repository.PackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private PackageRepository packageRepository;

    @Override
    public void run(String... args) throws Exception {
        // 只有当数据库为空时才加载数据（防止重复加载，虽然H2内存模式每次重启都是空的）
        if (packageRepository.count() == 0) {

            // 模拟数据 1: 已签收
            Package p1 = new Package();
            p1.setTrackingNumber("SF1000888");
            p1.setSenderName("马云");
            p1.setReceiverName("张三");
            p1.setCurrentLocation("北京市朝阳区客户地址");
            p1.setStatus("已签收");
            p1.setUpdateTime(LocalDateTime.now().minusDays(1)); // 昨天

            // 模拟数据 2: 运输中
            Package p2 = new Package();
            p2.setTrackingNumber("JD2024666");
            p2.setSenderName("刘强东");
            p2.setReceiverName("李四");
            p2.setCurrentLocation("武汉转运中心");
            p2.setStatus("运输中");
            p2.setUpdateTime(LocalDateTime.now().minusHours(5)); // 5小时前

            // 模拟数据 3: 新录入/已揽收
            Package p3 = new Package();
            p3.setTrackingNumber("YT9990001");
            p3.setSenderName("雷军");
            p3.setReceiverName("王五");
            p3.setCurrentLocation("小米科技园揽投部");
            p3.setStatus("已揽收"); // 使用默认状态或手动设置
            p3.setUpdateTime(LocalDateTime.now());

            // 模拟数据 4: 异常/滞留 (展示不同状态颜色)
            Package p4 = new Package();
            p4.setTrackingNumber("STO777888");
            p4.setSenderName("罗永浩");
            p4.setReceiverName("赵六");
            p4.setCurrentLocation("成都分拨中心");
            p4.setStatus("运输中");
            p4.setUpdateTime(LocalDateTime.now().minusMinutes(30));

            // 批量保存
            packageRepository.saveAll(Arrays.asList(p1, p2, p3, p4));

        }
    }
}
