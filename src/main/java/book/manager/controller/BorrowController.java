package book.manager.controller;

import book.manager.service.BookService;
import jakarta.annotation.Resource;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BorrowController {

    @Resource
    BookService bookService;

    @GetMapping({"/borrow", "/"})
    public String borrow(Model model) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        model.addAttribute("nickname", user.getUsername());
        model.addAttribute("borrow_list", bookService.selectAllUnreturnedBorrowDetail());
        model.addAttribute("book_count", bookService.countAllBooks());
        model.addAttribute("student_count", bookService.countAllStudents());
        return "borrow";
    }

    @GetMapping("/add-borrow")
    public String addBorrow(Model model) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        model.addAttribute("nickname", user.getUsername());
        model.addAttribute("book_list", bookService.selectAllBookAtAvailable());
        model.addAttribute("student_list", bookService.selectAllStudent());
        return "add-borrow";
    }

    @PostMapping("/add-borrow")
    public String addBorrow(String student,int book) {
        String operator = ((User) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
        bookService.insertBorrow(student, book, operator);
        return "redirect:/borrow";
    }

    @GetMapping("/return-book")
    public String returnBook(String id) {
        bookService.returnBook(id);
        return "redirect:/borrow";
    }

}
