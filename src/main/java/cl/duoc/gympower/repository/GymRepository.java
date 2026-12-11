package cl.duoc.gympower.repository;

import cl.duoc.gympower.dao.ClienteDAO;
import cl.duoc.gympower.dao.InscripcionDAO;
import cl.duoc.gympower.dao.PlanDAO;
import cl.duoc.gympower.model.Cliente;
import cl.duoc.gympower.model.Inscripcion;
import cl.duoc.gympower.model.Plan;

import java.sql.SQLException;
import java.util.List;

public class GymRepository {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final PlanDAO planDAO = new PlanDAO();
    private final InscripcionDAO inscripcionDAO = new InscripcionDAO();

    public List<Cliente> obtenerClientes() throws SQLException {
        return clienteDAO.listarTodos();
    }

    public void registrarCliente(Cliente cliente) throws SQLException {
        if (cliente.getRutCliente() == null || cliente.getRutCliente().isBlank() ||
                cliente.getNombreCompleto() == null || cliente.getNombreCompleto().isBlank() ||
                cliente.getTelefono() == null || cliente.getTelefono().isBlank() ||
                cliente.getCorreo() == null || cliente.getCorreo().isBlank()) {
            throw new IllegalArgumentException("Todos los campos del cliente son obligatorios.");
        }
        clienteDAO.insertar(cliente);
    }

    public List<Plan> obtenerPlanes() throws SQLException {
        return planDAO.listarTodos();
    }

    public List<Inscripcion> obtenerInscripciones() throws SQLException {
        return inscripcionDAO.listarTodas();
    }

    /**
     * Regla de negocio R4: Si el cliente ya tiene 2 o mas planes activos
     *  aplica 10% de descuento
     */
    public Inscripcion registrarInscripcionConReglaR4(Cliente cliente, Plan plan) throws SQLException {
        if (cliente == null || plan == null) {
            throw new IllegalArgumentException("debe seleccionar un cliente y un plan");
        }

        int planesActivosPrevios = inscripcionDAO.contarPlanesActivosCliente(cliente.getRutCliente());
        double descuento = (planesActivosPrevios >= 2) ? 10.0 : 0.0;
        int valorFinal = (int) Math.round(plan.getValorBase() * (1.0 - (descuento / 100.0)));

        Inscripcion nueva = new Inscripcion();
        nueva.setRutCliente(cliente.getRutCliente());
        nueva.setIdPlan(plan.getIdPlan());
        nueva.setEstado("ACTIVO");
        nueva.setPorcentajeDesc(descuento);
        nueva.setValorFinal(valorFinal);

        inscripcionDAO.insertar(nueva);
        return nueva;
    }

    public void cambiarEstadoInscripcion(int idInscripcion, String nuevoEstado) throws SQLException {
        inscripcionDAO.actualizarEstado(idInscripcion, nuevoEstado);
    }

    public void eliminarInscripcion(int idInscripcion) throws SQLException {
        inscripcionDAO.eliminar(idInscripcion);
    }
}