package cl.duoc.gympower.dao;

import cl.duoc.gympower.conexion.ConexionOracle;
import cl.duoc.gympower.model.Plan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlanDAO {

    public List<Plan> listarTodos() throws SQLException {
        List<Plan> lista = new ArrayList<>();
        String sql = "SELECT id_plan, nombre_plan, categoria, valor_base, duracion_dias FROM PLAN ORDER BY id_plan";

        try (Connection conn = ConexionOracle.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Plan p = new Plan(
                        rs.getInt("id_plan"),
                        rs.getString("nombre_plan"),
                        rs.getString("categoria"),
                        rs.getInt("valor_base"),
                        rs.getInt("duracion_dias")
                );
                lista.add(p);
            }
        }
        return lista;
    }
}