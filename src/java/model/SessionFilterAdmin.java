package model;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;

@WebFilter(filterName = "SessionFilterAdmin", urlPatterns = {
    "/feature-register.html",
    "/others.html",
    "/product-register.html",
    "/admin-account.html",
    "/view-users.html",
    "/OrderHistory.html"
})
public class SessionFilterAdmin implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization not needed
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
    HttpServletResponse res = (HttpServletResponse) response;
    HttpSession session = req.getSession(false);

    // Prevent browser caching to avoid showing protected pages from cache
    res.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1.
    res.setHeader("Pragma", "no-cache"); // HTTP 1.0.
    res.setDateHeader("Expires", 0); // Proxies.

    if (session != null && session.getAttribute("admin") != null) {
        chain.doFilter(request, response);
    } else {
        res.sendRedirect("admin-sign-in.html");
    }
    }

    @Override
    public void destroy() {
        // No cleanup required
    }
}