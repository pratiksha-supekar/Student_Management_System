package com.app;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.entity.Student;
import com.util.JDBCConnector;

@WebServlet(urlPatterns = "/delete")
public class DeleteStudentServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		// getting userid from url

		int sid = Integer.parseInt(req.getParameter("id"));
		Connection connection = null;
		PreparedStatement statement = null;
		Student s = null;

		try {

			connection = JDBCConnector.getConnection();

			String query = "select * from student where id=?";
			statement = connection.prepareStatement(query);
			statement.setInt(1, sid);

			ResultSet resultSet = statement.executeQuery();

			while (resultSet.next()) {
				int id = resultSet.getInt("id");
				String name = resultSet.getString("name");
				double marks = resultSet.getDouble("marks");
				int rollNum = resultSet.getInt("rollNum");
				s = new Student(id, name, marks, rollNum);
			}
			System.out.println(s);

		} catch (Exception e) {
			System.out.println("There is a problem while feteching data from database");
		} finally {
			try {
				statement.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		if (s != null) {
			req.setAttribute("obj", s);
		}

		RequestDispatcher rd = req.getRequestDispatcher("delete.jsp");
		rd.forward(req, resp);

	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int sid = Integer.parseInt(req.getParameter("id"));
		try {

			Connection connection = JDBCConnector.getConnection();

			PreparedStatement preparedStatement = connection.prepareStatement("Delete from student where id=?");
			preparedStatement.setInt(1, sid);

			int row = preparedStatement.executeUpdate();
			if (row > 0) {
				System.out.println("Data deleted successfully!!!");
			} else {
				System.out.println("Something wents wrong data is not deleted!!!");

			}
			preparedStatement.close();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("There is a Problem in Deleting onject");

		}

		resp.sendRedirect("list");

	}

}
