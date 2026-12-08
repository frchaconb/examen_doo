package cl.duoc.dao;

import cl.duoc.database.ConexionBD;
import cl.duoc.model.OrdenRecuperacion;
import cl.duoc.model.RecuperacionDisco;
import cl.duoc.model.RecuperacionMemoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class OrdenMySQLDAO implements OrdenDAO{

    private String tipoOrden(OrdenRecuperacion o) {
        if (o instanceof RecuperacionDisco) return "Disco";
        if (o instanceof RecuperacionMemoria) return "Memoria";
        throw new PersistenciaException("Tipo de orden invalido.");
    }

    @Override
    public List<OrdenRecuperacion> listar() throws PersistenciaException {
        List<OrdenRecuperacion> lista = new ArrayList<>();
        try {
            Connection conexion = ConexionBD.getConnection();
            String query = "SELECT " +
                    "    o.codigo, " +
                    "    o.descripcion AS tipo, " +
                    "    o.";
            PreparedStatement sel = conexion.prepareStatement(query);
            ResultSet rs = sel.executeQuery();
        }
    }

    @Override
    public void guardar(OrdenRecuperacion orden) throws PersistenciaException {
        try {
            Connection conexion = ConexionBD.getConnection();
            String query = "INSERT INTO orden_recuperacion( " +
                    ""
        }
    }

    @Override
    public void actualizar(OrdenRecuperacion orden) throws PersistenciaException {
        try {
            Connection conexion = ConexionBD.getConnection();
            String query = "UPDATE orden_recuperacion SET descripcion=?,cantidad_equipos=?," +
                    "estado=?,tipo_orden=?,solicitante_codigo=? WHERE codigo=?";
            PreparedStatement upd = conexion.prepareStatement(query);
            upd.setString(1, orden.getDescripcion());
            upd.setInt(2, orden.getCantidadEquipos());
            upd.setString(3, orden.getEstado());
            upd.setString(4, tipoOrden(orden));
                                                                //revisar solicitante
            upd.setInt(6,orden.getCodigo());
            upd.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al actualizar" + e.getMessage());
        }
    }

    @Override
    public void eliminar(int codigo) throws PersistenciaException {
        try {
            Connection conexion = ConexionBD.getConnection();
            String query = "DELETE FROM orden_recuperacion WHERE codigo=?";
            PreparedStatement del = conexion.prepareStatement(query);
            del.setInt(1, codigo);
            del.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al eliminar." + e.getMessage());
        }
    }
}
