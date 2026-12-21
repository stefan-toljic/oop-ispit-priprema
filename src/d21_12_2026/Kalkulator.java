package d21_12_2026;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Kalkulator extends JFrame {

	private JTextField poljeA, poljeB;
	private JButton saberi, oduzmi, pomnozi, podijeli;
	private JLabel rezultatLabel;

	public Kalkulator() {
		setTitle("Kalkulator");
		setSize(400, 300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		// 4 REDA; 2 KOLONE; 10 pix HORIZ; 10 pix VERTI;
		setLayout(new GridLayout(0, 2, 10, 10)); // 0 = automatski
		// KOMPONENTE //
		poljeA = new JTextField();
		poljeB = new JTextField();
		add(new JLabel("Broj A:"));
		add(poljeA);
		add(new JLabel("Broj B:"));
		add(poljeB);
		saberi = new JButton("+");
		oduzmi = new JButton("-");
		pomnozi = new JButton("*");
		podijeli = new JButton("/");
		ObradaDugmadi obrada = new ObradaDugmadi();
		saberi.addActionListener(obrada);
		oduzmi.addActionListener(obrada);
		pomnozi.addActionListener(obrada);
		podijeli.addActionListener(obrada);
		add(saberi);
		add(oduzmi);
		add(pomnozi);
		add(podijeli);
		rezultatLabel = new JLabel("---");
		add(new JLabel("Rezultat:"));
		add(rezultatLabel);
		/* setVisible */ setVisible(true);
	}

	private class ObradaDugmadi implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			try {
				double a = Double.parseDouble(poljeA.getText().trim());
				double b = Double.parseDouble(poljeB.getText().trim());
				if (!Double.isFinite(a) || !Double.isFinite(b))
					throw new IllegalArgumentException("Neispravni brojevi");
				double rezultat = izracunaj(a, b, ((JButton) e.getSource()).getText());
				rezultatLabel.setText(String.format("%.2f", rezultat));
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(null, "Unosi moraju da budu brojevi");
			} catch (IllegalArgumentException ex) {
				JOptionPane.showMessageDialog(null, ex.getMessage());
			}
		}
	}
	
	private double izracunaj(double a, double b, String operacija) {
		switch (operacija) {
		case "+":
			return a + b;
		case "-":
			return a - b;
		case "*":
			return a * b;
		case "/":
			if (b == 0)
				throw new IllegalArgumentException("Dijeljenje nulom nije dozvoljeno");
			return a / b;
		default:
			throw new IllegalArgumentException("Nepoznata operacija");
		}
	}

	public static void main(String args[]) {
		new Kalkulator();
	}
}
