package majiang;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		long st = System.currentTimeMillis();
//		Agth ag = new Agth();
//		ArrayList<Card> card=new ArrayList<Card>();
//		card.add(new Card(3,"万"));
//		card.add(new Card(2,"万"));
//		card.add(new Card(1,"万"));
//		card.add(new Card(7,"万"));
//		card.add(new Card(7,"万"));
//		System.out.println(ag.start(card));
		
		for(int i=0;i<=999999;i++) {
			Player p1 = new Player("P1");
			Agth ag = new Agth();
			Game g = new Game(p1);
			g.mj.shuffle();
			g.getCard(p1, g.mj, 14);
			if(ag.start(g.player.handCard)) {
				ag.sort(g.player.handCard);
				g.showCard(g.player);
			}
			
		}
		
		

		System.out.printf("\n%d", System.currentTimeMillis() - st);
	}
}
