package com.cognizant.librarymanagement.book;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String bookDashboard() {
        return "books/book-dashboard";
    }

    @GetMapping("/add")
    public String addBookPage(Model model) {
        model.addAttribute("book", new Book());
        return "books/add-book";
    }

    @PostMapping("/save")
    public String addBook(@ModelAttribute Book book) {
        bookService.addBook(book);
        return "redirect:/books/list";
    }

    @GetMapping("/list")
    public String getAllBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books/book-list";
    }

    @GetMapping("/search")
    public String searchPage() {
        return "books/search-book";
    }

    @PostMapping("/search")
    public String searchBooks(@RequestParam String title, Model model) {
        model.addAttribute("books", bookService.searchBooks(title));
        return "books/search-book";
    }

    @GetMapping("/details")
    public String detailsPage() {
        return "books/book-details";
    }

    @PostMapping("/details")
    public String getBookDetails(@RequestParam Integer bookId, Model model) {
        model.addAttribute("book", bookService.getBookDetails(bookId));
        return "books/book-details";
    }

    @GetMapping("/update")
    public String updatePage(Model model) {
        model.addAttribute("book", new Book());
        return "books/update-book";
    }

    @PostMapping("/update")
    public String updateBook(@ModelAttribute Book book) {
        bookService.updateBook(book.getBookId(), book);
        return "redirect:/books/list";
//        bghfhgjhckcmsc
    }
}
