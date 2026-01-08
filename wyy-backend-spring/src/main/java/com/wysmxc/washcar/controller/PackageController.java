package com.wysmxc.washcar.controller;

import com.wysmxc.washcar.dto.ApiResponse;
import com.wysmxc.washcar.dto.PackageDTO;
import com.wysmxc.washcar.service.PackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PackageController {

    @Autowired
    private PackageService packageService;

    @GetMapping("/packages")
    public ResponseEntity<ApiResponse<List<PackageDTO>>> getPackages() {
        ApiResponse<List<PackageDTO>> response = packageService.getAllPackages();
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
}







