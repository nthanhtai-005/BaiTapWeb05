package thanhtai.controllers;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

@WebServlet("/image/*")
public class ImageServlet extends HttpServlet {
	private static final String UPLOAD_DIR = "D:/upload/profile"; // root folder

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		String pathInfo = req.getPathInfo(); // /category/xxx.jpg or /profile/abc.jpg
		if (pathInfo == null || pathInfo.equals("/")) {
			resp.sendError(404);
			return;
		}

		// remove leading slash
		String relative = pathInfo.substring(1);
		File f = new File(UPLOAD_DIR, relative);
		if (!f.exists() || !f.isFile()) {
			resp.sendError(404);
			return;
		}

		String mime = getServletContext().getMimeType(f.getName());
		if (mime == null)
			mime = "application/octet-stream";
		resp.setContentType(mime);
		resp.setContentLengthLong(f.length());
		try (FileInputStream in = new FileInputStream(f); OutputStream out = resp.getOutputStream()) {
			in.transferTo(out);
		}
	}
}
