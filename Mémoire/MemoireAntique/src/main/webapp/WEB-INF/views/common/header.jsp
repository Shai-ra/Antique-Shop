<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" import="model.User" %>
<%
    String ctx = request.getContextPath();
    User loggedUser = (User) session.getAttribute("loggedUser");
    Object cartCountObj = session.getAttribute("cartCount");
    int cartCount = cartCountObj == null ? 0 : Integer.parseInt(String.valueOf(cartCountObj));
    String success = (String) session.getAttribute("success");
    String flashError = (String) session.getAttribute("error");
    String requestError = (String) request.getAttribute("error");
    session.removeAttribute("success");
    session.removeAttribute("error");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= request.getAttribute("pageTitle") == null ? "Mémoire Antique" : request.getAttribute("pageTitle") + " | Mémoire Antique" %></title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Noto+Serif:ital,wght@0,400;0,700;1,400&family=Newsreader:ital,wght@0,400;0,600;1,400&family=Work+Sans:wght@400;500;600&family=Great+Vibes&family=Bodoni+Moda:ital,wght@0,400;0,700;1,400&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="<%= ctx %>/assets/css/style.css">
    <script>const CTX = '<%= ctx %>';</script>
    <script defer src="<%= ctx %>/assets/js/main.js"></script>
</head>
<body>
<header class="site-header">
    <a class="brand" href="<%= ctx %>/home">
        <img src="<%= ctx %>/assets/images/logo_user.png" alt="Mémoire Antique Logo" class="navbar-logo">
        <span>
            <strong>Mémoire Antique</strong>
            <small>Curators of Timeless Heritage</small>
        </span>
    </a>
    <nav class="main-nav" aria-label="Primary navigation">
        <a href="<%= ctx %>/home">Home</a>
        <a href="<%= ctx %>/shop">Shop</a>
        <a href="<%= ctx %>/about">About</a>
        <a href="<%= ctx %>/contact">Contact</a>
        <% if (loggedUser != null && ("staff".equals(loggedUser.getRole()) || "admin".equals(loggedUser.getRole()))) { %>
            <a href="<%= ctx %>/staff/dashboard">Staff</a>
        <% } %>
        <% if (loggedUser != null && "admin".equals(loggedUser.getRole())) { %>
            <a href="<%= ctx %>/admin/dashboard">Admin</a>
        <% } %>
    </nav>
    <div class="header-actions">
        <form class="mini-search" action="<%= ctx %>/shop" method="get">
            <input name="q" aria-label="Search catalogue" placeholder="Search catalogue">
            <button type="submit" title="Search">⌕</button>
        </form>
        <% if (loggedUser == null) { %>
            <a class="ghost-link" href="<%= ctx %>/login">Login</a>
        <% } else { %>
            <a class="icon-link" href="<%= ctx %>/customer/wishlist" title="Wishlist">♡</a>
            <a class="icon-link badge-link" href="<%= ctx %>/cart" title="Cart">⌾<span><%= cartCount %></span></a>
            <a class="account-link" href="<%= ctx %>/customer/dashboard"><%= loggedUser.getFullName() %></a>
            <a class="ghost-link" href="<%= ctx %>/logout">Logout</a>
        <% } %>
    </div>
</header>
<main>
    <% if (success != null) { %>
        <div class="alert alert-success"><%= success %></div>
    <% } %>
    <% if (flashError != null || requestError != null) { %>
        <div class="alert alert-error"><%= flashError != null ? flashError : requestError %></div>
    <% } %>
