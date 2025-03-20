package facts;

import java.util.ArrayList;
import java.util.Random;


public class FactList{

	private ArrayList<Fact> factList;
	private Random randomGen;

	public FactList()
	{
		this.factList = new ArrayList<Fact>();
		randomGen = new Random (System.currentTimeMillis());
	}

	public void addFact(Fact fact)
	{
	    if (fact != null && fact.getAuthor() != null && fact.getType() != null && fact.getText() != null) {
	        factList.add(fact);  // only add valid facts
	    } 
	}

	public int getSize(){
		return factList.size();
	}

	public Fact getFact(int index){
		return (Fact) factList.get (index);
	}


	public Fact getRandomFact(){
		return factList.get(randomGen.nextInt(factList.size()));
	}
	
    public FactList search(String searchString, int mode) {
        FactList results = new FactList();
        for (Fact fact : factList) {
            if (matchesSearchCriteria(fact, searchString, mode)) {
                results.addFact(fact);
            }
        }
        return results;
    }
	
	// extracted method to handle matching logic to improve readability
    private boolean matchesSearchCriteria(Fact fact, String searchString, int mode) {
        String searchLower = searchString.toLowerCase();
        switch (mode) {
            case FactSearchMode.AUTHOR_VAL:
                return fact.getAuthor().toLowerCase().contains(searchLower);
            case FactSearchMode.TEXT_VAL:
                return fact.getText().toLowerCase().contains(searchLower);
            case FactSearchMode.TYPE_VAL:
                return fact.getType().toLowerCase().contains(searchLower);
            case FactSearchMode.ALL_VAL:
                return fact.getAuthor().toLowerCase().contains(searchLower) ||
                        fact.getText().toLowerCase().contains(searchLower) ||
                        fact.getType().toLowerCase().contains(searchLower);
            default:
                return false;
        }
    }

}

