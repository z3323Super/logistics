package com.example.demo.web;

import com.example.demo.entity.Package;
import com.example.demo.repository.PackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class PackageController {

    @Autowired
    private PackageRepository packageRepository;

    // 1. 首页：显示所有快递
    @GetMapping("/")
    public String index(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        List<Package> list;

        if (keyword != null && !keyword.isEmpty()) {
            // 如果有关键字，执行搜索
            list = packageRepository.findByTrackingNumberContaining(keyword);
        } else {
            // 否则显示全部
            list = packageRepository.findAll();
        }

        model.addAttribute("packages", list);
        // 将 keyword 回传给页面，用于让搜索框保留用户输入的内容
        model.addAttribute("keyword", keyword);

        return "index";
    }

    // 2. 跳转到新增页面
    @GetMapping("/add")
    public String addPackageForm(Model model) {
        model.addAttribute("pkg", new Package());
        return "add-package";
    }

    // 3. 保存快递信息
    @PostMapping("/save")
    public String savePackage(@ModelAttribute Package pkg) {
        pkg.setUpdateTime(LocalDateTime.now());
        packageRepository.save(pkg);
        return "redirect:/";
    }

    // 4. 更新状态 (模拟物流更新)
    @GetMapping("/update/{id}")
    public String updateStatus(@PathVariable Long id, @RequestParam String status, @RequestParam String location) {
        Package pkg = packageRepository.findById(id).orElse(null);
        if (pkg != null) {
            pkg.setStatus(status);
            pkg.setCurrentLocation(location);
            pkg.setUpdateTime(LocalDateTime.now());
            packageRepository.save(pkg);
        }
        return "redirect:/";
    }

    // 5. 删除快递
    @GetMapping("/delete/{id}")
    public String deletePackage(@PathVariable Long id) {
        packageRepository.deleteById(id);
        return "redirect:/";
    }
}
