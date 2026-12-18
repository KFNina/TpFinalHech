package estructuraTpVista;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import conexion.Sentencia;
import tpfinal.Barrio;
import tpfinal.ComplejosHabitacionales;
import tpfinal.TrazadoFormal;
import tpfinal.UrbanizacionPlanificada;

public class DetalleBarrio extends JPanel {

	private static final long serialVersionUID = 1L;

	private JFrame marco;
	private BarrioConsulta barrioConsulta;
	
	private JButton botonVolver;
	
	private JScrollPane scrollPane;
	
	private JTable tabla;
	
	private DefaultTableModel modelo;
	
	private Object[] columnas;
	
	private Barrio barrioSeleccionado;
	
	public DetalleBarrio(JFrame marco, BarrioConsulta barrioConsulta,Barrio barrioSeleccionado) {
		this.marco = marco;
		this.barrioConsulta = barrioConsulta;
		this.barrioSeleccionado = barrioSeleccionado;		
		setBounds(0,0,750,500);
		setLayout(null);
		
		
		crearBotones();
		crearLabels();
		accionBotones();
		crearTabla(barrioSeleccionado);
	}
	
	public void crearLabels() {
	}
	
	
	public void crearBotones() {
		botonVolver = new JButton("Volver");
		botonVolver.setBounds(25, 428, 89, 23);
		add(botonVolver);
		
	}
	
	public void accionBotones() {
		botonVolver.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				marco.setContentPane(barrioConsulta);
			}
		});
	}
	
	public void crearTabla(Barrio barrioSeleccionado) {
		setLayout(null);
		tabla =  new JTable();
		tabla.setBounds(57, 122, 300, 112);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 64, 730, 123);
		add(scrollPane);
		
		//Creo las columnas

		String valorDinamico1 = "";
		String valorDinamico2 = "";
		
		
		
		if(barrioSeleccionado instanceof ComplejosHabitacionales) {
			valorDinamico1 = "Cantidad de monoblocks";
			valorDinamico2 = "Tiene consorcio";
		}
		else if(barrioSeleccionado instanceof TrazadoFormal) {
			valorDinamico1 = "Cantidad de Edificios";
			valorDinamico2 = "Porcentaje de Asfalto";
			
		}
		else {
			valorDinamico1 = "Numero de Ley";
			valorDinamico2 = "Tiene conexion de agua";
		}
		
		columnas = new Object[] {"Nombre" , "Superficie","Fecha de Fundacion",valorDinamico1,valorDinamico2};
		
		modelo = new DefaultTableModel(columnas, 0);
	 
		tabla.setModel(modelo);
		scrollPane.setViewportView(tabla);

		actualizarTabla(barrioSeleccionado.getNombre());
	}
	
	public void actualizarTabla(String nombreBarrioActualizar) {
		modelo.setRowCount(0); 
		String nombre = "";
		float superficie = 0f;
		
		LocalDate fecha;
		
		int cantMonoblock;
	    boolean tieneConsorcio;
	    
	    int cantEdificios;
	    int porcentajeAsf;
	    
	    String numLey;
	    boolean conexionAgua;
	    
		
		for(Barrio b: Sentencia.conexionBarrio.conseguirTodosLosBarrios()) {
			if(b.getNombre().equals(nombreBarrioActualizar)) {
				nombre = b.getNombre();
				superficie = b.getSuperficieHectarea();
				fecha = b.getFechaFundacion();
				if(barrioSeleccionado instanceof ComplejosHabitacionales) {
					ComplejosHabitacionales bCH = (ComplejosHabitacionales) b;
					
					cantMonoblock = bCH.getCantMonoblocks();
					tieneConsorcio = bCH.getSiTieneConsorcio();
					
					modelo.addRow(new Object[] {nombre, superficie,cantMonoblock,tieneConsorcio});
				}
				else if(barrioSeleccionado instanceof TrazadoFormal) {
					TrazadoFormal bTF = (TrazadoFormal) b;
					
					cantEdificios = bTF.getCantEdificios();
					porcentajeAsf = bTF.getPorcetajeAsfalto();
					
					modelo.addRow(new Object[] {nombre, superficie,cantEdificios,porcentajeAsf});
				}
				else {
					UrbanizacionPlanificada bUP = (UrbanizacionPlanificada) b;
					
					numLey = bUP.getLeyLegislatura();
					conexionAgua = bUP.getConexionAguaPotable();
					
					modelo.addRow(new Object[] {nombre, superficie,fecha,numLey,conexionAgua});
					
				}
			}
			
		}

		
	}

}
