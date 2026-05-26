package org.example.it211ss2.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/genie")
public class GenieController {

    private static int wishCount = 0;
    private static final int MAX_WISHES = 3;
    private static final List<String> wishHistory = new ArrayList<>();

    // Lớp mô tả Exception tùy chỉnh
    public static class OutOfWishesException extends RuntimeException {
        public OutOfWishesException(String message) { super(message); }
    }

    // 1. Endpoint 1: Ban cho một vật phẩm (POST)
    @PostMapping("/items")
    public ResponseEntity<String> grantItemWish(@RequestBody String item) {
        checkWishesLimit();
        if(item == null || item.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Điều ước không hợp lệ: Vật phẩm không được để trống.");
        }
        wishCount++;
        String result = "Thần đèn đã ban cho bạn: " + item;
        wishHistory.add(LocalDateTime.now() + " - THÀNH CÔNG - " + result);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    // 2. Endpoint 2: Thay đổi trạng thái thời tiết (PUT)
    @PutMapping("/weather")
    public ResponseEntity<String> changeWeatherWish(@RequestParam String type) {
        checkWishesLimit();
        wishCount++;
        String result = "Thần đèn đã đổi thời tiết thành: " + type;
        wishHistory.add(LocalDateTime.now() + " - THÀNH CÔNG - " + result);
        return ResponseEntity.ok(result);
    }

    // 3. Endpoint 3: Lấy thông điệp ngẫu nhiên (GET)
    @GetMapping("/wisdom")
    public ResponseEntity<String> getWisdomWish() {
        checkWishesLimit();
        wishCount++;
        String result = "Thần đèn nói: Hãy code bằng cái đầu lạnh và trái tim nóng.";
        wishHistory.add(LocalDateTime.now() + " - THÀNH CÔNG - Xin lời khuyên");
        return ResponseEntity.ok(result);
    }

    // API Lịch sử
    @GetMapping("/history")
    public ResponseEntity<List<String>> getHistory() {
        return ResponseEntity.ok(wishHistory);
    }

    private void checkWishesLimit() {
        if (wishCount >= MAX_WISHES) {
            wishHistory.add(LocalDateTime.now() + " - TỪ CHỐI - Đã hết 3 lượt ước.");
            throw new OutOfWishesException("Thần đèn đã hết lượt ước!");
        }
    }
}

// Global Exception Handler
@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(GenieController.OutOfWishesException.class)
    public ResponseEntity<ErrorResponse> handleOutOfWishes(GenieController.OutOfWishesException ex) {
        ErrorResponse error = new ErrorResponse(HttpStatus.FORBIDDEN.value(), ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

    static class ErrorResponse {
        private int status; private String message;
        public ErrorResponse(int status, String message) { this.status = status; this.message = message; }
        public int getStatus() { return status; }
        public String getMessage() { return message; }
    }
}
