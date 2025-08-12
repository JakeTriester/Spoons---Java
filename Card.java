/*
 * Jake Triester
 * Student ID: 2422151
 * triester@chapman.edu
 * CPSC 231 - 04
 * Assignment: MP3B - Spoons
 */

 //This file makes a class that defines all cards
public class Card{
    private int m_value;
    private int m_suit;

    public static final int HEARTS = 0;
    public static final int SPADES = 1;
    public static final int CLUBS = 2;
    public static final int DIAMONDS = 3;

    public static final int JACK = 11;
    public static final int QUEEN = 12;
    public static final int KING = 13;
    public static final int ACE = 14;

    public Card(){
        m_value = 14;
        m_suit = 1;
    }

    public Card(int v, int s){
        m_value = v;
        m_suit = s;
    }

    public Card(Card c){
        m_value = c.m_value;
        m_suit = c.m_suit;
    }

    public int getValue(){
        return m_value;
    }

    public int getSuit(){
        return m_suit;
    }

    public void setValue(int v){
        m_value = v;
    }

    public void setSuit(int s){
        m_suit = s;
    }

    public String toString(){
        String s = "";
        if (m_value < 11){
            s += m_value;
        }
        else{
            if (m_value == 11){
                s += "Jack";
            }
            if (m_value == 12){
                s += "Queen";
            }
            if (m_value == 13){
                s += "King";
            }
            if (m_value == 14){
                s += "Ace";
            }
        }
        s += " of ";
        if (m_suit == 0){
            s += "Hearts";
        }
        if (m_suit == 1){
            s += "Spades";
        }
        if (m_suit == 2){
            s += "Clubs";
        }
        if (m_suit == 3){
            s += "Diamonds";
        }
        return s;
    }

    public boolean equals(Object o){
        if (this == o){
            return true;
        }
        if (!(o instanceof Card)){
            return false;
        }
        Card c = (Card) o;
        return (this.m_value == c.m_value);
    }
}