package com.edu.model.dto;

import jakarta.validation.constraints.NotBlank;
//dùng NotBlank thay vì NotNull

public class AddressDTO {
    @NotBlank(message = "Tên người nhận không được để trống")
    //@NotNull thanành @NotBlank
    private String receiverName;

    @NotBlank(message = "Địa chỉ không được để trống")
    //@NotNull thành @NotBlank
    private String detailedAddress;
}