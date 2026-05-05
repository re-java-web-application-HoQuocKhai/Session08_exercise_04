package com.ecommerce.exercise_04.DTO;

import com.ecommerce.exercise_04.annotation.FieldsValueMatch;

import jakarta.validation.constraints.NotBlank;

@FieldsValueMatch(
        field = "password",
        fieldMatch = "confirmPassword",
        message = "Mật khẩu xác nhận không khớp!"
)
public class UserRegisterDto {

    @NotBlank(message = "Tên đăng nhập không được để trống")
    private String username;

    @NotBlank(message = "Mật khẩu không được để trống")
    private String password;

    private String confirmPassword;

    // Getters and Setters

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}
