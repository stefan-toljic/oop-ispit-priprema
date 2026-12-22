package d22_12_2026;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class KalkulatorPopusta extends JFrame {

	public static final String DUGME_1 = "Izračunaj";
	public static final String DUGME_2 = "Obriši";

	private JTextField cijenaPolje, popustPolje;
	private JButton izracunaj, obrisi;
	private JLabel ustedaLabel, konacnaCijenaLabel;

	public KalkulatorPopusta() {
		setTitle("KalkulatorPopusta");
		setSize(500, 400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new GridLayout(0, 2, 10, 10));
		// KOMPONENTE
		cijenaPolje = new JTextField();
		popustPolje = new JTextField();
		add(new JLabel("Cijena (€):"));
		add(cijenaPolje);
		add(new JLabel("Popust (%):"));
		add(popustPolje);
		ObradaDogadjaja obrada = new ObradaDogadjaja();
		izracunaj = new JButton(DUGME_1);
		izracunaj.addActionListener(obrada);
		obrisi = new JButton(DUGME_2);
		obrisi.addActionListener(obrada);
		add(izracunaj);
		add(obrisi);
		ustedaLabel = new JLabel("---");
		add(new JLabel("Usteda:"));
		add(ustedaLabel);
		konacnaCijenaLabel = new JLabel("---");
		add(new JLabel("Konacna cijena:"));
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
				throw new IllegalArgumentException("Nepoznata operacija");
			}
		}
	}

	private void izracunaj() {
		try {
			// 1. PARSIRAM_VRIJESDNOST_POLJA
			double cijena = Double.parseDouble(cijenaPolje.getText().trim());
			double popust = Double.parseDouble(popustPolje.getText().trim());
			// 3. VALIDIRAM_VRIJEDNOSTI
			if (!Double.isFinite(cijena) || !Double.isFinite(popust) || cijena <= 0 || popust < 0 || popust > 100)
				throw new IllegalArgumentException("Neispravne vrijednosti");
			// 4. PROVJERA_PROSLA: RACUNAM
			double konacnaCijena = cijena * (1 - popust / 100);
			double usteda = cijena - konacnaCijena;
			// 5. PODESIM_TEKST_LABELAMA
			ustedaLabel.setText(String.format("%.2f", usteda));
			konacnaCijenaLabel.setText(String.format("%.2f", konacnaCijena));
		} catch (NumberFormatException e) {
			// 2. HANDLE-ujem_AKO_NIJE_BROJ
			JOptionPane.showMessageDialog(null, "Unos mora da bude broj");
		} catch (IllegalArgumentException e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
		}
	}

	private void obrisi() {
		cijenaPolje.setText("");
		popustPolje.setText("");
		ustedaLabel.setText("---");
		konacnaCijenaLabel.setText("---");
	}

	public static void main(String args[]) {
		new KalkulatorPopusta();
	}
}
