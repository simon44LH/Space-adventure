package pack1;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JLabel;

public class Label extends JLabel {
	private int temp = 0;
	private static final long serialVersionUID = 1L;

	protected void paintComponent(Graphics g) {

		super.paintComponent(g);

		Graphics2D g2d = (Graphics2D) g;

		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		if (Var.imSpiel) {

			g.drawImage(Var.ib1, 0, Var.backgroundY1, 800, 600, null);
			g.drawImage(Var.ib2, 0, Var.backgroundY2, 800, 600, null);

			for (int i = 0; i <= 4; i++) {
				g.drawImage(Var.ischrott1, Var.schrottx1[i], Var.schrotty1[i], 45, 35, null);
			}

			for (int i = 0; i <= 1; i++) {
				g.drawImage(Var.ischrott2, Var.schrottx2[i], Var.schrotty2[i], 45, 35, null);
			}

			g.drawImage(Var.ischrott3, Var.schrottx3, Var.schrotty3, 45, 35, null);

			for (int i = 0; i <= 4; i++) {
				g.drawImage(Var.igegner1, Var.gegnerx[i], Var.gegnery[i], 80, 60, null);
			}

			if (Var.schusskollishion == true) {
				g.drawImage(Var.igegner, Var.posgegnerx, Var.posgegnery, 80, 76, null);
			}
			
			if (Var.flammeanimation == 0) {
				g.drawImage(Var.iflamme1, Var.x, Var.y + 70, 50, 50, null);
			} else if (Var.flammeanimation == 1) {
				g.drawImage(Var.iflamme2, Var.x, Var.y + 70, 50, 50, null);
			}

			if (Var.schildanzahl > 0 && Var.schildanzahl <= Var.ischild.length) {
				g.drawImage(Var.ischild[Var.schildanzahl-1], Var.x-10, Var.y-10, 70, 90, null);
			}
			
			else if (Var.schildanzahl > Var.ischild.length) {
				g.drawImage(Var.ischild[Var.schildarraymax], Var.x-10, Var.y-10, 70, 90, null);
			}
			
			if (Var.bolschuss == true) {
				g.drawImage(Var.ischuss, Var.schussx, Var.schussy, 30, 40, null);
			}
			
			g.drawImage(Var.irakete, Var.x, Var.y, 50, 70, null);
			
			g.setColor(new Color(0, 230, 115));
			g.setFont(new Font("ARial", Font.BOLD, 35));
			g.drawString("Credit: " + Var.credit, 20, 50);
			
			if (Var.schildanzahl > 0) {
			g.setColor(new Color(0, 230, 115));
			g.setFont(new Font("ARial", Font.BOLD, 35));
			g.drawString("Schild: " + Var.schildanzahl, 600, 50);}
			
			//anzeige Leben, erst links dann rechts maxleben
			g.drawImage(Var.ileben, 600, 500, 50, 50, null); 
			g.setFont(new Font("ARial", Font.BOLD, 55));
			g.drawString("" + Var.leben, 670, 545);
			g.setFont(new Font("ARial", Font.BOLD, 25));
			g.drawString("/" + Var.maxleben, 730, 545);
			
			if (Var.ammo > 0) {
			g.drawImage(Var.iammo, 20, 495, 56, 65, null); 
			g.setFont(new Font("ARial", Font.BOLD, 55));
			g.drawString("" + Var.ammo, 90, 545);
			g.setFont(new Font("ARial", Font.BOLD, 25));
			g.drawString("/" + Var.maxammo, 155, 545); }
			
			repaint();

			if (Var.kollidiert) {
				
				g.drawImage(Var.gifexplosion, Var.x-10, Var.y-10, 71, 100, null); 

				if (Var.expanimation > 1 && Var.expanimation <= 4) {
					g.setColor(new Color(230, 0, 0, 45));
					g.fillRect(0, 0, Var.screenwidth, Var.screenheight);
				} else if (Var.expanimation >= 6 && Var.expanimation <= 9) {
					g.setColor(new Color(230, 0, 0, 45));
					g.fillRect(0, 0, Var.screenwidth, Var.screenheight);
				}
			}

			repaint();
		}

		// Standbild

		else if (Var.imMenü || Var.imOptionen || Var.imShop) {

			g.drawImage(Var.ib1, 0, Var.backgroundY1, 800, 600, null);
			g.drawImage(Var.ib2, 0, Var.backgroundY2, 800, 600, null);
			
			if (Var.flammeanimation == 0) {
				g.drawImage(Var.iflamme1, Var.x, Var.y + 70, 50, 50, null);
			} else if (Var.flammeanimation == 1) {
				g.drawImage(Var.iflamme2, Var.x, Var.y + 70, 50, 50, null);
			}
			
			if (Var.schildanzahl > 0 && Var.schildanzahl <= Var.ischild.length) {
				g.drawImage(Var.ischild[Var.schildanzahl-1], Var.x-10, Var.y-10, 70, 90, null);
			}
			
			else if (Var.schildanzahl > Var.ischild.length) {
				g.drawImage(Var.ischild[Var.schildarraymax], Var.x-10, Var.y-10, 70, 90, null);
			}
			
			if (Var.schusskollishion == true) {
				g.drawImage(Var.igegner, Var.posgegnerx, Var.posgegnery, 80, 76, null);
			}
			
			if (Var.bolschuss == true) {
				g.drawImage(Var.ischuss, Var.schussx, Var.schussy, 30, 40, null);
			}

			g.drawImage(Var.irakete, Var.x, Var.y, 50, 70, null);

			for (int i = 0; i <= 4; i++) {
				g.drawImage(Var.igegner1, Var.gegnerx[i], Var.gegnery[i], 80, 60, null);
			}

			g.setColor(new Color(100, 100, 100, 128));
			g.fillRect(0, 0, Var.screenwidth, Var.screenheight);

			if (Var.verloren) {
				g.setColor(new Color(0, 230, 115));
				g.setFont(new Font("ARial", Font.BOLD, 35));
				g.drawString("Credit: " + Var.credit, 310, 200);	
			
				repaint();

			}
			
			if (Var.imShop) {
				g.setColor(new Color(0, 230, 115));
				g.setFont(new Font("Arial", Font.BOLD, 35)); 
				g.drawString("Credit: " + Var.credit, 310, 180);
				
				g.drawString("Leben", 75, 340);
				g.drawString("Schüsse", 75, 415);
				g.drawString("Plasmaschild", 75, 485);
				
				g.drawString("St. " + Var.up1anzahl, 550, 340);
				g.drawString("St. " + Var.up2anzahl, 550, 410);
				g.drawString("St. " + Var.up3anzahl, 550, 485);
				
				g.drawString(Var.up1preis + "c", 310, 340);
				g.drawString(Var.up2preis + "c", 310, 410);
				g.drawString(Var.up3preis + "c", 310, 485);
				
				g.drawString(Var.uplebenpreis + "c", 700, 185);
				g.drawString("MAX-LEBEN", 480, 235);
				
				g.setColor(Color.BLACK);
				g.drawLine(50, 362, 750, 362);
				g.drawLine(50, 438, 750, 438);
				
				g.drawLine(300, 300, 300, 500);
				
				repaint(); 
				
			}

			g.setColor(new Color(0, 230, 115));
			g.setFont(new Font("ARial", Font.BOLD, 35));

		}

	}

}
