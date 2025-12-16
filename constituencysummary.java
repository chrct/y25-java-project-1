
	package Package.com.klu.era.model;
	import java.util.*; 
	
	public class constituencysummary { 

	    private String constituency; 

	    private Map<String,Integer> votesByParty = new HashMap<>(); 

	    private double turnout; 
	    private String winner; 
	    private int margin; 
 
	                                             
	    public constituencysummary(String constituency) { 
	    this.constituency = constituency; 
	} 

	 
	     
	    public void addVotes(String party, int votes) { 

	        votesByParty.put(party, votesByParty.getOrDefault(party, 0) + votes); 

	    } 

	 

	    public void computeTurnout(int totalVotes, int registered) { 

	        this.turnout = registered == 0 ? 0 : (totalVotes * 100.0 / registered); 

	    } 

	 	    public void determineWinner() { 

	        winner = ""; 
	        int max = -1; 
	        int second = -1; 

	        for (String party : votesByParty.keySet()) { 

	            int v = votesByParty.get(party); 

	            if (v > max) { 

	                second = max; 

	                max = v; 

	                winner = party; 

	            } else if (v > second) { 

	                second = v; 

	            } 

	        } 

	        margin = max - second; 

	    } 

	 

	    public String getWinner() { return winner; } 

	    public int getMargin() { return margin; } 

	 

	    public String toCsv() { 

	        return constituency + "," + winner + "," + margin + "," + String.format("%.2f", turnout); 

	    } 

	 

	    public void display() { 

	        System.out.println("----- " + constituency + " -----"); 

	        System.out.println("Winner: " + winner + " | Margin: " + margin); 

	        System.out.println("Turnout: " + turnout + "%"); 

	        System.out.println("Votes by party: " + votesByParty); 

	    } 

	}
	
	

