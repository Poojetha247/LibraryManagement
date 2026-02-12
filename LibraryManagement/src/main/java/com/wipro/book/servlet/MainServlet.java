package com.wipro.book.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        // Null safety check
        if(operation == null) {
            response.sendRedirect("Invalid.html");
            return;
        }

        // ADD BOOK OPERATION
        if("AddBook".equals(operation)) {

            String result = addBook(request);

            if("SUCCESS".equals(result)) {

                response.sendRedirect("Menu.html");

            }
            else if("INVALID".equals(result)) {

                response.sendRedirect("Invalid.html");

            }
            else if("FAILURE".equals(result)) {

                response.sendRedirect("Failure.html");

            }
        }

        // SEARCH BOOK OPERATION
        else if("Search".equals(operation)) {

            String isbn = request.getParameter("isbn");

            BookBean bookBean = viewBook(isbn);

            if(bookBean == null) {

                response.sendRedirect("Invalid.html");

            }
            else {

                HttpSession session = request.getSession();

                session.setAttribute("book", bookBean);

                RequestDispatcher rd =
                        request.getRequestDispatcher("ViewServlet");

                rd.forward(request, response);
            }
        }
    }


    // METHOD TO ADD BOOK
    public String addBook(HttpServletRequest request) {

        try {

            String isbn = request.getParameter("isbn");

            String bookName = request.getParameter("bookName");

            String bookType = request.getParameter("bookType");

            String cost = request.getParameter("cost");

            String authorName = request.getParameter("authorName");


            BookBean bookBean = new BookBean();

            AuthorBean authorBean = new AuthorBean();


            bookBean.setIsbn(isbn);

            bookBean.setBookName(bookName);

            bookBean.setBookType(bookType.charAt(0));

            bookBean.setCost(Float.parseFloat(cost));

            authorBean.setAuthorName(authorName);

            bookBean.setAuthor(authorBean);


            Administrator admin = new Administrator();

            String result = admin.addBook(bookBean);

            return result;

        }
        catch(Exception e) {

            e.printStackTrace();

            return "FAILURE";
        }
    }


    // METHOD TO VIEW BOOK
    public BookBean viewBook(String isbn) {

        Administrator admin = new Administrator();

        return admin.viewBook(isbn);
    }
}
