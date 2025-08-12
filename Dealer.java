/*
 * Jake Triester
 * Student ID: 2422151
 * triester@chapman.edu
 * CPSC 231 - 04
 * Assignment: MP3B - Spoons
 */

 //This file defines a class for a dealer to deal decks of cards
 
import java.util.LinkedList;
public class Dealer{
    private Deck m_deck;

    public Dealer(){
        m_deck = new Deck();
    }

    public LinkedList<Card> deals(int n){
        LinkedList<Card> dealtDeck = new LinkedList<Card>();
        if (m_deck.size() == 0){
            return dealtDeck;
        }
        for (int i = 0; i < n; i++){
            dealtDeck.add(m_deck.deal());
        }
        return dealtDeck;
    }

    public int size(){
        return m_deck.size();
    }

    public String toString(){
        String s = "";
        s += m_deck.toString();
        return s;
    }


}