public class A3{
	public static void main(String[] args) {
		int nrOfMatches = Integer.parseInt(args[0]);
		double betHome = Double.parseDouble(args[1]);
		double betAway = Double.parseDouble(args[2]);
		int awayWins = 0;
		int awayTies = 0;
		int awayLoses = 0;
		int homeWins = 0;
		int homeTies = 0;
		int homeLoses = 0;
		double probability = 0;
		double balance = 0;

		// Your code here...
	    for (int i = 1; i <= nrOfMatches; i++) {
	    	if (i % 2 == 0){
	    		probability = Math.random();

	    		if (probability < 0.3){
	    			awayWins++; 
	    			balance += betAway * 2.25;
	    		}
	    		else if (probability < 0.6){
	    			awayTies++;
	    			balance -= betAway;
	    		}
	    		else{
	    			awayLoses++;
	    			balance -= betAway;
	    		}
	    	}
	    	else{
	    		probability = Math.random();

	    		if (probability<0.66) {
	    			homeWins++;
	    			balance += betHome * 0.5;
	    		}
	    		else if(probability<0.9){
	    			homeTies++;
	    			balance -= betHome;
	    		}
	    		else{
	    			homeLoses++;
	    			balance -= betHome;
	    		}


	    	}
	    	
	    }

	    // avrunder till två Decimaler 
	    balance = balance*100;
	    balance = Math.round(balance);
	    balance= balance/100;
			
		// WARNING! Do not change these lines. Use exactly these strings as your output.

		System.out.println("Home:" + homeWins + " wins, " + homeTies + " ties, " + homeLoses + " loses");
		System.out.println("Away: " + awayWins + " wins, " + awayTies + " ties, " + awayLoses + " loses");
		System.out.println("Balance: " + balance);
	}
}
