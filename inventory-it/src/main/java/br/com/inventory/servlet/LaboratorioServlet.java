

// --- src/main/java/br/com/inventory/servlet/LaboratoriosServlet.java ---
package br.com.inventory.servlet;

import br.com.inventory.dao.LaboratorioDAO;
import br.com.inventory.modelo.Laboratorio;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/laboratorios")
public class LaboratorioServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        LaboratorioDAO dao = new LaboratorioDAO();
        List<Laboratorio> lista = dao.listarTodos();
        
        request.setAttribute("laboratorios", lista);
        request.getRequestDispatcher("/laboratorio.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String nome = request.getParameter("nome");
        String bloco = request.getParameter("bloco");

        Laboratorio lab = new Laboratorio();
        lab.setNome(nome);
        lab.setBloco(bloco);

        LaboratorioDAO dao = new LaboratorioDAO();
        dao.salvar(lab);

        response.sendRedirect("laboratorios");
    }
}