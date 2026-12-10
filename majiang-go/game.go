package main

import "fmt"

type game struct {
	player player
	mj     mj
}

func newGame(p player) *game {
	mj := newMj()
	return &game{p, *mj}
}

func (g *game) play() {
	var pickCard []card
	g.mj.shuffle()
	g.player.handCard, g.mj.card = g.getCard(0, 14, g.mj.card)
	n:=0
	sortCard(g.player.handCard)
	for !findJiang(g.player.handCard){
		showMj(g.player)
		fmt.Scanln(&n)
		g.player.handCard,_=g.strowCard(g.player,n)
		pickCard,g.mj.card=g.pickCard(g.mj.card)
		g.player.handCard=append(g.player.handCard,pickCard...)
		sortCard(g.player.handCard)
	}
	fmt.Println("\n胡牌了!!!!!!!\n胡牌了!!!!!!!\n胡牌了!!!!!!!")
	fmt.Scanln(n)

}

func (g *game) getCard(n, lenth int, m []card) (tem []card, org []card) { //取走牌。从m的牌中,取第n张牌给tem:玩家取牌,m剩余org张牌
	temp := make([]card, 0)
	temp = append(temp, m[n:lenth+n]...)
	s := make([]card, 0)
	s = append(s, m[:n]...)
	s = append(s, m[lenth+n:]...)
	return temp, s
}

func (g *game) strowCard(p player, num int) (orc []card, done card) {
	o:=make([]card,0)
	o = append(o,p.handCard[0:num-1]...)
	o=append(o,p.handCard[num:]...)
	d := p.handCard[num-1]
	fmt.Printf("\n打出了:%v",d)
	return o, d
}

func (g *game) pickCard(c []card) (player []card,orc []card) {
	s2:=make([]card,0)
	s2=append(s2,c[0])
	fmt.Printf("\n摸到了:%v",c[0])
	return s2,append(c[1:])
}
