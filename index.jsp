
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Movie Booking</title>
    <link rel="stylesheet" href="style.css">
</head>

<body>

<header>
    <h1>BOOK<span>MYMOVIE</span></h1>

    <nav>
        <a href="#">Home</a>
        <a href="#movies">Movies</a>
        <a href="#">Contact</a>
    </nav>
</header>

<section class="hero">
    <h2>Welcome to Movie Booking</h2>
    <p>Book your favourite movies online!</p>
    <a href="#movies" class="btn">Explore Movies</a>
</section>

<section id="movies">

    <h2>Now Showing</h2>

    <div class="movie-container">

        <c:forEach var="movie" items="${movies}">

            <div class="movie-card">

                <img src="${movie.image}" alt="${movie.name}">

                <h3><c:out value="${movie.name}"/></h3>

                <p>${movie.genre}</p>

                <p>Language: ${movie.language}</p>

                <h4>Ticket Price: ₹${movie.price}</h4>

                <form action="booking.jsp" method="get">
                    <input type="hidden"
                           name="movieId"
                           value="${movie.id}">

                    <button type="submit">Book Tickets</button>
                </form>

            </div>

        </c:forEach>

    </div>

</section>

<footer>
    <p>© 2026 BookMyMovie. All Rights Reserved.</p>
</footer>

</body>
</html>
