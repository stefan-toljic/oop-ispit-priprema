package seminar_ispit;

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

public class SeminarView extends JFrame {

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

	public static void main(String args[]) {
		SwingUtilities.invokeLater(() -> new SeminarView().setVisible(true));
	}

	public SeminarView() {
		super("Seminar");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLayout(new BorderLayout(10, 10));
		add(new JLabel("Unos seminara", JLabel.CENTER), BorderLayout.NORTH);
		add(napraviPanelPolja(), BorderLayout.CENTER);
		add(napraviPanelStilova(), BorderLayout.EAST);
		add(napraviPanelDugmadi(), BorderLayout.SOUTH);
		pack();
		setLocationRelativeTo(null);
		dodajListenere();
	}

	private void dodajRed(JPanel panel, String oznaka, JTextField polje) {
		panel.add(new JLabel(oznaka));
		panel.add(polje);
	}

	private JPanel napraviPanelPolja() {
		JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
		dodajRed(panel, "Naziv:", naziv);
		dodajRed(panel, "Predavaci:", predavaci);
		dodajRed(panel, "Kljucne rijeci:", rijeci);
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
			int t = Integer.parseInt(trajanje.getText().trim());
			Seminar s = new Seminar(naziv.getText(), predavaci.getText(), rijeci.getText(), g, grad.getText(),
					organizator.getText(), t);
			int stil = stil1.isSelected() ? 1 : 2;
			JOptionPane.showMessageDialog(this, s.formatiraj(stil), "Zapis seminara", JOptionPane.INFORMATION_MESSAGE);
		} catch (NumberFormatException e) {
			greska("Godina i trajanje moraju biti cijeli brojevi");
		} catch (IllegalArgumentException e) {
			greska(e.getMessage());
		}
	}

	private void ponisti() {
		JTextField[] polja = { naziv, predavaci, rijeci, grad, organizator, godina, trajanje };
		for (JTextField p : polja)
			p.setText("");
		stil1.setSelected(true);
	}
}
