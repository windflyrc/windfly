package majiang;

public class Game {
	Player player;
	Mj mj = new Mj("ÅÆ×À");

	public Game(Player player) {

		this.player = player;
	}

	public void play() {

	}

	public void showCard(Show show) {
		System.out.printf("\n%sµÄÅÆÊÇ:\n", show.getName());
		for (int i = 1; i <= show.getCard().size(); i++) {
			if ((i + 1) % 14 == 0) {
				System.out.print("\n");

			}
			System.out.printf("[%d]%d%s\t", i, show.getCard().get(i - 1).rank, show.getCard().get(i - 1).suit);
		}

	}

	public void getCard(Player p, Mj m, int len) {
		for (int i = 0; i < len; i++) {
			player.handCard.add(m.c.get(0));
			m.c.remove(0);
		}

	}
}
