package Noob.Developers.quickaid_backend.filter;

import Noob.Developers.quickaid_backend.service.JwtUtil;
import Noob.Developers.quickaid_backend.service.TokenBlockListService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    UserDetailsService userDetailsService;
    @Autowired
    TokenBlockListService blockListService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String token;
        String path = request.getServletPath();
        String header = request.getHeader("Authorization");
        if(header != null && header.startsWith("Bearer ")){
            token =  header.substring(7);
            if(blockListService.isBlacklisted(token)){
                throw new RuntimeException("Token is logout");
            }
        }
        // if swagger request aaye you should allow

        String pathURI = request.getRequestURI();

        if (pathURI.startsWith("/swagger-ui")
                || pathURI.startsWith("/v3/api-docs")
                || pathURI.equals("/error")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 1️⃣ Skip public APIs
        // IF API is public then don't need to check api
        if (path.startsWith("/public")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2️⃣ Allow preflight
        // (if request is preflight then send them forward without checking)

        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            filterChain.doFilter(request, response);
            return;
        }



        String authorizationHeader = request.getHeader("Authorization");
        String userName = null;
        String jwt = null;

        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            jwt = authorizationHeader.substring(7);
            userName = jwtUtil.extractUsername(jwt);
        }

        if (userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(userName);

            if (jwtUtil.validateToken(jwt, userDetails.getUsername())) {
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );
                auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        // 3️⃣ MOST IMPORTANT LINE
        filterChain.doFilter(request, response);
    }

}
