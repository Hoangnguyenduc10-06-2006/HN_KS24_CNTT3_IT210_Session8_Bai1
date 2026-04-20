package com.re.session8_bai1.model;

import jakarta.validation.constraints.NotBlank;

public class AddressDto {
    @NotBlank(message = "Tên người dùng không được thiếu")
    private String name;

    @NotBlank(message = "Địa chỉ không được thiếu")
    private String address;

    public AddressDto() {
    }

    public AddressDto(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
