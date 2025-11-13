<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<%@ taglib prefix="form"   uri="http://www.springframework.org/tags/form"%>

<%@ taglib prefix="c"      uri="http://java.sun.com/jsp/jstl/core" %>

<%@ taglib prefix="sec"
uri="http://www.springframework.org/security/tags"%> <!-- taglib de securité -->
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>home</h1>



<sec:authorize access="isAuthenticated()"> <!-- jibneha mil cours Si on veut afficher le nom de l’utilisateur connecté et aussi avoir un lien de déconnexion :-->
Bienvenue <sec:authentication property="name"/>
(<a href=
"<c:url value="/logout" />">Logout</a>)
</sec:authorize>

<sec:authorize access="hasRole('ADMIN')">
</sec:authorize> <!-- Si on veut limiter l’affichage des éléments que pour des rôles spécifiques -->
<a href="add"> ajouter</a>
</body>
</html>