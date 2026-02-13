package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.util.DBUtil;

public class AuthorDao {

    // METHOD 1: Get Author using authorCode
    public AuthorBean getAuthor(int authorCode) {

        AuthorBean authorBean = null;

        String sql =
        "SELECT Author_code, Author_name, Contact_no " +
        "FROM Author_Tbl WHERE Author_code = ?";

        try {

            Connection con =
            DBUtil.getDBConnection();

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setInt(1, authorCode);

            ResultSet rs =
            ps.executeQuery();

            if(rs.next()) {

                authorBean =
                new AuthorBean();

                authorBean.setAuthorCode(
                rs.getInt("Author_code"));

                authorBean.setAuthorName(
                rs.getString("Author_name"));

                authorBean.setContactNo(
                rs.getString("Contact_no"));
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return authorBean;
    }



    // METHOD 2: Get Author using authorName (used during AddBook)
    public AuthorBean getAuthor(String authorName) {

        AuthorBean authorBean = null;

        String sql =
        "SELECT Author_code, Author_name, Contact_no " +
        "FROM Author_Tbl WHERE Author_name = ?";

        try {

            Connection con =
            DBUtil.getDBConnection();

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setString(1, authorName);

            ResultSet rs =
            ps.executeQuery();

            if(rs.next()) {

                authorBean =
                new AuthorBean();

                authorBean.setAuthorCode(
                rs.getInt("Author_code"));

                authorBean.setAuthorName(
                rs.getString("Author_name"));

                authorBean.setContactNo(
                rs.getString("Contact_no"));
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return authorBean;
    }
}


