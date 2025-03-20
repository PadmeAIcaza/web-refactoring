package facts;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class NewFeatureTests {

    private FactList factList;

    @Before
    public void setUp() {
        factList = new FactList(); // initialize FactList before each test
    }

    @Test
    public void testAddValidFact() {
        // create a valid fact
        Fact fact = new Fact();
        fact.setAuthor("Padme Icaza");
        fact.setType("Programming");
        fact.setText("Whatever cool fact");
        
        // add fact and verify it's in the list
        factList.addFact(fact);
        assertEquals(1, factList.getSize());
    }

    @Test
    public void testAddFactWithMissingAuthor() {
        // create a fact with missing author
        Fact fact = new Fact();
        fact.setAuthor(null);
        fact.setType("Programming");
        fact.setText("Whatever cool fact");
        
        // attempt to add the fact (should not be added)
        factList.addFact(fact);
        assertEquals(0, factList.getSize()); // fact should not be added
    }

    @Test
    public void testAddFactWithMissingType() {
        // create a fact with missing type
        Fact fact = new Fact();
        fact.setAuthor("Robert Glass");
        fact.setType("A fact with no type.");
        fact.setText(null);
        
        // attempt to add the fact (should not be added)
        factList.addFact(fact);
        assertEquals(0, factList.getSize()); // fact should not be added
    }

    @Test
    public void testAddFactWithEmptyText() {
        // create a fact with empty text
        Fact fact = new Fact();
        fact.setAuthor("Robert Glass");
        fact.setType("Software Engineering");
        fact.setText(null); // Empty text
        
        // attempt to add the fact (should not be added)
        factList.addFact(fact);
        assertEquals(0, factList.getSize()); // fact should not be added
    }

    @Test
    public void testAddFactWithNullFields() {
        // create a fact with null fields
        Fact fact = new Fact();
        fact.setAuthor(null); // null author
        fact.setType(null);   // null type
        fact.setText(null);   // null text
        
        // attempt to add the fact (should not be added)
        factList.addFact(fact);
        assertEquals(0, factList.getSize()); // fact should not be added
    }
    

}
