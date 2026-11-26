package com.mycompany.cotizacionbdd;

import java.sql.*;

public class CotizacionDb implements dbMetodos {

    private String MYSQLDRIVE;
    private String SQLURLDB;
    private Connection conexion;
    private PreparedStatement sqlConsulta;
    private ResultSet registro;
    private String consulta;

    // constructor
    public CotizacionDb() {
        this.MYSQLDRIVE = "com.mysql.cj.jdbc.Driver";
        // CAMBIA user y password por los de tu MySQL
        this.SQLURLDB = "jdbc:mysql://localhost:3306/sistemas?user=root&password=1234"
                + "&useSSL=false&allowPublicKeyRetrieval=true";
    }

    // implementar los metodos de la interface dbMetodos
    @Override
    public boolean abrir() {
        boolean exito = false;
        try {
            // abrir la base de datos
            this.conexion = DriverManager.getConnection(SQLURLDB);
            exito = true;
        } catch (SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
            exito = false;
        }
        return exito;
    }

    @Override
    public boolean cerrar() {
        boolean exito = false;
        try {
            if (this.conexion != null && !this.conexion.isClosed()) {
                this.conexion.close();
                exito = true;
            }
        } catch (SQLException e) {
            exito = false;
        }
        return exito;
    }

    @Override
    public int insertar(Object obj) {
        Cotizacion cot = (Cotizacion) obj;
        int id = 0;
        try {
            this.abrir();
            this.consulta = "INSERT INTO cotizacion (numCotizacion, descripcion, "
                    + "precio, porcentaje, plazos, fecha, status) VALUES (?,?,?,?,?,?,?)";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta, Statement.RETURN_GENERATED_KEYS);

            // agregar valores a la consulta
            this.sqlConsulta.setString(1, cot.getNumCotizacion());
            this.sqlConsulta.setString(2, cot.getDescripcion());
            this.sqlConsulta.setFloat(3, cot.getPrecio());
            this.sqlConsulta.setFloat(4, cot.getPorcentaje());
            this.sqlConsulta.setInt(5, cot.getPlazos());
            this.sqlConsulta.setDate(6, cot.getFecha()); // la fecha debe ser java.sql.Date
            this.sqlConsulta.setInt(7, cot.getStatus());

            this.sqlConsulta.executeUpdate();
            this.registro = this.sqlConsulta.getGeneratedKeys();
            if (this.registro.next()) {
                id = this.registro.getInt(1);   // id generado
            }
        } catch (SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
            id = -1;
        } finally {
            this.cerrar();
        }
        return id;
    }

    @Override
    public int actualizar(Object obj) {
        Cotizacion cot = (Cotizacion) obj;
        int id = 0;
        try {
            this.abrir();
            this.consulta = "UPDATE cotizacion SET numCotizacion = ?, descripcion = ?, "
                    + "precio = ?, porcentaje = ?, plazos = ?, "
                    + "fecha = ?, status = ? WHERE idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);

            this.sqlConsulta.setString(1, cot.getNumCotizacion());
            this.sqlConsulta.setString(2, cot.getDescripcion());
            this.sqlConsulta.setFloat(3, cot.getPrecio());
            this.sqlConsulta.setFloat(4, cot.getPorcentaje());
            this.sqlConsulta.setInt(5, cot.getPlazos());
            this.sqlConsulta.setDate(6, cot.getFecha());
            this.sqlConsulta.setInt(7, cot.getStatus());
            this.sqlConsulta.setInt(8, cot.getIdCotizacion());

            id = this.sqlConsulta.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
            id = -1;
        } finally {
            this.cerrar();
        }
        return id;
    }

    // status 0 = habilitada, status 1 = deshabilitada
    @Override
    public int habilitar(int id) {
        return this.cambiarStatus(id, 0);
    }

    @Override
    public int deshabilitar(int id) {
        return this.cambiarStatus(id, 1);
    }

    private int cambiarStatus(int id, int status) {
        int idres = 0;
        try {
            this.abrir();
            this.consulta = "UPDATE cotizacion SET status = ? WHERE idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, status);
            this.sqlConsulta.setInt(2, id);
            idres = this.sqlConsulta.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
            idres = -1;
        } finally {
            this.cerrar();
        }
        return idres;
    }

    @Override
    public Object buscarId(int id) {
        Cotizacion cot = null;
        try {
            this.abrir();
            this.consulta = "SELECT * FROM cotizacion WHERE idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, id);
            this.registro = this.sqlConsulta.executeQuery();
            if (this.registro.next()) {
                cot = this.crearCotizacion(this.registro);
            }
        } catch (SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
        } finally {
            this.cerrar();
        }
        return cot;
    }

    @Override
    public Object buscar(String num) {
        Cotizacion cot = null;
        try {
            this.abrir();
            this.consulta = "SELECT * FROM cotizacion WHERE numCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setString(1, num);
            this.registro = this.sqlConsulta.executeQuery();
            if (this.registro.next()) {
                cot = this.crearCotizacion(this.registro);
            }
        } catch (SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
        } finally {
            this.cerrar();
        }
        return cot;
    }

    // El ResultSet se devuelve abierto: quien lo use debe llamar a cerrar() al terminar.
    @Override
    public ResultSet buscarActivos() {
        return this.listarPorStatus(0);
    }

    @Override
    public ResultSet buscarNoActivos() {
        return this.listarPorStatus(1);
    }

    private ResultSet listarPorStatus(int status) {
        this.registro = null;
        try {
            this.abrir();
            this.consulta = "SELECT * FROM cotizacion WHERE status = ? ORDER BY idCotizacion";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, status);
            this.registro = this.sqlConsulta.executeQuery();
        } catch (SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
        }
        return this.registro;
    }

    @Override
    public int borrar(int id) {
        int idres = 0;
        try {
            this.abrir();
            this.consulta = "DELETE FROM cotizacion WHERE idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, id);
            idres = this.sqlConsulta.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
            idres = -1;
        } finally {
            this.cerrar();
        }
        return idres;
    }

    private Cotizacion crearCotizacion(ResultSet rs) throws SQLException {
        Cotizacion cot = new Cotizacion();
        cot.setIdCotizacion(rs.getInt("idCotizacion"));
        cot.setNumCotizacion(rs.getString("numCotizacion"));
        cot.setDescripcion(rs.getString("descripcion"));
        cot.setPrecio(rs.getFloat("precio"));
        cot.setPorcentaje(rs.getFloat("porcentaje"));
        cot.setPlazos(rs.getInt("plazos"));
        cot.setFecha(rs.getDate("fecha"));
        cot.setStatus(rs.getInt("status"));
        return cot;
    }
}
