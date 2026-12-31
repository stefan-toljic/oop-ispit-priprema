package d31_12_2026_sim3;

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

	private final JTextField inovacija = new JTextField(20);
	private final JTextField inovatori = new JTextField(20);
	private final JTextField tehnologije = new JTextField(20);
	private final JTextField godina = new JTextField(20);
	private final JTextField sajam = new JTextField(20);
	private final JTextField mjesto = new JTextField(20);
	private final JTextField organizator = new JTextField(20);
	private final JTextField broj = new JTextField(20);
	private final JRadioButton stil1 = new JRadioButton("Stil 1", true);
	private final JButton formatiraj = new JButton("Formatiraj");
	private final JButton ponisti = new JButton("Ponisti");
	private final JButton izlaz = new JButton("Izlaz");

	public static void main(String args[]) {
		SwingUtilities.invokeLater(() -> new GUI().setVisible(true));
	}

	public GUI() {
		super("Sajamski eksponat");
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setLayout(new BorderLayout(10, 10));
		add(new JLabel("Unos podataka o sajamskom eksponatu", JLabel.CENTER), BorderLayout.NORTH);
		add(napraviPanelPolja(), BorderLayout.CENTER);
		add(napraviPanelStilova(), BorderLayout.EAST);
		add(napraviPanelDugmadi(), BorderLayout.SOUTH);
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
		dodajRed(panel, "Naziv inovacije:", inovacija);
		dodajRed(panel, "Lista inovatora:", inovatori);
		dodajRed(panel, "Tehnologije:", tehnologije);
		dodajRed(panel, "Godina razvoja:", godina);
		dodajRed(panel, "Naziv sajma:", sajam);
		dodajRed(panel, "Mjesto odrzavanja:", mjesto);
		dodajRed(panel, "Organizator:", organizator);
		dodajRed(panel, "Broj sajma:", broj);
		return panel;
	}

	private JPanel napraviPanelStilova() {
		JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
		JRadioButton stil2 = new JRadioButton("Stil 2");
		ButtonGroup grupa = new ButtonGroup();
		grupa.add(stil2);
		grupa.add(stil1);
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
			int b = Integer.parseInt(broj.getText().trim());
			SajamskiEksponat se = new SajamskiEksponat(inovacija.getText(), inovatori.getText(), tehnologije.getText(),
					g, sajam.getText(), mjesto.getText(), organizator.getText(), b);
			int stil = stil1.isSelected() ? 1 : 2;
			JOptionPane.showMessageDialog(this, se.formatirajZapisEksponata(stil), "Zapis eksponata",
					JOptionPane.INFORMATION_MESSAGE);
		} catch (NumberFormatException e) {
			greska("godina, broj: moraju da budu brojevi");
		} catch (IllegalArgumentException e) {
			greska(e.getMessage());
		}
	}

	private void ponisti() {
		JTextField[] polja = { inovacija, inovatori, tehnologije, godina, sajam, mjesto, organizator, broj };
		for (JTextField p : polja)
			p.setText("");
		stil1.setSelected(true);
	}
}
