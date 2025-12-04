package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.repository.jpa.JpaSpecificationRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface BookRepository extends JpaSpecificationRepository<Book, Long> {
    List<Book> findAllByAuthor_Id(Long authorId);
    List<Book> findByTitleContainingIgnoreCaseAndAverageRatingGreaterThanEqual(
            String text, Double rating);
    List<Book> findByAuthor_NameContainingIgnoreCase(String authorName);
}
