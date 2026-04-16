package org.example.bai4.controller;

import org.example.bai4.dto.SellerDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import jakarta.servlet.http.HttpSession;

@Controller
@SessionAttributes("sellerDto")   // ← Quan trọng: giữ dữ liệu xuyên suốt 3 bước
@RequestMapping("/seller/register")
public class SellerRegistrationController {

    // ==================== BƯỚC 1 ====================
    @GetMapping("/step1")
    public String showStep1(Model model) {
        model.addAttribute("sellerDto", new SellerDto());  // Khởi tạo lần đầu
        return "seller/step1";
    }

    @PostMapping("/step1")
    public String processStep1(@ModelAttribute("sellerDto") SellerDto sellerDto) {
        return "redirect:/seller/register/step2";
    }

    // ==================== BƯỚC 2 ====================
    @GetMapping("/step2")
    public String showStep2() {
        return "seller/step2";   // Dữ liệu tự động lấy từ Session
    }

    @PostMapping("/step2")
    public String processStep2(@ModelAttribute("sellerDto") SellerDto sellerDto) {
        return "redirect:/seller/register/step3";
    }

    // ==================== BƯỚC 3 ====================
    @GetMapping("/step3")
    public String showStep3() {
        return "seller/step3";   // Dữ liệu tự động lấy từ Session
    }

    @PostMapping("/step3")
    public String processStep3(@ModelAttribute("sellerDto") SellerDto sellerDto,
                               SessionStatus sessionStatus) {   // ← Dọn bộ nhớ

        // 1. Lưu vào Database (chỉ lưu 1 lần ở bước cuối)
        // sellerService.registerNewSeller(sellerDto);

        // 2. DỌN DẸP BỘ NHỚ – Giải quyết triệt để bẫy tràn RAM
        sessionStatus.setComplete();   // Xóa hoàn toàn "sellerDto" khỏi Session

        return "redirect:/seller/success";
    }

    // (Tùy chọn) API hủy đăng ký giữa chừng để dọn session
    @GetMapping("/cancel")
    public String cancelRegistration(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
        return "redirect:/";
    }
}

//Phần 1 – Phân tích & Đề xuất đa giải pháp
//Giải pháp 1: Dùng thẻ <input type="hidden"> của HTML (Thymeleaf)
//Toàn bộ dữ liệu từ Bước 1 được “đẩy” sang Bước 2 và Bước 3 dưới dạng các trường ẩn (type="hidden"). Mỗi form submit sẽ mang theo toàn bộ dữ liệu cũ + dữ liệu mới của bước hiện tại.
//Giải pháp 2: Dùng Annotation @SessionAttributes trên Controller (Spring)
//Spring tự động lưu toàn bộ object SellerDto vào HttpSession của người dùng. Dữ liệu sống trên server, các bước chỉ cần @ModelAttribute("sellerDto") là tự động lấy được dữ liệu từ session mà không cần truyền hidden field.
