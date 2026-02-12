package com.wipro.book.service;

import com.wipro.book.bean.BookBean;
import com.wipro.book.bean.AuthorBean;
import com.wipro.book.dao.BookDao;
import com.wipro.book.dao.AuthorDao;

public class Administrator {

    public String addBook(BookBean book) {

        AuthorDao authorDao =
        new AuthorDao();

        AuthorBean author =
        authorDao.getAuthor(
        book.getAuthor().getAuthorName());

        if(author == null)
            return "INVALID";

        book.setAuthor(author);

        BookDao dao =
        new BookDao();

        int result =
        dao.CreateBook(book);

        if(result > 0)
            return "SUCCESS";

        else
            return "FAILURE";
    }

    public BookBean viewBook(String isbn) {

        return new BookDao()
        .fetchBook(isbn);
    }
}

