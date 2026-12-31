package d31_12_2026_sim2;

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

	private final JTextField rad = new JTextField(20);
	private final JTextField autori = new JTextField(20);
	private final JTextField rijeci = new JTextField(20);
	private final JTextField godina = new JTextField(20);
	private final JTextField simpozijum = new JTextField(20);
	private final JTextField mjesto = new JTextField(20);
	private final JTextField organizator = new JTextField(20);
	private final JTextField broj = new JTextField(20);
	private final JRadioButton stil2 = new JRadioButton("Stil 2", true);
	private final JButton formatiraj = new JButton("Formatiraj");
	private final JButton ponisti = new JButton("Ponisti");
	private final JButton izlaz = new JButton("Izlaz");

	public static void main(String args[]) {
		SwingUtilities.invokeLater(() -> new GUI().setVisible(true));
	}

	public GUI() {
		super("Simpozijumski rad");
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setLayout(new BorderLayout(10, 10));
		add(new JLabel("Unos podataka o simpozijumskom radu", JLabel.CENTER), BorderLayout.NORTH);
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
		dodajRed(panel, "Naziv rada:", rad);
		dodajRed(panel, "Lista autora:", autori);
		dodajRed(panel, "Kljucne rijeci:", rijeci);
		dodajRed(panel, "Godina objave:", godina);
		dodajRed(panel, "Naziv simpozijuma:", simpozijum);
		dodajRed(panel, "Mjesto odrzavanja:", mjesto);
		dodajRed(panel, "Organizator:", organizator);
		dodajRed(panel, "Broj simpozijuma:", broj);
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
			int b = Integer.parseInt(broj.getText().trim());
			SimpozijumskiRad s = new SimpozijumskiRad(rad.getText(), autori.getText(), rijeci.getText(), g,
					simpozijum.getText(), mjesto.getText(), organizator.getText(), b);
			int stil = stil2.isSelected() ? 2 : 1;
			JOptionPane.showMessageDialog(this, s.formatirajZapisRada(stil), "Zapis rada",
					JOptionPane.INFORMATION_MESSAGE);
		} catch (NumberFormatException e) {
			greska("godina, broj: moraju da budu brojevi");
		} catch (IllegalArgumentException e) {
			greska(e.getMessage());
		}
	}

	private void ponisti() {
		JTextField polja[] = { rad, autori, rijeci, godina, simpozijum, mjesto, organizator, broj };
		for (JTextField p : polja)
			p.setText("");
		stil2.setSelected(true);
	}
}
