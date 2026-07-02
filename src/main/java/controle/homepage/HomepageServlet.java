package controle.homepage;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import modelo.produto.Produto;
import modelo.produto.ProdutoDAO;

public class HomepageServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Produto> produtos = new ProdutoDAO().obterEstoque();
        request.setAttribute("produtos", produtos);
        RequestDispatcher requestDispatcher = request.getRequestDispatcher("/WEB-INF/jsp/homepage.jsp");
        requestDispatcher.forward(request, response);
    }

}