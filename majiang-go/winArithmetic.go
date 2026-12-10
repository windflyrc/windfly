package main

import (
	"sort"
)

type sortSuit []card
type sortRank []card

func (s sortSuit) Len() int           { return len(s) }
func (s sortSuit) Less(i, j int) bool { return s[i].suit < s[j].suit }
func (s sortSuit) Swap(i, j int)      { s[i], s[j] = s[j], s[i] }
func (s sortRank) Len() int           { return len(s) }
func (s sortRank) Less(i, j int) bool { return s[i].rank < s[j].rank }
func (s sortRank) Swap(i, j int)      { s[i], s[j] = s[j], s[i] }
func sortCard(c []card) { // 给牌排序
	sortedCard := make([]card, 0)
	var c1 sortSuit = c
	sort.Sort(c1)
	var colour = c1[0].suit
	suitSli := make([]int, 1)
	suitSli[0] = 0
	for index, i := range c1 {
		if colour != i.suit {
			colour = i.suit
			suitSli = append(suitSli, index)
		}
	}
	suitSli = append(suitSli, len(c1))
	for i := 0; i < len(suitSli)-1; i++ {
		s := make([]card, 0)
		s = c1[suitSli[i]:suitSli[i+1]]
		var c2 sortRank = s
		sort.Sort(c2)
		sortedCard = append(sortedCard, c2...)
	}
	c = sortedCard
}

func del(c []card, n int, l int) []card {
	s := make([]card, 0)
	s = append(s, c[:n]...)
	s = append(s, c[n+l:]...)
	return s
}
func findJiang(c []card) bool {
	j := 1
	for i := 0; i < len(c)-1; i++ {
		if c[i] == c[j] {
			if ifshun(del(c, i, 2)) {
				return true
			}
		}
		j++
	}
	return false
}

func ifshun(c []card) bool {
	if len(c) == 0 {
		return true
	}
	for i := 0; i < len(c)-2; i++ {
		if (c[i+2].rank-c[i+1].rank == c[i+1].rank-c[i].rank && c[i+2].rank-c[i+1].rank == 1) &&
			(c[i].suit == c[i+1].suit && c[i+1].suit == c[i+2].suit) {
			return ifshun(del(c, i, 3))
		}
		if c[i+2] == c[i+1] && c[i+1] == c[i] {
			return ifshun(del(c, i, 3))
		}
		if c[i+1]==c[i+2]{
			c[i+1],c[i]=c[i],c[i+1]
			return ifshun(c)
		}
	}
	return false
}

//func jiang(c []card) ([]card,int){// 找出将牌
//	count:=0
//	s:=make([]card,0)
//	t:=make([]card,0)
//	ct:=make([]card,0)
//	ct=c
//	len:=len(c)
//	//pare:=make([]card,0)
//	for i:=0;i<len-1;i++{
//		for j:=i+1;j<len;j++{
//			if c[i]==c[j]{
//				count++
//				t,ct=getCard(j,1,c)
//				s=append(s,t...)
//				t,ct=getCard(j-1,1,c)
//				s=append(s,t...)
//				i+=1
//				j+=1
//				fmt.Printf("c are:%v",ct)
//
//				if j>=len-1{
//					return  s,count
//				}
//			}
//		}
//	}
//	return s,count
//}
