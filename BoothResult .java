package Package.com.klu.era.model;

public class BoothResult {
	

	    private String booth; 

	    private String constituency; 

	    private String party; 

	    private int votes; 

	    private int registered; 
	    
	    
		    public BoothResult(String booth, String consti, String party, int votes, int registered)
		    { 

	        this.booth = booth; 

	        this.constituency = consti; 

	        this.party = party; 

	        this.votes = votes; 

	        this.registered = registered; 

	        } 
         public String getBooth() { return booth; } 

	    public String getConstituency() { return constituency; } 

	    public String getParty() { return party; } 

	    public int getVotes() { return votes; } 

	    public int getRegistered() { return registered; } 

	 

	    public String toCsv() { 

	        return booth + "," + constituency + "," + party + "," + votes + "," + registered; 

	    } 

	}

