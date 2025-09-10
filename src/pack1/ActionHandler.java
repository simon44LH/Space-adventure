package pack1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ActionHandler implements ActionListener {

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == Var.btnresume) {

			Var.imSpiel = true;
			Var.imShop = false;
			Var.imOptionen = false;
			Var.imMenü = false;
			Var.btnresume.setVisible(false);
			Var.btnoptionen.setVisible(false);
			Var.btnshop.setVisible(false);
			Var.btnexit.setVisible(false);

			Var.btnupgrade1.setVisible(false);
			Var.btnupgrade2.setVisible(false);
			Var.btnupgrade3.setVisible(false);
			Var.btnleben.setVisible(false);

			KeyHandler.tempKeyhandler = 0;
			Aktualisierung.tempAktualisierung = 0;

			Var.jf1.requestFocus();

		}

		else if (e.getSource() == Var.btnshop) {

			Var.imSpiel = false;
			Var.imShop = true;
			Var.imOptionen = false;
			Var.imMenü = false;
			Var.btnresume.setVisible(true);
			Var.btnoptionen.setVisible(false);
			Var.btnshop.setVisible(false);
			Var.btnexit.setVisible(false);

			Var.btnupgrade1.setVisible(true);
			Var.btnupgrade2.setVisible(true);
			Var.btnupgrade3.setVisible(true);
			Var.btnleben.setVisible(true);

			KeyHandler.tempKeyhandler = 1;

			Var.jf1.requestFocus();

		}

		else if (e.getSource() == Var.btnoptionen) {

			Var.imSpiel = false;
			Var.imShop = false;
			Var.imOptionen = true;
			Var.imMenü = false;
			Var.btnresume.setVisible(true);
			Var.btnoptionen.setVisible(false);
			Var.btnshop.setVisible(false);
			Var.btnexit.setVisible(false);

			KeyHandler.tempKeyhandler = 1;

			Var.jf1.requestFocus();

		}

		else if (e.getSource() == Var.btnexit) {
			System.exit(0);

		}

		else if (e.getSource() == Var.btnupgrade1) {
			if (Var.credit >= Var.up1preis) {
				Var.maxleben += 1;
				Var.leben = Var.maxleben;
				Var.credit -= Var.up1preis;
				Var.up1preis = (Var.up1preis * 2);
				Var.up1anzahl += 1;

			}
			Var.jf1.requestFocus();

		}

		else if (e.getSource() == Var.btnupgrade2) {

			if (Var.credit >= Var.up2preis) {
				Var.maxammo += (Var.up2preis/10*5); 
				Var.ammo = Var.maxammo;
				Var.credit -= Var.up2preis;
				Var.up2preis = (Var.up2preis * 2);
			
			}
			
			Var.jf1.requestFocus();

		}

		else if (e.getSource() == Var.btnupgrade3) {

			if (Var.credit >= Var.up3preis) {
				Var.credit -= Var.up3preis;
				Var.up3preis = (Var.up3preis * 2);
				Var.up3anzahl += 1;
				
				Var.schildanzahl = Var.up3anzahl;
			}

			Var.jf1.requestFocus();

		}

		else if (e.getSource() == Var.btnleben) {

			if (Var.credit >= Var.uplebenpreis) {
				Var.credit -= Var.uplebenpreis;
				Var.leben = Var.maxleben;
			}
			Var.jf1.requestFocus();

		}
	}
}
