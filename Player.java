/*
 * Jake Triester
 * Student ID: 2422151
 * triester@chapman.edu
 * CPSC 231 - 04
 * Assignment: MP3B - Spoons
 */

 //This file makes a class that defines a Player

import java.util.HashMap;
import java.util.Random;
import java.util.LinkedList;
public class Player{
    private int m_num;
    private LinkedList<Card> m_hand;
    public static int m_numSpoonsAvailable;
    private boolean m_hasSpoon;
    private int numMatches;
    private LinkedList<Integer> matchVals;
    private Random rand;

    private int checkMatches(LinkedList<Card> h, int c, int numMatches, LinkedList<Integer> matchVals){
        //double for loop to check if each card matches others
        for (int i = 0; i < c; i++){
            for (int j = i + 1; j < c; j++){
                if (m_hand.get(i).getValue() == m_hand.get(j).getValue()){
                    numMatches += 1;
                    matchVals.add(m_hand.get(i).getValue());
                }
            }
        }
        //make sure there's no duplicates
        for (int i = 0; i < matchVals.size(); i++) {
            int number = matchVals.get(i);
            for (int j = i + 1; j < matchVals.size(); j++) {
                if (number == matchVals.get(j)) {
                    matchVals.remove(j);
                    numMatches -= 1;
                    j--;
                }
            }
        }
        return numMatches;
        //Make sure to make this equal to numMatches
    }

    public Player(int n, Dealer d, int p){
        m_num = n;
        //System.out.println(m_num);
        m_hand = d.deals(4);
        //System.out.println(m_hand.toString());
        numMatches = 0;
        matchVals = new LinkedList<Integer>();
        numMatches = checkMatches(m_hand, 4, numMatches, matchVals);
        rand = new Random();
        m_numSpoonsAvailable = p - 1;
    }

    public void stealSpoon(){
        m_hasSpoon = true;
        m_numSpoonsAvailable -= 1;
        System.out.println("Player " + m_num + " has taken a spoon.");
    }

    public int getNum(){
        return m_num;
    }

    public Card takeTurn(Card c, int m_numPlayers){
        if ((m_numSpoonsAvailable < (m_numPlayers-1)) && (m_hasSpoon == false) && (m_numSpoonsAvailable != 0)){
            int chance = rand.nextInt(100);
            if (chance < 33){
                System.out.println("Player " + m_num + " noticed a spoon was missing");
                stealSpoon();
            }
            else {
                System.out.println("Player " + m_num + " did not notice a spoon was missing");
            }
        }

        m_hand.add(c);
        System.out.println("Card picked up is the: " + c);
        System.out.println("Current hand is: " + m_hand.toString());
        numMatches = checkMatches(m_hand, 5, numMatches, matchVals);
        Card cardToPass = new Card();
        LinkedList<Card> cardsToLose = new LinkedList<Card>();
        if (numMatches == 0){
            int chance = rand.nextInt(5);
            cardToPass = m_hand.get(chance);
            m_hand.remove(cardToPass);
            // System.out.println("Zero matches");
            System.out.println("Passing card: " + cardToPass);
            System.out.println("Current hand is: " + m_hand);
            if (m_hasSpoon == false){
                if ((m_hand.get(0).getValue() == m_hand.get(1).getValue()) && (m_hand.get(1).getValue() == m_hand.get(2).getValue()) && (m_hand.get(2).getValue() == m_hand.get(3).getValue())){
                    System.out.println("Player has four cards of the same value");
                    stealSpoon();
                }
            }
            System.out.println("Number of Spoons left: " + m_numSpoonsAvailable);
            System.out.println("");
            return cardToPass;
        }
        if (numMatches == 1){
            //Checks if the list containing the values of the matching cards
            //contains the values of each card and if not sends it to a list of
            //cards that will be randomly taken from later
            // System.out.println("One Match");
            for (int i = 0; i < 5; i++){
                if (!(matchVals.contains(m_hand.get(i).getValue()))){
                    cardsToLose.add(m_hand.get(i));
                }
            }
            // System.out.println("Cards to Lose: " + cardsToLose.toString());
            int chance = rand.nextInt(cardsToLose.size());
            cardToPass = cardsToLose.get(chance);
            m_hand.remove(cardToPass);
            System.out.println("Passing card: " + cardToPass);
            System.out.println("Current hand is: " + m_hand);
            if (m_hasSpoon == false){
                if ((m_hand.get(0).getValue() == m_hand.get(1).getValue()) && (m_hand.get(1).getValue() == m_hand.get(2).getValue()) && (m_hand.get(2).getValue() == m_hand.get(3).getValue())){
                    System.out.println("Player has four cards of the same value");
                    stealSpoon();
                }
            }
            System.out.println("Number of Spoons left: " + m_numSpoonsAvailable);
            System.out.println("");
            return cardToPass;
        }
        if (numMatches == 2){
            // System.out.println("Two matches");
            for (int i = 0; i < 5; i++){
                if (!(matchVals.contains(m_hand.get(i).getValue()))){
                    cardsToLose.add(m_hand.get(i));
                }
            }
            // System.out.println("Cards to Lose: " + cardsToLose.toString());
            //means we have 3 of one value and 2 of another
            if (cardsToLose.isEmpty()){
                HashMap<Integer, Integer> hm = new HashMap<Integer, Integer>();
                for (int i = 0; i < 5; i++){
                    if (hm.containsKey(m_hand.get(i).getValue())){
                        hm.put(m_hand.get(i).getValue(), (hm.get(m_hand.get(i).getValue()) + 1));
                    }
                    else{
                        hm.put(m_hand.get(i).getValue(), 1);
                    }
                }
                if (hm.get(matchVals.get(0)) == 2){
                    for (int i = 0; i < 5; i++){
                        if (m_hand.get(i).getValue() == matchVals.get(0)){
                            cardsToLose.add(m_hand.get(i));
                        }
                    }
                    // System.out.println("Cards to Lose: " + cardsToLose.toString());
                    int chance = rand.nextInt(cardsToLose.size());
                    cardToPass = cardsToLose.get(chance);
                    m_hand.remove(cardToPass);
                    System.out.println("Passing card: " + cardToPass);
                    System.out.println("Current hand is: " + m_hand);
                    if (m_hasSpoon == false){
                        if ((m_hand.get(0).getValue() == m_hand.get(1).getValue()) && (m_hand.get(1).getValue() == m_hand.get(2).getValue()) && (m_hand.get(2).getValue() == m_hand.get(3).getValue())){
                            System.out.println("Player has four cards of the same value");
                            stealSpoon();
                        }
                    }
                    System.out.println("Number of Spoons left: " + m_numSpoonsAvailable);
                    System.out.println("");
                    return cardToPass;
                }
                else {
                    for (int i = 0; i < 5; i++){
                        if (m_hand.get(i).getValue() == matchVals.get(1)){
                            cardsToLose.add(m_hand.get(i));
                        }
                    }
                    // System.out.println("Cards to Lose: " + cardsToLose.toString());
                    int chance = rand.nextInt(cardsToLose.size());
                    cardToPass = cardsToLose.get(chance);
                    m_hand.remove(cardToPass);
                    System.out.println("Passing card: " + cardToPass);
                    System.out.println("Current hand is: " + m_hand);
                    if (m_hasSpoon == false){
                        if ((m_hand.get(0).getValue() == m_hand.get(1).getValue()) && (m_hand.get(1).getValue() == m_hand.get(2).getValue()) && (m_hand.get(2).getValue() == m_hand.get(3).getValue())){
                            System.out.println("Player has four cards of the same value");
                            stealSpoon();
                        }
                    }
                    System.out.println("Number of Spoons left: " + m_numSpoonsAvailable);
                    System.out.println("");
                    return cardToPass;
                }
            }
            else{
                cardToPass = cardsToLose.get(0);
                m_hand.remove(cardToPass);
                System.out.println("Passing card: " + cardToPass);
                System.out.println("Current hand is: " + m_hand);
                if (m_hasSpoon == false){
                    if ((m_hand.get(0).getValue() == m_hand.get(1).getValue()) && (m_hand.get(1).getValue() == m_hand.get(2).getValue()) && (m_hand.get(2).getValue() == m_hand.get(3).getValue())){
                        System.out.println("Player has four cards of the same value");
                        stealSpoon();
                    }
                }
                System.out.println("Number of Spoons left: " + m_numSpoonsAvailable);
                System.out.println("");
                return cardToPass;
            }
        }
        if (m_hasSpoon == false){
            if ((m_hand.get(0).getValue() == m_hand.get(1).getValue()) && (m_hand.get(1).getValue() == m_hand.get(2).getValue()) && (m_hand.get(2).getValue() == m_hand.get(3).getValue())){
                System.out.println("Player has four cards of the same value");
                stealSpoon();
            }
        }
        System.out.println("Number of Spoons left: " + m_numSpoonsAvailable);
        System.out.println("");
        return cardToPass;
    }

    public boolean getHasSpoon(){
        return m_hasSpoon;
    }

    public int getNumSpoons(){
        return m_numSpoonsAvailable;
    }

    // public static void main(String[] args){
    //     Dealer d = new Dealer();
    //     Player p = new Player(1, d, 4);
    //     for (int i = 0; i < 40; i++){
    //         LinkedList<Card> c = new LinkedList<Card>();
    //         c = d.deals(1);
    //         Card c1 = c.get(0);
    //         p.takeTurn(c1, 4);
    //     }
    // }
}
