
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
        
        Fact fact0 = new Fact();
        fact0.setAuthor("Padme Icaza");
        fact0.setText("cool fact");
        fact0.setType("meme");
        
        Fact fact1 = new Fact();
        fact1.setAuthor("Robert Glass");
        fact1.setText("You can manage quality into a software product.");
        fact1.setType("Fallacy");
        
        Fact fact2 = new Fact();
        fact2.setAuthor("John Cena");
        fact2.setText("my name is John Cena");
        fact2.setType("Truths");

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
    public void testSearchByAuthor_CaseInsensitive() {
        // searching by author with mixed case 
        FactList results = factList.search("rObErT", FactSearchMode.AUTHOR_VAL);

        // verifying that the search is case insens and returns the correct fact
        assertEquals(1, results.getSize());
        assertEquals("Robert Glass", results.getFact(0).getAuthor());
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
    public void testSearchByText_CaseInsensitive() {
        // searching by text with mixed case
        FactList results = factList.search("qUALITY", FactSearchMode.TEXT_VAL);

        // verifying that the search is case insensitive and returns the correct fact
        assertEquals(1, results.getSize());
        assertEquals("You can manage quality into a software product.", results.getFact(0).getText());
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
    public void testSearchByType_CaseInsensitive() {
        // searching by type with mixed case
        FactList results = factList.search("fALLacy", FactSearchMode.TYPE_VAL);

        // Verifying that the search is case-insensitive and returns the correct fact
        assertEquals(1, results.getSize());
        assertEquals("Fallacy", results.getFact(0).getType());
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
    
    @Test
    public void testSearchByAll_CaseInsensitive() {
        // searching by a word that matches in any field with mixed case
        FactList results = factList.search("FALlacy", FactSearchMode.ALL_VAL);

        // verifying that the search is case-insensitive and returns the correct fact
        assertEquals(1, results.getSize());
        assertEquals("You can manage quality into a software product.", results.getFact(0).getText());
    }
    
    @Test
    public void testAddFactValidFact() {
        // adding a valid fact
        Fact fact = new Fact();
        fact.setAuthor("Robert Glass");
        fact.setType("Meme");
        fact.setText("Whatever cool fac6t");

        factList.addFact(fact);

        // verifying the fact was added
        assertEquals(2, factList.getSize());
        assertEquals("Robert Glass", factList.getFact(0).getAuthor());
    }
    
    @Test
    public void testAddFactInvalidFact() {
        // trying to add an invalid fact with null fields
        Fact invalidFact = new Fact();
        invalidFact.setAuthor(null);
        invalidFact.setType("Invalid");
        invalidFact.setText("Invalid fact text.");

        factList.addFact(invalidFact);

        // verifying the fact was not added
        assertEquals(1, factList.getSize());  // List size should remain 3
    }
    

    @Test
    public void testMatchesSearchCriteria_Author() {
        Fact fact = factList.getFact(0); 
        assertTrue(factList.matchesSearchCriteria(fact, "Robert", FactSearchMode.AUTHOR_VAL));
        assertFalse(factList.matchesSearchCriteria(fact, "Padme", FactSearchMode.AUTHOR_VAL));
    }
    

    @Test
    public void testMatchesSearchCriteria_Type() {
        Fact fact = factList.getFact(0);  
        assertTrue(factList.matchesSearchCriteria(fact, "Fallacy", FactSearchMode.TYPE_VAL));
        assertFalse(factList.matchesSearchCriteria(fact, "History", FactSearchMode.TYPE_VAL));
    }
    
    @Test
    public void testMatchesSearchCriteria_Text() {
        Fact fact = factList.getFact(0);  
        assertTrue(factList.matchesSearchCriteria(fact, "software", FactSearchMode.TEXT_VAL));
        assertFalse(factList.matchesSearchCriteria(fact, "science", FactSearchMode.TEXT_VAL));
    }
    
}
