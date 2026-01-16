/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.utils;

import java.util.regex.Pattern;

/**
 * Lớp kiểm tra dữ liệu đầu vào
 * 
 * @author admin
 */
public class Validator {

    // Pattern cho email
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    // Pattern cho số điện thoại Việt Nam
    private static final Pattern PHONE_PATTERN = Pattern.compile(
            "^(0|\\+84)(3|5|7|8|9)[0-9]{8}$");

    /**
     * Kiểm tra chuỗi rỗng hoặc null
     * 
     * @param str chuỗi cần kiểm tra
     * @return true nếu rỗng hoặc null
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Kiểm tra email hợp lệ
     * 
     * @param email email cần kiểm tra
     * @return true nếu email hợp lệ
     */
    public static boolean isValidEmail(String email) {
        if (isEmpty(email)) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Kiểm tra số điện thoại hợp lệ
     * 
     * @param phone số điện thoại cần kiểm tra
     * @return true nếu số điện thoại hợp lệ
     */
    public static boolean isValidPhone(String phone) {
        if (isEmpty(phone)) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * Kiểm tra độ dài mật khẩu
     * 
     * @param password  mật khẩu cần kiểm tra
     * @param minLength độ dài tối thiểu
     * @return true nếu mật khẩu đủ độ dài
     */
    public static boolean isValidPassword(String password, int minLength) {
        if (isEmpty(password)) {
            return false;
        }
        return password.length() >= minLength;
    }

    /**
     * Kiểm tra tên đăng nhập hợp lệ (chỉ chứa chữ, số và dấu gạch dưới)
     * 
     * @param username tên đăng nhập cần kiểm tra
     * @return true nếu tên đăng nhập hợp lệ
     */
    public static boolean isValidUsername(String username) {
        if (isEmpty(username)) {
            return false;
        }
        return username.matches("^[a-zA-Z0-9_]{3,50}$");
    }

    /**
     * Kiểm tra hai mật khẩu có khớp nhau không
     * 
     * @param password        mật khẩu
     * @param confirmPassword xác nhận mật khẩu
     * @return true nếu khớp
     */
    public static boolean isPasswordMatch(String password, String confirmPassword) {
        if (isEmpty(password) || isEmpty(confirmPassword)) {
            return false;
        }
        return password.equals(confirmPassword);
    }

    /**
     * Kiểm tra độ dài chuỗi trong khoảng cho phép
     * 
     * @param str       chuỗi cần kiểm tra
     * @param minLength độ dài tối thiểu
     * @param maxLength độ dài tối đa
     * @return true nếu trong khoảng cho phép
     */
    public static boolean isValidLength(String str, int minLength, int maxLength) {
        if (isEmpty(str)) {
            return false;
        }
        int length = str.trim().length();
        return length >= minLength && length <= maxLength;
    }
}
