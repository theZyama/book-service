package telran.java58.book.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import telran.java58.book.model.Publisher;

import java.util.List;
import java.util.stream.Stream;

public interface PublisherRepository extends JpaRepository<Publisher, String> {

    Stream<Publisher> findDistinctByBooksAuthorsAuthorNameIgnoreCase(String authorName);
}
