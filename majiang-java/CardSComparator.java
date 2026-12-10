package majiang;

import java.util.Comparator;

public class CardSComparator implements Comparator<Card>{
	@Override
	public int compare(Card o1, Card o2) {
		// TODO Auto-generated method stub
		if(o1.suit.hashCode()<o2.suit.hashCode()){
			return -1;
		}
		else if(o1.suit==o2.suit) {
			return 0;
		}
		else {
			return 1;
		}
	}
}
