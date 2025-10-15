package com.bookApplication.BookApplication.repository;

import com.bookApplication.BookApplication.entity.Book;
import org.hibernate.boot.archive.internal.JarProtocolArchiveDescriptor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Integer> {

    public Book findBookByTitle(String Title);

}
