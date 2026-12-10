package main

type player struct {
	name string
	handCard []card
	score int
}
func (m player)getName() string{return m.name}
func (m player)getCard() []card{return m.handCard}
