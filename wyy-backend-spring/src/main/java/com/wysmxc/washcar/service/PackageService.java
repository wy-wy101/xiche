package com.wysmxc.washcar.service;

import com.wysmxc.washcar.dto.ApiResponse;
import com.wysmxc.washcar.dto.PackageDTO;
import com.wysmxc.washcar.repository.PackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PackageService {

    @Autowired
    private PackageRepository packageRepository;

    public ApiResponse<List<PackageDTO>> getAllPackages() {
        try {
            System.out.println("PackageService - Starting to get all packages");
            List<PackageDTO> packages = packageRepository.findAll()
                    .stream()
                    .map(PackageDTO::new)
                    .collect(Collectors.toList());
            System.out.println("PackageService - Found " + packages.size() + " packages");

            return new ApiResponse<>(true, "获取套餐信息成功", packages);

        } catch (Exception e) {
            System.err.println("PackageService - Error getting packages: " + e.getMessage());
            e.printStackTrace();
            return new ApiResponse<>(false, "获取套餐信息失败: " + e.getMessage());
        }
    }
}

