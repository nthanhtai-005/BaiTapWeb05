<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://www.opensymphony.com/sitemesh/decorator" prefix="decorator"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title><decorator:title default="My App"/></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="#">MyApp</a>
            <ul class="navbar-nav">
                <li class="nav-item"><a class="nav-link" href="/ProfileController">Profile</a></li>
                <li class="nav-item"><a class="nav-link" href="/LoginController?logout=true">Logout</a></li>
            </ul>
        </div>
    </nav>

    <div class="container mt-4">
        <decorator:body/>
    </div>
</body>
</html>
