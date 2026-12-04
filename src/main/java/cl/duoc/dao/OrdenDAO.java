package cl.duoc.dao;

import cl.duoc.model.OrdenRecuperacion;

import java.util.List;

public interface OrdenDAO {

    List<OrdenRecuperacion> listar() throws PersistenciaException;

    void guardar(OrdenRecuperacion orden) throws PersistenciaException;

    void actualizar(OrdenRecuperacion orden) throws PersistenciaException;

    void eliminar(OrdenRecuperacion orden) throws PersistenciaException;
}
