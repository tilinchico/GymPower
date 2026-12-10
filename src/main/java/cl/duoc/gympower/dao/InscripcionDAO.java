package cl.duoc.gympower.dao;

import cl.duoc.gympower.conexion.ConexionOracle;
import cl.duoc.gympower.model.Inscripcion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InscripcionDAO {

    public List<Inscripcion> listarTodas() throws SQLException {
        List<Inscripcion> lista = new ArrayList<>();
        String sql = """
                SELECT i.id_inscripcion, i.rut_cliente, c.nombre_completo,
                       i.id_plan, p.nombre_plan, p.categoria, p.valor_base,
                       i.fecha_inscripcion, i.estado, i.porcentaje_desc, i.valor_final
                FROM INSCRIPCION i
                JOIN CLIENTE c ON i.rut_cliente = c.rut_cliente
                JOIN PLAN p ON i.id_plan = p.id_plan
                ORDER BY i.id_inscripcion DESC
                """;

        try (Connection conn = ConexionOracle.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Inscripcion ins = new Inscripcion();
                ins.setIdInscripcion(rs.getInt("id_inscripcion"));
                ins.setRutCliente(rs.getString("rut_cliente"));
                ins.setNombreCliente(rs.getString("nombre_completo"));
                ins.setIdPlan(rs.getInt("id_plan"));
                ins.setNombrePlan(rs.getString("nombre_plan"));
                ins.setCategoriaPlan(rs.getString("categoria"));
                ins.setValorBase(rs.getInt("valor_base"));
                Date fecha = rs.getDate("fecha_inscripcion");
                if (fecha != null) {
                    ins.setFechaInscripcion(fecha.toLocalDate());
                }
                ins.setEstado(rs.getString("estado"));
                ins.setPorcentajeDesc(rs.getDouble("porcentaje_desc"));
                ins.setValorFinal(rs.getInt("valor_final"));
                lista.add(ins);
            }
        }
        return lista;
    }

    public int contarPlanesActivosCliente(String rutCliente) throws SQLException {
        String sql = "SELECT COUNT(*) FROM INSCRIPCION WHERE rut_cliente = ? AND estado = 'ACTIVO'";
        try (Connection conn = ConexionOracle.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rutCliente);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    public void insertar(Inscripcion ins) throws SQLException {
        String sql = """
                INSERT INTO INSCRIPCION (rut_cliente, id_plan, estado, porcentaje_desc, valor_final)
                VALUES (?, ?, ?, ?, ?)
                """;
        try (Connection conn = ConexionOracle.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ins.getRutCliente());
            ps.setInt(2, ins.getIdPlan());
            ps.setString(3, ins.getEstado());
            ps.setDouble(4, ins.getPorcentajeDesc());
            ps.setInt(5, ins.getValorFinal());
            ps.executeUpdate();
        }
    }

    public void actualizarEstado(int idInscripcion, String nuevoEstado) throws SQLException {
        String sql = "UPDATE INSCRIPCION SET estado = ? WHERE id_inscripcion = ?";
        try (Connection conn = ConexionOracle.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setInt(2, idInscripcion);
            ps.executeUpdate();
        }
    }

    public void eliminar(int idInscripcion) throws SQLException {
        String sql = "DELETE FROM INSCRIPCION WHERE id_inscripcion = ?";
        try (Connection conn = ConexionOracle.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idInscripcion);
            ps.executeUpdate();
        }
    }
}