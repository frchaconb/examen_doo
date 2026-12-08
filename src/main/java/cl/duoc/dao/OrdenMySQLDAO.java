package cl.duoc.dao;

import cl.duoc.database.ConexionBD;
import cl.duoc.model.OrdenRecuperacion;
import cl.duoc.model.RecuperacionDisco;
import cl.duoc.model.RecuperacionMemoria;
import cl.duoc.model.Solicitante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class OrdenMySQLDAO implements OrdenDAO {

    // Conviert el codigo numerico al formato REC-0001
    private String codigoOrden(int codigo) {
        return "REC-" + String.format("%04d", codigo);
    }

    // Convierte el codigo numerico al formato ENT-0001
    private String codigoSolicitante(int codigoSoli) {
        return "ENT-" + String.format("%04d", codigoSoli);
    }

    @Override
    public List<OrdenRecuperacion> listar() throws PersistenciaException {

        List<OrdenRecuperacion> lista = new ArrayList<>();
        try {
            Connection conexion = ConexionBD.getConnection();
            String query = "SELECT o.codigo,o.descripcion,o.cantidad_equipos,o.estado,o.tipo_orden, " +
                    "s.solicitante_codigo AS solicitante_codigo,s.nombre,s.correo,d.gigabytes,d.prioridad,m.medio,m.entrega " +
                    "FROM orden_recuperacion o JOIN solicitante s ON s.codigo=o.codigoSoli " +
                    "LEFT JOIN recuperacion_disco d ON d.codigo=o.codigo " +
                    "LEFT JOIN recuperacion_memoria m ON m.codigo=o.codigo ORDER BY o.codigo";
            PreparedStatement ps = conexion.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int codigo = Integer.parseInt(rs.getString("codigo").substring(4));
                int codigoSoli = Integer.parseInt(rs.getString("solicitante_codigo").substring(4));
                String descripcion = rs.getString("descripcion");
                int cantidad = rs.getInt("cantidad_equipos");
                String estado = rs.getString("estado");
                String tipo = rs.getString("tipo_orden");
                Solicitante solicitante = new Solicitante(codigoSoli,
                        rs.getString("nombre"),
                        rs.getString("correo"));
                OrdenRecuperacion orden = null;
                if ("RecuperacionDisco".equals(tipo)) {
                    orden = new RecuperacionDisco(
                            codigo,
                            descripcion,
                            cantidad,
                            estado,
                            solicitante,
                            rs.getInt("Gigabytes"),
                            rs.getString("prioridad"));
                } else if ("RecuperacionMemoria".equals(tipo)) {
                    orden = new RecuperacionMemoria(
                            codigo,
                            descripcion,
                            cantidad,
                            estado,
                            solicitante,
                            rs.getString("medio"),
                            rs.getString("entrega"));
                }
                if (orden != null) {
                    lista.add(orden);
                }
            }
        } catch (Exception e) {
            throw new PersistenciaException("Error al listar las ordenes: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public void guardar(OrdenRecuperacion orden) throws PersistenciaException {
        //Almacenamos los codigos llamando al metodo que los convierte en el formato indicado
        String codigo = codigoOrden(orden.getCodigo());
        String codigoSoli = codigoSolicitante(orden.getSolicitante().getCodigoSoli());
        try {
            Connection conexion = ConexionBD.getConnection();
            String query = "INSERT INTO orden_recuperacion(codigo, " +
                    "descripcion, cantidad_equipos, estado, tipo_orden, solicitante_codigo)" +
                    "VALUES(?,?,?,?,?,?)";
            PreparedStatement gd = conexion.prepareStatement(query);
            gd.setString(1, codigo);
            gd.setString(2, orden.getDescripcion());
            gd.setInt(3, orden.getCantidadEquipos());
            gd.setString(4, orden.getEstado());

            String tipo; // con esto determinamos el tipo de orden
            if (orden instanceof RecuperacionDisco) {
                tipo = "RecuperacionDisco";
            } else {
                tipo = "RecuperacionMemoria";
            }
            gd.setString(5, tipo);
            gd.setString(6, codigoSoli);

            gd.executeUpdate();
        } catch (Exception e) {
            throw new PersistenciaException("Error al guardar la orden: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(OrdenRecuperacion orden) throws PersistenciaException {

        String codigo = codigoOrden(orden.getCodigo());
        String codigoSoli = codigoSolicitante(
                orden.getSolicitante().getCodigoSoli());
        try {
            Connection conexion = ConexionBD.getConnection();
            String query = "UPDATE orden_recuperacion SET descripcion=?, cantidad_equipos=?, estado=?," +
                    "tipo_orden=?, solicitante_codigo=? WHERE codigo=?";
            PreparedStatement up = conexion.prepareStatement(query);
            up.setString(1, orden.getDescripcion());
            up.setInt(2, orden.getCantidadEquipos());
            up.setString(3, orden.getEstado());
            String tipo; // con esto determinamos el tipo de orden
            if (orden instanceof RecuperacionDisco) {
                tipo = "RecuperacionDisco";
            } else {
                tipo = "RecuperacionMemoria";
            }
            up.setString(4, tipo);
            up.setString(5, codigoSoli);
            up.setString(6, codigo);

            up.executeUpdate();

        } catch (Exception e) {
            throw new PersistenciaException("Error al actualizar: " + e.getMessage());
        }
    }

        @Override
        public void eliminar ( int codigo) throws PersistenciaException {
            String codigoFormateado = codigoOrden(codigo);
            try {
                Connection conexion = ConexionBD.getConnection();

                String query = "DELETE FROM orden_recuperacion WHERE codigo=?"; //query establecido
                PreparedStatement del = conexion.prepareStatement(query);
                del.setString(1, codigoFormateado);
                del.executeUpdate();
            } catch (Exception e) {
                System.out.println("Error al eliminar." + e.getMessage());
            }
        }

}
