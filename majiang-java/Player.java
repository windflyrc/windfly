package majiang;

import java.util.ArrayList;

public class Player implements Show {
	String name;
	ArrayList<Card> handCard = new ArrayList<Card>();
	String score;

	public Player(String name) {
		this.name = name;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return this.name;
	}

	@Override
	public ArrayList<Card> getCard() {
		// TODO Auto-generated method stub
		return this.handCard;
	}

}
