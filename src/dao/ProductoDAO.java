package dao;

import conexion.ConexionBD;
import modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    // ===========================
    // GUARDAR PRODUCTO
    // ===========================
    public boolean guardarProducto(Producto producto) {

        String sql = "INSERT INTO productos(nombre, descripcion, precio, stock, id_categoria, id_proveedor) VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            ps.setInt(5, producto.getIdCategoria());
            ps.setInt(6, producto.getIdProveedor());

            ps.executeUpdate();

            System.out.println("✅ Producto guardado correctamente.");
            return true;

        } catch (SQLException e) {

            System.out.println("❌ Error al guardar el producto.");
            e.printStackTrace();
            return false;
        }
    }

    // ===========================
    // LISTAR PRODUCTOS
    // ===========================
    public List<Producto> listarProductos() {

        List<Producto> productos = new ArrayList<>();

        String sql = "SELECT * FROM productos";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                productos.add(convertirResultSetEnProducto(rs));

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return productos;
    }

    // ===========================
    // BUSCAR PRODUCTO POR NOMBRE
    // ===========================
    public List<Producto> buscarPorNombre(String nombre) {

        List<Producto> productos = new ArrayList<>();

        String sql = "SELECT * FROM productos WHERE nombre LIKE ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, "%" + nombre + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    productos.add(convertirResultSetEnProducto(rs));

                }

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return productos;
    }

    // ===========================
    // CONVIERTE UNA FILA DEL RESULTSET
    // EN UN OBJETO PRODUCTO
    // ===========================
    private Producto convertirResultSetEnProducto(ResultSet rs) throws SQLException {

        Producto producto = new Producto();

        producto.setIdProducto(rs.getInt("id_producto"));
        producto.setNombre(rs.getString("nombre"));
        producto.setDescripcion(rs.getString("descripcion"));
        producto.setPrecio(rs.getDouble("precio"));
        producto.setStock(rs.getInt("stock"));
        producto.setIdCategoria(rs.getInt("id_categoria"));
        producto.setIdProveedor(rs.getInt("id_proveedor"));

        return producto;
    }

    // ===========================
    // BUSCAR PRODUCTO POR ID
    // ===========================
    public Producto buscarPorId(int id) {

        String sql = "SELECT * FROM productos WHERE id_producto = ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return convertirResultSetEnProducto(rs);

                }

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return null;

    }

    // ===========================
    // ACTUALIZAR PRODUCTO
    // ===========================
    public boolean actualizarProducto(Producto producto) {

        String sql = """
        UPDATE productos
        SET nombre = ?,
            descripcion = ?,
            precio = ?,
            stock = ?,
            id_categoria = ?,
            id_proveedor = ?
        WHERE id_producto = ?
        """;

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            ps.setInt(5, producto.getIdCategoria());
            ps.setInt(6, producto.getIdProveedor());
            ps.setInt(7, producto.getIdProducto());

            int filasActualizadas = ps.executeUpdate();

            if (filasActualizadas > 0) {

                System.out.println("✅ Producto actualizado correctamente.");
                return true;

            } else {

                System.out.println("⚠ No existe un producto con ese ID.");
                return false;

            }

        } catch (SQLException e) {

            System.out.println("❌ Error al actualizar el producto.");
            e.printStackTrace();
            return false;

        }

    }

    // ===========================
    // ELIMINAR PRODUCTO
    // ===========================
    public boolean eliminarProducto(int idProducto) {

        String sql = "DELETE FROM productos WHERE id_producto = ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idProducto);

            int filasEliminadas = ps.executeUpdate();

            if (filasEliminadas > 0) {

                System.out.println("✅ Producto eliminado correctamente.");
                return true;

            } else {

                System.out.println("⚠ No existe un producto con ese ID.");
                return false;

            }

        } catch (SQLException e) {

            System.out.println("❌ Error al eliminar el producto.");
            e.printStackTrace();
            return false;

        }

    }

    // ===========================
    // BUSCAR PRODUCTO POR STOCK
    // ===========================
    public List<Producto> listarProductosBajoStock() {

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos WHERE stock <= 5";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                lista.add(convertirResultSetEnProducto(rs));
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return lista;
    }

    
    // ===============================
    // CALCULAR VALOR TOTAL INVENTARIO
    // ===============================
    public double calcularValorTotalInventario() {

        String sql = "SELECT SUM(precio * stock) AS valor_total FROM productos";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble("valor_total");
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return 0.0;
    }
}
