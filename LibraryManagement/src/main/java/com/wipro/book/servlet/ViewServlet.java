package com.wipro.book.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import com.wipro.book.bean.BookBean;

@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doPost(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession();
        BookBean bookBean = (BookBean) session.getAttribute("book");
        
        out.println("<html><head><title>Book Details</title></head><body>");
        if (bookBean != null && bookBean.getAuthor() != null) {
            out.println("<h2>Book Details</h2>");
            out.println("ISBN: " + bookBean.getIsbn() + "<br>");
            out.println("Book Title: " + bookBean.getBookName() + "<br>");
            out.println("Author: " + bookBean.getAuthor().getAuthorName() + "<br>");
            out.println("Contact: " + bookBean.getAuthor().getContactNo() + "<br>");
            out.println("Type: " + bookBean.getBookType() + "<br>");
            out.println("Cost: Rs. " + bookBean.getCost() + "<br>");
            out.println("<a href='Menu.html'>Back to Menu</a>");
        } else {
            out.println("<h2>No Book Found</h2>");
            out.println("<a href='Menu.html'>Back to Menu</a>");
        }
        out.println("</body></html>");
        out.close();
    }
}
