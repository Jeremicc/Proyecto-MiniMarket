package datos;

import Entidad.Producto;
import java.sql.*;

public class ProductoDAO {

    public static void insertar(Producto x) throws SQLException {
        Connection cn = Conexion.getConexion();
        PreparedStatement ps = null;
        try {
            ps = cn.prepareStatement("insert into producto(idproducto, "
                + "descripcion, precio, stock) values(?,?,?,?)");
            ps.setString(1, x.getIdproducto());
            ps.setString(2, x.getDescripcion());
            ps.setDouble(3, x.getPrecio());
            ps.setInt(4, x.getStock());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            if (ps != null) ps.close();
            if (cn != null) cn.close();
        }
    }
    public static Producto buscarProducto(String idproducto)throws SQLException {
        Connection cn = Conexion.getConexion();
        PreparedStatement ps=null;
        ResultSet rs=null;
        Producto prod=null;
        try {
            ps = cn.prepareStatement("select * from producto where idproducto=?");
            ps.setString(1, idproducto);
            rs = ps.executeQuery();
            if (rs.next()) {
                String descripcion=rs.getString("descripcion");
                double precio = rs.getDouble("precio");
                int stock =rs.getInt("stock");
                prod= new Producto(idproducto,descripcion,precio,stock);
            }
        }catch (SQLException ex){
            System.out.println("ERROR: "+ ex.getMessage());
        }finally {
            if(ps!=null) ps.close();
            if(rs!=null) rs.close();
            if(cn!=null) cn.close();
        }
    return prod;
}
    public static void actualizar(Producto x) throws SQLException {
    Connection cn = Conexion.getConexion();
    PreparedStatement ps = null;
    try {
        ps = cn.prepareStatement("update producto set descripcion=?,"
                + "precio=?,stock=? where idproducto=?");
        ps.setString(1, x.getDescripcion());
        ps.setDouble(2, x.getPrecio());
        ps.setInt(3, x.getStock());
        ps.setString(4, x.getIdproducto());
        ps.executeUpdate();
    } catch (SQLException ex) {
        System.out.println("ERROR: " + ex.getMessage());
    } finally {
        if (ps != null) ps.close();
        if (cn != null) cn.close();
    }
}
    public static void eliminar(String idproducto) throws SQLException {
    Connection cn = Conexion.getConexion();
    PreparedStatement ps = null;
    try {
        ps = cn.prepareStatement("delete from producto where idproducto=?");
        ps.setString(1, idproducto);
        ps.executeUpdate();
    } catch (SQLException ex) {
        System.out.println("ERROR: " + ex.getMessage());
    } finally {
        if (ps != null) ps.close();
        if (cn != null) cn.close();
    }
    }
    public static void mostrarProductos() throws SQLException {
    Connection cn = Conexion.getConexion();
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        ps = cn.prepareStatement("SELECT * FROM producto");
        rs = ps.executeQuery();
        while (rs.next()) {
            String idproducto = rs.getString("idproducto");
            String descripcion = rs.getString("descripcion");
            double precio = rs.getDouble("precio");
            int stock = rs.getInt("stock");
            System.out.println(idproducto + ", " + descripcion + ", " + precio + ", " + stock);
        }
    } catch (SQLException ex) {
        System.out.println("ERROR: " + ex.getMessage());
    } finally {
        cn.close();
        ps.close();
    }
}
}

