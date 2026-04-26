package com.solid.designpatterns.singleresponsibility.gooda1;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;

/*# Single Responsibility Principle

**Every class should have a single responsibility. There should never be more than one reason for a class to change.
This example is derived from my Tic Tac Toe game. The bad example provides a generic Board class that does board-related things--
it stores the values of spots on the board, returns the board's rows, and prints the board out to the screen. 
This approach reminds me of models in many Rails apps. On the surface, everything seems legitimately related to a real-world Board object, 
but the Single Responsibility Principle tells us that this class is actually handling far too many responsibilities.
Consider the Board class in the "good" example. The only thing it is responsible for is knowing the values of its spots. 
It is entirely unconcerned with how those spots are being manipulated per the rules of Tic Tac Toe (rows, columns, diagonals) 
or displayed to the user (in a console, on the web, etc.). The BoardShaper and BoardPresenter classes are similarly focused on specific tasks.
They are also only passed attributes they need; for example, BoardShaper objects are initialized with only a size (they don't need the whole board).
*/

public class BoardShaperTest {
    @Test
    public void testItReturnsRowIndexes() {
        BoardShaper shaper = new BoardShaper(2);
        ArrayList<ArrayList<Integer>> rowIndexes = new ArrayList<ArrayList<Integer>>();
        ArrayList<Integer> rowOne = new ArrayList<Integer>();
        ArrayList<Integer> rowTwo = new ArrayList<Integer>();
        rowOne.add(0);
        rowOne.add(1);
        rowTwo.add(2);
        rowTwo.add(3);
        rowIndexes.add(rowOne);
        rowIndexes.add(rowTwo);

        assertEquals(rowIndexes, shaper.rowIndexes());
    }
}
