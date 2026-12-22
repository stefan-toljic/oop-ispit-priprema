package d22_12_2026;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class EvidencijaStudenata extends JFrame {

	public static final String DUGME_1 = "Izračunaj";
	public static final String DUGME_2 = "Obriši";
	public static final String BEZ_UNOSA = "---";

	private JTextField imeIPrezimeField, brojIndeksaField, kolokvijumField, ispitField;
	private JButton izracunajButton, obrisiButton;
	private JLabel ukupnoBodovaLabel, ocjenaLabel, statusLabel;

	public EvidencijaStudenata() {
		setTitle("Evidencija studenata");
		setSize(500, 400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new GridLayout(0, 2, 10, 10));
		// KOMPONENTE
		add(new JLabel("Ime i prezime:"));
		imeIPrezimeField = new JTextField();
		add(imeIPrezimeField);
		add(new JLabel("Broj indeksa:"));
		brojIndeksaField = new JTextField();
		add(brojIndeksaField);
		add(new JLabel("Kolokvijum:"));
		kolokvijumField = new JTextField();
		add(kolokvijumField);
		add(new JLabel("Ispit:"));
		ispitField = new JTextField();
		add(ispitField);
		ObradaDogadjaja obrada = new ObradaDogadjaja();
		izracunajButton = new JButton(DUGME_1);
		add(izracunajButton);
		izracunajButton.addActionListener(obrada);
		obrisiButton = new JButton(DUGME_2);
		add(obrisiButton);
		obrisiButton.addActionListener(obrada);
		add(new JLabel("Ukupno bodova:"));
		ukupnoBodovaLabel = new JLabel(BEZ_UNOSA);
		add(ukupnoBodovaLabel);
		add(new JLabel("Ocjena:"));
		ocjenaLabel = new JLabel(BEZ_UNOSA);
		add(ocjenaLabel);
		add(new JLabel("Status:"));
		statusLabel = new JLabel(BEZ_UNOSA);
		add(statusLabel);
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
			String ime = imeIPrezimeField.getText().trim();
			String indeks = brojIndeksaField.getText().trim();
			double kolokvijum = Double.parseDouble(kolokvijumField.getText().trim());
			double ispit = Double.parseDouble(ispitField.getText().trim());
			if (ime == null || ime.length() < 3 || indeks == null || indeks.isBlank() || !Double.isFinite(kolokvijum)
					|| !Double.isFinite(ispit) || kolokvijum < 0 || kolokvijum > 30 || ispit < 0 || ispit > 70)
				throw new IllegalArgumentException("Unos nije validan");
			double ukupnoBodova = kolokvijum + ispit;
			String ocjena, status = (ukupnoBodova >= 50) ? "Položio" : "Nije položio";
			if (ukupnoBodova < 50) {
				ocjena = "F";
			} else if (ukupnoBodova < 60) {
				ocjena = "E";
			} else if (ukupnoBodova < 70) {
				ocjena = "D";
			} else if (ukupnoBodova < 80) {
				ocjena = "C";
			} else if (ukupnoBodova < 90) {
				ocjena = "B";
			} else {
				ocjena = "A";
			}
			ukupnoBodovaLabel.setText(String.format("%.2f", ukupnoBodova));
			ocjenaLabel.setText(ocjena);
			statusLabel.setText(status);
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "Polje mora da bude broj");
		} catch (IllegalArgumentException e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
		}
	}

	private void obrisi() {
		imeIPrezimeField.setText("");
		brojIndeksaField.setText("");
		kolokvijumField.setText("");
		ispitField.setText("");
		ukupnoBodovaLabel.setText(BEZ_UNOSA);
		ocjenaLabel.setText(BEZ_UNOSA);
		statusLabel.setText(BEZ_UNOSA);
	}

	public static void main(String args[]) {
		new EvidencijaStudenata();
	}
}
