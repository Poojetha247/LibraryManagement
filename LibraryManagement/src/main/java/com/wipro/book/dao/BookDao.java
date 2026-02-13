package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;

public class BookDao {

    // METHOD TO INSERT BOOK
    public int CreateBook(BookBean bookBean) {

        int result = 0;

        String sql =
        "INSERT INTO Book_tbl " +
        "(ISBN, Book_title, Author_code, Book_type, Book_cost) " +
        "VALUES (?, ?, ?, ?, ?)";

        try {

            Connection con =
            DBUtil.getDBConnection();

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setString(1,
            bookBean.getIsbn());

            ps.setString(2,
            bookBean.getBookName());

            ps.setInt(3,
            bookBean.getAuthor().getAuthorCode());

            ps.setString(4,
            String.valueOf(bookBean.getBookType()));

            ps.setFloat(5,
            bookBean.getCost());

            result =
            ps.executeUpdate();

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return result;
    }


    // METHOD TO FETCH BOOK WITH AUTHOR DETAILS
    public BookBean fetchBook(String isbn) {

        BookBean bookBean = null;

        String sql =
        "SELECT * FROM Book_tbl WHERE ISBN=?";

        try {

            Connection con =
            DBUtil.getDBConnection();

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setString(1, isbn);

            ResultSet rs =
            ps.executeQuery();

            if(rs.next()) {

                bookBean =
                new BookBean();

                bookBean.setIsbn(
                rs.getString("ISBN"));

                bookBean.setBookName(
                rs.getString("Book_title"));

                int authorCode =
                rs.getInt("Author_code");

                // IMPORTANT: fetch author details
                AuthorDao authorDao =
                new AuthorDao();

                AuthorBean authorBean =
                authorDao.getAuthor(authorCode);

                bookBean.setAuthor(authorBean);

                bookBean.setBookType(
                rs.getString("Book_type").charAt(0));

                bookBean.setCost(
                rs.getFloat("Book_cost"));
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return bookBean;
    }
}

