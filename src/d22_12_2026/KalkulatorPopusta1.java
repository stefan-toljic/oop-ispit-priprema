package d22_12_2026;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class KalkulatorPopusta1 extends JFrame {

	public static final String DUGME_1 = "Izračunaj";
	public static final String DUGME_2 = "Obriši";

	private JTextField cijenaField, popustField;
	private JButton izracunajButton, obrisiButton;
	private JLabel ustedaLabel, konacnaCijenaLabel;

	public KalkulatorPopusta1() {
		setTitle("Kalkulator popusta");
		setSize(500, 400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new GridLayout(0, 2, 10, 10));
		// KOMPONENTE
		add(new JLabel("Cijena (€):"));
		cijenaField = new JTextField();
		add(cijenaField);
		add(new JLabel("Popust (%):"));
		popustField = new JTextField();
		add(popustField);
		ObradaDogadjaja obrada = new ObradaDogadjaja();
		izracunajButton = new JButton(DUGME_1);
		izracunajButton.addActionListener(obrada);
		obrisiButton = new JButton(DUGME_2);
		obrisiButton.addActionListener(obrada);
		add(izracunajButton);
		add(obrisiButton);
		add(new JLabel("Ušteda:"));
		ustedaLabel = new JLabel("---");
		add(ustedaLabel);
		add(new JLabel("Konačna cijena:"));
		konacnaCijenaLabel = new JLabel("---");
		add(konacnaCijenaLabel);
		/* setVisible */ setVisible(true);
	}

	private class ObradaDogadjaja implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			switch (((JButton) e.getSource()).getText()) {
			case DUGME_1:
				izracunaj();
				break;
			case DUGME_2:
				obrisi();
				break;
			default:
				throw new IllegalArgumentException("Nepoznata akcija");
			}
		}
	}

	private void izracunaj() {
		try {
			double cijena = Double.parseDouble(cijenaField.getText().trim());
			double popust = Double.parseDouble(popustField.getText().trim());
			if (!Double.isFinite(cijena) || !Double.isFinite(popust) || cijena <= 0 || popust < 0 || popust > 100)
				throw new IllegalArgumentException("Unos nije validan");
			double konacnaCijena = cijena * (1 - popust / 100);
			double usteda = cijena - konacnaCijena;
			ustedaLabel.setText(String.format("%.2f", usteda));
			konacnaCijenaLabel.setText(String.format("%.2f", konacnaCijena));
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "Unos mora da bude broj");
		} catch (IllegalArgumentException e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
		}
	}

	private void obrisi() {
		cijenaField.setText("");
		popustField.setText("");
		ustedaLabel.setText("---");
		konacnaCijenaLabel.setText("---");
	}

	public static void main(String args[]) {
		new KalkulatorPopusta1();
	}
}
