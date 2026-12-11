package cl.duoc.gympower.repository;

import cl.duoc.gympower.model.Cliente;
import cl.duoc.gympower.model.Inscripcion;
import cl.duoc.gympower.model.Plan;
import java.sql.SQLException;
import java.util.List;

public interface IGymRepository {
    List<Cliente> obtenerClientes() throws SQLException;
    void registrarCliente(Cliente cliente) throws SQLException;
    List<Plan> obtenerPlanes() throws SQLException;
    List<Inscripcion> obtenerInscripciones() throws SQLException;
    Inscripcion registrarInscripcionConReglaR4(Cliente cliente, Plan plan) throws SQLException;
    void cambiarEstadoInscripcion(int idInscripcion, String nuevoEstado) throws SQLException;
    void eliminarInscripcion(int idInscripcion) throws SQLException;
}