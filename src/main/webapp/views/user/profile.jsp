<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
    <title>Profile</title>
    <link rel="stylesheet" 
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" />
</head>
<body class="bg-light">
    <div class="container d-flex justify-content-center align-items-center" style="min-height:100vh;">
        <div class="card shadow-lg rounded-4" style="max-width: 600px; width:100%;">
            <div class="card-header bg-primary text-white text-center rounded-top-4">
                <h3 class="mb-0">My Profile</h3>
            </div>
            <div class="card-body p-4">
                <form method="post" enctype="multipart/form-data">
                    <!-- Avatar -->
                    <div class="text-center mb-4">
                        <c:if test="${not empty user.image}">
                            <img src="${pageContext.request.contextPath}/uploads/${user.image}"
                                 class="rounded-circle shadow-sm"
                                 style="width:120px; height:120px; object-fit:cover;" />
                        </c:if>
                        <c:if test="${empty user.image}">
                            <img src="https://via.placeholder.com/120x120.png?text=Avatar"
                                 class="rounded-circle shadow-sm"
                                 style="width:120px; height:120px; object-fit:cover;" />
                        </c:if>
                    </div>

                    <!-- Fullname -->
                    <div class="mb-3">
                        <label class="form-label fw-bold">Full Name</label>
                        <input type="text" name="fullname" 
                               value="${user.fullname}" 
                               class="form-control rounded-3 shadow-sm" />
                    </div>

                    <!-- Phone -->
                    <div class="mb-3">
                        <label class="form-label fw-bold">Phone</label>
                        <input type="text" name="phone" 
                               value="${user.phone}" 
                               class="form-control rounded-3 shadow-sm" />
                    </div>

                    <!-- Upload Image -->
                    <div class="mb-3">
                        <label class="form-label fw-bold">Upload New Image</label>
                        <input type="file" name="image" class="form-control rounded-3 shadow-sm" />
                    </div>

                    <!-- Submit -->
                    <div class="d-grid">
                        <button type="submit" class="btn btn-primary btn-lg rounded-3 shadow-sm">
                            <i class="bi bi-save"></i> Update Profile
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <!-- Bootstrap Icons -->
    <link rel="stylesheet" 
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
</body>
</html>
