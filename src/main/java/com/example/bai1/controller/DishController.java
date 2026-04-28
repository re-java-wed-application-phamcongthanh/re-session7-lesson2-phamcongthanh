package com.example.bai1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Arrays;
import java.util.List;

@Controller
public class DishController {

    /**
     * GIẢI PHÁP: Sử dụng Method-level @ModelAttribute
     * Spring sẽ TỰ ĐỘNG gọi hàm này TRƯỚC mọi hàm @RequestMapping / @GetMapping / @PostMapping khác trong Controller.
     * Danh sách trả về sẽ tự động được thêm vào Model với key là "categories".
     * Nhờ đó, ta chỉ cần viết logic lấy danh sách "Nhóm món ăn" ở ĐÂY DUY NHẤT 1 LẦN.
     */
    @ModelAttribute("categories")
    public List<String> populateCategories() {
        // Giả lập việc gọi service/repository để lấy dữ liệu từ DB
        return Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    // ----------------------------------------------------------------------
    // Các hàm xử lý giao diện giờ đây RẤT SẠCH, không còn bị lặp code nữa
    // ----------------------------------------------------------------------

    @GetMapping("/dish/add")
    public String showAddPage(Model model) {
        // Không cần dòng này nữa: model.addAttribute("categories", getCategories());
        return "add-dish"; 
    }

    @GetMapping("/dish/edit")
    public String showEditPage(Model model) {
        return "edit-dish";
    }

    @GetMapping("/dish/search")
    public String showSearchPage(Model model) {
        return "search-dish";
    }
}
