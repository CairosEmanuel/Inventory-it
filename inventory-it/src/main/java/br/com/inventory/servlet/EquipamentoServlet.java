package br.com.inventory.servlet;

import br.com.inventory.dao.EquipamentoDAO;
import br.com.inventory.dao.LaboratorioDAO;
import br.com.inventory.modelo.Equipamento;
import br.com.inventory.modelo.Laboratorio;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = {"/equipamentos", "/novo-equipamento"})
public class EquipamentoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getServletPath();
        
        EquipamentoDAO equipDao = new EquipamentoDAO();
        LaboratorioDAO labDao = new LaboratorioDAO();
        
        if ("/novo-equipamento".equals(action)) {
            // Busca os laboratórios e direciona para o formulário de cadastro
            List<Laboratorio> laboratorios = labDao.listarTodos();
            request.setAttribute("laboratorios", laboratorios);
            request.getRequestDispatcher("/novo-equipamento.jsp").forward(request, response);
        } else {
            // Lista os equipamentos cadastrados e os laboratórios (caso necessário na listagem)
            List<Equipamento> equipamentos = equipDao.listarTodos();
            List<Laboratorio> laboratorios = labDao.listarTodos();
            
            request.setAttribute("equipamentos", equipamentos);
            request.setAttribute("laboratorios", laboratorios);
            request.getRequestDispatcher("/Equipamento.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String numeroSerie = request.getParameter("numeroSerie");
        String tipo = request.getParameter("tipo");
        String laboratorioIdStr = request.getParameter("laboratorioId");

        LaboratorioDAO labDao = new LaboratorioDAO();
        Laboratorio laboratorio = labDao.buscarPorId(Long.parseLong(laboratorioIdStr));

        Equipamento equipamento = new Equipamento();
        equipamento.setNumeroSerie(numeroSerie);
        equipamento.setTipo(tipo);
        equipamento.setLaboratorio(laboratorio);

        EquipamentoDAO equipDao = new EquipamentoDAO();
        equipDao.salvar(equipamento);

        response.sendRedirect("equipamentos");
    }
}