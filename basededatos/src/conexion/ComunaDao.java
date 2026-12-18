package conexion;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import tpfinal.Barrio;
import tpfinal.ComplejosHabitacionales;
import tpfinal.Comuna;
import tpfinal.TrazadoFormal;
import tpfinal.UrbanizacionPlanificada;

public class ComunaDao {
	private Conexion c;
	private BarrioDao conexionBarrio;
	
	public ComunaDao(Conexion c) {
		this.c = c;
		conexionBarrio = new BarrioDao(c,this);
	}
	
	
	public void cargarComuna(Comuna com) {		
		String sql = "INSERT INTO Comuna(NombreSede,NumeroSede)VALUES(?,?)";
		
		try (Connection conexion = c.conectar()){
			PreparedStatement stmt = conexion.prepareStatement(sql);
			
			stmt.setString(2, com.getNombreComuna());
			stmt.setString(1, com.getNumerocomuna());
			
			stmt.executeUpdate();
			
		}catch(SQLException e){
			e.printStackTrace();
			
		}finally {
			try (Connection conexion = c.conectar()){
				conexion.close();

			}catch(SQLException e){
				e.printStackTrace();
			}
			
		}
		
	}
	
	public int conseguirId(String numeroSede, Connection conexion) {
		int id = 0;
		
		String sql = "SELECT IdComuna FROM Comuna WHERE NumeroSede = ?";

		try{
	        PreparedStatement stmt = conexion.prepareStatement(sql);
	        stmt.setString(1, numeroSede);
	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {
	        	id = rs.getInt("Idcomuna");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

		return id;
	}
	
	public void modificarComuna(Comuna comuna, String numeroSedeAntiguo) {

	    String nombre = comuna.getNombreComuna();
	    String numeroSede =comuna.getNumerocomuna();
	    
	    String sql = "UPDATE Comuna "
	    		+ "SET NombreSede = ?, "
	    		+ "    NumeroSede = ? "
	    		+ "WHERE NumeroSede = ?;";

	    try(Connection conexion = c.conectar()) {
	        PreparedStatement stmt = conexion.prepareStatement(sql);
	        
	        stmt.setString(2,nombre);
	        stmt.setString(1,numeroSede);
	        stmt.setString(3,numeroSedeAntiguo);
	        
	        stmt.executeUpdate();
	        

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	}
	
	public boolean eliminarComunaSeleccionada(String numeroSede) {
		String sql = "DELETE FROM Comuna where NumeroSede = ?";
		int filasAfectadas = 0;	
		try (Connection conexion = c.conectar()){
		
			PreparedStatement stmt = conexion.prepareStatement(sql);

	        stmt.setString(1, numeroSede);
	        
	        filasAfectadas = stmt.executeUpdate();

		
		}catch(SQLException e){
			e.printStackTrace();
			
		}finally {
			try(Connection conexion = c.conectar()) {
				conexion.close();

			}catch(SQLException e){
				e.printStackTrace();
			}
			
		}
		
		return filasAfectadas > 0;
	}
	
	public ArrayList<Comuna> conseguirTodasLasComunas() {
		
	    ArrayList<Comuna> comunas = new ArrayList<>();

	    String nombre;
	    String numeroComuna;
	    
	    String sql = "SELECT * FROM comuna";

	    try(Connection conexion = c.conectar()) {
	        PreparedStatement stmt = conexion.prepareStatement(sql);
	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {
	        	
	        	nombre = rs.getString("NombreSede");
	        	numeroComuna = rs.getString("NumeroSede");
	        	
	            Comuna comuna = new Comuna(numeroComuna, nombre);
	            
	            comunas.add(comuna);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return comunas;
	}
	
	public Comuna conseguirComunaeEspecifica(String numeroSede) {
		
		Comuna com = null;

	    String nombre;
	    String numeroComuna;
	    
	    String sql = "SELECT * FROM Comuna WHERE NumeroSede = ?";

	    try (Connection conexion = c.conectar()){
	        PreparedStatement stmt = conexion.prepareStatement(sql);
	        
	        stmt.setString(1, numeroSede);
	        
	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {
	        	
	        	nombre = rs.getString("NombreSede");
	        	numeroComuna = rs.getString("NumeroSede");
	        	
	            com = new Comuna(numeroComuna, nombre);
	            
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return com;
	}
	
	public boolean existeComunaConEsteNumero(String numeroComunaACheckear) {
		boolean existe = false;

		String sql = "SELECT * FROM comuna WHERE NumeroSede = ?";
		
		try(Connection conexion = c.conectar()){
			PreparedStatement stmt = conexion.prepareStatement(sql);
		
			stmt.setString(1, numeroComunaACheckear);
			
			ResultSet rs = stmt.executeQuery();
			
			if(rs.next()) {
				existe = true;
			}
			
			
		}catch(SQLException e) {
			
			e.printStackTrace();
		}
		
		return existe;
	}
	
	public ArrayList<Comuna> asociarComunasConBarrios() {

	    ArrayList<Comuna> comunas = new ArrayList<>();

	    String sql = "SELECT c.NumeroSede, c.NombreSede, "
	            + "b.Nombre, b.Superficie,b.FechaFundacion, "
	            + "b.CantEdificios, b.PorcentajeAsfalto, "
	            + "b.NumLey, b.ConexionAgua, "
	            + "b.CantMonoblock, b.TieneConsorcio "
	            + "FROM Comuna c "
	            + "LEFT JOIN Barrio b "
	            + "ON c.idComuna = b.Comuna_idComuna "
	            + "ORDER BY c.idComuna";

	    try (Connection conexion = c.conectar();
	         PreparedStatement stmt = conexion.prepareStatement(sql);
	         ResultSet rs = stmt.executeQuery()) {

	        Comuna comunaActual = null;
	        String numeroAnterior = null;

	        while (rs.next()) {

	            String numeroComuna = rs.getString("NumeroSede");

	            // Crear la comuna si todavía no existe en la lista.
	            if (!numeroComuna.equals(numeroAnterior)) {

	                comunaActual = new Comuna(
	                        numeroComuna,
	                        rs.getString("NombreSede")
	                );

	                comunas.add(comunaActual);
	                numeroAnterior = numeroComuna;
	            }

	            // Comprobar si la comuna tiene un barrio.
	            String nombreBarrio = rs.getString("Nombre");

	            if (nombreBarrio != null) {

	                float superficie = rs.getFloat("Superficie");
	                
	                LocalDate fecha = rs.getDate("FechaFundacion").toLocalDate();

	                Barrio barrio = null;

	                // Identificar el tipo de barrio.
	                if (rs.getObject("CantMonoblock") != null) {

	                    barrio = new ComplejosHabitacionales(
	                            nombreBarrio,
	                            superficie,
	                            fecha,
	                            rs.getInt("CantMonoblock"),
	                            rs.getBoolean("TieneConsorcio")
	                    );

	                } else if (rs.getObject("CantEdificios") != null) {

	                    barrio = new TrazadoFormal(
	                            nombreBarrio,
	                            superficie,
	                            fecha,
	                            rs.getInt("CantEdificios"),
	                            rs.getInt("PorcentajeAsfalto")
	                    );

	                } else if (rs.getString("NumLey") != null) {

	                    barrio = new UrbanizacionPlanificada(
	                            nombreBarrio,
	                            superficie,
	                            fecha,
	                            rs.getString("NumLey"),
	                            rs.getBoolean("ConexionAgua")
	                    );
	                }

	                if (barrio != null) {
	                    comunaActual.getBarrios().add(barrio);
	                }
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return comunas;
	}
	
	public int barriosAsociadosComuna(String numeroSede) {
		int barriosAsociados = 0 ;
		
		String sql = "SELECT count(*) FROM comuna c "
	               + "INNER JOIN barrio b ON c.IdComuna = b.Comuna_IdComuna "
	               + "WHERE c.NumeroSede = ?";		
		try(Connection conexion = c.conectar()){
			PreparedStatement stmt = conexion.prepareStatement(sql);
			stmt.setString(1, numeroSede);
			
			ResultSet rs = stmt.executeQuery();
			
			if(rs.next()) {
				barriosAsociados = rs.getInt(1);
			}
			
			
		}catch(SQLException e) {
			
			e.printStackTrace();
		}
		
		return barriosAsociados;
	}

}
