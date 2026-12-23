package d23_12_2026;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Ispravka extends JFrame {

	public static final String BEZ_UNOSA = "---";

	private JTextField predjenaKilometrazaField, potrosenoGorivoField, cijenaGorivaField;
	private JButton izracunajButton, obrisiButton;
	private JLabel potrosnjaLabel, ukupanTrosakLabel, kategorijaPotrosnjeLabel;

	public Ispravka() {
		setTitle("Kalkulator potrosnje goriva");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(500, 400);
		setLocationRelativeTo(null);
		setLayout(new GridLayout(0, 2, 10, 10));
		// KOPONENTE
		add(new JLabel("Predjena kilometraza:"));
		predjenaKilometrazaField = new JTextField();
		add(predjenaKilometrazaField);
		add(new JLabel("Potroseno gorivo (L):"));
		potrosenoGorivoField = new JTextField();
		add(potrosenoGorivoField);
		add(new JLabel("Cijena goriva (E/L):"));
		cijenaGorivaField = new JTextField();
		add(cijenaGorivaField);
		izracunajButton = new JButton("Izracunaj");
		add(izracunajButton);
		obrisiButton = new JButton("Obrisi");
		add(obrisiButton);
		ObradaDogadjaja obrada = new ObradaDogadjaja();
		izracunajButton.addActionListener(obrada);
		obrisiButton.addActionListener(obrada);
		add(new JLabel("Potrosnja (L/100 km):"));
		potrosnjaLabel = new JLabel(BEZ_UNOSA);
		add(potrosnjaLabel);
		add(new JLabel("Ukupan trosak (E):"));
		ukupanTrosakLabel = new JLabel(BEZ_UNOSA);
		add(ukupanTrosakLabel);
		add(new JLabel("Kategorija potrosnje"));
		kategorijaPotrosnjeLabel = new JLabel(BEZ_UNOSA);
		add(kategorijaPotrosnjeLabel);
		/* setVisible */ setVisible(true);
	}

	private class ObradaDogadjaja implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == izracunajButton)
				izracunaj();
			else if (e.getSource() == obrisiButton)
				obrisi();
		}
	}

	/*
	 * VALIDACIJA { predjenaKilometraza, potrosenoGorivo, cijenaGoriva } 1.
	 * !Double.isFinite(...); 2. N >= 0
	 */
	private void validiraj(double kilometraza, double gorivo, double cijena) {
		if (!Double.isFinite(kilometraza) || kilometraza <= 0)
			throw new IllegalArgumentException("Neispravna kilometraza");
		if (!Double.isFinite(gorivo) || gorivo <= 0)
			throw new IllegalArgumentException("Neispravna kolicina goriva");
		if (!Double.isFinite(cijena) || cijena <= 0)
			throw new IllegalArgumentException("Neispravna cijena goriva");
	}

	private void izracunaj() {
		try {
			// AKVIZICIJA
			double kilometraza = Double.parseDouble(predjenaKilometrazaField.getText().trim());
			double gorivo = Double.parseDouble(potrosenoGorivoField.getText().trim());
			double cijena = Double.parseDouble(cijenaGorivaField.getText().trim());
			// VALIDACIJA
			validiraj(kilometraza, gorivo, cijena);
			// IZRACUNAVANJE
			double potrosnja = gorivo / kilometraza * 100;
			double trosak = gorivo * cijena;
			String kategorija;
			if (potrosnja < 6)
				kategorija = "Niska";
			else if (potrosnja <= 9)
				kategorija = "Umjerena";
			else
				kategorija = "Visoka";
			// PRIKAZ
			potrosnjaLabel.setText(String.format("%.2f", potrosnja));
			ukupanTrosakLabel.setText(String.format("%.2f", trosak));
			kategorijaPotrosnjeLabel.setText(kategorija);
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "Unos mora da bude broj");
		} catch (IllegalArgumentException e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
		}

	}

	private void obrisi() {
		predjenaKilometrazaField.setText("");
		potrosenoGorivoField.setText("");
		cijenaGorivaField.setText("");
		potrosnjaLabel.setText(BEZ_UNOSA);
		ukupanTrosakLabel.setText(BEZ_UNOSA);
		kategorijaPotrosnjeLabel.setText(BEZ_UNOSA);
	}

	public static void main(String args[]) {
		new Ispravka();
	}
}
