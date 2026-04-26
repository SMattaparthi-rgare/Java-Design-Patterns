package com.solid.designpatterns.openclosed.badb1;

/*
 * # Open/Closed Principle
**Software entitites should be open for extension, but closed for modification**
*I find the Strategy Pattern a great demonstration of the open/closed principle. Notice how in the bad example, any time we want to add a new style of greeting, 
*we have to change the Greeter class to accept a new type of personality. We don't want to have to modify our existing, working code to add something new. 
*Instead, as demonstrated in the good example, we have a high-level Greeter class that is instantiated with some Personality... we don't know which yet,
* just that it will be some object that implements the Personality interface. Now we can add new objects like FormalPersonality, CasualPersonality, and IntimatePersonality,
*  and just make sure they correctly implement the Personality interface (in this case that means they must have a `greet()` method). 
*  The Greeter class is now open for future extension, while remaining closed for modification.
*/
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class GreeterTest {
    @Test
    public void testSaysHello() {
        Greeter greeter = new Greeter();
        assertEquals("Hello.", greeter.greet());
    }

    @Test
    public void testSaysHelloFormally() {
        Greeter greeter = new Greeter();
        greeter.setFormality("formal");
        assertEquals("Good evening, sir.", greeter.greet());
    }

    @Test
    public void testSaysHelloCasually() {
        Greeter greeter = new Greeter();
        greeter.setFormality("casual");
        assertEquals("Sup bro?", greeter.greet());
    }

    @Test
    public void testSaysHelloIntimately() {
        Greeter greeter = new Greeter();
        greeter.setFormality("intimate");
        assertEquals("Hello Darling!", greeter.greet());
    }
}
