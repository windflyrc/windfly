package majiang;


import java.util.ArrayList;
import java.util.Collections;

public class Mj implements Show{
	ArrayList<Card> c=new ArrayList<Card>();
	String name;

	public Mj(String name) {
		this.name=name;
		String[] suit = { "Íò", "Í²", "Ìõ" };
		for (int k = 0; k < 4; k++) {
			for (int i=0;i<3;i++) {
				for (int j = 0; j < 9; j++) {
					c.add(new Card(j+1, suit[i]));
				}
			}
		}
	}
	
	public void shuffle() {
		Collections.shuffle(this.c);
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return this.name;
	}

	@Override
	public ArrayList<Card> getCard() {
		// TODO Auto-generated method stub
		return this.c;
	}
}
