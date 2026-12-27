package d27_12_2026;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class View1 extends JFrame {

	public static void main(String args[]) {
		SwingUtilities.invokeLater(() -> new View1().setVisible(true));
	}

	// TEKST_POLJA
	private final JTextField naziv = new JTextField(20);
	private final JTextField predavaci = new JTextField(20);
	private final JTextField kljucneRijeci = new JTextField(20);
	private final JTextField grad = new JTextField(20);
	private final JTextField organizator = new JTextField(20);
	private final JTextField godina = new JTextField(20);
	private final JTextField trajanje = new JTextField(20);
	// RADIO_BUTTON
	private final JRadioButton stil1 = new JRadioButton("Stil 1", true);
	// DUGMAD
	private final JButton formatiraj = new JButton("Formatiraj");
	private final JButton ponisti = new JButton("Ponisti");
	private final JButton izlaz = new JButton("Izlaz");

	public View1() {
		super("Seminar");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLayout(new BorderLayout(10, 10));
		add(new JLabel("Unos seminara", JLabel.CENTER), BorderLayout.NORTH);
		add(napraviPanelPolja(), BorderLayout.CENTER);
		add(napraviPanelStilova(), BorderLayout.EAST);
		add(napraviPanelDugmadi(), BorderLayout.SOUTH);
		pack();
		setLocationRelativeTo(null);
	}

	private void dodajRed(JPanel panel, String oznaka, JTextField polje) {
		panel.add(new JLabel(oznaka));
		panel.add(polje);
	}

	private JPanel napraviPanelPolja() {
		JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
		dodajRed(panel, "Naziv:", naziv);
		dodajRed(panel, "Predavaci:", predavaci);
		dodajRed(panel, "Kljucne rijeci:", kljucneRijeci);
		dodajRed(panel, "Grad:", grad);
		dodajRed(panel, "Organizator:", organizator);
		dodajRed(panel, "Godina:", godina);
		dodajRed(panel, "Trajanje (h):", trajanje);
		return panel;
	}

	private JPanel napraviPanelStilova() {
		JPanel panel = new JPanel(new GridLayout(3, 1));
		JRadioButton stil2 = new JRadioButton("Stil 2");
		ButtonGroup grupa = new ButtonGroup();
		grupa.add(stil1);
		grupa.add(stil2);
		panel.add(new JLabel("Format"));
		panel.add(stil1);
		panel.add(stil2);
		return panel;
	}

	private JPanel napraviPanelDugmadi() {
		JPanel panel = new JPanel(new FlowLayout());
		panel.add(formatiraj);
		panel.add(ponisti);
		panel.add(izlaz);
		return panel;
	}
}
