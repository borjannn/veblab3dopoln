package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.service.AuthorService;
import mk.ukim.finki.wp.lab.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @GetMapping("/edit/{bookId}")
    public String formEditBook(@PathVariable Long bookId,
                               Model model){
        model.addAttribute("book", bookService.getBookById(bookId));
        model.addAttribute("authors", authorService.findAll());
        return "book-form";
    }

    @PostMapping("/edit/{bookId}")
    public String editBook(@PathVariable Long bookId,
                           @RequestParam String title,
                           @RequestParam String genre,
                           @RequestParam Double averageRating,
                           @RequestParam Long authorId){
        bookService.update(bookId, title, genre, averageRating, authorId);
        return "redirect:/books";
    }

    @GetMapping("/add")
    public String formSaveBook(Model model){
        model.addAttribute("authors", authorService.findAll());
        return "book-form";
    }

    @PostMapping("/add")
    public String saveBook(@RequestParam String title,
                           @RequestParam String genre,
                           @RequestParam Double averageRating,
                           @RequestParam Long authorId){
        bookService.create(title, genre, averageRating, authorId);
        return "redirect:/books";
    }

    @PostMapping("/delete/{bookId}")
    public String deleteBook(@PathVariable Long bookId){
        bookService.delete(bookId);
        return "redirect:/books";
    }
    //title genre avrage
    @GetMapping("")
    public String getBooksPage(
            @RequestParam(required = false) String error,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) Double average,
            Model model
    ){
//        if(author!=null){
//            model.addAttribute("books", bookService.booksByAuthor(author));
//            model.addAttribute("authorSearch", author);
//
//        }
//        else{
//            model.addAttribute("books", bookService.listAll());
//        }
//        model.addAttribute("authors", authorService.findAll());

        List<Book> books=bookService.find(title,genre,average,authorService.findByName(author));
        model.addAttribute("books",books);

        model.addAttribute("title", title);
        model.addAttribute("author", author);
        model.addAttribute("genre", genre);
        model.addAttribute("average", average);

        model.addAttribute("authors", authorService.findAll());

        return "listBooks";
    }

}
