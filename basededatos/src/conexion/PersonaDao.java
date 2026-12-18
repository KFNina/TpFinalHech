package conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import tpfinal.Comuna;
import tpfinal.Persona;

public class PersonaDao {
	private Conexion c;
	private BarrioDao conexionBarrio;
	
	
	
	public PersonaDao(Conexion c, BarrioDao conexionBarrio) {
		this.c = c;
		this.conexionBarrio = conexionBarrio;
	}
	
	
	public void cargarPersona(Persona pen) {
		Connection conexion = c.conectar();
		
		String sql = "INSERT INTO Persona(DNI,Nombre,FechaNacimineto)VALUES(?,?,?)";
		
		try {
			PreparedStatement stmt = conexion.prepareStatement(sql);
			
			stmt.setString(2, pen.getNombreCompl());
			stmt.setString(1, pen.getDni());
			//stmt.setDate(3, pen.getFechaNacimiento());
			
			stmt.executeUpdate();
			
			
			
			
			
			
		}catch(SQLException e){
			e.printStackTrace();
			
		}finally {
			try {
				conexion.close();

			}catch(SQLException e){
				e.printStackTrace();
			}
			
		}
		
	}
	
	
	
}
