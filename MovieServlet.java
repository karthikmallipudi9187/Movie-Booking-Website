
package com.moviebooking;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/")
public class MovieServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie(
            1, "Avengers Endgame", "Action",
            "English", 250,
            "https://image.tmdb.org/t/p/w500/or06FN3Dka5tukK1e9sl16pB3iy.jpg"
        ));

        movies.add(new Movie(
            2, "RRR", "Action / Drama",
            "Telugu", 200,
            "https://image.tmdb.org/t/p/w500/nEufeZlyAOLqO2brrs0yeF1lgXO.jpg"
        ));

        movies.add(new Movie(
            3, "KGF Chapter 2", "Action",
            "Kannada", 220,
            "https://image.tmdb.org/t/p/w500/khNVygolU0TxLIDWff5tQlAhZ23.jpg"
        ));

        movies.add(new Movie(
            4, "Jawan", "Action / Thriller",
            "Hindi", 180,
            "https://image.tmdb.org/t/p/w500/jFt1gS4BGHlK8xt76Y81Alp4dbt.jpg"
        ));

        request.setAttribute("movies", movies);

        request.getRequestDispatcher("/index.jsp")
               .forward(request, response);
    }
}
