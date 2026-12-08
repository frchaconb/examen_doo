package cl.duoc.dao;

import cl.duoc.database.ConexionBD;
import cl.duoc.model.OrdenRecuperacion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

public class OrdenMySQLDAO implements OrdenDAO{

    @Override
    public List<OrdenRecuperacion> listar() throws PersistenciaException {
        return List.of();
    }

    @Override
    public void guardar(OrdenRecuperacion orden) throws PersistenciaException {

    }

    @Override
    public void actualizar(OrdenRecuperacion orden) throws PersistenciaException {

    }

    @Override
    public void eliminar(int codigo) throws PersistenciaException {
        try {
            Connection conexion = ConexionBD.getConnection();
            String query = "DELETE FROM WHERE ";
            PreparedStatement del = conexion.prepareStatement(query);
            del.setString();
            del.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al eliminar." + e.getMessage());
        }
    }
}
