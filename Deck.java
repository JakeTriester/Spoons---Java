/*
 * Jake Triester
 * Student ID: 2422151
 * triester@chapman.edu
 * CPSC 231 - 04
 * Assignment: MP3B - Spoons
 */

 //This file makes a class that defines all decks of cards
 
import java.util.LinkedList;
import java.util.Random;
public class Deck{
   LinkedList<Card> m_cards = new LinkedList<Card>();
   
   public Deck(){
      for (int val = 2; val < 15; val++){
         for (int suit = 0; suit < 4; suit++){
            Card c = new Card(val, suit);
            m_cards.add(c);
         }
      }
   }

   public Deck(Deck d){
      for (int i = 0; i < 52; i++){
         m_cards.add(d.m_cards.get(i));
      }
   }

   public String toString(){
      String s = "";
      s += m_cards.toString();
      return s;
   }

   public int size(){
      return m_cards.size();
   }

   public Card deal(){
      Random rand = new Random();
      int rint = rand.nextInt(this.m_cards.size());
      Card c = m_cards.get(rint);
      m_cards.remove(rint);
      return c;
   }




 }