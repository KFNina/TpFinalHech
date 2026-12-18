package estructuraTpVista;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JTextField;

import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

import conexion.Sentencia;
import tpfinal.Barrio;
import tpfinal.ComplejosHabitacionales;
import tpfinal.Comuna;
import tpfinal.TrazadoFormal;
import tpfinal.UrbanizacionPlanificada;

import javax.swing.JCheckBox;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;

import javax.swing.SpinnerDateModel;

import java.util.Calendar;

public class AgregarBarrio extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private JFrame marco;
	private MenuBarrio menuBarrio;
	
	private JLabel labelTitulo;
	private JLabel labelNombre;
	private JLabel labelSuperficie;
	private JLabel labelTipo;
	private JLabel labelDatosEspecificos;
	private JLabel labelAsignarComuna;
	private JLabel labelEspecifico1;
	private JLabel labelEspecifico2;
	private JLabel labelNombreComuna;
	private JLabel labelTextoNombreComuna;
	private JLabel labelFecha;
	
	
	private JButton botonCargar;
	private JButton botonVolver;
	
	private JTextField textFieldNombre;
	private JTextField textFieldLey;

	
	private JComboBox comboBoxTipoBarrio;
	private JComboBox comboBoxComuna;
	

	private JPanel panelActual = this;
	
	private JSpinner spinnerPorcentajeAsfalto;
	private JSpinner spinnerCantEdificios;
	private JSpinner spinnerSuperficie;
	private JSpinner spinnerMonoBlocks;
	
	private JCheckBox checkBoxConsorcio;
	private JCheckBox checkBoxAgua;

	private String nombreBarrioAntiguo;
	private boolean modoModificar = false;
	private JTextField textFieldFecha;
	
	/**
	 * @wbp.parser.constructor
	 */
	public AgregarBarrio(JFrame marco, MenuBarrio menuBarrio, String nombreBarrioAntiguo) {
		this.marco = marco;
		this.menuBarrio = menuBarrio;
		this.nombreBarrioAntiguo = nombreBarrioAntiguo;
		modoModificar = true;
		setBounds(0, 0, 750, 500);
		setLayout(null);
	
		crearComboBox();
		crearLabels();
		crearBotones();
		crearSpinner();
		crearTextFields();
		eventos();
		
		crearDiseñoTrazadoFormal();
		crearDiseñoComplejos();
		crearDiseñoUrbanizacion();
		
		cambiarDiseño();
		cargarDatosParaModificar();
	}
	

	
	
	public AgregarBarrio(JFrame marco, MenuBarrio menuBarrio) {
		this.marco = marco;
		this.menuBarrio = menuBarrio;
		modoModificar = false;
		setBounds(0, 0, 750, 500);
		setLayout(null);
	
		crearComboBox();
		crearLabels();
		crearBotones();
		crearSpinner();
		crearTextFields();
		eventos();
		
		crearDiseñoTrazadoFormal();
		crearDiseñoComplejos();
		crearDiseñoUrbanizacion();
		
		cambiarDiseño();
	}
	public void crearSpinner() {
		spinnerSuperficie = new JSpinner();
		spinnerSuperficie.setBounds(119, 184, 107, 17);
		spinnerSuperficie.setModel(new SpinnerNumberModel(
				Float.valueOf(0),   // valor inicial
    Float.valueOf(0),   // mínimo
    Float.valueOf(100000), // máximo
    Float.valueOf(1)));   // paso);
		add(spinnerSuperficie);
	}
	
	public void cargarDatosParaModificar() {
		Barrio b = Sentencia.conexionBarrio.buscarBarrioPorNombre(nombreBarrioAntiguo);
		
		textFieldNombre.setText(b.getNombre());
		
		spinnerSuperficie.setValue(b.getSuperficieHectarea());
		if(b instanceof TrazadoFormal) {
			TrazadoFormal bTF = (TrazadoFormal) b;
			
			comboBoxTipoBarrio.setSelectedItem("Trazado Formal");
			cambiarDiseño();
			
			spinnerCantEdificios.setValue(bTF.getCantEdificios());
			spinnerPorcentajeAsfalto.setValue(bTF.getPorcetajeAsfalto());
		}
		else if(b instanceof ComplejosHabitacionales) {
			ComplejosHabitacionales bCH = (ComplejosHabitacionales) b;
			
			comboBoxTipoBarrio.setSelectedItem("Complejos Habitacionales");
			cambiarDiseño();
			
			spinnerMonoBlocks.setValue(bCH.getCantMonoblocks());
			checkBoxConsorcio.setSelected(bCH.getSiTieneConsorcio());
			
		}
		else if(b instanceof UrbanizacionPlanificada){
			UrbanizacionPlanificada bUP = (UrbanizacionPlanificada) b;
			
			comboBoxTipoBarrio.setSelectedItem("Urbanizacion Planificada");
			cambiarDiseño();
			
			textFieldLey.setText(bUP.getLeyLegislatura());
			checkBoxAgua.setSelected(bUP.getConexionAguaPotable());
		}
		
		comboBoxComuna.setSelectedItem(Sentencia.conexionBarrio.conseguirNumeroSedeBarrioAsociado(nombreBarrioAntiguo));
		labelNombreComuna.setText(conseguirNombreComunaComboBox());

		
	}
	
	public void reiniciarCarga() {
		
		textFieldNombre.setText("");
		
		spinnerSuperficie.setValue(0);
		

		comboBoxTipoBarrio.setSelectedItem("Trazado Formal");
			
		spinnerCantEdificios.setValue(0);
		spinnerPorcentajeAsfalto.setValue(0);
		
		spinnerMonoBlocks.setValue(0);
		checkBoxConsorcio.setSelected(false);
			
		textFieldLey.setText("");
		checkBoxAgua.setSelected(false);
		
		comboBoxComuna.setSelectedIndex(0);
		labelNombreComuna.setText(conseguirNombreComunaComboBox());

		
	}
	
	public void crearLabels() {
		if(modoModificar) {
			labelTitulo = new JLabel("Menu Modificar Barrios");
		}else {
			labelTitulo = new JLabel("Menu Cargar Barrios");
		}
		labelTitulo.setBounds(321, 23, 145, 14);
		add(labelTitulo);
		
		labelNombre = new JLabel("Nombre");
		labelNombre.setBounds(10, 110, 83, 14);
		add(labelNombre);
		
		labelSuperficie = new JLabel("Superficie");
		labelSuperficie.setBounds(10, 186, 93, 14);
		add(labelSuperficie);
		
		labelTipo = new JLabel("Tipo de Barrio");
		labelTipo.setBounds(10, 252, 83, 14);
		add(labelTipo);
		
		labelDatosEspecificos = new JLabel("Datos Especificos");
		labelDatosEspecificos.setBounds(481, 73, 151, 14);
		add(labelDatosEspecificos);
	
		labelAsignarComuna = new JLabel("Asignar Comuna");
		labelAsignarComuna.setBounds(10, 317, 83, 14);
		add(labelAsignarComuna);
		
		labelEspecifico1 = new JLabel("Cantidad de Edificios");
		labelEspecifico1.setBounds(348, 110, 127, 14);
		add(labelEspecifico1);
		
		labelEspecifico2 = new JLabel("Porcentaje de Asfalto");
		labelEspecifico2.setBounds(348, 186, 181, 14);
		add(labelEspecifico2);
		
		labelNombreComuna = new JLabel("Nombre Comuna");
		labelNombreComuna.setBounds(10, 356, 107, 14);
		add(labelNombreComuna);

		labelTextoNombreComuna = new JLabel(conseguirNombreComunaComboBox());
		labelTextoNombreComuna.setBounds(119, 356, 146, 14);
		add(labelTextoNombreComuna);
		
		labelFecha = new JLabel("Fecha de Fundación");
		labelFecha.setBounds(350, 287, 111, 23);
		add(labelFecha);
	}
	
	
	public void crearBotones() {
		botonCargar = new JButton("Cargar");
		botonCargar.setBounds(319, 368, 107, 23);
		add(botonCargar);
		
		botonVolver = new JButton("Volver");
		botonVolver.setBounds(10, 425, 89, 23);
		add(botonVolver);
		
	}
	
	public void eventos() {
		comboBoxTipoBarrio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cambiarDiseño();
			}
		});
		
		botonCargar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Barrio b = cargarBarrio();
				
				String numeroSedeComuna = (String) comboBoxComuna.getSelectedItem(); 
				
				
				if(!Sentencia.conexionBarrio.existeBarrioConEsteNombre(b.getNombre()) && !b.getNombre().equals(nombreBarrioAntiguo)) {
					
					if(modoModificar) {
						JOptionPane.showMessageDialog(panelActual, "Modificado con exito!");
						
						Sentencia.conexionBarrio.modificarBarrioElegido(b,nombreBarrioAntiguo,numeroSedeComuna);
						marco.setContentPane(menuBarrio);
					}
					
					else {
						Sentencia.conexionBarrio.cargarBarrio(b, numeroSedeComuna);
						JOptionPane.showMessageDialog(panelActual, "Cargado con exito!!!");
						reiniciarCarga();
					}
				}
				else {
					JOptionPane.showMessageDialog(panelActual, "Ya existe un barrio con ese nombre, cambielo");
					textFieldNombre.setText("");
				}
			}
		});
		
		botonVolver.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				marco.setContentPane(menuBarrio);
			}
		});
		
		comboBoxComuna.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombreComuna = conseguirNombreComunaComboBox();
				
				labelTextoNombreComuna.setText(nombreComuna);
			}
		});
	}
	
	public String conseguirNombreComunaComboBox() {
		String numeroSedeComuna = (String) comboBoxComuna.getSelectedItem(); 
		
		Comuna comunaEspecifica = Sentencia.conexionComuna.conseguirComunaeEspecifica(numeroSedeComuna);
		
		String nombreComuna = comunaEspecifica.getNombreComuna();
		
		
		return nombreComuna;
	}
	
	
	public void cambiarTextoSpinnerEspecifico(String nombre1,String nombre2) {
		labelEspecifico1.setText(nombre1);
		labelEspecifico2.setText(nombre2);
	}
	
	
	public void crearComboBox() {
		comboBoxTipoBarrio = new JComboBox();
		comboBoxTipoBarrio.setBounds(119, 248, 145, 22);
		add(comboBoxTipoBarrio);
		
		comboBoxComuna = new JComboBox();
		comboBoxComuna.setBounds(119, 313, 145, 22);
		add(comboBoxComuna);
		
		cargarComboBox();
	}
	
	public void crearTextFields() {
		textFieldNombre = new JTextField();
		textFieldNombre.setBounds(119, 107, 148, 20);
		add(textFieldNombre);
		textFieldNombre.setColumns(10);
		
		textFieldFecha = new JTextField();
		textFieldFecha.setBounds(521, 288, 86, 20);
		add(textFieldFecha);
		textFieldFecha.setColumns(10);
		
	}
	
	/**
	 * Crear diseño especial de los complejos habitacionales
	 * 
	 * 
	**/
	public void crearDiseñoComplejos() {
		cambiarTextoSpinnerEspecifico("Cantidad de monoblocks","Tiene consorcio?");
		
		spinnerMonoBlocks = new JSpinner();
		spinnerMonoBlocks.setModel(new SpinnerNumberModel(0, 0, 400, 1));
		spinnerMonoBlocks.setBounds(539, 107, 53, 20);
		add(spinnerMonoBlocks);
		
		
		checkBoxConsorcio = new JCheckBox("");
		checkBoxConsorcio.setBounds(562, 186, 97, 23);
		add(checkBoxConsorcio);
	}
	
	/**
	 * Crear diseño especial de las Urbanizaciones Planificadas
	 * 
	 * 
	**/
	public void crearDiseñoUrbanizacion() {
		cambiarTextoSpinnerEspecifico("Numero de ley","Tiene conexión de agua?");
		
		textFieldLey = new JTextField();
		textFieldLey.setBounds(491, 107, 116, 20);
		add(textFieldLey);
		textFieldLey.setColumns(10);
		
		checkBoxAgua = new JCheckBox("");
		checkBoxAgua.setBounds(555, 182, 97, 23);
		add(checkBoxAgua);
	
	}
	
	/**
	 * Hacer el diseño especifico a dinamico
	 * 
	 * 
	**/
	public void cambiarDiseño() {

	    String tipo = (String) comboBoxTipoBarrio.getSelectedItem();

	    // ocultar todos los componentes q sean especificos del tipo

	    spinnerCantEdificios.setVisible(false);
	    spinnerPorcentajeAsfalto.setVisible(false);

	    spinnerMonoBlocks.setVisible(false);
	    checkBoxConsorcio.setVisible(false);

	    textFieldLey.setVisible(false);
	    checkBoxAgua.setVisible(false);

	    // checkeo el tipo y muestro los correspondientes solamente
	    if (tipo.equals("Trazado Formal")) {
	    	cambiarTextoSpinnerEspecifico("Cantidad de Edificios","Porcentaje de Asfalto");

	        spinnerCantEdificios.setVisible(true);
	        spinnerPorcentajeAsfalto.setVisible(true);

	    } else if (tipo.equals("Complejos Habitacionales")) {
	    	cambiarTextoSpinnerEspecifico("Cantidad de monoblocks","Tiene consorcio?");

	        spinnerMonoBlocks.setVisible(true);
	        checkBoxConsorcio.setVisible(true);

	    } else if (tipo.equals("Urbanizacion Planificada")) {
	    	cambiarTextoSpinnerEspecifico("Numero de ley","Tiene conexión de agua?");

	        textFieldLey.setVisible(true);
	        checkBoxAgua.setVisible(true);
	    }

	    revalidate();
	    repaint();
	}
	
	/**
	 * Crear diseño especial del trazado formal
	 * 
	 * 
	**/
	public void crearDiseñoTrazadoFormal() {
		cambiarTextoSpinnerEspecifico("Cantidad de Edificios","Porcentaje de Asfalto");
		
		spinnerCantEdificios = new JSpinner();
		spinnerCantEdificios.setModel(new SpinnerNumberModel(0, 0, 400, 1));
		spinnerCantEdificios.setBounds(549, 107, 55, 20);
		add(spinnerCantEdificios);
		
		spinnerPorcentajeAsfalto = new JSpinner();
		spinnerPorcentajeAsfalto.setModel(new SpinnerNumberModel(0, 0, 100, 1));
		spinnerPorcentajeAsfalto.setBounds(549, 183, 55, 20);
		add(spinnerPorcentajeAsfalto);
	}
	
	public void cargarComboBox() {
		comboBoxTipoBarrio.addItem("Trazado Formal");
		comboBoxTipoBarrio.addItem("Complejos Habitacionales");
		comboBoxTipoBarrio.addItem("Urbanizacion Planificada");
		
		
		
		for(Comuna comuna: Sentencia.conexionComuna.conseguirTodasLasComunas()) {
			comboBoxComuna.addItem(comuna.getNumerocomuna());
		}
		
	}
	
	public Barrio cargarBarrio() {
		Barrio b = null;
		
		String nombre = textFieldNombre.getText();
		float superficie = (float) spinnerSuperficie.getValue();
		String fech = textFieldFecha.getText();
		LocalDate fecha = LocalDate.parse(fech);
		
		int cantMonoblocks;
		boolean tieneConsorcio;
		
		int cantEdificios;
		int porcentajeAsfalto;
		
		String numLey; 
		boolean conexionAgua;
		
		String tipo = (String) comboBoxTipoBarrio.getSelectedItem();
		
		switch(tipo) {
		case "Trazado Formal":
			
			cantEdificios = (int) spinnerCantEdificios.getValue();
			porcentajeAsfalto = (int) spinnerPorcentajeAsfalto.getValue();
			
			b = (Barrio) new TrazadoFormal(nombre,superficie, fecha,cantEdificios,porcentajeAsfalto);
			
			break;
		case "Complejos Habitacionales":
			
			cantMonoblocks = (int) spinnerMonoBlocks.getValue();
			tieneConsorcio = checkBoxConsorcio.isSelected();
			
			b = (Barrio) new ComplejosHabitacionales(nombre,superficie,fecha,cantMonoblocks,tieneConsorcio);
			break;
		case "Urbanizacion Planificada":
			
			numLey = textFieldLey.getText();
			conexionAgua = checkBoxAgua.isSelected();
			
			
			b = (Barrio) new UrbanizacionPlanificada(nombre,superficie,fecha,numLey,conexionAgua);
			break;
		}
		
		return b;
	}
}