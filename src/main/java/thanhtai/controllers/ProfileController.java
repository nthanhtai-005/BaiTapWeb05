package thanhtai.controllers;

import java.io.File;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import thanhtai.dao.UserDao;
import thanhtai.dao.impl.UserDaoImpl;
import thanhtai.entity.User;

@WebServlet("/profile")
@MultipartConfig
public class ProfileController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	UserDao userDao = new UserDaoImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		User currentUser = (User) session.getAttribute("user"); // lấy user trong session

		if (currentUser != null) {
			User u = userDao.findById(currentUser.getId());
			req.setAttribute("user", u);
			req.getRequestDispatcher("/views/user/profile.jsp").forward(req, resp);
		} else {
			resp.sendRedirect("login");
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		User currentUser = (User) session.getAttribute("user");

		if (currentUser != null) {
			String fullname = req.getParameter("fullname");
			String phone = req.getParameter("phone");

			// Upload file ảnh
			Part part = req.getPart("image");
			String fileName = null;
			if (part != null && part.getSize() > 0) {
				fileName = System.currentTimeMillis() + "_" + part.getSubmittedFileName();
				String uploadPath = getServletContext().getRealPath("/uploads");
				File uploadDir = new File(uploadPath);
				if (!uploadDir.exists())
					uploadDir.mkdir();
				part.write(uploadPath + File.separator + fileName);
			}

			// Update user
			User u = userDao.findById(currentUser.getId());
			u.setFullname(fullname);
			u.setPhone(phone);
			if (fileName != null) {
				u.setImage(fileName);
			}
			userDao.update(u);

			session.setAttribute("user", u); // cập nhật lại session
			resp.sendRedirect("profile");
		} else {
			resp.sendRedirect("login");
		}
	}
}
