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

public class View3 extends JFrame {

	public static void main(String args[]) {
		SwingUtilities.invokeLater(() -> new View3().setVisible(true));
	}

	private final JTextField naziv = new JTextField(20);
	private final JTextField predavaci = new JTextField(20);
	private final JTextField rijeci = new JTextField(20);
	private final JTextField grad = new JTextField(20);
	private final JTextField organizator = new JTextField(20);
	private final JTextField godina = new JTextField(20);
	private final JTextField trajanje = new JTextField(20);
	private final JRadioButton stil1 = new JRadioButton("Stil 1", true);
	private final JButton formatiraj = new JButton("Formatiraj");
	private final JButton ponisti = new JButton("Ponisti");
	private final JButton izlaz = new JButton("Izlaz");

	public View3() {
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

	private void napraviRed(JPanel panel, String oznaka, JTextField polje) {
		panel.add(new JLabel(oznaka));
		panel.add(polje);
	}

	private JPanel napraviPanelPolja() {
		JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
		napraviRed(panel, "Naziv:", naziv);
		napraviRed(panel, "Predavaci:", predavaci);
		napraviRed(panel, "Kljucne rijeci:", rijeci);
		napraviRed(panel, "Grad:", grad);
		napraviRed(panel, "Organizator", organizator);
		napraviRed(panel, "Godina:", godina);
		napraviRed(panel, "Trajanje (h):", trajanje);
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
