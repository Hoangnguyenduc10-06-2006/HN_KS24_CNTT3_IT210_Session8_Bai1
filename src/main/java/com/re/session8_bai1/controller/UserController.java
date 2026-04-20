package com.re.session8_bai1.controller;

import com.re.session8_bai1.model.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> update(@Valid @RequestBody  AddressDto addressDto){


        return ResponseEntity.ok("Cập nhật địa chỉ thành công");
    }
}
