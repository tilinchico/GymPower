package cl.duoc.gympower.dao;

import cl.duoc.gympower.conexion.ConexionOracle;
import cl.duoc.gympower.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public List<Cliente> listarTodos() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT rut_cliente, nombre_completo, telefono, correo, fecha_registro FROM CLIENTE ORDER BY nombre_completo";

        try (Connection conn = ConexionOracle.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setRutCliente(rs.getString("rut_cliente"));
                c.setNombreCompleto(rs.getString("nombre_completo"));
                c.setTelefono(rs.getString("telefono"));
                c.setCorreo(rs.getString("correo"));
                Date fecha = rs.getDate("fecha_registro");
                if (fecha != null) {
                    c.setFechaRegistro(fecha.toLocalDate());
                }
                lista.add(c);
            }
        }
        return lista;
    }

    public void insertar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO CLIENTE (rut_cliente, nombre_completo, telefono, correo) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionOracle.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cliente.getRutCliente().trim());
            ps.setString(2, cliente.getNombreCompleto().trim());
            ps.setString(3, cliente.getTelefono().trim());
            ps.setString(4, cliente.getCorreo().trim());
            ps.executeUpdate();
        }
    }
}