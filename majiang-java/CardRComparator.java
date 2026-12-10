package majiang;

import java.util.Comparator;

public class CardRComparator implements Comparator<Card>{
	public int compare(Card o1, Card o2) {
		// TODO Auto-generated method stub
		if(o1.rank<o2.rank){
			return -1;
		}
		else if(o1.rank==o2.rank) {
			return 0;
		}
		else {
			return 1;
		}
	}

}
