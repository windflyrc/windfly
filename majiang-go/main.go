package main

import (
	"fmt"
	"math/rand"
	"time"

)

func main() {
	st:=time.Now()
	for i:=0;i<=10000000;i++{
		newMj()
	}
	fmt.Println(time.Since(st))
	//n:=0
	//p1 := player{name: "p1"}
	//fmt.Println("你要干嘛(1:玩游戏,2测试):")
	//fmt.Scanln(&n)
	//if n==1{
	//	g:=newGame(p1)
	//	g.play()
	//}
	//if n==2{
	//	fmt.Println("输入测试次数:")
	//	fmt.Scanln(&n)
	//	st:=time.Now()
	//	c:=0
	//	for i:=0;i<n;i++{
	//		mj := newMj()
	//		mj.shuffle()
	//		p1.handCard=append(mj.card[0:14])
	//		sortCard(p1.handCard)
	//		if findJiang(p1.handCard){
	//			showMj(p1)
	//			c++
	//		}
	//	}
	//	fmt.Printf("找到:%v个,用时:%v",c,time.Since(st))
	//}



}

type card struct { //创建单张麻将结构体
	rank int
	suit string
}

type mj struct {//创建一副麻将结构图
	card []card
	name string
}

func newMj() *mj {  //初始化一副麻将
	var spai []card
	var suit = [3]string{"万", "筒", "条"}
	for k := 0; k < 4; k++ {
		for _, i := range suit {
			for j := 1; j <= 9; j++ {
				spai = append(spai, card{j, i})
			}
		}
	}
	return &mj{spai, "牌桌"}
}
func (m *mj) shuffle() {  //给麻将洗牌
	rand.Seed(time.Now().UnixNano())
	rand.Shuffle(len(m.card), func(i, j int) { m.card[i], m.card[j] = m.card[j], m.card[i] })
}
func showMj(g getdetal) {  //打印麻将牌,可传入玩家和一副麻将类,用接口getdetal实现
	fmt.Println("\n========================================================================================" +
		"================================================================")
	fmt.Printf("%s的牌是:\n", g.getName())
	for index, i := range g.getCard() {
		fmt.Printf("[%d]:%v%v  \t", index+1, i.rank, i.suit)
		if (index+1)%14 == 0 {
			fmt.Println()
		}
	}
	fmt.Println()
}


type getdetal interface {
	getName() string
	getCard() []card
}

func (m mj) getName() string { return m.name }
func (m mj) getCard() []card { return m.card }
//p1.handCard=[]card{{3,"万"},{4,"万"},{5,"万"},{7,"万"},{8,"万"},
//{9,"万"},{1,"条"},{2,"条"},{3,"条"},{5,"条"},{6,"条"},
//{7,"条"},{2,"筒"},{2,"筒"}}