package com.edu.controller;

import com.edu.model.dto.AddressDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(
            @Valid @RequestBody AddressDTO addressDto
            //thêm @Valid để sử dụng validation
    ) {
        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}