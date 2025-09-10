package zona_fit.datos;

import zona_fit.conexion.Conexion;
import zona_fit.dominio.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static zona_fit.conexion.Conexion.getConexion;

public class ClienteDAO implements IClienteDAO{
    @Override
    public List<Cliente> listarClientes() {
        List<Cliente> clientes = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        Connection con = getConexion();
        var sql = "SELECT * FROM cliente ORDER BY id";
        try{
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while(rs.next()){
                var cliente = new Cliente();
                cliente.setId(rs.getInt("id"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setRut(rs.getString("rut"));
                cliente.setFechaNacimiento(rs.getString("fecha_nacimiento"));
                cliente.setEmail(rs.getString("email"));
                cliente.setTelefono(rs.getString("telefono"));
                cliente.setDireccion(rs.getString("direccion"));
                cliente.setFechaRegistro(rs.getString("fecha_registro"));
                cliente.setMembresia(rs.getInt("membresia"));
                clientes.add(cliente);
            }
        }catch (Exception e){
            System.out.println("Error al mostrar los clientes" + e.getMessage());
        }
        finally {
            try {
                con.close();
            } catch (Exception e){
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return clientes;
    }

    @Override
    public boolean buscarClientePorId(Cliente cliente) {
        PreparedStatement ps;
        ResultSet rs;
        var con = getConexion();
        var sql = "SELECT * FROM cliente WHERE id = ?";
        try{
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getId());
            rs = ps.executeQuery();
            if (rs.next()) {
                cliente.setId(rs.getInt("id"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setRut(rs.getString("rut"));
                cliente.setFechaNacimiento(rs.getString("fecha_nacimiento"));
                cliente.setEmail(rs.getString("email"));
                cliente.setTelefono(rs.getString("telefono"));
                cliente.setDireccion(rs.getString("direccion"));
                cliente.setFechaRegistro(rs.getString("fecha_registro"));
                cliente.setMembresia(rs.getInt("membresia"));
                return true;
            }
        }catch(Exception e){
            System.out.println("Error al recuperar al cliente por id " + e.getMessage());
        }
        finally {
            try{
                con.close();
            } catch (Exception e){
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }

        return false;
    }

    @Override
    public boolean agregarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = getConexion();
        String sql = "INSERT INTO cliente(nombre, apellido, rut, fecha_nacimiento, email, telefono, direccion, fecha_registro, membresia) " + " VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setString(3, cliente.getRut());
            ps.setString(4, cliente.getFechaNacimiento());
            ps.setString(5, cliente.getEmail());
            ps.setString(6, cliente.getTelefono());
            ps.setString(7, cliente.getDireccion());
            ps.setString(8, cliente.getFechaRegistro());
            ps.setInt(9, cliente.getMembresia());
            ps.execute();
            return true;

        }catch(Exception e){
            System.out.println("Error al agregar cliente " + e.getMessage());
        }
        finally {
            try{
                con.close();
            }catch (Exception e){
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean modificarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = getConexion();
        var sql = "UPDATE cliente SET nombre=?, apellido=?, rut=?, fecha_nacimiento=?, email=?, telefono=?, direccion=?, fecha_registro=?, membresia=? " + "WHERE id = ?";
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setString(3, cliente.getRut());
            ps.setString(4, cliente.getFechaNacimiento());
            ps.setString(5, cliente.getEmail());
            ps.setString(6, cliente.getTelefono());
            ps.setString(7, cliente.getDireccion());
            ps.setString(8, cliente.getFechaRegistro());
            ps.setInt(9, cliente.getMembresia());
            ps.setInt(10, cliente.getId());
            ps.execute();
            return true;
        }catch(Exception e){
            System.out.println("Error al modificar el cliente " + e.getMessage());
        }
        finally {
            try{
                con.close();
            }catch (Exception e){
                System.out.println("Error al cerrar conexion" + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean eliminarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = getConexion();
        String sql = "DELETE FROM cliente WHERE id = ?";
        try{
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getId());
            ps.execute();
            return true;
        }catch(Exception e){
            System.out.println("Error al eliminar cliente: " + e.getMessage());
        }
        finally {
            try{
            con.close();

            }catch(Exception e){
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return false;
    }

    public static void main(String[] args) {
        IClienteDAO clienteDAO = new ClienteDAO();

//        var cliente1 = new Cliente(2);
//        System.out.println("Cliente antes de la busqueda: " + cliente1);
//        var encontrado = clienteDAO.buscarClientePorId(cliente1);
//        if (encontrado) {
//            System.out.println("Cliente encontrado " + cliente1);
//        }else {
//            System.out.println("No se encontro cliente: " + cliente1.getId());
//        }

//        var nuevoCliente = new Cliente("Camila", "Muñoz", "12.345.678-9", "1990-05-12", "camila.munoz@example.cl", "+56912345678", "Av. Providencia 1234, Santiago", "2023-11-01", 3874);
//        var agregado = clienteDAO.agregarCliente(nuevoCliente);
//        if (agregado ) {
//            System.out.println("Cliente agregado: " + nuevoCliente);
//        }else{
//            System.out.println("No se agrego el cliente: " + nuevoCliente);
//        }


//        Modificar cliente
//        var modificarCliente = new Cliente(4, "Camila", "Chavez", "12.345.678-9", "1990-05-12", "camila.munoz@example.cl", "+56912345678", "Av. Providencia 1234, Santiago", "2023-11-01", 3874);
//        var modificado = clienteDAO.modificarCliente(modificarCliente);
//        if (modificado) {
//            System.out.println("Cliente modificado: " + modificarCliente);
//        }else {
//            System.out.println("No se modifico cliente: " + modificarCliente);
//        }


//        Eliminar cliente
        var clienteEliminar = new Cliente(4);
        var eliminado = clienteDAO.eliminarCliente(clienteEliminar);
        if (eliminado) {
            System.out.println("Cliente eliminado: " + clienteEliminar);
        }else{
            System.out.println("No se elimino el cliente: " + clienteEliminar);
        }

        System.out.println("*** Listar Clientes ***");
        var clientes = clienteDAO.listarClientes();
        clientes.forEach(System.out::println);
    }
}
