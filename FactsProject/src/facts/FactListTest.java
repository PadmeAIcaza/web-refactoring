package facts;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * these test cases are to check the core functionality of the program (how it behaves with valid and invalid inputs)
 * the actual program (when running and going to the HTTPs link) only accepts one author, two types of facts, and specific texts
 */
public class FactListTest {

    private FactList factList;

    @Before
    public void setUp() {
        factList = new FactList();

        /** 
         * CONTROLLABILITY: Providing controlled input data
         */
        Fact fact1 = new Fact();
        fact1.setAuthor("Robert Glass");
        fact1.setText("You can manage quality into a software product.");
        fact1.setType("Fallacy");

        factList.addFact(fact1);
    }

    @Test
    public void testSearchByAuthor_MatchExists() {
    	// controllability: search string "Robert"
        FactList result = factList.search("Robert", FactSearchMode.AUTHOR_VAL);

        // observability: returns the factList of the author
        assertEquals(1, result.getSize());
        assertEquals("Robert Glass", result.getFact(0).getAuthor());
    }

    @Test
    public void testSearchByAuthor_NoMatch() {
    	// controllability: search string "Padme"
        FactList result = factList.search("Padme", FactSearchMode.AUTHOR_VAL);

        // observability: returns nothing
        assertEquals(0, result.getSize());
    }

    @Test
    public void testSearchByText_MatchExists() {
    	// controllability: search string "quality"
        FactList result = factList.search("quality", FactSearchMode.TEXT_VAL);

        // observability: returns factList that contains the given string
        assertEquals(1, result.getSize());
        assertEquals("You can manage quality into a software product.", result.getFact(0).getText());
    }

    @Test
    public void testSearchByText_NoMatch() {
    	// controllability: search string "woeld"
        FactList result = factList.search("world", FactSearchMode.TEXT_VAL);

        // observability: return nothing
        assertEquals(0, result.getSize());
    }

    @Test
    public void testSearchByType_MatchExists() {
    	// controllability: search string "fallacy"
        FactList result = factList.search("Fallacy", FactSearchMode.TYPE_VAL);

        // observability: return factList of fallacy type
        assertEquals(1, result.getSize());
        assertEquals("Fallacy", result.getFact(0).getType());
    }

    @Test
    public void testSearchByType_NoMatch() {
    	// controllability: search string "history"
        FactList result = factList.search("History", FactSearchMode.TYPE_VAL);

        // observability: returns nothing
        assertEquals(0, result.getSize());
    }
    
    @Test
    public void testSearchByAll_MatchExists() {
    	// controllability: search string "quality"
        FactList result = factList.search("quality", FactSearchMode.ALL_VAL);

        // observability: return factList that contain given string from valid author
        assertEquals(1, result.getSize());
        assertEquals("Robert Glass", result.getFact(0).getAuthor());
    }
    
    @Test
    public void testSearchByAll_NoMatch() {
    	// controllability: search string "whatever"
        FactList result = factList.search("whatever", FactSearchMode.ALL_VAL);

        // observability: return nothing
        assertEquals(0, result.getSize());
    }
    
}
