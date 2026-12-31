package d31_12_2026_sim4;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class GUI extends JFrame {

	private final JTextField poglavlje = new JTextField(20);
	private final JTextField autori = new JTextField(20);
	private final JTextField oblasti = new JTextField(20);
	private final JTextField godina = new JTextField(20);
	private final JTextField zbornik = new JTextField(20);
	private final JTextField izdavac = new JTextField(20);
	private final JTextField prva = new JTextField(20);
	private final JTextField posljednja = new JTextField(20);
	private final JRadioButton stil2 = new JRadioButton("Stil 2", true);
	private final JButton formatiraj = new JButton("Formatiraj");
	private final JButton ponisti = new JButton("Ponisti");
	private final JButton izlaz = new JButton("Izlaz");

	public static void main(String args[]) {
		SwingUtilities.invokeLater(() -> new GUI().setVisible(true));
	}

	public GUI() {
		super("Poglavlje zbornika");
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setLayout(new BorderLayout(10, 10));
		add(new JLabel("Unos podataka o poglavlju zbornika", JLabel.CENTER), BorderLayout.NORTH);
		add(napraviPanelPolja(), BorderLayout.CENTER);
		add(napraviPanelStilova(), BorderLayout.EAST);
		add(napraviPanelDugmadi(), BorderLayout.SOUTH);
		this.pack();
		this.setLocationRelativeTo(null);
		dodajListenere();
	}

	private static void dodajRed(JPanel panel, String oznaka, JTextField polje) {
		panel.add(new JLabel(oznaka));
		panel.add(polje);
	}

	private JPanel napraviPanelPolja() {
		JPanel panel = new JPanel(new GridLayout(8, 2, 5, 5));
		dodajRed(panel, "Naslov poglavlja:", poglavlje);
		dodajRed(panel, "Lista autora:", autori);
		dodajRed(panel, "Oblasti:", oblasti);
		dodajRed(panel, "Godina izdavanja:", godina);
		dodajRed(panel, "Naziv zbornika:", zbornik);
		dodajRed(panel, "Izdavac:", izdavac);
		dodajRed(panel, "Prva strana:", prva);
		dodajRed(panel, "Posljednja strana:", posljednja);
		return panel;
	}

	private JPanel napraviPanelStilova() {
		JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
		JRadioButton stil1 = new JRadioButton("Stil 1");
		ButtonGroup grupa = new ButtonGroup();
		grupa.add(stil1);
		grupa.add(stil2);
		panel.add(new JLabel("Format zapisa"));
		panel.add(stil1);
		panel.add(stil2);
		return panel;
	}

	private JPanel napraviPanelDugmadi() {
		JPanel panel = new JPanel(new GridLayout(1, 3, 5, 5));
		panel.add(formatiraj);
		panel.add(ponisti);
		panel.add(izlaz);
		return panel;
	}

	private void dodajListenere() {
		formatiraj.addActionListener(l -> formatiraj());
		ponisti.addActionListener(l -> ponisti());
		izlaz.addActionListener(l -> dispose());
	}

	private void greska(String poruka) {
		JOptionPane.showMessageDialog(this, poruka, "Greska", JOptionPane.ERROR_MESSAGE);
	}

	private void formatiraj() {
		try {
			int g = Integer.parseInt(godina.getText().trim());
			int pr = Integer.parseInt(prva.getText().trim());
			int po = Integer.parseInt(posljednja.getText().trim());
			PoglavljeZbornika pz = new PoglavljeZbornika(poglavlje.getText(), autori.getText(), oblasti.getText(), g,
					zbornik.getText(), izdavac.getText(), pr, po);
			int stil = stil2.isSelected() ? 2 : 1;
			JOptionPane.showMessageDialog(this, pz.formatirajZapisPoglavlja(stil), "Zapis poglavlja",
					JOptionPane.INFORMATION_MESSAGE);
		} catch (NumberFormatException e) {
			greska("godina, prva, posljednja: moraju biti brojevi");
		} catch (IllegalArgumentException e) {
			greska(e.getMessage());
		}
	}

	private void ponisti() {
		JTextField polja[] = { poglavlje, autori, oblasti, godina, zbornik, izdavac, prva, posljednja };
		for (JTextField p : polja)
			p.setText("");
		stil2.setSelected(true);
	}
}
