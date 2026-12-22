package d22_12_2026;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class PotrosnjaGoriva extends JFrame {

	public static final String DUGME_1 = "Izračunaj";
	public static final String DUGME_2 = "Obriši";
	public static final String BEZ_UNOSA = "---";

	private JTextField predjenaKilometrazaField, potrosenoGorivoField, cijenaGorivaField;
	private JButton izracunajButton, obrisiButton;
	private JLabel potrosnjaLabel, ukupanTrosakLabel, kategorijaPotrosnjeLabel;

	public PotrosnjaGoriva() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Kalkulator potrosnje goriva");
		setLayout(new GridLayout(0, 2, 10, 10));
		setSize(500, 400);
		setLocationRelativeTo(null);
		// KOMPONENTE
		add(new JLabel("Pređena kilometraža:"));
		predjenaKilometrazaField = new JTextField();
		add(predjenaKilometrazaField);
		add(new JLabel("Potrošeno gorivo (L):"));
		potrosenoGorivoField = new JTextField();
		add(potrosenoGorivoField);
		add(new JLabel("Cijena goriva (€/L):"));
		cijenaGorivaField = new JTextField();
		add(cijenaGorivaField);
		ObradaDogadjaja obrada = new ObradaDogadjaja();
		izracunajButton = new JButton(DUGME_1);
		add(izracunajButton);
		izracunajButton.addActionListener(obrada);
		obrisiButton = new JButton(DUGME_2);
		add(obrisiButton);
		obrisiButton.addActionListener(obrada);
		add(new JLabel("Potrošnja (L/100 km):"));
		potrosnjaLabel = new JLabel(BEZ_UNOSA);
		add(potrosnjaLabel);
		add(new JLabel("Ukupan trošak (€):"));
		ukupanTrosakLabel = new JLabel(BEZ_UNOSA);
		add(ukupanTrosakLabel);
		add(new JLabel("Kategorija potrošnje:"));
		kategorijaPotrosnjeLabel = new JLabel(BEZ_UNOSA);
		add(kategorijaPotrosnjeLabel);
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
			double predjenaKilometraza = Double.parseDouble(predjenaKilometrazaField.getText().trim());
			double potrosenoGorivo = Double.parseDouble(potrosenoGorivoField.getText().trim());
			double cijenaGoriva = Double.parseDouble(cijenaGorivaField.getText().trim());
			if (!Double.isFinite(predjenaKilometraza) || !Double.isFinite(potrosenoGorivo)
					|| !Double.isFinite(cijenaGoriva) || predjenaKilometraza <= 0 || potrosenoGorivo <= 0
					|| cijenaGoriva <= 0)
				throw new IllegalArgumentException("Unos nije validan");
			double potrosnja = potrosenoGorivo / predjenaKilometraza * 100;
			double trosak = potrosenoGorivo * cijenaGoriva;
			String kategorijaPotrosnje;
			if (potrosnja < 6)
				kategorijaPotrosnje = "Niska";
			else if (potrosnja <= 9)
				kategorijaPotrosnje = "Umjerena";
			else
				kategorijaPotrosnje = "Visoka";
			potrosnjaLabel.setText(String.format("%.2f", potrosnja));
			ukupanTrosakLabel.setText(String.format("%.2f", trosak));
			kategorijaPotrosnjeLabel.setText(kategorijaPotrosnje);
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

	public static void main(String argsp[]) {
		new PotrosnjaGoriva();
	}
}
