package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.util.DBUtil;

public class AuthorDao {

    public AuthorBean getAuthor(String authorName) {

        AuthorBean author = null;

        String sql =
        "SELECT * FROM Author_Tbl WHERE Author_name=?";

        try {

            Connection con = DBUtil.getDBConnection();

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setString(1, authorName);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                author = new AuthorBean();

                author.setAuthorCode(
                rs.getInt("Author_code"));

                author.setAuthorName(
                rs.getString("Author_name"));

                author.setContactNo(
                rs.getString("Contact_no"));
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return author;
    }
}

