package d21_12_2026;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Konvertor extends JFrame {
	
	public static final String OZNAKA_1 = "°C → °F";
	public static final String OZNAKA_2 = "°F → °C";
	
	private JTextField poljeZaUnos;
	private JButton celzijusUFarenhajt, farenhajtUCelzijus;
	private JLabel rezultatLabel;

	public Konvertor() {
		setTitle("Konvertor");
		setSize(400, 300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		// LAYOUT: 0 R; 2 C; 10 pix H, 10 pix V;
		setLayout(new GridLayout(0, 2, 10, 10));
		// KOMPONENTE
		add(new JLabel("Temperatura:"));
		poljeZaUnos = new JTextField(); add(poljeZaUnos);
		celzijusUFarenhajt = new JButton(OZNAKA_1);
		farenhajtUCelzijus = new JButton(OZNAKA_2);
		ObradaDugmadi obrada = new ObradaDugmadi();
		celzijusUFarenhajt.addActionListener(obrada);
		farenhajtUCelzijus.addActionListener(obrada);
		add(celzijusUFarenhajt); add(farenhajtUCelzijus);
		add(new JLabel("Rezultat:")); rezultatLabel = new JLabel("---");
		add(rezultatLabel); /* setVisible */ setVisible(true);
	}
	
	private class ObradaDugmadi implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			try {
				double unos = Double.parseDouble(poljeZaUnos.getText().trim());
				if (!Double.isFinite(unos))
					throw new IllegalArgumentException("Neispravan unos");
				double rezultat = izracunaj(unos,
					((JButton) e.getSource()).getText().trim());
				rezultatLabel.setText(String.format("%.2f", rezultat));
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(null, "Unos mora da bude broj");
			} catch (IllegalArgumentException ex) {
				JOptionPane.showMessageDialog(null, ex.getMessage());
			} 
		}
	}
	
	private double izracunaj(double unos, String konverzija) {
		switch (konverzija) {
			case OZNAKA_1: return unos * 1.8 + 32;
			case OZNAKA_2: return (unos - 32) / 1.8;
			default: 
				throw new IllegalArgumentException("Nepoznata operacija");
		}
	}
	
	public static void main(String args[]) {
		new Konvertor();
	}
}
