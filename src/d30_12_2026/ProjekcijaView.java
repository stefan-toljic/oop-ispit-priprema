package d30_12_2026;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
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

public class ProjekcijaView extends JFrame {

	private final JTextField film = new JTextField(20);
	private final JTextField glumci = new JTextField(20);
	private final JTextField zanrovi = new JTextField(20);
	private final JTextField godina = new JTextField(20);
	private final JTextField bioskop = new JTextField(20);
	private final JTextField grad = new JTextField(20);
	private final JTextField organizator = new JTextField(20);
	private final JTextField sala = new JTextField(20);
	private final JRadioButton stil1 = new JRadioButton("Stil 1", true);
	private final JButton formatiraj = new JButton("Formatiraj");
	private final JButton ponisti = new JButton("Ponisti");
	private final JButton izlaz = new JButton("Izlaz");

	public static void main(String args[]) {
		SwingUtilities.invokeLater(() -> new ProjekcijaView().setVisible(true));
	}

	public ProjekcijaView() {
		super("Projekcija");
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setLayout(new BorderLayout(10, 10));
		this.add(new JLabel("Unos projekcije", JLabel.CENTER), BorderLayout.NORTH);
		this.add(napraviPanelPolja(), BorderLayout.CENTER);
		this.add(napraviPanelStilova(), BorderLayout.EAST);
		this.add(napraviPanelDugmadi(), BorderLayout.SOUTH);
		this.pack();
		this.setLocationRelativeTo(null);
		dodajListenere();
	}

	private void dodajRed(JPanel panel, String oznaka, JTextField polje) {
		panel.add(new JLabel(oznaka));
		panel.add(polje);
	}

	private JPanel napraviPanelPolja() {
		JPanel panel = new JPanel(new GridLayout(8, 2, 5, 5));
		dodajRed(panel, "Naziv filma:", film);
		dodajRed(panel, "Lista glumaca:", glumci);
		dodajRed(panel, "Zanrovi:", zanrovi);
		dodajRed(panel, "Godina izlaska:", godina);
		dodajRed(panel, "Naziv bioskopa:", bioskop);
		dodajRed(panel, "Grad:", grad);
		dodajRed(panel, "Organizator:", organizator);
		dodajRed(panel, "Broj sale:", sala);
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
			int s = Integer.parseInt(sala.getText().trim());
			Projekcija p = new Projekcija(film.getText(), glumci.getText(), zanrovi.getText(), g, bioskop.getText(), grad.getText(), organizator.getText(), s);
			int stil = stil1.isSelected() ? 1 : 2;
			JOptionPane.showMessageDialog(this, p.formatiraj(stil));
		} catch (NumberFormatException e) {
			greska("godina, brojSale: moraju biti brojevi");
		} catch (IllegalArgumentException e) {
			greska(e.getMessage());
		}
	}

	private void ponisti() {
		JTextField[] polja = { film, glumci, zanrovi, godina, bioskop, grad, organizator, sala };
		for (JTextField p : polja)
			p.setText("");
		stil1.setSelected(true);
	}
}
