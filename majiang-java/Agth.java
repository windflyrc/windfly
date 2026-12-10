package majiang;

import java.util.ArrayList;

public class Agth {
	public ArrayList<Card> sort(ArrayList<Card> arr) {
		ArrayList<Card> newArr = new ArrayList<Card>();
		ArrayList<Card> temArr = new ArrayList<Card>();
		arr.sort(new CardSComparator());
		for (int i = 0; i < arr.size() - 1; i++) {
			temArr.add(arr.get(i));
			if ((arr.get(i + 1).suit != arr.get(i).suit) || (arr.size() - 2 == i)) {
				temArr.sort(new CardRComparator());
				newArr.addAll(temArr);
				temArr.clear();
			}

		}
		newArr.add(arr.get(arr.size() - 1));
		return newArr;
	}

	public ArrayList<Card> del(ArrayList<Card> arr, int n , int l){
		ArrayList<Card> newArr=new ArrayList<Card>();
		newArr.addAll(arr.subList(0, n));
		newArr.addAll(arr.subList(n+l, arr.size()));
		return newArr;
	}
	public boolean start(ArrayList<Card> c) {
		c=sort(c);
		return findJiang(c);
	}
	
	public boolean findJiang(ArrayList<Card> c){
		int j = 1;
		for (int i= 0; i < c.size()-1; i++ ){
			if (c.get(i).rank==c.get(j).rank&&c.get(i).suit==c.get(j).suit){
				if(ifshun(del(c, i, 2))) {
					return true;
				}
			}
			j++;
		}
		return false;
	}
	
	public boolean ifshun(ArrayList<Card>c){
		if(c.size() == 0 ){
			return true;
		}
		for(int i= 0; i < c.size()-2; i++ ){
			if ((c.get(i+2).rank-c.get(i+1).rank == c.get(i+1).rank-c.get(i).rank && c.get(i+2).rank-c.get(i+1).rank == 1) &&
				(c.get(i).suit == c.get(i+1).suit && c.get(i+1).suit == c.get(i+2).suit)) {
				return ifshun(del(c, i, 3));
			}
			if (c.get(i+2) == c.get(i+1) && c.get(i+1) == c.get(i)) {
				return ifshun(del(c, i, 3));
			}
			if (c.get(i+1) == c.get(i+2) ){
				Card tem=c.get(i);
				c.set(i, c.get(i+1));
				c.set(i+1, tem);
				return ifshun(c);
			}
		}
		return false;
	}

}
