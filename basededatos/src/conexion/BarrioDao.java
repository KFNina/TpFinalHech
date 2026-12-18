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
import tpfinal.TrazadoFormal;
import tpfinal.UrbanizacionPlanificada;

public class BarrioDao {
	private Conexion c;
	private ComunaDao conexComuna;

	public BarrioDao(Conexion c, ComunaDao conexComuna) {
		this.c = c;
		this.conexComuna = conexComuna;
	}
	
	
	public void cargarBarrio(Barrio b, String numeroSedeComuna) {
		String sql = "INSERT INTO `tpfinalnk`.`barrio`(`Nombre`,`Superficie`,`FechaFundacion`,`CantEdificios`,`PorcentajeAsfalto`,`NumLey`,`ConexionAgua`,`CantMonoblock`,`TieneConsorcio`,`Comuna_idComuna`) VALUES(?,?,?,?,?,?,?,?,?,?);";
		
		try(Connection conexion = c.conectar()) {
			int idComuna = conexComuna.conseguirId(numeroSedeComuna,conexion);
			PreparedStatement stmt = conexion.prepareStatement(sql);
			
			stmt.setString(1, b.getNombre());
			stmt.setFloat(2, b.getSuperficieHectarea());
			Date fecha = Date.valueOf(b.getFechaFundacion());
			stmt.setDate(3, fecha);
			
			stmt.setInt(10, idComuna);
			
			for(int i = 4;i<10;i++) {
				stmt.setObject(i, null);
			}
			
			
			if(b instanceof ComplejosHabitacionales) {
				ComplejosHabitacionales barrioCH = (ComplejosHabitacionales) b; 
				
				stmt.setInt(8, barrioCH.getCantMonoblocks());
				stmt.setBoolean(9,barrioCH.getSiTieneConsorcio());
				
			}
			else if(b instanceof TrazadoFormal) {
				
				TrazadoFormal barrioTF = (TrazadoFormal) b;
				
				stmt.setInt(4, barrioTF.getCantEdificios());
				stmt.setInt(5, barrioTF.getPorcetajeAsfalto());
			}
			else if(b instanceof UrbanizacionPlanificada) {
				UrbanizacionPlanificada barrioUP = (UrbanizacionPlanificada) b;
				
				stmt.setString(6, barrioUP.getLeyLegislatura());
				stmt.setBoolean(7, barrioUP.getConexionAguaPotable());
				
			}
			
			stmt.executeUpdate();
			
		}catch(SQLException e){
			e.printStackTrace();
			
		}		
				
	}
	
	public boolean eliminarBarrioSeleccionado(String nombreBarrio) {
		
		String sql = "DELETE FROM barrio WHERE nombre = ?";
		int filasAfectadas = 0;
		try(Connection conexion = c.conectar()) {
		
			PreparedStatement stmt = conexion.prepareStatement(sql);
	
	        stmt.setString(1, nombreBarrio);
	        
	        filasAfectadas = stmt.executeUpdate();
	
		
		}catch(SQLException e){
			e.printStackTrace();
			
		}
		
		return filasAfectadas > 0;
	}
	
	public void modificarBarrioElegido(Barrio b, String nombreBarrioAntiguo, String numeroSedeComuna) {

    String nombre = b.getNombre();
    float superficie = b.getSuperficieHectarea();
    Date fecha = Date.valueOf(b.getFechaFundacion());

    String sql = "UPDATE `Barrio` "
            + "SET "
            + "`Nombre` = ?, `Superficie` = ?, `FechaFundacion` = ?, "
            + "`CantEdificios` = ?, `PorcentajeAsfalto` = ?, "
            + "`NumLey` = ?, `ConexionAgua` = ?, "
            + "`CantMonoblock` = ?, `TieneConsorcio` = ?, "
            + "`Comuna_idComuna` = ? "
            + "WHERE `Nombre` = ?;";

    try (Connection conexion = c.conectar();
         PreparedStatement stmt = conexion.prepareStatement(sql)) {

        stmt.setString(1, nombre);
        stmt.setFloat(2, superficie);
        stmt.setDate(3, fecha);
        stmt.setInt(10, conexComuna.conseguirId(numeroSedeComuna, conexion));
        stmt.setString(11, nombreBarrioAntiguo);

        for (int i = 4; i < 10; i++) {
            stmt.setObject(i, null);
        }

        if (b instanceof ComplejosHabitacionales) {

            ComplejosHabitacionales barrioCH = (ComplejosHabitacionales) b;

            stmt.setInt(8, barrioCH.getCantMonoblocks());
            stmt.setBoolean(9, barrioCH.getSiTieneConsorcio());

        } else if (b instanceof TrazadoFormal) {

            TrazadoFormal barrioTF = (TrazadoFormal) b;

            stmt.setInt(4, barrioTF.getCantEdificios());
            stmt.setInt(5, barrioTF.getPorcetajeAsfalto());

        } else if (b instanceof UrbanizacionPlanificada) {

            UrbanizacionPlanificada barrioUP = (UrbanizacionPlanificada) b;

            stmt.setString(6, barrioUP.getLeyLegislatura());
            stmt.setBoolean(7, barrioUP.getConexionAguaPotable());
        }

        stmt.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

	public Barrio buscarBarrioPorNombre(String nombreBarrioAntiguo){
		Barrio b = null;
		
		
		String nombre;
	    float superficie;
	    LocalDate fecha;
	    
	    int cantMonoblock;
	    boolean tieneConsorcio;
	    
	    int cantEdificios;
	    int porcentajeAsf;
	    
	    String numLey;
	    boolean conexionAgua;
	    
	    boolean esComplejo;
	    boolean esTrazadoFormal;
	    String sql = "SELECT * FROM barrio WHERE nombre = ?";

	    try(Connection conexion = c.conectar()) {
	        PreparedStatement stmt = conexion.prepareStatement(sql);
	        
	        stmt.setString(1, nombreBarrioAntiguo);
	        
	        ResultSet rs = stmt.executeQuery();
	        
	        
	        while(rs.next()) {
	       	 	
	 		   nombre = rs.getString("nombre");
	 		   superficie = rs.getFloat("Superficie");
	 		   fecha = rs.getDate("FechaFundacion").toLocalDate();
	 		   	
	 		   cantMonoblock = rs.getInt("CantMonoblock");
	 		   tieneConsorcio = rs.getBoolean("TieneConsorcio");
	 		   
	 		   esComplejo = !rs.wasNull();
	 		        
	 		        
	 		   porcentajeAsf = rs.getInt("PorcentajeAsfalto");
	 		   cantEdificios = rs.getInt("CantEdificios");
	 		        	
	 		   esTrazadoFormal = !rs.wasNull();
	 		        	
	 		   numLey = rs.getString("Numley"); 
	 		   conexionAgua = rs.getBoolean("ConexionAgua");
	 		        	
	 		   if(esComplejo) 
	 		   {
	 			   b = (Barrio) new ComplejosHabitacionales(nombre,superficie,fecha, cantMonoblock,tieneConsorcio);
	 		   }
	 		   else if(esTrazadoFormal) {
	 			   b = (Barrio) new TrazadoFormal(nombre,superficie,fecha,cantEdificios, porcentajeAsf);
	 		   }
	 		   else {
	 			   b = (Barrio) new UrbanizacionPlanificada(nombre,superficie,fecha,numLey,conexionAgua);
	 		   }

	            
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	        
	    }		
	    
		return b;
	}
	
	public ArrayList<Barrio> conseguirTodosLosBarrios(){
		ArrayList<Barrio> barrios = new ArrayList<>();
		Barrio b;
			
		String nombre;
		float superficie;
		LocalDate fecha;
		    
		int cantMonoblock;
		boolean tieneConsorcio;
		   
		int porcentajeAsf;
		int cantEdificios;

		String numLey;
		boolean conexionAgua;
		
		boolean esComplejo;
		boolean esTrazadoFormal;
		
		String sql = "SELECT * FROM barrio";
		
		try(Connection conexion = c.conectar()) {
		 PreparedStatement stmt = conexion.prepareStatement(sql);
		 ResultSet rs = stmt.executeQuery();
			
		 while (rs.next()) 
		 {
			 
			   	 	
			 nombre = rs.getString("nombre");
	 		 superficie = rs.getFloat("Superficie");
	 		 fecha = rs.getDate("FechaFundacion").toLocalDate();
	 		   	
	 		 cantMonoblock = rs.getInt("CantMonoblock");
	 		 tieneConsorcio = rs.getBoolean("TieneConsorcio");
	 		   
	 		 esComplejo = !rs.wasNull();
	 		        
	 		        
	 		 porcentajeAsf = rs.getInt("PorcentajeAsfalto");
	 		 cantEdificios = rs.getInt("CantEdificios");
	 		        	
	 		 esTrazadoFormal = !rs.wasNull();
	 		        	
	 		 numLey = rs.getString("Numley"); 
	 		 conexionAgua = rs.getBoolean("ConexionAgua");
		        	
		   if(esComplejo) 
		   {
			   b = (Barrio) new ComplejosHabitacionales(nombre,superficie, fecha, cantMonoblock,tieneConsorcio);
		   }
		   else if(esTrazadoFormal) {
			   b = (Barrio) new TrazadoFormal(nombre,superficie, fecha,cantEdificios, porcentajeAsf);
		   }
		   else {
			   b = (Barrio) new UrbanizacionPlanificada(nombre,superficie, fecha,numLey,conexionAgua);
		   }
		        	
		   barrios.add(b);
		  }

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return barrios;
	}
	
	public boolean existeBarrioConEsteNombre(String nombreBarrioACheckear) {

		boolean existe = false;
		
		String sql = "SELECT * FROM barrio WHERE nombre = ?";
		
		try(Connection conexion = c.conectar()){
			PreparedStatement stmt = conexion.prepareStatement(sql);
			
			stmt.setString(1, nombreBarrioACheckear);
			
			ResultSet rs = stmt.executeQuery();
			
			if(rs.next()) {
				existe = true;
			}
			
			
		}catch(SQLException e) {
			
			e.printStackTrace();
		}
		
		return existe;
	}
	
	public String conseguirNumeroSedeBarrioAsociado(String nombreBarrio) {
		String numeroSede = null;
		
		String sql = "SELECT c.NumeroSede " 
				+"FROM Barrio b "
				+"INNER JOIN Comuna c "
				+"ON b.Comuna_IdComuna = c.IdComuna "
				+"WHERE b.nombre = ?";
		
		try(Connection conexion = c.conectar()){
			PreparedStatement stmt = conexion.prepareStatement(sql);
			stmt.setString(1, nombreBarrio);
			
			ResultSet rs = stmt.executeQuery();
			
			while(rs.next()) {
				numeroSede = rs.getString("NumeroSede");
			}
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return numeroSede;
	}
	
}